import { useEffect, useState } from 'react'
import { goiApi } from '../service/api'

const tien = (so) => Number(so).toLocaleString('vi-VN') + ' đ'
const FORM_TRONG = { MaKhachHang: null, HoTen: '', SoDienThoai: '', DiaChi: '' }

function KhachHang() {
  const [danhSach, setDanhSach] = useState([])
  const [tuKhoa, setTuKhoa] = useState('')
  const [form, setForm] = useState(FORM_TRONG)
  const [loi, setLoi] = useState('')

  function taiDanhSach() {
    goiApi('/khach-hang')
        .then(setDanhSach)
        .catch((e) => setLoi(e.message))
  }

  useEffect(taiDanhSach, [])

  function doiGiaTri(e) {
    setForm({ ...form, [e.target.name]: e.target.value })
  }

  async function luu(e) {
    e.preventDefault()
    setLoi('')
    try {
      if (form.MaKhachHang) {
        await goiApi(`/khach-hang/${form.MaKhachHang}`, 'PUT', form)
      } else {
        await goiApi('/khach-hang', 'POST', form)
      }
      setForm(FORM_TRONG)
      taiDanhSach()
    } catch (err) {
      setLoi(err.message)
    }
  }

  async function xoa(khach) {
    if (!window.confirm(`Xóa khách hàng "${khach.HoTen}"?`)) return
    setLoi('')
    try {
      await goiApi(`/khach-hang/${khach.MaKhachHang}`, 'DELETE')
      setForm(FORM_TRONG)
      taiDanhSach()
    } catch (err) {
      setLoi(err.message)
    }
  }

  // Lọc theo tên hoặc số điện thoại
  const hienThi = danhSach.filter((k) =>
    (k.HoTen + ' ' + k.SoDienThoai).toLowerCase().includes(tuKhoa.toLowerCase()),
  )

  return (
    <div style={{ display: 'grid', gap: 16 }}>
      <form className="khung" onSubmit={luu} style={{ display: 'flex', flexWrap: 'wrap', gap: 8 }}>
        <input name="HoTen" placeholder="Họ tên" value={form.HoTen} onChange={doiGiaTri} required />
        <input name="SoDienThoai" type="tel" placeholder="Số điện thoại" value={form.SoDienThoai} onChange={doiGiaTri} required />
        <input name="DiaChi" placeholder="Địa chỉ" value={form.DiaChi || ''} onChange={doiGiaTri} style={{ flex: 1 }} />
        <button type="submit">{form.MaKhachHang ? 'Lưu thay đổi' : 'Thêm khách hàng'}</button>
        {form.MaKhachHang && (
          <button type="button" className="phu" onClick={() => setForm(FORM_TRONG)}>Hủy</button>
        )}
      </form>

      {loi && <div className="thong-bao-loi">{loi}</div>}

      <input placeholder="Tìm theo tên hoặc số điện thoại" value={tuKhoa} onChange={(e) => setTuKhoa(e.target.value)} />

      <table>
        <thead>
          <tr>
            <th>Họ tên</th>
            <th>Số điện thoại</th>
            <th>Địa chỉ</th>
            <th>Tổng chi tiêu</th>
            <th></th>
          </tr>
        </thead>
        <tbody>
          {hienThi.map((k) => (
            <tr key={k.MaKhachHang}>
              <td>{k.HoTen}</td>
              <td>{k.SoDienThoai}</td>
              <td>{k.DiaChi}</td>
              <td>{tien(k.TongChiTieu)}</td>
              <td style={{ textAlign: 'right', paddingRight: '50px' }}>
                <button className="phu" onClick={() => setForm(k)}>Sửa</button>{' '}
                <button className="xoa" onClick={() => xoa(k)}>Xóa</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}

export default KhachHang