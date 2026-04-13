package org.example;

import org.example.limiter.ILimiter;
import org.example.limiter.TokenBucketLimiter;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ILimiter rateLimiter = new TokenBucketLimiter(5, 10);

        Runnable task = () -> {
            if(rateLimiter.allowRequest() == true) {
                System.out.println("Allowed task" + Thread.currentThread().getName());
            } else {
                System.out.println("Rejected task" + Thread.currentThread().getName());
            }
        };
        for (int i = 1; i <= 20; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            new Thread(task).start();
        }
    }
}