package web.model;

public class Car {
    public Car() {

    }

    public Car(String model, Integer number, Boolean isInsured) {
        this.model = model;
        this.number = number;
        this.isInsured = isInsured;
    }

    private String model;
    private Integer number;
    private Boolean isInsured;

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public Boolean getInsured() {
        return isInsured;
    }

    public void setInsured(Boolean insured) {
        isInsured = insured;
    }
}
