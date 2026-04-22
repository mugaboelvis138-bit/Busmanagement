package Busmanagement;

class Payment {
    private String id;
    private double amount;
    private String status;
    public Payment(String id, double amount) {
        this.id = id; this.amount = amount;
    }
    public void process() {
        status = "PAID";
        System.out.println("Payment successful");
    }
}
