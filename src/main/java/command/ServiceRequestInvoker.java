package command;

import java.util.Stack;

public class ServiceRequestInvoker {
    private Stack<Command> commandHistory;

    public ServiceRequestInvoker() {
        this.commandHistory = new Stack<>();
    }

    public void submitRequest(Command command) {
        System.out.println("\n📨 Submitting new request: " + command.getRequestType());
        command.execute();
        commandHistory.push(command);
        System.out.println("✅ Request completed and added to history");
    }

    public void undoLastRequest() {
        if (!commandHistory.isEmpty()) {
            Command command = commandHistory.pop();
            System.out.println("\n↩️ Undoing last request...");
            command.undo();
            System.out.println("✅ Last request undone");
        } else {
            System.out.println("\n⚠️ No requests to undo");
        }
    }

    public void showHistory() {
        System.out.println("\n📋 Command History:");
        if (commandHistory.isEmpty()) {
            System.out.println("   No commands executed");
            return;
        }
        for (int i = 0; i < commandHistory.size(); i++) {
            System.out.println("   " + (i + 1) + ". " + commandHistory.get(i).getDescription());
        }
    }

    public int getHistorySize() {
        return commandHistory.size();
    }
}