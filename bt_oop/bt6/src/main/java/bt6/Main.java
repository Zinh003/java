package bt6;

public class Main {
    public static void main(String[] args) {
        Ticket[] tickets = {
                new AdultTicket(),
                new StudentTicket(),
                new ChildTicket()
        };
        int total = 0;
        for (Ticket ticket : tickets) {
            int p = ticket.price();
            System.out.println(p);
            total += p;
        }
        System.out.println(total);
    }
}