import { useEffect, useState } from 'react'
import { goiApi } from '../service/api'

const tien = (so) => Math.round(so).toLocaleString('vi-VN') + ' đ'
const SAP_HET = 10 // tồn kho từ mức này trở xuống là sắp hết

function Bang({ tieuDe, cot, dong }) {
  return (
    <div className="khung" style={{ overflowX: 'auto' }}>
      <h2>{tieuDe}</h2>
      <table>
        <thead>
          <tr>{cot.map((c) => <th key={c}>{c}</th>)}</tr>
        </thead>
        <tbody>
          {dong.map((d, i) => (
            <tr key={i}>{d.map((o, j) => <td key={j}>{o}</td>)}</tr>
          ))}
        </tbody>
      </table>
      {dong.length === 0 && <p>Chưa có dữ liệu.</p>}
    </div>
  )
}

function TongQuan() {
  const [duLieu, setDuLieu] = useState(null)
  const [loi, setLoi] = useState('')

  useEffect(() => {
    Promise.all([goiApi('/tong-quan'), goiApi('/hang-hoa')])
      .then(([thongKe, hangHoa]) => setDuLieu({ thongKe, hangHoa }))
      .catch((e) => setLoi(e.message))
  }, [])

  if (loi) return <p className="thong-bao-loi">{loi}</p>
  if (!duLieu) return <p>Đang tải...</p>

  const { thongKe, hangHoa } = duLieu
  const doanhThu = Number(thongKe.TienMat) + Number(thongKe.ChuyenKhoan)
  const sapHet = hangHoa
    .filter((h) => h.DangBan && h.SoLuongTon <= SAP_HET)
    .sort((a, b) => a.SoLuongTon - b.SoLuongTon)

  const cacO = [
    ['Tổng doanh thu', tien(doanhThu)],
    ['Tiền mặt', tien(thongKe.TienMat)],
    ['Chuyển khoản', tien(thongKe.ChuyenKhoan)],
    ['Số đơn hàng', thongKe.SoDonHang],
    ['Hàng hóa bán được', thongKe.SoHangBanRa],
  ]

  return (
    <div style={{ display: 'grid', gap: 16 }}>
      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(200px, 1fr))', gap: 12 }}>
        {cacO.map(([ten, giaTri]) => (
          <div key={ten} className="khung">
            <div>{ten}</div>
            <strong style={{ fontSize: 26 }}>{giaTri}</strong>
          </div>
        ))}
      </div>

      <Bang
        tieuDe="5 hàng bán chạy hôm nay"
        cot={['Hàng hóa', 'Số lượng']}
        dong={thongKe.BanChay.map((h) => [h.TenHangHoa, h.SoLuong])}
      />
      <Bang
        tieuDe={`Hàng sắp hết (${sapHet.length})`}
        cot={['Hàng hóa', 'Còn lại']}
        dong={sapHet.map((h) => [h.TenHangHoa, `${h.SoLuongTon} ${h.DonViTinh}`])}
      />
    </div>
  )
}

export default TongQuan