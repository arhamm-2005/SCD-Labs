class TablePrinter extends Thread {
    private int number;    

    public TablePrinter(int number, String tableName) {
        this.number = number;
    }

    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
            try {
                Thread.sleep(500); 
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}
public class Task2 {
    public static void main(String[] args) {
        System.out.println("Table of Roll Number (89):");
        System.out.println("Table of DOB (19):\n");

        TablePrinter rollTable = new TablePrinter(89, "Roll Number Table");
        TablePrinter dobTable = new TablePrinter(19, "DOB Table");

        rollTable.start();
        dobTable.start();

        try {
            rollTable.join();
            dobTable.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("\nBoth tables printed concurrently!");
    }
}



