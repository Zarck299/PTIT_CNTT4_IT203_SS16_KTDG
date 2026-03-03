package SS16_KTDG;

import java.util.*;

interface IRepository<T> {
    boolean add(T item);
    boolean removeById(String id);
    T findById(String id);
    List<T> findAll();
}

abstract class Product {
    protected String id;
    protected String name;
    protected double price;

    public Product(String id, String name, double price){
        this.id = id;
        this.name = name;
        this.price = price;
    }
    public String getId(){
        return id;
    }
    public double getPrice(){
        return price;
    }
    public abstract double calculateFinalPrice();
    public void displayInfo(){
        System.out.println("ID: " + id + "Tên: " + name + "Gía: " + price);
    }
}
class ElectronicProduct extends Product {
    public int warrantyMonths;
    public ElectronicProduct(String id, String name, double price, int warrantyMonths){
        super(id, name, price);
        this.warrantyMonths = warrantyMonths;
    }
    @Override
    public double calculateFinalPrice(){
        if (warrantyMonths > 12) {
            return price + 1000000;
        }
        return price;
    }
    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Số tháng bảo hành: " + warrantyMonths);
    }
}
class FoodProduct extends Product {
    public int discountPrecent;
    public FoodProduct(String id, String name, double price, int discountPrecent){
        super(id, name, price);
        this.discountPrecent = discountPrecent;
    }
    @Override
    public void  displayInfo(){
        super.displayInfo();
        System.out.println("Phần trăm giảm giá: " + discountPrecent);
    }
}

class ProductRespository implements IRepository<Product> {
    private List<Product> productList = new ArrayList<>();
    private Map<String, Product> productMap = new HashMap<>();
    @Override
    public boolean add(Product item) {
        if (item == null || productMap.containsKey(item.getId())) {
            return false;
        }
        productList.add(item);
        productMap.put(item.getId(), item);
        return true;
    }

    @Override
    public boolean removeById(String id) {
        if (!productMap.containsKey(id)) return false;

        Product p = productMap.get(id);
        productList.remove(p);
        productMap.remove(id);
        return true;
    }

    @Override
    public Product findById(String id) {
        if (id == null) return null;
        return productMap.get(id);
    }

    @Override
    public List<Product> findAll() {
        return productList;
    }
}
public class ProductManagementApp {

    public static void main(String[] args) {

        ProductRepository repo = new ProductRepository();
        repo.add(new ElectronicProduct("E01", "Laptop", 15000000, 24));
        repo.add(new ElectronicProduct("E02", "TV", 10000000, 6));
        repo.add(new FoodProduct("F01", "Milk", 20000, 10));
        repo.add(new FoodProduct("F02", "Bread", 15000, 5));
        System.out.println("=== DANH SÁCH SẢN PHẨM ===");
        for (Product p : repo.findAll()) {
            p.displayInfo();
            System.out.println("Final Price: " + p.calculateFinalPrice());
            System.out.println("------------------------");
        }
        System.out.println("=== TÌM SẢN PHẨM THEO ID (E01) ===");
        Product found = repo.findById("E01");
        if (found != null) {
            found.displayInfo();
            System.out.println("Final Price: " + found.calculateFinalPrice());
        } else {
            System.out.println("Không tìm thấy sản phẩm!");
        }
        Collections.sort(repo.findAll(), new Comparator<Product>() {
            @Override
            public int compare(Product o1, Product o2) {
                return Double.compare(o1.calculateFinalPrice(), o2.calculateFinalPrice());
            }
        });

        System.out.println("=== DANH SÁCH SAU KHI SẮP XẾP THEO GIÁ TĂNG DẦN ===");
        for (Product p : repo.findAll()) {
            p.displayInfo();
            System.out.println("Final Price: " + p.calculateFinalPrice());
            System.out.println("------------------------");
        }
        Map<String, Integer> statistics = new HashMap<>();

        for (Product p : repo.findAll()) {
            String type = p.getClass().getSimpleName();
            statistics.put(type, statistics.getOrDefault(type, 0) + 1);
        }
        System.out.println("=== THỐNG KÊ SẢN PHẨM THEO LOẠI ===");
        for (Map.Entry<String, Integer> entry : statistics.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}