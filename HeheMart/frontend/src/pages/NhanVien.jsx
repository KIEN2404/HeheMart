import { useEffect, useState } from 'react'
import { goiApi } from '../service/api'

const FORM_TRONG = {
  MaNguoiDung: null,
  TenDangNhap: '',
  MatKhau: '',
  HoTen: '',
  SoDienThoai: '',
  VaiTro: 'THU_NGAN',
  DangHoatDong: true,
}

function NhanVien() {
  const [danhSach, setDanhSach] = useState([])
  const [toi, setToi] = useState(null) // tài khoản đang đăng nhập
  const [form, setForm] = useState(FORM_TRONG)
  const [loi, setLoi] = useState('')

  function taiDanhSach() {
    goiApi('/nhan-vien').then(setDanhSach).catch((e) => setLoi(e.message))
  }

  useEffect(() => {
    taiDanhSach()
    goiApi('/dang-nhap')
        .then(setToi)
        .catch((e) => setLoi(e.message))
  }, [])

  // Không cho tự khóa hoặc tự đổi quyền của chính mình
  const laToi = form.MaNguoiDung !== null && form.MaNguoiDung === toi?.MaNguoiDung

  function doiGiaTri(e) {
    const { name, value, type, checked } = e.target
    setForm({ ...form, [name]: type === 'checkbox' ? checked : value })
  }

  async function luu(e) {
    e.preventDefault()
    setLoi('')
    try {
      if (form.MaNguoiDung) {
        await goiApi(`/nhan-vien/${form.MaNguoiDung}`, 'PUT', form)
      } else {
        await goiApi('/nhan-vien', 'POST', form)
      }
      setForm(FORM_TRONG)
      taiDanhSach()
    } catch (err) {
      setLoi(err.message)
    }
  }

  async function khoa(nv) {
    if (!window.confirm(`Khóa tài khoản của "${nv.HoTen}"?`)) return
    setLoi('')
    try {
      await goiApi(`/nhan-vien/${nv.MaNguoiDung}`, 'DELETE')
      setForm(FORM_TRONG)
      taiDanhSach()
    } catch (err) {
      setLoi(err.message)
    }
  }

  return (
    <div style={{ display: 'grid', gap: 16 }}>
      <form className="khung" onSubmit={luu} style={{ display: 'flex', flexWrap: 'wrap', gap: 8, alignItems: 'center' }}>
        <input name="HoTen" placeholder="Họ tên" value={form.HoTen} onChange={doiGiaTri} required />
        <input name="SoDienThoai" type="tel" placeholder="Số điện thoại" value={form.SoDienThoai || ''} onChange={doiGiaTri} />
        <input name="TenDangNhap" placeholder="Tên đăng nhập" value={form.TenDangNhap} onChange={doiGiaTri} required disabled={!!form.MaNguoiDung} />
        {!laToi && (
          <input
            name="MatKhau"
            type="password"
            autoComplete="new-password"
            placeholder={form.MaNguoiDung ? 'Mật khẩu mới (nếu đổi)' : 'Mật khẩu'}
            value={form.MatKhau}
            onChange={doiGiaTri}
            required={!form.MaNguoiDung}
          />
        )}
        <select name="VaiTro" value={form.VaiTro} onChange={doiGiaTri} disabled={laToi}>
          <option value="THU_NGAN">Thu ngân</option>
          <option value="QUAN_LY">Quản lý</option>
        </select>
        <label>
          <input name="DangHoatDong" type="checkbox" checked={form.DangHoatDong} onChange={doiGiaTri} disabled={laToi} /> Đang làm việc
        </label>
        <button type="submit">{form.MaNguoiDung ? 'Lưu thay đổi' : 'Thêm nhân viên'}</button>
        {form.MaNguoiDung && (
          <button type="button" className="phu" onClick={() => setForm(FORM_TRONG)}>Hủy</button>
        )}
      </form>

      {loi && <div className="thong-bao-loi">{loi}</div>}

      <table>
        <thead>
          <tr>
            <th>Họ tên</th>
            <th>Tên đăng nhập</th>
            <th>Số điện thoại</th>
            <th>Vai trò</th>
            <th>Trạng thái</th>
            <th></th>
          </tr>
        </thead>
        <tbody>
          {danhSach.map((nv) => (
            <tr key={nv.MaNguoiDung}>
              <td>{nv.HoTen}</td>
              <td>{nv.TenDangNhap}</td>
              <td>{nv.SoDienThoai}</td>
              <td>{nv.VaiTro === 'QUAN_LY' ? 'Quản lý' : 'Thu ngân'}</td>
              <td>{nv.DangHoatDong ? 'Đang làm việc' : 'Đã khóa'}</td>
              <td style={{ textAlign: 'right', paddingRight: '50px' }}>
                {nv.DangHoatDong && nv.MaNguoiDung !== toi?.MaNguoiDung && (
                  <button className="xoa" onClick={() => khoa(nv)}>Khóa</button>
                )}{' '}
                <button className="phu" onClick={() => setForm({ ...nv, MatKhau: '' })}>Sửa</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}

export default NhanVien