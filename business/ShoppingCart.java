package Session14.BTVN.b6.business;

import Session14.BTVN.b6.exception.NotEnoughStockException;
import Session14.BTVN.b6.exception.NotFoundIDException;
import Session14.BTVN.b6.model.CartItem;
import Session14.BTVN.b6.model.Product;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


public class ShoppingCart {
    private List<CartItem> items = new ArrayList<>();
    private List<Product> products = new ArrayList<>();

    //Hàm đi tìm Product từ productId (trong kho)
    public Product findProduct(String productId) throws NotFoundIDException {
        for (Product product : products) {
            if (product.getId().equalsIgnoreCase(productId)) return product;
        }
        throw new NotFoundIDException("<!> Lỗi: Không tìm thấy sản phẩm trong kho");
    }

    //Add to cart
    public void addToCart(String productId, int quantity) throws NotFoundIDException, NotEnoughStockException {
        Product product = findProduct(productId);

        if (quantity > product.getStock())
            throw new NotEnoughStockException("<!> Lỗi: Không đủ hàng! Kho chỉ còn " + product.getStock());

        for (CartItem item : items) {
            if (item.getProduct().getId().equalsIgnoreCase(productId)) {
                item.setQuantity(item.getQuantity() + quantity);
                product.setStock(product.getStock() - quantity);
                System.out.println("=> Thêm sản phẩm thành công vào giỏ hàng");
                return;
            }
        }
        product.setStock(product.getStock() - quantity);
        items.add(new CartItem(product, quantity));
        System.out.println("=> Thêm sản phẩm thành công vào giỏ hàng");
    }

    //Remove from cart
    public void removeFromCart(String productId) throws NotFoundIDException {
        Product product = findProduct(productId);
        boolean found = false;
        for (Iterator<CartItem> it = items.iterator(); it.hasNext(); ) {
            CartItem item = it.next();
            if (item.getProduct().getId().equalsIgnoreCase(productId)) {
                found = true;
                product.setStock(product.getStock() + item.getQuantity());
                it.remove();
                System.out.println("=>Xóa sản phẩm thành công khỏi giỏ hàng");
                break;
            }
        }
        if (!found) throw new NotFoundIDException("<!> Lỗi: Không tìm thấy sản phẩm trong giỏ hàng");
    }

    // Display cart
    public void displayCart() {
        for (CartItem item : items) {
            System.out.println(item.toString());
        }
    }

    // Checkout
    public void checkout() {
        double totalAmount = 0;
        System.out.println("Danh sách thanh toán cho mỗi sản phẩm:");
        for (CartItem item : items) {
            double price = item.getTotalPrice();
            System.out.println(item.getProduct().toString() + " : " + price + " VNĐ");
            totalAmount += price;
        }
        System.out.println("Tổng tiền cẩn thanh toán = " + totalAmount + " VNĐ");
    }

    //Display Products (thêm cái này cho menu1)
    public void displayProducts() {
        for (Product product : products) {
            System.out.println(product.toString());
        }
    }
    //thêm mẫu sp
    public void seedProducts() {
        products.add(new Product("P01", "But bi", 5000, 50));
        products.add(new Product("P02", "Vo ke ngang", 12000, 40));
        products.add(new Product("P03", "But chi", 4000, 60));
    }
}
