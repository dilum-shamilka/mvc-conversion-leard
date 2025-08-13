package lk.ijse.pahasarastudiofp.dto.tm;

public class DiscountTM {
    private int discountId;
    private String name;
    private Double percentage;
    private Double amount;

    public DiscountTM(int discountId, String name, Double percentage, Double amount) {
        this.discountId = discountId;
        this.name = name;
        this.percentage = percentage;
        this.amount = amount;
    }

    public int getDiscountId() {
        return discountId;
    }

    public String getName() {
        return name;
    }

    public Double getPercentage() {
        return percentage;
    }

    public Double getAmount() {
        return amount;
    }
}
