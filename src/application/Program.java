package application;

import entities.Employee;
import service.AverageSuperiorSalary;
import service.FirstLetterEmployees;
import service.ListService;
import java.io.File;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Program {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        List<Employee> list = new ArrayList<>();

        try{
            System.out.print("Enter full file path: ");
            File file = new File(sc.nextLine());

            ListService.buildList(list, file);

            System.out.print("Enter salary: ");
            Double salaryMetric = Double.parseDouble(sc.nextLine());

            System.out.print("Enter the first letter of employees: ");
            String firstLetter = sc.nextLine();

            AverageSuperiorSalary.superiorAvg(list, salaryMetric);
            FirstLetterEmployees.firstLetter(list, firstLetter);
        }
        catch(InputMismatchException e){
            System.out.println("Error: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("An unexpected error has occur, please try again.");;
        }
    }
}
