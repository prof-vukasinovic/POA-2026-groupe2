package ui;

import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JViewport;
import javax.swing.Scrollable;
import javax.swing.ScrollPaneConstants;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Rectangle;

/**
 * Une zone qui défile seulement de haut en bas, et dont le contenu prend toujours
 * la largeur de la fenêtre. Sans elle, un JScrollPane laisse son contenu aussi large
 * qu'il le souhaite : les textes ne reviennent plus à la ligne et sont coupés à droite.
 */
public final class ZoneDefilante {

    private ZoneDefilante() {
    }

    /** @param contenu placé en haut de la zone, à sa hauteur naturelle */
    public static JScrollPane creer(JComponent contenu) {
        JScrollPane defilement = new JScrollPane(new Vue(contenu),
                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        defilement.setBorder(null);
        defilement.getVerticalScrollBar().setUnitIncrement(16);
        return defilement;
    }

    /** Scrollable permet de dire au JScrollPane : « donne-moi exactement ta largeur ». */
    private static class Vue extends JPanel implements Scrollable {

        Vue(JComponent contenu) {
            super(new BorderLayout());
            add(contenu, BorderLayout.NORTH);
        }

        @Override
        public boolean getScrollableTracksViewportWidth() {
            return true;
        }

        /** Quand le contenu est plus petit que la zone, on remplit la zone (sinon le fond du viewport apparaît). */
        @Override
        public boolean getScrollableTracksViewportHeight() {
            return getParent() instanceof JViewport && getParent().getHeight() > getPreferredSize().height;
        }

        @Override
        public Dimension getPreferredScrollableViewportSize() {
            return getPreferredSize();
        }

        @Override
        public int getScrollableUnitIncrement(Rectangle visible, int orientation, int direction) {
            return 16;
        }

        @Override
        public int getScrollableBlockIncrement(Rectangle visible, int orientation, int direction) {
            return visible.height;
        }
    }
}
