import { useEffect, useState } from 'react'
import DangNhap from './pages/DangNhap.jsx'
import BanHang from './pages/BanHang.jsx'
import TongQuan from './pages/TongQuan.jsx'
import DonHang from './pages/DonHang.jsx'
import NhapHang from './pages/NhapHang.jsx'
import DanhMuc from './pages/DanhMuc.jsx'
import HangHoa from './pages/HangHoa.jsx'
import KhachHang from './pages/KhachHang.jsx'
import NhanVien from './pages/NhanVien.jsx'
import { goiApi, dangXuat } from './service/api'


// Danh sách chức năng và vai trò được dùng
const CA_HAI = ['QUAN_LY', 'THU_NGAN']
const QUAN_LY = ['QUAN_LY']
const CHUC_NANG = [
  { ma: 'tongQuan', ten: 'Tổng quan', vaiTro: QUAN_LY, icon: 'fa-chart-line' },
  { ma: 'banHang', ten: 'Bán hàng', vaiTro: CA_HAI, icon: 'fa-cart-shopping' },
  { ma: 'donHang', ten: 'Đơn hàng', vaiTro: CA_HAI, icon: 'fa-clipboard-list' },
  { ma: 'nhapHang', ten: 'Nhập hàng', vaiTro: CA_HAI, icon: 'fa-truck-loading' },
  { ma: 'danhMuc', ten: 'Danh mục', vaiTro: QUAN_LY, icon: 'fa-tags' },
  { ma: 'hangHoa', ten: 'Hàng hóa', vaiTro: QUAN_LY, icon: 'fa-box' },
  { ma: 'khachHang', ten: 'Khách hàng', vaiTro: QUAN_LY, icon: 'fa-users' },
  { ma: 'nhanVien', ten: 'Nhân viên', vaiTro: QUAN_LY, icon: 'fa-user-gear' },
]

const TRANG = {
  tongQuan: <TongQuan />,
  banHang: <BanHang />,
  donHang: <DonHang />,
  nhapHang: <NhapHang />,
  danhMuc: <DanhMuc />,
  hangHoa: <HangHoa />,
  khachHang: <KhachHang />,
  nhanVien: <NhanVien />,
}

function App() {
  const [nguoiDung, setNguoiDung] = useState(null)
  const [trang, setTrang] = useState('banHang')
  const [dangTai, setDangTai] = useState(() => !!sessionStorage.getItem('maDangNhap'))

  // Tải lại trang thì lấy lại thông tin người đang đăng nhập
  useEffect(() => {
    if (sessionStorage.getItem('maDangNhap')) {
      goiApi('/dang-nhap')
        .then(setNguoiDung)
        .catch(dangXuat)
        .finally(() => setDangTai(false))
    }
  }, [])

  function xuLyDangXuat() {
    dangXuat()
    setNguoiDung(null)
    setTrang('banHang')
  }

  if (dangTai) return <p>Đang tải...</p>
  if (!nguoiDung) return <DangNhap khiDangNhap={setNguoiDung} />

  const menu = CHUC_NANG.filter((muc) => muc.vaiTro.includes(nguoiDung.VaiTro))
  const trangHienTai = menu.find((muc) => muc.ma === trang)

  return (
    <div style={{ display: 'flex', flexWrap: 'wrap', minHeight: '100vh' }}>
      <nav
        style={{
          width: 200,
          padding: 12,
          background: 'var(--mau-chinh)',
          color: 'var(--mau-trang)',
          display: 'flex',
          flexDirection: 'column',
          gap: 6,
          position: 'sticky',
          top: 0,
          height: '100vh',
          overflowY: 'auto',
        }}
      >
        <strong style={{ fontSize: 26, marginBottom: 28, textAlign: 'center' }}>
          <i className="fa-solid fa-store"></i>
          {' '}HeheMart
        </strong>
        {menu.map((muc) => (
          <button
            key={muc.ma}
            onClick={() => setTrang(muc.ma)}
            style={muc.ma === trang ? { background: 'var(--mau-nhan)', color: 'var(--mau-chu)' } : {}}
          >
            <i className={`fa-solid ${muc.icon}`} style={{ width: 20 }}></i>
            {' ' + muc.ten}
          </button>
        ))}
        <div
          style={{
            marginTop: 'auto',
            paddingTop: 12,
            borderTop: '1px solid rgba(255, 255, 255, 0.3)',
            display: 'grid',
            gap: 8,
            textAlign: 'center',
          }}
        >
          <span>{nguoiDung.HoTen}</span>
          <button className="phu" onClick={xuLyDangXuat}>
            <i className="fa-solid fa-right-from-bracket"></i>
            {' '} Đăng xuất
          </button>
        </div>
      </nav>

      <main style={{ flex: 1, padding: 20, minWidth: 300, overflowX: 'auto' }}>
        <h1>{trangHienTai?.ten}</h1>
        {TRANG[trang] || <p>Trang này đang được xây dựng.</p>}
      </main>
    </div>
  )
}

export default App