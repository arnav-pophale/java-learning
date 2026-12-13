public class Operators{

public static void main(String[] args) {
    int hourlyRate = 55;
    int hoursPerWeek = 40;
    int weeks = 12;
    int relocation = 9000;
    int weeklyEarnings = hourlyRate * hoursPerWeek;
    int totalInternshipWages = weeklyEarnings * weeks;
    int totalCompensation = totalInternshipWages + relocation;
    boolean exceeds30k = totalCompensation > 30000;

    System.out.println("Weekly Earnings: " + weeklyEarnings);
    System.out.println("Total Internship Wages: " + totalInternshipWages);
    System.out.println("Total Compensation: " + totalCompensation);
    System.out.println("Exceeds $30,000: " + exceeds30k);
    }
}

