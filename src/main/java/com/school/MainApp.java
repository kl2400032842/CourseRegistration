package com.school;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {

    public static void main(String[] args) {

        ClassPathXmlApplicationContext ctx =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        StudentCourses a = ctx.getBean("sc1", StudentCourses.class);
        StudentCourses b = ctx.getBean("sc2", StudentCourses.class);

        a.print();
        b.print();

        ctx.close();
    }
}
