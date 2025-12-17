package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

public class MainApp {
   public static void main(String[] args) throws SQLException {
      AnnotationConfigApplicationContext context = 
            new AnnotationConfigApplicationContext(AppConfig.class);

      UserService userService = context.getBean(UserService.class);

       List<Car> cars = Arrays.asList(new Car("Toyta", 21),
               new Car("BMW", 156),new Car("Ford", 1),  new Car("Fiat", 12));

       List<User> usersq = Arrays.asList(new User("Игорь", "Анатольевичь", "user1@mail.ru"), new User("Александр", "Андропов", "dasi54re3@gmail.com"),
               new User("Дамир", "Саубеновичь", "user3@mail.ru"), new User("Данил", "Александровичь", "usds@gmail.com"));

       for (int i = 0; i < usersq.size(); i++) {
           usersq.get(i).setCar(cars.get(i));
       }

       for (User user : usersq) {
           userService.add(user);
       }

       System.out.println("Получаем user по машинам: ");

       for (int i = 0; i < cars.size(); i++) {
           User user = userService.getUserByModelAndSeries(cars.get(i).getModel(), cars.get(i).getSeries());
           System.out.println(user);
       }

       List<User> users = userService.listUsers();
       System.out.println("Все user: ");
       for (User user : users) {
           System.out.println("Id = "+user.getId());
           System.out.println("First Name = "+user.getFirstName());
           System.out.println("Last Name = "+user.getLastName());
           System.out.println("Email = "+user.getEmail());
           System.out.println("Car =  " + user.getCar());
           System.out.println();
       }

      context.close();
   }
}
