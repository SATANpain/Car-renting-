package com.example.carrental.controller;

import com.example.carrental.model.Car;
import com.example.carrental.model.Customer;
import com.example.carrental.model.Rental;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CarRentalController {
    private final List<Car> cars = new ArrayList<>();
    private final List<Customer> customers = new ArrayList<>();
    private final List<Rental> rentals = new ArrayList<>();

    public CarRentalController() {
        // Initialize with some cars
        cars.add(new Car("C001", "Toyota", "Camry", 60.0));
        cars.add(new Car("C002", "Honda", "Accord", 70.0));
        cars.add(new Car("C003", "Mahindra", "Thar", 150.0));
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("cars", cars);
        model.addAttribute("availableCars", getAvailableCars());
        return "index";
    }

    @PostMapping("/rent")
    @ResponseBody
    public String rentCar(@RequestParam String customerName,
                          @RequestParam String carId,
                          @RequestParam int days) {
        Car selectedCar = cars.stream()
                .filter(car -> car.getCarId().equals(carId) && car.isAvailable())
                .findFirst()
                .orElse(null);

        if (selectedCar != null) {
            Customer customer = new Customer("CUS" + (customers.size() + 1), customerName);
            customers.add(customer);
            selectedCar.setAvailable(false);
            rentals.add(new Rental(selectedCar, customer, days));
            return "Car rented successfully!";
        }
        return "Car not available for rent.";
    }

    @PostMapping("/return")
    @ResponseBody
    public String returnCar(@RequestParam String carId) {
        Car carToReturn = cars.stream()
                .filter(car -> car.getCarId().equals(carId) && !car.isAvailable())
                .findFirst()
                .orElse(null);

        if (carToReturn != null) {
            carToReturn.setAvailable(true);
            rentals.removeIf(rental -> rental.getCar().getCarId().equals(carId));
            return "Car returned successfully!";
        }
        return "Invalid car ID or car is not rented.";
    }

    private List<Car> getAvailableCars() {
        List<Car> availableCars = new ArrayList<>();
        for (Car car : cars) {
            if (car.isAvailable()) {
                availableCars.add(car);
            }
        }
        return availableCars;
    }
}
