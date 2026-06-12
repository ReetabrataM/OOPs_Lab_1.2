public class Ass15 {
    public static void main(String[] args) {
        // (i) Create four date objects using each of the constructors
        Date d1 = new Date();
        Date d2 = new Date(15);
        Date d3 = new Date(28, 2);
        Date d4 = new Date(31, 12, 2024);

        Date[] dates = {d1, d2, d3, d4};

        for (int i = 0; i < dates.length; i++) {
            System.out.println("--- Testing Constructor " + (i + 1) + " ---");
            System.out.print("Current Date: ");
            dates[i].printDate();

            // (ii) Print the next and the previous date
            System.out.print("Next Date:    ");
            dates[i].getNextDate().printDate();

            System.out.print("Prev Date:    ");
            dates[i].getPreviousDate().printDate();
            System.out.println();
        }
    }
    
}


class Date{

    int day, month, year;
    Date(int day, int month, int year){
        this.day = day;
        this.month = month;
        this.year = year;
    }

    Date(){
        this(1,1,1970);
    }

    Date(int day){
        this(day,1,1970);
    }

    Date(int day, int month){
        this(day, month, 1970);
        
    }
     // Helper to check for leap year
    private boolean isLeapYear(int y) {
        return (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
    }

    // Helper to get max days in current month
    private int daysInMonth(int m, int y) {
        switch (m) {
            case 4: case 6: case 9: case 11:
                return 30;
            case 2:
                return isLeapYear(y) ? 29 : 28;
            default:
                return 31;
        }
    }

    // (i) Getting the previous date
    public Date getPreviousDate() {
        int prevDay = day - 1;
        int prevMonth = month;
        int prevYear = year;

        if (prevDay < 1) {
            prevMonth--;
            if (prevMonth < 1) {
                prevMonth = 12;
                prevYear--;
            }
            prevDay = daysInMonth(prevMonth, prevYear);
        }
        return new Date(prevDay, prevMonth, prevYear);
    }

    // (iv) Getting the next date
    public Date getNextDate() {
        int nextDay = day + 1;
        int nextMonth = month;
        int nextYear = year;

        if (nextDay > daysInMonth(month, year)) {
            nextDay = 1;
            nextMonth++;
            if (nextMonth > 12) {
                nextMonth = 1;
                nextYear++;
            }
        }
        return new Date(nextDay, nextMonth, nextYear);
    }

    // (iii) Printing a date
    public void printDate() {
        System.out.printf("%02d/%02d/%d%n", day, month, year);
    }

}