import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Représente un ticket dans le système.
 * Respecte les attributs du diagramme (String pour status/priority, Date pour les dates).
 * Un registre statique (REGISTRY) conserve tous les tickets créés pour que l'Admin
 * puisse les lister via viewAllTickets().
 */
public class Ticket {

    // --------- Attributs demandés par l'énoncé/diagramme ----------
    private int ticketID;
    private String title;
    private String description;
    private String status;       // "OUVERT", "ASSIGNE", "VALIDATION", "TERMINE"...
    private String priority;     // "BASSE", "MOYENNE", "HAUTE" ... (libre selon l'énoncé)
    private Date creationDate;
    private Date updateDate;
    private User assignedTo;     // Utilisateur auquel le ticket est assigné
    private final List<String> comments = new ArrayList<>();

    // --------- Registre statique pour retrouver tous les tickets ----------
    private static final List<Ticket> REGISTRY = new ArrayList<>();

    // --------- Constructeurs ----------
    public Ticket(int ticketID, String title, String description, String priority) {
        this.ticketID = ticketID;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = "OUVERT";     // Par défaut, un ticket nouvellement créé est OUVERT
        this.creationDate = new Date();
        this.updateDate = new Date();
        // assignedTo = null au début (non assigné)
    }

    // Méthode utilitaire : enregistre le ticket dans le registre global.
    public void register() {
        REGISTRY.add(this);
    }

    // --------- Méthodes demandées ----------
    /**
     * Ajoute un commentaire au ticket.
     */
    public void addComment(String comment) {
        comments.add(comment);
        touch();
    }

    /**
     * Met à jour le statut du ticket. Ex: "ASSIGNE", "VALIDATION", "TERMINE", etc.
     */
    public void updateStatus(String status) {
        this.status = status;
        touch();
    }

    /**
     * Assigne le ticket à un utilisateur (appelé par un Admin dans la démo).
     */
    public void assignTo(User user) {
        this.assignedTo = user;
        touch();
    }

    // --------- Getters (accès lecture) ----------
    public int getTicketID() { return ticketID; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
    public String getPriority() { return priority; }
    public Date getCreationDate() { return creationDate; }
    public Date getUpdateDate() { return updateDate; }
    public User getAssignedTo() { return assignedTo; }
    public List<String> getComments() { return new ArrayList<>(comments); }

    // --------- Setters minimaux utiles ----------
    public void setDescription(String description) {
        this.description = description;
        touch();
    }

    // --------- Utilitaires ----------
    private void touch() {
        // met à jour la date de modification
        this.updateDate = new Date();
    }

    public static List<Ticket> getAllTickets() {
        return new ArrayList<>(REGISTRY);
    }

    @Override
    public String toString() {
        String assignedName = (assignedTo == null) ? "—" : assignedTo.getName();
        return "Ticket #" + ticketID +
                " | titre='" + title + '\'' +
                " | statut=" + status +
                " | priorité=" + priority +
                " | assigné à=" + assignedName +
                " | créé=" + creationDate +
                " | maj=" + updateDate;
    }
}

