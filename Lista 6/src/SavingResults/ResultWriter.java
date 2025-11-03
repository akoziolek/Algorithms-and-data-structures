package SavingResults;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class ResultWriter {

    public static void clearFile(String fileName){
        try (PrintWriter writer = new PrintWriter(fileName)) {
            writer.print("");
            System.out.println("Plik został wyczyszczony: " + fileName);
        } catch (IOException e) {
            System.out.println("Nie można wyczyścić pliku: " + fileName);
        }
    }

    public static void goToNextLine(String fileName){
        try (BufferedWriter br = new BufferedWriter(new FileWriter(fileName, true))) {
            br.newLine();
        }
        catch (IOException e) {
            System.out.println("Niepoprawna nazwa pliku");
        }
    }

    public static void writeALine(String fileName, int number){
        try (BufferedWriter br = new BufferedWriter(new FileWriter(fileName, true))) {
            br.write(Integer.toString(number));
            br.write(";");
        }
        catch (IOException e) {
            System.out.println("Niepoprawna nazwa pliku");
        }
    }

    public static void writeALine(String fileName, double number){
        try (BufferedWriter br = new BufferedWriter(new FileWriter(fileName, true))) {
            br.write(Double.toString(number));
            br.write(";");
        }
        catch (IOException e) {
            System.out.println("Niepoprawna nazwa pliku");
        }
    }
}
