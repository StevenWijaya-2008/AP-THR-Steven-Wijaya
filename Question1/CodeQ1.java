package Question1;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.Stack;

class MoriohSolver {
    public String[] solving(Stack<String> rawStack) {
        String[] monthRef = { "january", "february", "march", "april", "may", "june", "july", "august", "september", "october", "november", "december" };
        List<String> monthList = Arrays.asList(monthRef); 

        String[] orderedNames = new String[12];
        String[] orderedMonths = new String[12];

        while (!rawStack.isEmpty()) {
            String currentMonth = rawStack.pop();
            String currentName = rawStack.pop();

            int index = monthList.indexOf(currentMonth.toLowerCase());
            
            if (index != -1) {
                orderedMonths[index] = currentMonth;
                orderedNames[index] = currentName;
            }
        }

        Stack<String> sortedStack = new Stack<>();
        for (int i = 11; i >= 0; i--) {
            if (orderedNames[i] != null && orderedMonths[i] != null) {
                sortedStack.push(orderedMonths[i]);
                sortedStack.push(orderedNames[i]);
            }
        }

        String[] finalOutput = new String[sortedStack.size()];
        for (int j = 0; j < finalOutput.length; j++) {
            finalOutput[j] = sortedStack.pop();
        }

        return finalOutput;
    }
}

public class CodeQ1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        if (scanner.hasNextLine()) {
            String input = scanner.nextLine();
            String[] words = input.split(" ");
            
            Stack<String> tempStack = new Stack<>();
            for (String w : words) {
                tempStack.push(w);
            }

            MoriohSolver solver = new MoriohSolver();
            String[] answer = solver.solving(tempStack);
        
            System.out.println(Arrays.toString(answer));
        }
        scanner.close();
    }
}