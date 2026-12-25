import { useEffect, useState } from 'react'
import { goiApi } from '../service/api'

const FORM_TRONG = { MaDanhMuc: null, TenDanhMuc: '', MoTa: '' }

function DanhMuc() {
  const [danhSach, setDanhSach] = useState([])
  const [hangHoa, setHangHoa] = useState([])
  const [tuKhoa, setTuKhoa] = useState('')
  const [form, setForm] = useState(FORM_TRONG)
  const [loi, setLoi] = useState('')

  function taiDanhSach() {
    goiApi('/danh-muc')
        .then(setDanhSach)
        .catch((e) => setLoi(e.message))
    goiApi('/hang-hoa')
        .then(setHangHoa)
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
      // Có mã là đang sửa, chưa có mã là thêm mới
      if (form.MaDanhMuc) {
        await goiApi(`/danh-muc/${form.MaDanhMuc}`, 'PUT', form)
      } else {
        await goiApi('/danh-muc', 'POST', form)
      }
      setForm(FORM_TRONG)
      taiDanhSach()
    } catch (err) {
      setLoi(err.message)
    }
  }

  async function xoa(muc) {
    if (!window.confirm(`Xóa danh mục "${muc.TenDanhMuc}"?`)) return
    setLoi('')
    try {
      await goiApi(`/danh-muc/${muc.MaDanhMuc}`, 'DELETE')
      setForm(FORM_TRONG)
      taiDanhSach()
    } catch (err) {
      setLoi(err.message)
    }
  }

    const demHang = (maDanhMuc) => hangHoa.filter((h) => h.MaDanhMuc === maDanhMuc).length
    const tu = tuKhoa.trim().toLowerCase()
    const hienThi = danhSach.filter(
        (muc) => String(muc.MaDanhMuc) === tu || muc.TenDanhMuc.toLowerCase().includes(tu),
    )

  return (
    <div style={{ display: 'grid', gap: 16 }}>
      <form className="khung" onSubmit={luu} style={{ display: 'flex', flexWrap: 'wrap', gap: 8 }}>
        <input name="TenDanhMuc" placeholder="Tên danh mục" value={form.TenDanhMuc} onChange={doiGiaTri} required />
        <input name="MoTa" placeholder="Mô tả" value={form.MoTa || ''} onChange={doiGiaTri} style={{ flex: 1 }} />
        <button type="submit">{form.MaDanhMuc ? 'Lưu thay đổi' : 'Thêm danh mục'}</button>
        {form.MaDanhMuc && (
          <button type="button" className="phu" onClick={() => setForm(FORM_TRONG)}>
            Hủy
          </button>
        )}
      </form>

      {loi && <div className="thong-bao-loi">{loi}</div>}
         <input placeholder="Tìm danh mục theo mã hoặc tên" value={tuKhoa} onChange={(e) => setTuKhoa(e.target.value)} />
      <table>
        <thead>
          <tr>
            <th>Mã</th>
            <th>Tên danh mục</th>
            <th>Mô tả</th>
            <th>Số hàng hóa</th>
            <th></th>
          </tr>
        </thead>
        <tbody>
          {hienThi.map((muc) => (
            <tr key={muc.MaDanhMuc}>
              <td>{muc.MaDanhMuc}</td>
              <td>{muc.TenDanhMuc}</td>
              <td>{muc.MoTa}</td>
              <td>{demHang(muc.MaDanhMuc)}</td>
              <td style={{ textAlign: 'right', paddingRight: '50px' }}>
                <button className="phu" onClick={() => setForm(muc)}>Sửa</button>{' '}
                <button className="xoa" onClick={() => xoa(muc)}>Xóa</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}

export default DanhMuc