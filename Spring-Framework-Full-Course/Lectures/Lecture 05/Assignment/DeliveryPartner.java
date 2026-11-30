// Lecture 04-এর PaymentGateway-এর মতোই abstraction — FoodOrderService শুধু এই interface
// চিনবে, কোন partner আসলে deliver করছে সেটা জানবে না (loose coupling)।
package in.practice.food;

public interface DeliveryPartner {

    // deliver(String item) — কোনো রিটার্ন নেই, শুধু কে deliver করছে সেটা print করবে
}
