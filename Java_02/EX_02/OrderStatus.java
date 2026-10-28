public class OrderStatus {
    public static void main(String[] args) {
        String[] statuses = {"NEW", "PAID", "SHIPPED", "DELIVERED", "LOST"};
        for (String s : statuses) {
            System.out.println(s + ": " + label(s) + " | can cancel: " + canCancel(s));
        }
        System.out.println(label(normalize("  paid ")));
    }

    static String label(String status) {
        return switch(status) {
            case "NEW" -> "Waiting for payment";
            case "PAID" -> "Ready to ship";
            case "SHIPPED" -> "On the way";
            case "DELIVERED" -> "Delivered";
            default -> "Unknown status";
        };
    }

    static boolean canCancel(String status) {
        return status.equals("NEW") || status.equals("PAID");
    }

    static String normalize(String input) {
        return input.trim().toUpperCase();
    }
}
