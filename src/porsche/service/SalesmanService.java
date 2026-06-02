package porsche.service;

import java.math.BigDecimal;
import java.sql.SQLException;

import porsche.dao.AdminDAO.QueryResult;
import porsche.dao.SalesmanDAO;

public class SalesmanService {

    private final SalesmanDAO salesmanDAO;

    public SalesmanService() {
        this.salesmanDAO = new SalesmanDAO();
    }

    public QueryResult getAvailableVehicles() throws SQLException {
        return salesmanDAO.findAvailableVehicles();
    }

    public QueryResult getAvailableVehiclesByPriceRange(BigDecimal minPrice, BigDecimal maxPrice)
            throws SQLException {
        if (minPrice == null || maxPrice == null) {
            throw new IllegalArgumentException("최소 가격과 최대 가격을 모두 입력해야 합니다.");
        }

        if (minPrice.compareTo(BigDecimal.ZERO) < 0 || maxPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("가격은 0 이상이어야 합니다.");
        }

        if (minPrice.compareTo(maxPrice) > 0) {
            throw new IllegalArgumentException("최소 가격은 최대 가격보다 클 수 없습니다.");
        }

        return salesmanDAO.findAvailableVehiclesByPriceRange(minPrice, maxPrice);
    }

    public QueryResult getMyCustomers(int salesmanId) throws SQLException {
        return salesmanDAO.findMyCustomers(salesmanId);
    }

    public QueryResult getMySales(int salesmanId) throws SQLException {
        return salesmanDAO.findMySales(salesmanId);
    }
}
