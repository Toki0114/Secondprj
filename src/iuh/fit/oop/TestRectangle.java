/**
 * @description this is code header
 * @author Nguyen Dao Hoang
 * @version 1.0
 * @created 3-Sep-2025 11:10:00 PM
 */

package iuh.fit.oop;
import java.util.Scanner;

public class TestRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter length: ");
            double length = sc.nextDouble();

            System.out.print("Enter width: ");
            double width = sc.nextDouble();
            Rectangle rect = new Rectangle(length, width);
            System.out.println(rect.toString());

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}