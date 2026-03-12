package service;

import model.Product;

import java.util.Scanner;

public class ProductManager {
    private final ProductService productService = new ProductService();
    private final Scanner sc = new Scanner(System.in);

    // Hiển thị menu chính
    public void showMenu() {
        System.out.println("=============================================");
        System.out.println("====== PRODUCT MANAGEMENT SYSTEM ======");
        System.out.println("1. Them san pham moi");
        System.out.println("2. Hien thi danh sach san pham");
        System.out.println("3. Cap nhat so luong theo ID");
        System.out.println("4. Xoa san pham da het hang");
        System.out.println("5. Thoat chuong trinh");
        System.out.println("=============================================");
    }

    // Vòng lặp chính điều hướng chương trình
    public void run() {
        int choice;
        do {
            showMenu();
            System.out.print("Lua chon cua ban: ");
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so tu 1 den 5!");
                choice = -1;
                continue;
            }
            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    productService.displayProducts();
                    break;
                case 3:
                    updateProduct();
                    break;
                case 4:
                    productService.deleteOutOfStockProducts();
                    break;
                case 5:
                    System.out.println("Thoat chuong trinh thanh cong. Tam biet!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le! Vui long chon tu 1 den 5.");
            }
        } while (choice != 5);
        sc.close();
    }

    // Thêm sản phẩm mới
    private void addProduct() {
        try {
            System.out.println("--- THEM SAN PHAM MOI ---");

            System.out.print("Nhap ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Nhap ten san pham: ");
            String name = sc.nextLine();

            System.out.print("Nhap gia san pham: ");
            double price = Double.parseDouble(sc.nextLine());

            System.out.print("Nhap so luong: ");
            int quantity = Integer.parseInt(sc.nextLine());

            System.out.print("Nhap danh muc: ");
            String category = sc.nextLine();

            Product product = new Product(id, name, price, quantity, category);
            productService.addProduct(product);
            System.out.println("Them san pham thanh cong!");
        } catch (InvalidProductException e) {
            System.out.println("Loi: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Loi: Du lieu nhap vao khong hop le!");
        }
    }

    // Cập nhật số lượng sản phẩm theo ID
    private void updateProduct() {
        try {
            System.out.println("--- CAP NHAT SO LUONG SAN PHAM ---");

            System.out.print("Nhap ID san pham can cap nhat: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Nhap so luong moi: ");
            int newQuantity = Integer.parseInt(sc.nextLine());

            productService.updateQuantityById(id, newQuantity);
            System.out.println("Cap nhat so luong thanh cong!");
        } catch (InvalidProductException e) {
            System.out.println("Loi: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Loi: Du lieu nhap vao khong hop le!");
        }
    }
}

