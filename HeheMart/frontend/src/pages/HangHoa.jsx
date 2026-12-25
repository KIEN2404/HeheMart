import { useEffect, useState } from 'react'
import { goiApi } from '../service/api'

const tien = (so) => Number(so).toLocaleString('vi-VN') + ' đ'
const FORM_TRONG = { MaHangHoa: null, MaDanhMuc: '', TenHangHoa: '', DonViTinh: '', GiaBan: '', DangBan: true }

function HangHoa() {
  const [danhSach, setDanhSach] = useState([])
  const [danhMuc, setDanhMuc] = useState([])
  const [tuKhoa, setTuKhoa] = useState('')
  const [form, setForm] = useState(FORM_TRONG)
  const [loi, setLoi] = useState('')

  function taiDanhSach() {
    goiApi('/hang-hoa').then(setDanhSach).catch((e) => setLoi(e.message))
  }

  useEffect(() => {
    taiDanhSach()
    goiApi('/danh-muc')
        .then(setDanhMuc)
        .catch((e) => setLoi(e.message))
  }, [])

  function doiGiaTri(e) {
    const { name, value, type, checked } = e.target
    setForm({ ...form, [name]: type === 'checkbox' ? checked : value })
  }

  async function luu(e) {
    e.preventDefault()
    setLoi('')
    try {
      if (form.MaHangHoa) {
        await goiApi(`/hang-hoa/${form.MaHangHoa}`, 'PUT', form)
      } else {
        await goiApi('/hang-hoa', 'POST', form)
      }
      setForm(FORM_TRONG)
      taiDanhSach()
    } catch (err) {
      setLoi(err.message)
    }
  }

  async function ngungBan(hang) {
    if (!window.confirm(`Ngừng bán "${hang.TenHangHoa}"?`)) return
    setLoi('')
    try {
      await goiApi(`/hang-hoa/${hang.MaHangHoa}`, 'DELETE')
      setForm(FORM_TRONG)
      taiDanhSach()
    } catch (err) {
      setLoi(err.message)
    }
  }

  const tenDanhMuc = (ma) => danhMuc.find((d) => d.MaDanhMuc === ma)?.TenDanhMuc
  const tu = tuKhoa.trim().toLowerCase()
  const hienThi = danhSach.filter(
    (h) => String(h.MaHangHoa) === tu || h.TenHangHoa.toLowerCase().includes(tu),
  )

  return (
    <div style={{ display: 'grid', gap: 16 }}>
      <form className="khung" onSubmit={luu} style={{ display: 'flex', flexWrap: 'wrap', gap: 8, alignItems: 'center' }}>
        <input name="TenHangHoa" placeholder="Tên hàng hóa" value={form.TenHangHoa} onChange={doiGiaTri} required />
        <select name="MaDanhMuc" value={form.MaDanhMuc} onChange={doiGiaTri} required>
          <option value="">Chọn danh mục</option>
          {danhMuc.map((d) => (
            <option key={d.MaDanhMuc} value={d.MaDanhMuc}>{d.TenDanhMuc}</option>
          ))}
        </select>
        <input name="DonViTinh" placeholder="Đơn vị tính" value={form.DonViTinh} onChange={doiGiaTri} required />
        <input name="GiaBan" type="number" min="0" placeholder="Giá bán" value={form.GiaBan} onChange={doiGiaTri} required />
        <label>
          <input name="DangBan" type="checkbox" checked={form.DangBan} onChange={doiGiaTri} /> Đang bán
        </label>
        <button type="submit">{form.MaHangHoa ? 'Lưu thay đổi' : 'Thêm hàng hóa'}</button>
        {form.MaHangHoa && (
          <button type="button" className="phu" onClick={() => setForm(FORM_TRONG)}>Hủy</button>
        )}
      </form>

      {loi && <div className="thong-bao-loi">{loi}</div>}
        <input placeholder="Tìm hàng hóa theo mã hoặc tên" value={tuKhoa} onChange={(e) => setTuKhoa(e.target.value)} />
      <table>
        <thead>
          <tr>
            <th>Mã</th>
            <th>Tên hàng</th>
            <th>Danh mục</th>
            <th>Đơn vị</th>
            <th>Giá nhập</th>
            <th>Giá bán</th>
            <th>Tồn kho</th>
            <th>Trạng thái</th>
            <th></th>
          </tr>
        </thead>
        <tbody>
          {hienThi.map((h) => (
            <tr key={h.MaHangHoa}>
              <td>{h.MaHangHoa}</td>
              <td>{h.TenHangHoa}</td>
              <td>{tenDanhMuc(h.MaDanhMuc)}</td>
              <td>{h.DonViTinh}</td>
              <td>{tien(h.GiaNhap)}</td>
              <td>{tien(h.GiaBan)}</td>
              <td>{h.SoLuongTon}</td>
              <td>{h.DangBan ? 'Đang bán' : 'Ngừng bán'}</td>
              <td style={{ textAlign: 'right', paddingRight: '50px' }}>
                <button className="phu" onClick={() => setForm(h)}>Sửa</button>{' '}
                {h.DangBan && <button className="xoa" onClick={() => ngungBan(h)}>Ngừng bán</button>}
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}

export default HangHoa