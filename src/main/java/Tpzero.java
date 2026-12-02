import io.jbotsim.core.Color;
import io.jbotsim.core.Node;

public class Tpzero extends Node {

    @Override // au départ
    public void onStart() {
        ;;;
	System.out.println("Hello World");
	this.setColor(Color.RED);
        // ne pas oublier d'envoyer un premier message
    }

    @Override // à chaque top horloge
    public void onClock() {
        ;;;
    }

}
