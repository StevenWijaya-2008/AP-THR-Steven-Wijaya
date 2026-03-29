package Question2;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

abstract class Stand {
    public boolean expose(String name) {
        return false; 
    }
    
    public void arrest(Stack<String> jail, String name) {
    }
}

class DetectiveStand extends Stand {
    @Override
    public void arrest(Stack<String> jail, String name) {
        jail.push(name);
    }
}


class Josuke extends Stand {
    @Override
    public boolean expose(String name) {
        return name.toLowerCase().startsWith("k");
    }
}

class Jotaro extends Stand {
    @Override
    public boolean expose(String name) {
        return name.length() <= 3;
    }
}

class Okuyasu extends Stand {
    @Override
    public boolean expose(String name) {
        String lowerName = name.toLowerCase();
        for (int i = 0; i < lowerName.length() - 1; i++) {
            if (lowerName.charAt(i) == lowerName.charAt(i + 1)) {
                return true;
            }
        }
        return false;
    }
}

class Koichi extends Stand {
    @Override
    public boolean expose(String name) {
        int vowels = 0;
        String lowerName = name.toLowerCase();
        for (int i = 0; i < lowerName.length(); i++) {
            char c = lowerName.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                vowels++;
            }
        }
        return vowels >= 3;
    }
}

class Rohan extends Stand {
    @Override
    public boolean expose(String name) {
        if (name.length() < 2) return false; 
        String reversed = new StringBuilder(name).reverse().toString();
        return name.equalsIgnoreCase(reversed);
    }
}


public class CodeQ2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        if (!sc.hasNextLine()){
            System.out.println("Input tidak ada.");
            sc.close();
            return;
        }
        
        String allyName = sc.nextLine().trim();
        String suspectsLine = sc.nextLine().trim();
        sc.close();

        Queue<String> suspectsQueue = new LinkedList<>();
        String[] suspectArray = suspectsLine.split(" ");
        for (String suspect : suspectArray) {
            suspectsQueue.add(suspect);
        }

        Stack<String> arrestedStack = new Stack<>();

        Stand allyStand = null;
        switch (allyName.toLowerCase()) {
            case "josuke": allyStand = new Josuke(); break;
            case "jotaro": allyStand = new Jotaro(); break;
            case "okuyasu": allyStand = new Okuyasu(); break;
            case "koichi": allyStand = new Koichi(); break;
            case "rohan": allyStand = new Rohan(); break;
            default: 
                System.out.println("Stand untuk " + allyName + " tidak ditemukan.");
                return;
        }

        Stand detectiveStand = new DetectiveStand();

        while (!suspectsQueue.isEmpty()) {
            String currentSuspect = suspectsQueue.poll();
            
            if (allyStand.expose(currentSuspect)) {
                detectiveStand.arrest(arrestedStack, currentSuspect);
            }
        }

        if (arrestedStack.isEmpty()) {
            System.out.println(allyName + " exposed no one.");
        } else {
            System.out.println(allyName + " exposed someone!");
        }
        
        System.out.println("Arrested: " + arrestedStack.toString());
    }
}