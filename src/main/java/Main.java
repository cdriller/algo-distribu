import io.jbotsim.core.Topology;
import io.jbotsim.ui.JTopology;
import io.jbotsim.ui.JViewer;

public class Main {

    public static void main(String[] args) {

        Topology T = new Topology(800,600);  // fenêtre de w x h pixels
        T.setDefaultNodeModel(Tpzero.class); // algo des sommets = Tpzero

        JTopology J = new JTopology(T);
        new JViewer(J);  // dessine la topologie
        T.start();       // démarre l'algorithme
	
        T.pause();       // mode pas-à-pas (clic-droit dans l'interface)
    }
}
