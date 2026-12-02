import io.jbotsim.core.Topology;
import io.jbotsim.ui.JTopology;
import io.jbotsim.ui.JViewer;

public class Main {

	public static void main(String[] args) {
		Topology T = new Topology(680,540); // fenêtre de w x h pixels
		T.setDefaultNodeModel(DetectC34.class); // algo des sommets = DetectC34
		String s = T.getFileManager().read("graph.plain"); // lecture du fichier
		T.getSerializer().importFromString(T,s); // construction du graphe
							     //T.shuffleNodeIds(); // permutation aléatoire des IDs dans [0,n[

		DetectC34.n = T.getNodes().size(); // calcule n pour tous les sommets

		JTopology J = new JTopology(T);
		new JViewer(J);  // dessine la topologie
		T.start();       // démarre l'algorithme
		T.pause();       // mode pas-à-pas (clic-droit dans l'interface)
    }
}
