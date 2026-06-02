package porsche.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Sale {

    private int saleId;
    private int vehicleId;
    private int customerId;
    private int salesmanId;
    private LocalDate saleDate;
    private BigDecimal salePrice;
    private String paymentMethod;
    private BigDecimal discountAmount;
    private LocalDate deliveryDate;
    private String saleMemo;
    private LocalDateTime createdAt;

    public Sale() {
    }

    public Sale(int saleId, int vehicleId, int customerId, int salesmanId, LocalDate saleDate, BigDecimal salePrice,
            String paymentMethod, BigDecimal discountAmount, LocalDate deliveryDate, String saleMemo,
            LocalDateTime createdAt) {
        this.saleId = saleId;
        this.vehicleId = vehicleId;
        this.customerId = customerId;
        this.salesmanId = salesmanId;
        this.saleDate = saleDate;
        this.salePrice = salePrice;
        this.paymentMethod = paymentMethod;
        this.discountAmount = discountAmount;
        this.deliveryDate = deliveryDate;
        this.saleMemo = saleMemo;
        this.createdAt = createdAt;
    }

    public int getSaleId() {
        return saleId;
    }

    public void setSaleId(int saleId) {
        this.saleId = saleId;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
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

    public LocalDate getSaleDate() {
        return saleDate;
    }

    public void setSaleDate(LocalDate saleDate) {
        this.saleDate = saleDate;
    }

    public BigDecimal getSalePrice() {
        return salePrice;
    }

    public void setSalePrice(BigDecimal salePrice) {
        this.salePrice = salePrice;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public BigDecimal getDiscountAmount() {
        return discountAmount;
    }

    public void setDiscountAmount(BigDecimal discountAmount) {
        this.discountAmount = discountAmount;
    }

    public LocalDate getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(LocalDate deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public String getSaleMemo() {
        return saleMemo;
    }

    public void setSaleMemo(String saleMemo) {
        this.saleMemo = saleMemo;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Sale #" + saleId + " vehicle=" + vehicleId + " customer=" + customerId;
    }
}
