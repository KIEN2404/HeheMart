const DIA_CHI = 'http://localhost:8080/api'

// Mã hóa "tên:mật khẩu" theo chuẩn HTTP Basic (dùng được cả chữ có dấu)
function taoMaDangNhap(tenDangNhap, matKhau) {
  const bytes = new TextEncoder().encode(tenDangNhap + ':' + matKhau)
  return 'Basic ' + btoa(String.fromCharCode(...bytes))
}

// Hàm dùng chung cho mọi lần gọi backend
export async function goiApi(duongDan, phuongThuc = 'GET', duLieu) {
  const headers = {}
  const maDangNhap = sessionStorage.getItem('maDangNhap')
  if (maDangNhap) {
    headers['Authorization'] = maDangNhap
  }
  if (duLieu) {
    headers['Content-Type'] = 'application/json'
  }

  const phanHoi = await fetch(DIA_CHI + duongDan, {
    method: phuongThuc,
    headers: headers,
    body: duLieu ? JSON.stringify(duLieu) : undefined,
  })

  // Một số API (như xóa) không trả về nội dung
  const noiDung = await phanHoi.text()
  const ketQua = noiDung ? JSON.parse(noiDung) : null

  if (!phanHoi.ok) {
    if (phanHoi.status === 401) {
      throw new Error('Sai tài khoản hoặc mật khẩu')
    }
    if (phanHoi.status === 403) {
      throw new Error('Bạn không có quyền dùng chức năng này')
    }
    throw new Error(ketQua?.message || 'Có lỗi xảy ra, vui lòng thử lại')
  }
  return ketQua
}

export async function dangNhap(tenDangNhap, matKhau) {
  sessionStorage.setItem('maDangNhap', taoMaDangNhap(tenDangNhap, matKhau))
  try {
    return await goiApi('/dang-nhap')
  } catch (loi) {
    dangXuat()
    throw loi
  }
}

export function dangXuat() {
  sessionStorage.removeItem('maDangNhap')
}