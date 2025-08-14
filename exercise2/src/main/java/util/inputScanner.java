package util;

import java.util.Scanner;

public class inputScanner {
    private final Scanner in;

    public inputScanner() {
        in = new Scanner(System.in);
    }

    public int scanNumbers(String prompt, String errorMessage) {
        int result;
        String line;

        while (true) {
            line = scanLine(prompt);
            try {
                result = Integer.parseInt(line);
                if (result <= 0) {
                    System.out.print(errorMessage);
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.print(errorMessage);
            }
        }

        return result;
    }

    public Number scanMeaning(String prompt, String errorMessage, boolean isInt){
        Number result = 0;
        String line;
        line = scanLine(prompt);

        try{
            if (isInt){
                int resInt = Integer.parseInt(line);
                if (resInt > 0)
                     result = resInt;
                else System.out.println(errorMessage);
            } else {
                double resDouble = Double.parseDouble(line);
                if (resDouble > 0)
                    result = resDouble;
                else
                    System.out.println(errorMessage);
            }
        }catch (NumberFormatException e){
            System.out.println(errorMessage);
        }

        return result;
    }

    public String scanPetsType() {
        String line;
        line = scanLine("Enter pets type: ");
        if (!line.equals("dog") &&
                !line.equals("cat") &&
                !line.equals("guinea") &&
                !line.equals("hamster")){
            System.out.println("Incorrect input. Unsupported pet type.");
        }
        return line;
    }

    public String scanLine(String prompt) {
        String line;
        while (true) {
            System.out.print(prompt);
            line = in.nextLine();
            if (line.isEmpty())
                System.out.println("Line empty. Please, try again.");
            else break;
        }
       return line;
    }

}