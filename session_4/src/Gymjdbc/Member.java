package Gymjdbc;

public class Member {

    private int memberId;
    private String fullName;
    private String city;
    private String plan;
    private double monthlyFee;

    public Member(int memberId, String fullName, String city,
                  String plan, double monthlyFee) {

        this.memberId = memberId;
        this.fullName = fullName;
        this.city = city;
        this.plan = plan;
        this.monthlyFee = monthlyFee;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getCity() {
        return city;
    }

    public String getPlan() {
        return plan;
    }

    public double getMonthlyFee() {
        return monthlyFee;
    }

    @Override
    public String toString() {
        return memberId + " | " + fullName + " | "
                + city + " | " + plan + " | " + monthlyFee;
    }
}

