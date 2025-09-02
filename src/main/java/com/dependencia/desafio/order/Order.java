package com.dependencia.desafio.order;

public class Order {
    private Integer code;
    private Double basic;
    private Double discount;

    public Order() {}

    public Order(Integer code, Double basic, Double discount) {
        this.code = code;
        this.basic = basic;
        this. discount = discount;
    }

    public Integer getCode() {
        return this.code;
    }

    public Double getBasic() {
        return this.basic;
    }

    public Double getDiscount() {
        return this.discount;
    }

    public void setCode(Integer value) {
        this.code = value;
    }

    public void setBasic(Double value) {
        this.basic = value;
    }

    public void setDiscount(Double value) {
        this.discount = value;
    }

    @Override
    public String toString() {
        String formattedString = String.format("code= %s\n" +
                "basic= R$%.2f\n" +
                "discount= %.1f%%\n", code, basic, discount);
        return formattedString;
    }
}
