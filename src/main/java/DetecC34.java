import io.jbotsim.core.Node;

public class DetecC34 extends Node {
	private boolean detect = true;


	@Override
	public void onStart() {
		// TODO Auto-generated method stub
		super.onStart();
	}

	@Override
	public void onClock() {
		this.sendAll("test");
		// this.
	}

}
