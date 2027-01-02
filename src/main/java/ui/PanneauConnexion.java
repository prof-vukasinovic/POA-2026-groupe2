package ui;

import joueur.GestionComptes;
import joueur.Joueur;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/** Premier écran : se connecter, créer un compte, ou jouer en invité (rien n'est enregistré). */
public class PanneauConnexion extends JPanel {

    private final GestionComptes comptes;
    private final Navigation navigation;

    private final JTextField pseudo = new JTextField(15);
    private final JPasswordField motDePasse = new JPasswordField(15);
    private final JButton connexion = new JButton("Se connecter");
    private final JButton creation = new JButton("Créer un compte");
    private final JButton invite = new JButton("Jouer sans compte");
    private final JLabel message = new JLabel(" ", SwingConstants.CENTER);

    public PanneauConnexion(GestionComptes comptes, Navigation navigation) {
        this.comptes = comptes;
        this.navigation = navigation;
        setLayout(new BorderLayout(0, 20));
        setBorder(Style.marge(40));

        JLabel titre = new JLabel("Apprends Java", SwingConstants.CENTER);
        titre.setFont(Style.TITRE);
        add(titre, BorderLayout.NORTH);
        add(creerFormulaire(), BorderLayout.CENTER);

        message.setFont(Style.TEXTE);
        message.setForeground(Style.FAUX);
        add(message, BorderLayout.SOUTH);
    }

    private JPanel creerFormulaire() {
        JPanel formulaire = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.anchor = GridBagConstraints.WEST;

        c.gridx = 0;
        c.gridy = 0;
        formulaire.add(etiquette("Pseudo"), c);
        c.gridx = 1;
        formulaire.add(pseudo, c);

        c.gridx = 0;
        c.gridy = 1;
        formulaire.add(etiquette("Mot de passe"), c);
        c.gridx = 1;
        formulaire.add(motDePasse, c);

        JPanel boutons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        boutons.add(connexion);
        boutons.add(creation);
        c.gridx = 0;
        c.gridy = 2;
        c.gridwidth = 2;
        c.anchor = GridBagConstraints.CENTER;
        formulaire.add(boutons, c);

        c.gridy = 3;
        c.insets = new Insets(20, 6, 6, 6);
        formulaire.add(invite, c);
        invite.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                navigation.ouvrirSession(comptes.jouerEnInvite());
            }
        });

        connexion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                essayer(false);
            }
        });
        creation.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                essayer(true);
            }
        });
        // Entrée dans le champ mot de passe = se connecter.
        motDePasse.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                essayer(false);
            }
        });
        return formulaire;
    }

    private JLabel etiquette(String texte) {
        JLabel etiquette = new JLabel(texte);
        etiquette.setFont(Style.TEXTE);
        return etiquette;
    }

    private void essayer(boolean nouveauCompte) {
        String nom = pseudo.getText().trim();
        String secret = new String(motDePasse.getPassword());
        Joueur joueur;
        if (nouveauCompte) {
            String probleme = comptes.verifierCreation(nom, secret);
            if (!probleme.isEmpty()) {
                refuser(probleme);
                return;
            }
            joueur = comptes.creerCompte(nom, secret);
            if (joueur == null) {
                refuser("Le compte n'a pas pu être enregistré dans le fichier.");
                return;
            }
        } else {
            joueur = comptes.connecter(nom, secret);
            // Même message dans les deux cas : on ne révèle pas quels pseudos existent.
            if (joueur == null) {
                refuser("Pseudo ou mot de passe incorrect.");
                return;
            }
        }
        navigation.ouvrirSession(joueur);
    }

    private void refuser(String raison) {
        message.setText(raison);
        motDePasse.setText("");
    }

    /** Pour les tests. */
    JTextField getChampPseudo() {
        return pseudo;
    }

    /** Pour les tests. */
    JPasswordField getChampMotDePasse() {
        return motDePasse;
    }

    /** Pour les tests. */
    JButton getBoutonConnexion() {
        return connexion;
    }

    /** Pour les tests. */
    JButton getBoutonCreation() {
        return creation;
    }

    /** Pour les tests. */
    JButton getBoutonInvite() {
        return invite;
    }

    /** Pour les tests. */
    String getMessage() {
        return message.getText();
    }
}
