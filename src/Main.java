//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean position = false;
        position = !(position);
        System.out.println(position);
    }
}

class Tank{
    int position;

    public Tank(){
        position = 0;
    }

    public Tank(int pos){
        this.position = pos;
    }

    void goForward(int num){
        position += num;
    }

    void goBackwards(int num){
        position -= num;
    }

    void printPosition(){
        System.out.println("The Tank is at " + position + " now.");
    }
}
