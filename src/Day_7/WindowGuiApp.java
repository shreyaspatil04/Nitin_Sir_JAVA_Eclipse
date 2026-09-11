package Day_7;

public class WindowGuiApp implements MouseHandler,WindowHandler{

	@Override
	public void windowClosing() {
		System.out.println("1");
	}

	@Override
	public void windowClosed() {
		System.out.println("2");
		
	}

	@Override
	public void mouseClicked() {
		System.out.println("3");
		
	}

	@Override
	public void mousePressed() {
		System.out.println("4");
		
	}

	@Override
	public void mouseReleased() {
		System.out.println("5");
		
	}

}
