import java.util.List;

/**
 * Programme de test (laboratoire) :
 * 1) Crée des utilisateurs et un admin
 * 2) Crée des tickets (createTicket)
 * 3) L'admin assigne un ticket (assignTicket)
 * 4) Un user met à jour (updateTicket), ajoute un commentaire, change le statut (updateStatus)
 * 5) L'admin liste tous les tickets (viewAllTickets)
 *
 * Compile & exécute :
 *   javac *.java
 *   java Main
 */
public class Main {

    public static void main(String[] args) {
        // 1) Création d'utilisateurs
        User alice = new User(101, "Alice", "alice@uqac.ca");
        User bob   = new User(102, "Bob",   "bob@uqac.ca");

        // 2) Création d'un admin
        Admin root = new Admin(1, "Root Admin", "admin@uqac.ca", 999);

        // 3) Création de tickets par les utilisateurs
        Ticket t1 = new Ticket(1, "Bug page login", "Erreur 500 quand on soumet le formulaire.", "HAUTE");
        alice.createTicket(t1); // enregistre + commentaire "Créé par Alice"

        Ticket t2 = new Ticket(2, "Améliorer l'UX", "Boutons trop petits sur mobile.", "MOYENNE");
        bob.createTicket(t2);

        // 4) L'admin assigne un ticket à Bob
        root.assignTicket(t1, bob);

        // 5) Un utilisateur consulte et met à jour son ticket
        bob.viewTicket(t1);
        bob.updateTicket(t1); // ajoute un commentaire "Mise à jour par Bob"
        t1.addComment("J'ai reproduit le bug et identifié la cause (NullPointerException).");

        // Passage du ticket en VALIDATION (ex: la correction est faite et on veut vérifier)
        t1.updateStatus("VALIDATION");

        // 6) Un autre ticket reste non assigné (t2), Alice le consulte et le met à jour
        alice.viewTicket(t2);
        alice.updateTicket(t2);
        t2.setDescription("Boutons trop petits sur mobile (taille cible 44px min).");
        t2.addComment("Proposition: augmenter la taille et l'espacement.");

        // 7) L'admin liste tous les tickets
        List<Ticket> all = root.viewAllTickets();

        // 8) (Optionnel) Terminer un ticket pour illustrer le cycle
        t1.updateStatus("TERMINE");
        t1.addComment("Ticket clôturé après validation.");
        System.out.println("\n[Après clôture] " + t1);
    }
}
