import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter # seconds of the countdown:");
        Timer timer = new Timer();
        TimerTask timerTask = new TimerTask() {
            int count = sc.nextInt();
            @Override
            public void run() {

                System.out.println(count);
               count--;
               if(count<0){
                   System.out.println("Happy New Year!!");
                   timer.cancel();
               }
            }
        };

        timer.schedule(timerTask,0, 1000);

    }
}