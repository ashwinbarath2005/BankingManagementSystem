public class Customer {

    private String customerId;
    private String name;
    private int age;
    private String phone;
    private String address;

    // Constructor
    public Customer(String customerId, String name, int age, String phone, String address) {
        this.customerId = customerId;
        this.name = name;
        this.age = age;
        this.phone = phone;
        this.address = address;
    }

    // Getters
    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // Display Customer Details
    public void displayCustomer() {
        System.out.println("Customer ID : " + customerId);
        System.out.println("Name        : " + name);
        System.out.println("Age         : " + age);
        System.out.println("Phone       : " + phone);
        System.out.println("Address     : " + address);
    }
}