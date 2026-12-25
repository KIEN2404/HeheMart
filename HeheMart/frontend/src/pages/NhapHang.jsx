import { useEffect, useState } from 'react'
import { goiApi } from '../service/api'

const tien = (so) => Number(so).toLocaleString('vi-VN') + ' đ'
const FORM_TRONG = { MaHangHoa: '', SoLuong: '', GiaNhap: '', GhiChu: '' }

function NhapHang() {
  const [hangHoa, setHangHoa] = useState([])
  const [lichSu, setLichSu] = useState([])
  const [form, setForm] = useState(FORM_TRONG)
  const [loi, setLoi] = useState('')
  const [thongBao, setThongBao] = useState('')
  const [dangGui, setDangGui] = useState(false)

  function taiDuLieu() {
    goiApi('/hang-hoa/de-ban')
        .then(setHangHoa)
        .catch((e) => setLoi(e.message))
    goiApi('/nhap-hang')
        .then(setLichSu)
        .catch((e) => setLoi(e.message))
  }

  useEffect(taiDuLieu, [])

  // Dùng chung cho mọi ô nhập, dựa vào thuộc tính name
  function doiGiaTri(e) {
    setForm({ ...form, [e.target.name]: e.target.value })
  }

  async function luuPhieuNhap(e) {
    e.preventDefault()
    setLoi('')
    setThongBao('')
    setDangGui(true)
    try {
      await goiApi('/nhap-hang', 'POST', {
        MaHangHoa: Number(form.MaHangHoa),
        SoLuong: Number(form.SoLuong),
        GiaNhap: Number(form.GiaNhap),
        GhiChu: form.GhiChu,
      })
      setForm(FORM_TRONG)
      setThongBao('Đã nhập hàng vào kho')
      taiDuLieu()
    } catch (err) {
      setLoi(err.message)
    }
    setDangGui(false)
  }

  const tenHang = (ma) => hangHoa.find((h) => h.MaHangHoa === ma)?.TenHangHoa || `Hàng số ${ma}`

  return (
    <div style={{ display: 'grid', gap: 16 }}>
      <form className="khung" onSubmit={luuPhieuNhap} style={{ display: 'flex', flexWrap: 'wrap', gap: 8 }}>
        <select name="MaHangHoa" value={form.MaHangHoa} onChange={doiGiaTri} required>
          <option value="">Chọn hàng hóa</option>
          {hangHoa.map((h) => (
            <option key={h.MaHangHoa} value={h.MaHangHoa}>
              {h.TenHangHoa} (còn {h.SoLuongTon})
            </option>
          ))}
        </select>
        <input name="SoLuong" type="number" min="1" placeholder="Số lượng" value={form.SoLuong} onChange={doiGiaTri} required />
        <input name="GiaNhap" type="number" min="0" placeholder="Giá nhập 1 đơn vị" value={form.GiaNhap} onChange={doiGiaTri} required />
        <input name="GhiChu" placeholder="Ghi chú" value={form.GhiChu} onChange={doiGiaTri} />
        <button type="submit" disabled={dangGui}>Nhập hàng</button>
      </form>

      {loi && <div className="thong-bao-loi">{loi}</div>}
      {thongBao && <div>{thongBao}</div>}

      <table>
        <thead>
          <tr>
            <th>Ngày nhập</th>
            <th>Hàng hóa</th>
            <th>Số lượng</th>
            <th>Giá nhập</th>
            <th>Tổng tiền</th>
            <th>Ghi chú</th>
          </tr>
        </thead>
        <tbody>
          {lichSu.map((p) => (
            <tr key={p.MaNhapHang}>
              <td>{new Date(p.NgayNhap).toLocaleString('vi-VN')}</td>
              <td>{tenHang(p.MaHangHoa)}</td>
              <td>{p.SoLuong}</td>
              <td>{tien(p.GiaNhap)}</td>
              <td>{tien(p.TongTien)}</td>
              <td>{p.GhiChu}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}

export default NhapHang