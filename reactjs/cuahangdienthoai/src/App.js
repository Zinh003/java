import { useMemo, useState } from 'react'; // Hook quản lý bộ lọc và ghi nhớ danh sách sau khi lọc
import './App.css'; // Style tổng thể của trang
import Avatar from './components/Avatar'; // Bài tập 1: Họ tên, ngày sinh, ảnh đại diện
import MyButton from './components/MyButton'; // Nút bấm cho thanh lọc danh mục
import Product from './components/Product'; // Bài tập 2: Thẻ sản phẩm (bên trong có Detail - Bài tập 3)
import storeData from './data/Product.json'; // Dữ liệu danh mục & sản phẩm tách riêng ra JSON

// Rút trích danh sách danh mục và sản phẩm từ file JSON
const { categories, products } = storeData;

function App() {
  // State lưu danh mục đang chọn: mặc định 'all' để hiện đủ 3 máy
  const [selectedCategory, setSelectedCategory] = useState('all');

  // Lọc sản phẩm theo danh mục đang chọn
  const filteredProducts = useMemo(() => {
    if (selectedCategory === 'all') return products;
    return products.filter((product) => product.category === selectedCategory);
  }, [selectedCategory]);

  return (
    <div className="App">
      <h1>Cửa hàng điện thoại</h1>

      {/* Bài tập 1 */}
      <Avatar />

      {/* Thanh lọc danh mục sinh từ categories trong Product.json */}
      <div className="toolbar">
        {categories.map((cat) => (
          <MyButton key={cat.id} onClick={() => setSelectedCategory(cat.id)}>
            {cat.label}
          </MyButton>
        ))}
      </div>

      {/* Bài tập 2 + Bài tập 3 */}
      <h2>Danh sách sản phẩm</h2>
      <div className="product-list">
        {filteredProducts.map((product) => (
          <Product key={product.id} product={product} />
        ))}
      </div>
    </div>
  );
}

export default App;