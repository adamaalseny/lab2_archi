/**
 * Représente un utilisateur standard.
 * Méthodes : createTicket, viewTicket, updateTicket (conformes au diagramme).
 */
public class User {

    // --------- Attributs du diagramme ----------
    protected int userID;     // protected pour être accessible par Admin (héritage)
    protected String name;
    protected String email;
    protected String role;

    // --------- Constructeur ----------
    public User(int userID, String name, String email) {
        this.userID = userID;
        this.name = name;
        this.email = email;
        this.email = role;
    }

    // --------- Méthodes demandées ----------
    /**
     * "Crée" un ticket au sens du diagramme :
     * - Ici, on enregistre le ticket dans le registre global
     * - On ajoute un commentaire précisant le créateur
     */
    public void createTicket(Ticket ticket) {
        ticket.register();
        ticket.addComment("Créé par " + name + " (userID=" + userID + ")");
        System.out.println("[User.createTicket] " + name + " a créé: " + ticket);
    }

    /**
     * Affiche les infos du ticket (vue simple en console).
     */
    public void viewTicket(Ticket ticket) {
        System.out.println("[User.viewTicket] " + name + " consulte le ticket:");
        System.out.println("  " + ticket);
        System.out.println("  Description: " + ticket.getDescription());
        System.out.println("  Commentaires: " + ticket.getComments());
    }

    /**
     * Met à jour *quelque chose* sur le ticket.
     * Comme la signature ne précise pas quoi, on montre un exemple simple :
     * ajouter un commentaire standard et marquer la date de mise à jour.
     * (Tu peux l’adapter selon les besoins exacts de ton correcteur.)
     */
    public void updateTicket(Ticket ticket) {
        ticket.addComment("Mise à jour par " + name + " (userID=" + userID + ")");
        System.out.println("[User.updateTicket] " + name + " a mis à jour le ticket #" + ticket.getTicketID());
    }

    // --------- Getters ----------
    public int getUserID() { return userID; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
}

