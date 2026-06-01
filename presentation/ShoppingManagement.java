package Session14.BTVN.b6.presentation;

import Session14.BTVN.b6.business.ShoppingCart;
import Session14.BTVN.b6.exception.InvalidNumberException;
import Session14.BTVN.b6.exception.NotEnoughStockException;
import Session14.BTVN.b6.exception.NotFoundIDException;
import Session14.BTVN.b6.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ShoppingManagement {
    static boolean NotEmpty = false;
    static Scanner sc = new Scanner(System.in);
    static String InEnd = "-----------------------------------------------------------";
    static int choice;

    static void menu() {
        System.out.println("""
                =========== MENU ===========
                1. Xem danh sách sản phẩm
                2. Thêm sản phẩm vào giỏ hàng
                3. Xóa sản phẩm khỏi giỏ hàng
                4. Xem giỏ hàng
                5. Thanh toán
                0. Thoát
                ============================
                """);
        System.out.print("Lựa chọn của bạn: ");
        choice = Integer.parseInt(sc.nextLine());
    }

    static void task() {
        ShoppingCart shoppingCart = new ShoppingCart();
        shoppingCart.seedProducts();
        while (true) {
            menu();
            switch (choice) {
                case 1:
                    System.out.println(InEnd);
                    shoppingCart.displayProducts();
                    System.out.println(InEnd);
                    break;
                case 2:
                    System.out.println(InEnd);
                    String id;
                    int quantity;

                    while (true) {
                        System.out.print("Nhập id sản phẩm muốn thêm: ");
                        id = sc.nextLine();
                        try {
                            shoppingCart.findProduct(id);
                            break;
                        } catch (NotFoundIDException e) {
                            System.out.println(e.getMessage());
                        }
                    }

                    while (true) {
                        System.out.print("Nhập số lượng: ");
                        try {
                            quantity = Integer.parseInt(sc.nextLine());   //nhập chữ cũng báo lỗi
                            if (quantity <= 0) throw new Exception();
                            shoppingCart.addToCart(id, quantity);
                            break;
                        } catch (NotEnoughStockException e) {
                            System.out.println(e.getMessage());
                        } catch (Exception e) {
                            //lỗi nhập chữ (parse) + lỗi <=0
                            System.out.println("<!>Lỗi: Số lượng không hợp lệ!");
                        }
                    }
                    NotEmpty = true;
                    System.out.println(InEnd);
                    break;
                case 3:
                    System.out.println(InEnd);
                    if (!NotEmpty) {
                        System.out.println("<!> Giỏ hàng trống");
                        System.out.println(InEnd);
                        break;
                    }
                    while (true) {
                        System.out.print("Nhập vào id sản phẩm muốn xóa khỏi giỏ: ");
                        String idRemove = sc.nextLine();
                        try {
                            shoppingCart.removeFromCart(idRemove);
                            break;
                        } catch (NotFoundIDException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    System.out.println(InEnd);
                    break;
                case 4:
                    System.out.println(InEnd);
                    if (!NotEmpty) {
                        System.out.println("<!> Giỏ hàng trống");
                        System.out.println(InEnd);
                        break;
                    }
                    shoppingCart.displayCart();
                    System.out.println(InEnd);
                    break;
                case 5:
                    System.out.println(InEnd);
                    if (!NotEmpty) {
                        System.out.println("<!> Giỏ hàng trống");
                        System.out.println(InEnd);
                        break;
                    }
                    shoppingCart.checkout();
                    System.out.println(InEnd);
                    break;
                case 0:
                    System.out.println(InEnd);
                    System.out.println("Tạm biệt !");
                    System.out.println(InEnd);
                    System.exit(0);
                default:
                    System.out.println(InEnd);
                    System.out.println("Bạn chỉ được chọn từ 0-5, vui lòng thử lại");
                    System.out.println(InEnd);
                    break;
            }
        }
    }
    public static void main(String[] args) {
        task();
    }
}
