import io.jbotsim.core.Color;
import io.jbotsim.core.Message;
import io.jbotsim.core.Node;

public class DetectC34 extends Node {
	private boolean _b = false;
	public static int n;

	void setB(boolean b){
		_b = b;
		setColor(b ? Color.BLUE : Color.RED);
	}

	boolean getB(){
		return _b;
	}

	@Override
	public void onStart() {
		int x = getID();
		sendAll(new Message(x));
	}

	@Override
	public void onClock() {
		switch (getTime()) {
			case 0:
				rondeUn();
				break;
			case 1:
				rondeDeux();
				break;
			default:
				phaseTrois();
				break;
		}

	}

	private void rondeUn() {
	      	setB(getMailbox().size() < Math.sqrt(n));
		sendAll(new Message(getB()));
	}

	private void rondeDeux() {

		int countVoisinFaux = 0;
		for (Message m : getMailbox()) {
			boolean bVoisin = (boolean) m.getContent(); 
			if (!bVoisin) countVoisinFaux++; 
		}
		
		boolean r = countVoisinFaux < Math.sqrt(n);

	}

	private void phaseTrois(){

	}
}
