package porsche.model;

import java.math.BigDecimal;

public class CarModel {

    private int modelId;
    private int categoryId;
    private String modelName;
    private int modelYear;
    private String engineType;
    private BigDecimal basePrice;
    private String releaseStatus;
    private String description;

    public CarModel() {
    }

    public CarModel(int modelId, int categoryId, String modelName, int modelYear, String engineType,
            BigDecimal basePrice, String releaseStatus, String description) {
        this.modelId = modelId;
        this.categoryId = categoryId;
        this.modelName = modelName;
        this.modelYear = modelYear;
        this.engineType = engineType;
        this.basePrice = basePrice;
        this.releaseStatus = releaseStatus;
        this.description = description;
    }

    public int getModelId() {
        return modelId;
    }

    public void setModelId(int modelId) {
        this.modelId = modelId;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public int getModelYear() {
        return modelYear;
    }

    public void setModelYear(int modelYear) {
        this.modelYear = modelYear;
    }

    public String getEngineType() {
        return engineType;
    }

    public void setEngineType(String engineType) {
        this.engineType = engineType;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(BigDecimal basePrice) {
        this.basePrice = basePrice;
    }

    public String getReleaseStatus() {
        return releaseStatus;
    }

    public void setReleaseStatus(String releaseStatus) {
        this.releaseStatus = releaseStatus;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return modelName + " " + modelYear;
    }
}
