package Hardware;

public class Desktop implements HardWareResourse,softwareResources {

	@Override
	public void softwareResources() {
		System.out.println("Logical Software Resources,Software Resources");
		
	}

	@Override
	public void HardwareResources() {
		System.out.println("I/O port addresses, interrupt vectors");
		
	}

	public void desktopmode() {
		System.out.println("Hp");
		
	}
	public static void main(String[] args) {
		Desktop d= new Desktop();
		
		d.softwareResources();
		d.HardwareResources();
		d.desktopmode();
		
	}
}

