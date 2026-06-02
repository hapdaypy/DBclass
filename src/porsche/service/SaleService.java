package porsche.service;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;

import porsche.dao.SaleDAO;

public class SaleService {

    private final SaleDAO saleDAO;

    public SaleService() {
        this.saleDAO = new SaleDAO();
    }

    public int registerSale(int vehicleId, int customerId, int salesmanId, LocalDate saleDate, BigDecimal salePrice,
            String paymentMethod, BigDecimal discountAmount, LocalDate deliveryDate, String saleMemo)
            throws SQLException {
        if (saleDate == null) {
            throw new IllegalArgumentException("판매일을 입력하세요.");
        }
        if (salePrice == null || salePrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("판매가격은 0보다 커야 합니다.");
        }
        if (discountAmount == null || discountAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("할인금액은 0 이상이어야 합니다.");
        }

        return saleDAO.insertSaleAndMarkSold(vehicleId, customerId, salesmanId, saleDate, salePrice, paymentMethod,
                discountAmount, deliveryDate, saleMemo);
    }

    public int updateOwnCustomer(int customerId, int salesmanId, String phone, String email, String address,
            LocalDate birthDate, String gender, String memo) throws SQLException {
        if (isBlank(phone)) {
            throw new IllegalArgumentException("전화번호를 입력하세요.");
        }

        int updatedCount = saleDAO.updateOwnCustomer(customerId, salesmanId, phone.trim(), trim(email), trim(address),
                birthDate, gender, trim(memo));

        if (updatedCount == 0) {
            throw new IllegalArgumentException("본인 담당 고객만 수정할 수 있습니다.");
        }

        return updatedCount;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private String trim(String value) {
        return value == null ? null : value.trim();
    }
}
