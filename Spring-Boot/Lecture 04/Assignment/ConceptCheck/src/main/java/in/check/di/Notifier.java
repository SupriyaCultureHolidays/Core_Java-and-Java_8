package in.check.di;

// abstraction — OrderService শুধু এটুকুই জানে: "কেউ একজন notify করতে পারে"
public interface Notifier {
    void send(String message);
}
