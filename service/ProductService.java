package service;

import model.Product;

import java.util.ArrayList;


public class ProductService {
    private final ArrayList<Product> productList = new ArrayList<>();

    // Thêm sản phẩm mới
    public void addProduct(Product product) {
        boolean isDuplicate = productList.stream()
                .anyMatch(p -> p.getId() == product.getId());

        productList.add(product);
    }

    // Hiển thị danh sách sản phẩm dưới dạng bảng
    public void displayProducts() {
        if (productList.isEmpty()) {
            System.out.println("Danh sach san pham trong!");
            return;
        }
        String header = String.format("| %-5s | %-20s | %10s | %8s | %-15s |", "ID", "Ten SP", "Gia", "So luong", "Danh muc");
        String line = "+-------+----------------------+------------+----------+-----------------+";
        System.out.println(line);
        System.out.println(header);
        System.out.println(line);
        productList.stream().forEach(System.out::println);
        System.out.println(line);
    }

    // Cập nhật số lượng sản phẩm theo ID
    public void updateQuantityById(int id, int newQuantity) {

    }

    // Xóa sản phẩm đã hết hàng (quantity == 0)
    public void deleteOutOfStockProducts() {
        long count = productList.stream()
                .filter(p -> p.getQuantity() == 0)
                .count();
        if (count == 0) {
            System.out.println("Khong co san pham nao het hang de xoa!");
            return;
        }
        productList.removeIf(p -> p.getQuantity() == 0);
        System.out.println("Da xoa " + count + " san pham het hang thanh cong!");
    }
}

