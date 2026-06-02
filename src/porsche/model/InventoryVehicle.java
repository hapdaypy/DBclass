package porsche.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class InventoryVehicle {

    private int vehicleId;
    private int importId;
    private String stockNumber;
    private String location;
    private BigDecimal listedPrice;
    private int mileage;
    private String stockStatus;
    private LocalDate registeredDate;
    private LocalDateTime updatedAt;

    public InventoryVehicle() {
    }

    public InventoryVehicle(int vehicleId, int importId, String stockNumber, String location, BigDecimal listedPrice,
            int mileage, String stockStatus, LocalDate registeredDate, LocalDateTime updatedAt) {
        this.vehicleId = vehicleId;
        this.importId = importId;
        this.stockNumber = stockNumber;
        this.location = location;
        this.listedPrice = listedPrice;
        this.mileage = mileage;
        this.stockStatus = stockStatus;
        this.registeredDate = registeredDate;
        this.updatedAt = updatedAt;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public int getImportId() {
        return importId;
    }

    public void setImportId(int importId) {
        this.importId = importId;
    }

    public String getStockNumber() {
        return stockNumber;
    }

    public void setStockNumber(String stockNumber) {
        this.stockNumber = stockNumber;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public BigDecimal getListedPrice() {
        return listedPrice;
    }

    public void setListedPrice(BigDecimal listedPrice) {
        this.listedPrice = listedPrice;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    public String getStockStatus() {
        return stockStatus;
    }

    public void setStockStatus(String stockStatus) {
        this.stockStatus = stockStatus;
    }

    public LocalDate getRegisteredDate() {
        return registeredDate;
    }

    public void setRegisteredDate(LocalDate registeredDate) {
        this.registeredDate = registeredDate;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return stockNumber + " (" + stockStatus + ")";
    }
}
