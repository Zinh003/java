import './Product.css'; // Nạp CSS riêng cho thẻ sản phẩm
import Detail from './Detail'; // Nhúng component Detail (Bài tập 3) vào trong mỗi thẻ

// Component nhận 1 object `product` từ App.js để hiển thị thông tin điện thoại
function Product({ product }) {
  return (
    <div className="product-card">
      {/* Ảnh sản phẩm lấy từ public/product/... */}
      <img className="product-image" src={product.image} alt={product.name} />

      {/* Tên, giá và mô tả ngắn */}
      <h3>{product.name}</h3>
      <p className="product-price">{product.price}</p>
      <p className="product-desc">{product.description}</p>

      {/* Thông tin chi tiết: Kích thước, Màu sắc, Số lượng còn, Mô tả đầy đủ */}
      <Detail detail={product.detail} />
    </div>
  );
}

export default Product; // Xuất đúng component Product (không phải Avatar)