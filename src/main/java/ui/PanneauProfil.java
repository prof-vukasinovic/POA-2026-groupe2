package ui;

import joueur.GestionComptes;
import joueur.Joueur;
import joueur.LigneClassement;
import niveau.Niveau;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/** Onglet Profil : les chiffres du joueur, la déconnexion et la suppression du compte. */
public class PanneauProfil extends JPanel {

    private final GestionComptes comptes;
    private final Joueur joueur;
    private final Navigation navigation;

    private final JButton deconnexion = new JButton("Se déconnecter");
    private final JPasswordField confirmation = new JPasswordField(12);
    private final JButton suppression = new JButton("Supprimer mon compte");
    private final JLabel message = new JLabel(" ");

    public PanneauProfil(GestionComptes comptes, Joueur joueur, List<Niveau> niveaux,
                         List<LigneClassement> classement, final Navigation navigation) {
        this.comptes = comptes;
        this.joueur = joueur;
        this.navigation = navigation;
        setLayout(new BorderLayout(0, 20));
        setBorder(Style.marge(20));

        JPanel haut = new JPanel(new GridLayout(0, 1, 0, 6));
        JLabel pseudo = new JLabel(joueur.getPseudo());
        pseudo.setFont(Style.TITRE);
        haut.add(pseudo);
        haut.add(ligne("Rang : " + rang(classement) + " sur " + classement.size()));
        haut.add(ligne("Points : " + joueur.getScoreTotal()));
        haut.add(ligne("Niveaux réussis : " + joueur.getNombreNiveauxReussis() + "/" + niveaux.size()));
        add(haut, BorderLayout.NORTH);

        JPanel detail = new JPanel(new GridLayout(0, 1, 0, 4));
        detail.setBorder(BorderFactory.createTitledBorder("Détail par niveau"));
        for (Niveau niveau : niveaux) {
            detail.add(ligne(niveau.getTitre() + " - " + PanneauNiveaux.decrireEtat(niveau, joueur)));
        }
        JPanel milieu = new JPanel(new BorderLayout());
        milieu.add(detail, BorderLayout.NORTH);
        add(milieu, BorderLayout.CENTER);

        add(creerBas(), BorderLayout.SOUTH);
    }

    private JPanel creerBas() {
        deconnexion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                navigation.afficherConnexion();
            }
        });
        suppression.setForeground(Style.FAUX);
        suppression.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                supprimer();
            }
        });
        message.setFont(Style.TEXTE);
        message.setForeground(Style.FAUX);

        JPanel danger = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        danger.add(ligne("Mot de passe :"));
        danger.add(confirmation);
        danger.add(suppression);
        JPanel zoneSuppression = new JPanel(new BorderLayout(0, 6));
        zoneSuppression.setBorder(BorderFactory.createTitledBorder(
                "Supprimer le compte : la progression est effacée, sans retour possible"));
        zoneSuppression.add(danger, BorderLayout.CENTER);
        zoneSuppression.add(message, BorderLayout.SOUTH);

        JPanel boutonDeconnexion = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        boutonDeconnexion.add(deconnexion);

        JPanel bas = new JPanel(new BorderLayout(0, 15));
        bas.add(boutonDeconnexion, BorderLayout.NORTH);
        bas.add(zoneSuppression, BorderLayout.CENTER);
        return bas;
    }

    private void supprimer() {
        if (comptes.supprimerCompte(joueur, new String(confirmation.getPassword()))) {
            navigation.afficherConnexion();
        } else {
            message.setText("Le compte n'a pas été supprimé : vérifie ton mot de passe.");
            confirmation.setText("");
        }
    }

    private int rang(List<LigneClassement> classement) {
        for (LigneClassement ligne : classement) {
            if (ligne.getPseudo().equals(joueur.getPseudo())) {
                return ligne.getRang();
            }
        }
        return classement.size();
    }

    private static JLabel ligne(String texte) {
        JLabel etiquette = new JLabel(texte);
        etiquette.setFont(Style.TEXTE);
        return etiquette;
    }

    /** Pour les tests. */
    JButton getBoutonDeconnexion() {
        return deconnexion;
    }

    /** Pour les tests. */
    JPasswordField getChampConfirmation() {
        return confirmation;
    }

    /** Pour les tests. */
    JButton getBoutonSuppression() {
        return suppression;
    }

    /** Pour les tests. */
    String getMessage() {
        return message.getText();
    }
}
