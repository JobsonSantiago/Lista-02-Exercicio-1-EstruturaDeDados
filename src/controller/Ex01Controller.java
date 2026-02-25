package controller;

public class Ex01Controller {

	public Ex01Controller() {
		// TODO Auto-generated constructor stub
		super();
	}
	public int fMultiplica(int a, int b) {
		if(b == 0) {
			return a-a;
		}
		else {
			return a + fMultiplica(a,b-1);
		}
	}

}
