import { useEffect, useState } from 'react'
import { goiApi } from '../service/api'

const tien = (so) => Number(so).toLocaleString('vi-VN') + ' đ'

function BanHang() {
  const [hangHoa, setHangHoa] = useState([])
  const [khachHang, setKhachHang] = useState([])
  const [tuKhoa, setTuKhoa] = useState('')
  const [gioHang, setGioHang] = useState({}) // { MaHangHoa: số lượng }
  const [maKhachHang, setMaKhachHang] = useState('')
  const [giamGia, setGiamGia] = useState('')
  const [thuThem, setThuThem] = useState('')
  const [phuongThuc, setPhuongThuc] = useState('TIEN_MAT')
  const [hoaDon, setHoaDon] = useState(null)
  const [loi, setLoi] = useState('')
  const [dangGui, setDangGui] = useState(false)

  function taiHangHoa() {
    goiApi('/hang-hoa/de-ban')
        .then(setHangHoa)
        .catch((e) => setLoi(e.message))
  }

  useEffect(() => {
    taiHangHoa()
    goiApi('/khach-hang/tim-kiem').then(setKhachHang).catch((e) => setLoi(e.message))
  }, [])

  const timHang = (ma) => hangHoa.find((h) => h.MaHangHoa === Number(ma))
  const hienThi = hangHoa.filter((h) =>
    h.TenHangHoa.toLowerCase().includes(tuKhoa.toLowerCase()),
  )
  const dongHang = Object.entries(gioHang).map(([ma, soLuong]) => ({ hang: timHang(ma), soLuong }))
  const tongTienHang = dongHang.reduce((tong, d) => tong + d.hang.GiaBan * d.soLuong, 0)
  const phaiTra = tongTienHang - Number(giamGia) + Number(thuThem)

  function doiSoLuong(ma, thayDoi) {
    const moi = { ...gioHang }
    const soLuong = (moi[ma] || 0) + thayDoi
    if (soLuong > timHang(ma).SoLuongTon) return
    if (soLuong <= 0) delete moi[ma]
    else moi[ma] = soLuong
    setGioHang(moi)
  }

  async function thanhToan() {
    setLoi('')
    setDangGui(true)
    try {
      const ketQua = await goiApi('/don-hang', 'POST', {
        DonHang: {
          MaKhachHang: maKhachHang ? Number(maKhachHang) : null,
          GiamGia: Number(giamGia),
          ThuThem: Number(thuThem),
          PhuongThuc: phuongThuc,
        },
        ChiTiet: dongHang.map((d) => ({ MaHangHoa: d.hang.MaHangHoa, SoLuong: d.soLuong })),
      })
      setHoaDon(ketQua)
      taiHangHoa() // cập nhật tồn kho
    } catch (e) {
      setLoi(e.message)
    }
    setDangGui(false)
  }

  function donMoi() {
    setGioHang({})
    setMaKhachHang('')
    setGiamGia('')
    setThuThem('')
    setPhuongThuc('TIEN_MAT')
    setHoaDon(null)
  }

  // Thanh toán xong thì hiện hóa đơn
  if (hoaDon) {
    const don = hoaDon.DonHang
    return (
      <div className="khung" style={{ maxWidth: 480 }}>
        <h2>Thanh toán thành công</h2>
        <p>Hóa đơn số {don.MaDonHang}, lúc {new Date(don.NgayTao).toLocaleString('vi-VN')}</p>
        <p>Khách hàng: {khachHang.find((k) => k.MaKhachHang === don.MaKhachHang)?.HoTen || 'Khách lẻ'}</p>
        <table>
          <tbody>
            {hoaDon.ChiTiet.map((c) => (
              <tr key={c.MaChiTiet}>
                <td>{timHang(c.MaHangHoa)?.TenHangHoa}</td>
                <td>{c.SoLuong} x {tien(c.DonGia)}</td>
                <td>{tien(c.ThanhTien)}</td>
              </tr>
            ))}
          </tbody>
        </table>
        <p>Tiền hàng: {tien(don.TongTienHang)}</p>
        <p>Giảm giá: {tien(don.GiamGia)}</p>
        <p>Thu thêm: {tien(don.ThuThem)}</p>
        <p><strong>Đã thanh toán: {tien(don.ThanhToan)}</strong></p>
        <p>Phương thức: {don.PhuongThuc === 'TIEN_MAT' ? 'Tiền mặt' : 'Chuyển khoản'}</p>
        <button onClick={donMoi}>Tạo đơn mới</button>
      </div>
    )
  }

  return (
    <div style={{ display: 'flex', flexWrap: 'wrap', gap: 16, alignItems: 'flex-start' }}>
      {/* Bên trái: chọn hàng */}
      <section style={{ flex: 2, minWidth: 280 }}>
        <input
          placeholder="Tìm hàng hóa"
          value={tuKhoa}
          onChange={(e) => setTuKhoa(e.target.value)}
          style={{ width: '100%', marginBottom: 12 }}
        />
        <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fill, minmax(150px, 1fr))', gap: 8 }}>
          {hienThi.map((h) => (
            <button
              key={h.MaHangHoa}
              className="phu"
              disabled={h.SoLuongTon === 0}
              onClick={() => doiSoLuong(h.MaHangHoa, 1)}
            >
              <strong>{h.TenHangHoa}</strong>
              <br />
              {tien(h.GiaBan)}
              <br />
              <small>Còn {h.SoLuongTon}</small>
            </button>
          ))}
        </div>
      </section>

      {/* Bên phải: giỏ hàng và thanh toán */}
      <section className="khung" style={{ flex: 1, minWidth: 280, display: 'grid', gap: 10 }}>
        {dongHang.length === 0 && <p>Bấm vào hàng hóa để thêm vào đơn.</p>}
        {dongHang.map((d) => (
          <div key={d.hang.MaHangHoa} style={{ display: 'flex', gap: 8, alignItems: 'center' }}>
            <span style={{ flex: 1 }}>{d.hang.TenHangHoa}</span>
            <button className="phu" onClick={() => doiSoLuong(d.hang.MaHangHoa, -1)}>-</button>
            {d.soLuong}
            <button className="phu" onClick={() => doiSoLuong(d.hang.MaHangHoa, 1)}>+</button>
          </div>
        ))}

        <select value={maKhachHang} onChange={(e) => setMaKhachHang(e.target.value)}>
          <option value="">Khách lẻ</option>
          {khachHang.map((k) => (
            <option key={k.MaKhachHang} value={k.MaKhachHang}>
              {k.HoTen} - {k.SoDienThoai}
            </option>
          ))}
        </select>
        <input type="number" min="0" placeholder="Giảm giá (đ)" value={giamGia} onChange={(e) => setGiamGia(e.target.value)} />
        <input type="number" min="0" placeholder="Thu thêm (đ)" value={thuThem} onChange={(e) => setThuThem(e.target.value)} />
        <select value={phuongThuc} onChange={(e) => setPhuongThuc(e.target.value)}>
          <option value="TIEN_MAT">Tiền mặt</option>
          <option value="CHUYEN_KHOAN">Chuyển khoản</option>
        </select>

        <div>Tiền hàng: {tien(tongTienHang)}</div>
        <strong>Khách phải trả: {tien(phaiTra)}</strong>
        {loi && <div className="thong-bao-loi">{loi}</div>}
        <button onClick={thanhToan} disabled={dangGui || dongHang.length === 0 || phaiTra < 0}>
          {dangGui ? 'Đang thanh toán...' : 'Xác nhận thanh toán'}
        </button>
      </section>
    </div>
  )
}

export default BanHang