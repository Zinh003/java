import './Avatar.css'; // Nạp CSS riêng cho Avatar

// Đối tượng mặc định nếu người gọi <Avatar /> không truyền prop `user`
const defaultUser = {
  name: 'Cửa hàng điện thoại',
  birthDate: '01/01/2024',
  imageUrl: '/product/shop-logo.jpg', // Ảnh nằm trong public/product/ nên gọi bằng đường dẫn /product/...
};

// Destructuring `user` với giá trị mặc định là `defaultUser`
function Avatar({ user = defaultUser }) {
  return (
    <div className="avatar-box">
      {/* Nhúng biến JS vào thuộc tính src và alt bằng dấu {} */}
      <img className="avatar" src={user.imageUrl} alt={user.name} />
      {/* Tên/họ tên của shop hoặc người dùng */}
      <strong>{user.name}</strong>
      {/* Ngày sinh / ngày thành lập */}
      <small>Ngày sinh: {user.birthDate}</small>
    </div>
  );
}

export default Avatar;