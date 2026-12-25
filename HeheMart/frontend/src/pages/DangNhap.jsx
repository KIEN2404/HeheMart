import { useState } from 'react'
import { dangNhap } from '../service/api'

function DangNhap({ khiDangNhap }) {
    const [tenDangNhap, setTenDangNhap] = useState('')
    const [matKhau, setMatKhau] = useState('')
    const [loi, setLoi] = useState('')
    const [dangGui, setDangGui] = useState(false)

    async function xuLyDangNhap(e) {
        e.preventDefault() // không cho trình duyệt tải lại trang
        setLoi('')
        setDangGui(true)
        try {
            const nguoiDung = await dangNhap(tenDangNhap, matKhau)
            khiDangNhap(nguoiDung)
        } catch (err) {
            setLoi(err.message)
            setDangGui(false)
        }
    }

    return (
        <form
            className="khung"
            onSubmit={xuLyDangNhap}
            style={{ maxWidth: 360, margin: '12vh auto', display: 'grid', gap: 12 }}
        >
            <h1>Đăng nhập HeheMart</h1>

            <label htmlFor="tenDangNhap">Tên đăng nhập</label>
            <input
                id="tenDangNhap"
                value={tenDangNhap}
                onChange={(e) => setTenDangNhap(e.target.value)}
                required
                autoFocus
            />

            <label htmlFor="matKhau">Mật khẩu</label>
            <input
                id="matKhau"
                type="password"
                value={matKhau}
                onChange={(e) => setMatKhau(e.target.value)}
                required
            />

            {loi && <div className="thong-bao-loi">{loi}</div>}

            <button type="submit" disabled={dangGui}>
                {dangGui ? 'Đang đăng nhập...' : 'Đăng nhập'}
            </button>
        </form>
    )
}

export default DangNhap