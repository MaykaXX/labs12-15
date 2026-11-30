package main.java.lab15.strategy;

public interface PricingStrategy {
    double calculatePrice(Screening screening);

    String getName();
}
