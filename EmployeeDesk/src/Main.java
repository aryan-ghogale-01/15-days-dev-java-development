import java.util.Scanner;
import java.util.NoSuchElementException;
import service.EmployeeService;
import util.InputHelper;

/** Runs the EmployeeDesk terminal session. */
public class Main {
    public static void main(String[] args) {
        System.out.println("EmployeeDesk | Employee record management");
        System.out.println("Register staff and look up job titles or monthly pay.");
        System.out.println("Session data clears on exit.");
        try (Scanner scanner = new Scanner(System.in)) {
            InputHelper in = new InputHelper(scanner);
            EmployeeService service = new EmployeeService(in);
            while (true) {
                System.out.println("""

                        -- Main menu --
                        1. Add employee
                        2. View all employees
                        3. Search employee
                        4. Update designation
                        5. View employee salary
                        6. Employee count
                        7. Exit""");
                switch (in.number("Choice", 1, 7)) {
                    case 1 -> service.register();
                    case 2 -> service.list();
                    case 3 -> service.search();
                    case 4 -> service.update();
                    case 5 -> service.salary();
                    case 6 -> service.count();
                    case 7 -> {
                        System.out.println("Goodbye.");
                        return;
                    }
                }
            }
        } catch (NoSuchElementException end) {
            System.out.println("Input closed. Goodbye.");
        }
    }
}
