package porsche.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Customer {

    private int customerId;
    private int salesmanId;
    private String customerName;
    private String phone;
    private String email;
    private String address;
    private LocalDate birthDate;
    private String gender;
    private LocalDateTime registeredAt;
    private String memo;

    public Customer() {
    }

    public Customer(int customerId, int salesmanId, String customerName, String phone, String email, String address,
            LocalDate birthDate, String gender, LocalDateTime registeredAt, String memo) {
        this.customerId = customerId;
        this.salesmanId = salesmanId;
        this.customerName = customerName;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.birthDate = birthDate;
        this.gender = gender;
        this.registeredAt = registeredAt;
        this.memo = memo;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getSalesmanId() {
        return salesmanId;
    }

    public void setSalesmanId(int salesmanId) {
        this.salesmanId = salesmanId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public LocalDateTime getRegisteredAt() {
        return registeredAt;
    }

    public void setRegisteredAt(LocalDateTime registeredAt) {
        this.registeredAt = registeredAt;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    @Override
    public String toString() {
        return customerName + " (" + phone + ")";
    }
}
