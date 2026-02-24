interface IMixable {
    void mix();
}

abstract class Drink {
    protected String id;
    protected String name;
    protected double price;

    public Drink(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    abstract double calculatePrice();

    void displayInfo() {
        System.out.print("ID: " + id + "Tên: " + name + "Giá gốc: " + price );
    }
}

class Coffee extends Drink {
    private boolean hasMilk;

    public Coffee(String id, String name, double price, boolean hasMilk) {
        super(id, name, price);
        this.hasMilk = hasMilk;
    }

    @Override
    double calculatePrice() {
        return hasMilk ? (price + 5000) : price;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        String milkStatus = hasMilk ? "[Có sữa]" : "[Đen đá]";
        System.out.println( milkStatus + " Tổng thanh toán: " + calculatePrice());
    }
}

class FruitJuice extends Drink implements IMixable {
    private int discountPercent;

    public FruitJuice(String id, String name, double price, int discountPercent) {
        super(id, name, price);
        this.discountPercent = discountPercent;
    }

    @Override
    double calculatePrice() {
        return price - (price * discountPercent / 100.0);
    }

    @Override
    public void mix() {
        System.out.println(" Đang ép trái cây tươi");
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println(" Giảm giá: " + discountPercent + "%] | Tổng thanh toán: " + calculatePrice());
    }
}

public class BaiThucHanh {
    public static void main(String[] args) {
        Drink[] drinks = new Drink[3];

        drinks[0] = new Coffee("C001", "Bạc sỉu", 30000, true);
        drinks[1] = new FruitJuice("J001", "Nước cam", 40000, 10);
        drinks[2] = null;

        System.out.println("====== HÓA ĐƠN ĐỒ UỐNG =======");

        for (int i = 0; i < drinks.length; i++) {
            if (drinks[i] != null) {
                System.out.println("Sản phẩm thứ " + (i + 1) + ":");

                drinks[i].displayInfo();

                System.out.println("Thành tiền: " + drinks[i].calculatePrice() + " VNĐ");

                if (drinks[i] instanceof IMixable) {
                    ((IMixable) drinks[i]).mix();
                }

                System.out.println("------------------------------------");
            } else {
                System.out.println("Sản phẩm thứ " + (i + 1) );
                System.out.println("------------------------------------");
            }
        }
    }
}
