package service;

import entities.Employee;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class ListService {

    public static void buildList(List<Employee> list, File file){

        try(BufferedReader br = new BufferedReader(new FileReader(file))){

            String line = br.readLine();
            while(line != null){

                String[] vector = line.split(",");
                list.add(new Employee(vector[0], vector[1], Double.parseDouble(vector[2])));
                line = br.readLine();
            }
        }
        catch(IOException e){
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
