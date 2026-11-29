package SmartRetailStore;
public class Customer {

    private int customerId;
    private String customerName;
    private String phone;
    private String email;
    private String city;

    public Customer(int customerId,
                    String customerName,
                    String phone,
                    String email,
                    String city) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.phone = phone;
        this.email = email;
        this.city = city;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public String getCity() {
        return city;
    }

    public String toString() {
        return customerId + " | " +customerName + " | " +phone + " | " +city;
    }
}