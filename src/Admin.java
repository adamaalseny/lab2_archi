import java.util.List;

/**
 * Représente un administrateur.
 * Hérite de User (un Admin est aussi un utilisateur, avec des pouvoirs en plus).
 */
public class Admin extends User {

    // Attribut spécifique du diagramme (distinct de userID pour coller à l'énoncé)
    private int adminID;

    public Admin(int userID, String name, String email, int adminID) {
        super(userID, name, email);
        this.adminID = adminID;
    }

    /**
     * Assigne un ticket à un utilisateur et met le statut à "ASSIGNE".
     */
    public void assignTicket(Ticket ticket, User user) {
        ticket.assignTo(user);
        ticket.updateStatus("ASSIGNE");
        ticket.addComment("Assigné par Admin " + name + " (adminID=" + adminID + ") à " + user.getName());
        System.out.println("[Admin.assignTicket] " + name + " a assigné le ticket #" + ticket.getTicketID() + " à " + user.getName());
    }

    /**
     * Retourne la liste de tous les tickets connus du système.
     * (Ici récupérés via le registre statique dans Ticket)
     */
    public List<Ticket> viewAllTickets() {
        List<Ticket> all = Ticket.getAllTickets();
        System.out.println("[Admin.viewAllTickets] " + name + " voit " + all.size() + " ticket(s).");
        for (Ticket t : all) {
            System.out.println("  - " + t);
        }
        return all;
    }

    public int getAdminID() { return adminID; }
}

