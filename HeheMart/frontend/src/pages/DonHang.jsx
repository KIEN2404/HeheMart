import { useEffect, useState } from 'react'
import { goiApi } from '../service/api'

const tien = (so) => Number(so).toLocaleString('vi-VN') + ' đ'

function DonHang() {
  const [donHang, setDonHang] = useState([])
  const [hangHoa, setHangHoa] = useState([])
  const [loi, setLoi] = useState('')

  useEffect(() => {
    goiApi('/don-hang')
        .then(setDonHang)
        .catch((e) => setLoi(e.message))
    goiApi('/hang-hoa/de-ban')
        .then(setHangHoa)
        .catch((e) => setLoi(e.message))
  }, [])

  async function xemChiTiet(don) {
    setLoi('')
    try {
      const chiTiet = await goiApi(`/don-hang/${don.MaDonHang}/chi-tiet`)

      // Mỗi mặt hàng là một dòng
      const cacDong = chiTiet.map(
        (c) => `${tenHang(c.MaHangHoa)}: ${c.SoLuong} x ${tien(c.DonGia)} = ${tien(c.ThanhTien)}`,
      )

      window.alert(
        [
          `Chi tiết đơn số ${don.MaDonHang}`,
          '',
          ...cacDong,
          '',
          `Giảm giá: ${tien(don.GiamGia)}`,
          `Thu thêm: ${tien(don.ThuThem)}`,
          `Tổng thanh toán: ${tien(don.ThanhToan)}`,
        ].join('\n'),
      )
    } catch (e) {
      setLoi(e.message)
    }
  }

  const tenHang = (ma) => hangHoa.find((h) => h.MaHangHoa === ma)?.TenHangHoa || `Hàng số ${ma}`

  return (
    <div style={{ display: 'grid', gap: 16 }}>
      {loi && <div className="thong-bao-loi">{loi}</div>}

      <table>
        <thead>
          <tr>
            <th>Mã đơn</th>
            <th>Giờ bán</th>
            <th>Thanh toán</th>
            <th>Phương thức</th>
            <th></th>
          </tr>
        </thead>
        <tbody>
          {donHang.map((don) => (
            <tr key={don.MaDonHang}>
              <td>{don.MaDonHang}</td>
              <td>{new Date(don.NgayTao).toLocaleTimeString('vi-VN')}</td>
              <td>{tien(don.ThanhToan)}</td>
              <td>{don.PhuongThuc === 'TIEN_MAT' ? 'Tiền mặt' : 'Chuyển khoản'}</td>
              <td>
                <button className="phu" onClick={() => xemChiTiet(don)}>Xem</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
      {donHang.length === 0 && <p>Hôm nay chưa có đơn hàng nào.</p>}

    </div>
  )
}

export default DonHang