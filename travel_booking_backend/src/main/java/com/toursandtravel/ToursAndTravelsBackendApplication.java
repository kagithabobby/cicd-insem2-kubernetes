package com.toursandtravel;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.toursandtravel.entity.User;
import com.toursandtravel.service.UserService;
import com.toursandtravel.utility.Constants.ActiveStatus;
import com.toursandtravel.utility.Constants.UserRole;

@SpringBootApplication
public class ToursAndTravelsBackendApplication {

	private static final Logger LOG = LoggerFactory.getLogger(ToursAndTravelsBackendApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(ToursAndTravelsBackendApplication.class, args);
	}

	/**
	 * Initialize default admin user on startup, but skip during tests (profile 'test').
	 */
	@Bean
	@Profile("!test")
	public org.springframework.boot.CommandLineRunner dataInitializer(UserService userService,
			PasswordEncoder passwordEncoder) {
		return args -> {
			User admin = userService.getUserByEmailIdAndRoleAndStatus("demo.admin@demo.com",
					UserRole.ROLE_ADMIN.value(), ActiveStatus.ACTIVE.value());

			if (admin == null) {
				LOG.info("Admin not found in system, so adding default admin");

				User user = new User();
				user.setEmailId("demo.admin@demo.com");
				user.setPassword(passwordEncoder.encode("123456"));
				user.setRole(UserRole.ROLE_ADMIN.value());
				user.setStatus(ActiveStatus.ACTIVE.value());

				userService.addUser(user);
			}
		};
	}

}


/*

Planning:

user table --> admin, tour guide, customer

location table --> table   [Mumbai, Delhi, Kashmir]

activities --> table [Trekking, Cycling, Swimming]

transport --> table [Bus, Train, Flight with RegistrationNo]

lodging --> table [Hotel Room, Tent, Bungalow, Villa]

Meal --> table [Breakfast, Lunch, Dinner, Snack, etc.]

tour table -->

name
description
fromLocation
toLocation
activities
transport
fromDate
toDate
travellingNote --> in this column Tour Guide can write for eg. [participant are expecting to reach ABC Bustop at 9 pm, from here will to XYZ station and then by 2am we will reach the desctination by Train]
lodging   --> stay details
total tickets
ticket price

booking --> table

payment --> table











*/