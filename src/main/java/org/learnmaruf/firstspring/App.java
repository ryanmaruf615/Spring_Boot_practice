package org.learnmaruf.firstspring;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import org.learnmaruf.firstspring.config.AppConfig;

public class App {
    public static void main(String[] args) {

        //for Java based Configuration
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

//        //Desktop dt = context.getBean("com2",Desktop.class);
//        Desktop dt = context.getBean(Desktop.class);
//        dt.compile();

//        Desktop dt1 = context.getBean(Desktop.class);
//        dt.compile();

        Alien obj1 = context.getBean(Alien.class);
        //obj1.setAge(29);
        System.out.println(obj1.getAge());
        obj1.code();


        //for XML file
//    	ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");  // create a container
//    	Alien obj1 = context.getBean("alien1",Alien.class);
////    	obj1.setAge(21);
//    	System.out.println(obj1.getAge());
//    	obj1.code();
////
////    	Alien obj2 = (Alien) context.getBean("alien1");
////    	System.out.println(obj2.age);
////    	//obj2.code();
//
//
//
////        Computer com=	context.getBean( Computer.class);
//
//
//
////    	Desktop obj=(Desktop)context.getBean("com2",Desktop.class);
////	 Desktop obj= context.getBean( Desktop.class);
    }
}