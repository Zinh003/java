import './MyButton.css'; // Nạp CSS riêng cho nút bấm

// `children`: chữ nằm giữa <MyButton>...</MyButton>
// `onClick`: hàm xử lý khi bấm nút
function MyButton({ children = 'Xem chi tiết', onClick }) {
  return (
    // type="button" tránh tự submit nếu sau này nằm trong <form>
    <button type="button" className="button" onClick={onClick}>
      {children}
    </button>
  );
}

export default MyButton;