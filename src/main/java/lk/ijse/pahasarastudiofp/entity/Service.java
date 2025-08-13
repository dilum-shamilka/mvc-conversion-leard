package lk.ijse.pahasarastudiofp.entity;

public class Service {
    private int serviceId;
    private int packageId;
    private String name;
    private double price;
    // Removed: private String description;

    public Service() {
    }

    // Updated constructor: description removed
    public Service(int serviceId, int packageId, String name, double price) {
        this.serviceId = serviceId;
        this.packageId = packageId;
        this.name = name;
        this.price = price;
    }

    public int getServiceId() {
        return serviceId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public int getPackageId() {
        return packageId;
    }

    public void setPackageId(int packageId) {
        this.packageId = packageId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Removed: getDescription() and setDescription()

    @Override
    public String toString() {
        return "Service{" +
                "serviceId=" + serviceId +
                ", packageId=" + packageId +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}'; // description removed from toString
    }
}
