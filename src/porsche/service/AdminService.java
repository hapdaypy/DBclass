package porsche.service;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import porsche.dao.AdminDAO;
import porsche.dao.AdminDAO.QueryResult;
import porsche.dao.CustomerDAO;
import porsche.dao.InventoryVehicleDAO;
import porsche.dao.VehicleImportDAO;

public class AdminService {

    private final AdminDAO adminDAO;
    private final VehicleImportDAO vehicleImportDAO;
    private final InventoryVehicleDAO inventoryVehicleDAO;
    private final CustomerDAO customerDAO;

    public AdminService() {
        this.adminDAO = new AdminDAO();
        this.vehicleImportDAO = new VehicleImportDAO();
        this.inventoryVehicleDAO = new InventoryVehicleDAO();
        this.customerDAO = new CustomerDAO();
    }

    public List<String> getTableNames() {
        return adminDAO.getTableNames();
    }

    public QueryResult getTableRowCounts() throws SQLException {
        return adminDAO.findTableRowCounts();
    }

    public QueryResult getTableData(String tableName) throws SQLException {
        return adminDAO.findAllFromTable(tableName);
    }

    public QueryResult getAllInventory() throws SQLException {
        return adminDAO.findAllInventory();
    }

    public QueryResult getAvailableVehicles() throws SQLException {
        return adminDAO.findAvailableVehicles();
    }

    public QueryResult getAllImports() throws SQLException {
        return adminDAO.findAllImports();
    }

    public QueryResult getCategoryStatistics() throws SQLException {
        return adminDAO.findCategoryStatistics();
    }

    public QueryResult getSalesmanPerformance() throws SQLException {
        return adminDAO.findSalesmanPerformance();
    }

    public QueryResult getUnsoldInventory() throws SQLException {
        return adminDAO.findUnsoldInventory();
    }

    public QueryResult getUnsoldInventoryCountByStatus() throws SQLException {
        return adminDAO.findUnsoldInventoryCountByStatus();
    }

    public QueryResult getVehicleImportManageData() throws SQLException {
        return adminDAO.findVehicleImportManageData();
    }

    public QueryResult getInventoryVehicleManageData() throws SQLException {
        return adminDAO.findInventoryVehicleManageData();
    }

    public QueryResult getCustomerManageData() throws SQLException {
        return adminDAO.findCustomerManageData();
    }

    public int addVehicleImport(int modelId, String vin, String exteriorColor, String interiorColor,
            LocalDate importDate, BigDecimal importPrice, String importCountry, String importerName,
            String importStatus, String note) throws SQLException {
        return vehicleImportDAO.insert(modelId, vin, exteriorColor, interiorColor, importDate, importPrice,
                importCountry, importerName, importStatus, note);
    }

    public int updateVehicleImport(int importId, int modelId, String vin, String exteriorColor, String interiorColor,
            LocalDate importDate, BigDecimal importPrice, String importCountry, String importerName,
            String importStatus, String note) throws SQLException {
        return vehicleImportDAO.update(importId, modelId, vin, exteriorColor, interiorColor, importDate, importPrice,
                importCountry, importerName, importStatus, note);
    }

    public int addInventoryVehicle(int importId, String stockNumber, String location, BigDecimal listedPrice,
            int mileage, String stockStatus, LocalDate registeredDate) throws SQLException {
        return inventoryVehicleDAO.insert(importId, stockNumber, location, listedPrice, mileage, stockStatus,
                registeredDate);
    }

    public int updateInventoryVehicle(int vehicleId, int importId, String stockNumber, String location,
            BigDecimal listedPrice, int mileage, String stockStatus, LocalDate registeredDate) throws SQLException {
        return inventoryVehicleDAO.update(vehicleId, importId, stockNumber, location, listedPrice, mileage,
                stockStatus, registeredDate);
    }

    public int addCustomer(int salesmanId, String customerName, String phone, String email, String address,
            LocalDate birthDate, String gender, String memo) throws SQLException {
        return customerDAO.insert(salesmanId, customerName, phone, email, address, birthDate, gender, memo);
    }

    public int updateCustomer(int customerId, int salesmanId, String customerName, String phone, String email,
            String address, LocalDate birthDate, String gender, String memo) throws SQLException {
        return customerDAO.update(customerId, salesmanId, customerName, phone, email, address, birthDate, gender,
                memo);
    }
}
