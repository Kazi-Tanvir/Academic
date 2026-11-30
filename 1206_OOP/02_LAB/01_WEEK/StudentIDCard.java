class StudentIDCard {
    private String studentName;
    private String studentId;
    private double printBalance;

    StudentIDCard(String studentName, String studentId, double printBalance) {
        this.studentName = studentName;
        this.studentId = studentId;
        this.printBalance = printBalance;
    }

    void topUpBalance(double amount) {
        if (amount > 0) {
            printBalance += amount;
            System.out.println("Added $" + amount + " to print balance.");
        } else {
            System.out.println("Top-up amount must be greater than $0.");
        }
    }

    void deductPrintFee(double cost) {
        if (cost <= 0) {
            System.out.println("Print fee must be greater than $0.");
        } else if (cost > printBalance) {
            System.out.println("Insufficient print balance.");
        } else {
            printBalance -= cost;
            System.out.println("Charged print fee of $" + cost);
        }
    }

    void displayCardDetails() {
        System.out.println("Student Name: " + studentName);
        System.out.println("Student ID: " + studentId);
        System.out.println("Print Balance: $" + printBalance);
    }
}
