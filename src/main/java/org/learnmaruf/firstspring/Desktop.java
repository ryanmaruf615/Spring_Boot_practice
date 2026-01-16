package org.learnmaruf.firstspring;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("desktop")
//@Primary
public class Desktop implements Computer {

    public  Desktop() {
        System.out.println("Desktop  Object Created");
    }
    @Override
    public void compile() {
        System.out.println("Compiling using Desktop");
    }
}