import './Detail.css';  //Nạp file CSS riêng cho component Detail

// Component nhận prop 'detail'từ Product.js để hiện thị thông tin chi tiết của sản phẩm
function Detail({ detail }) {

    if (!detail) return null;

    return (
        <div className="detail-box">
            {/* Hiển thị kích thước máy */}
            <p><strong>Kích thước:</strong> {detail.size}</p>
            {/* Hiển thị các màu sắc có sẵn */}
            <p><strong>Màu sắc:</strong> {detail.color}</p>
            {/* Hiển thị số lượng tồn kho */}
            <p><strong>Số lượng còn lại:</strong> {detail.stock}</p>
            {/* Hiển thị mô tả đầy đủ */}
            <p><strong>Mô tả đầy đủ:</strong> {detail.fullDescription}</p>
        </div>
    );
}

export default Detail;  // Xuất mặc định để Product.js import