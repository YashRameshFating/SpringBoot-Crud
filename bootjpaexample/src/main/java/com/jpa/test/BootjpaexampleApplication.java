package com.jpa.test;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.jpa.test.dao.UserRepository;
import com.jpa.test.entities.User;

@SpringBootApplication
public class BootjpaexampleApplication {

    private final UserRepository userRepository;

    BootjpaexampleApplication(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

	public static void main(String[] args) {
	ApplicationContext context=	SpringApplication.run(BootjpaexampleApplication.class, args);
		UserRepository userRepository=context.getBean(UserRepository.class);
		
		
		              ///this is code for saving
		/// 
		/// 
		/// 
		//create object of user
//	  User user1=new User();
//	  user1.setName("sai");
//	  user1.setCity("mtz");
//	  user1.setStatus("i am python developer");
//	    
//	  User user2=new User();
//	  user2.setName("swami desh");
//	  user2.setCity("ds");
//	  user2.setStatus("i am python developer");
//	   
//	  
//	  //for saving multiple obj
//	  List<User> users=List.of(user1,user2);
//	  Iterable<User> res=  userRepository.saveAll(users);
//	  
//	   res.forEach(user->{
//		  System.out.println(user); 
//	   });
		
		        //this is for updating the data
//	     Optional<User> optional=	userRepository.findById(3);
//		 User user= optional.get();
//		 user.setStatus("I am a express programmer");
//	     User res= userRepository.save(user);
//	     System.out.println(res);
		
		
		//to get data from database
		//1.findById=>return optional containing data
		Iterable<User> itr= userRepository.findAll();
//		itr.forEach(new Consumer<User>() {
//
//			@Override
//			public void accept(User t) {
//				// TODO Auto-generated method stub
//				 System.out.println(t);
//			}
//		});
		//print using lyamda 
//		itr.forEach(user->{
//			 System.out.println(user);
//		});
//		
		
		     //deleting the user element
		userRepository.deleteById(4);
		 System.out.println("user deleted successfully");
		
	}

}
