package in.spring.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.spring.beans.Student;
import in.spring.resources.AppConfig;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext conatiner=new AnnotationConfigApplicationContext(AppConfig.class);
        Student s=conatiner.getBean(Student.class);
        s.display();
    }
}
