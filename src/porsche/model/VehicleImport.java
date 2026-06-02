package porsche.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class VehicleImport {

    private int importId;
    private int modelId;
    private String vin;
    private String exteriorColor;
    private String interiorColor;
    private LocalDate importDate;
    private BigDecimal importPrice;
    private String importCountry;
    private String importerName;
    private String importStatus;
    private String note;

    public VehicleImport() {
    }

    public VehicleImport(int importId, int modelId, String vin, String exteriorColor, String interiorColor,
            LocalDate importDate, BigDecimal importPrice, String importCountry, String importerName,
            String importStatus, String note) {
        this.importId = importId;
        this.modelId = modelId;
        this.vin = vin;
        this.exteriorColor = exteriorColor;
        this.interiorColor = interiorColor;
        this.importDate = importDate;
        this.importPrice = importPrice;
        this.importCountry = importCountry;
        this.importerName = importerName;
        this.importStatus = importStatus;
        this.note = note;
    }

    public int getImportId() {
        return importId;
    }

    public void setImportId(int importId) {
        this.importId = importId;
    }

    public int getModelId() {
        return modelId;
    }

    public void setModelId(int modelId) {
        this.modelId = modelId;
    }

    public String getVin() {
        return vin;
    }

    public void setVin(String vin) {
        this.vin = vin;
    }

    public String getExteriorColor() {
        return exteriorColor;
    }

    public void setExteriorColor(String exteriorColor) {
        this.exteriorColor = exteriorColor;
    }

    public String getInteriorColor() {
        return interiorColor;
    }

    public void setInteriorColor(String interiorColor) {
        this.interiorColor = interiorColor;
    }

    public LocalDate getImportDate() {
        return importDate;
    }

    public void setImportDate(LocalDate importDate) {
        this.importDate = importDate;
    }

    public BigDecimal getImportPrice() {
        return importPrice;
    }

    public void setImportPrice(BigDecimal importPrice) {
        this.importPrice = importPrice;
    }

    public String getImportCountry() {
        return importCountry;
    }

    public void setImportCountry(String importCountry) {
        this.importCountry = importCountry;
    }

    public String getImporterName() {
        return importerName;
    }

    public void setImporterName(String importerName) {
        this.importerName = importerName;
    }

    public String getImportStatus() {
        return importStatus;
    }

    public void setImportStatus(String importStatus) {
        this.importStatus = importStatus;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    @Override
    public String toString() {
        return vin + " (" + importStatus + ")";
    }
}
