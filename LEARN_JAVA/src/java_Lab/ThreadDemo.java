package java_Lab;

class MyThread extends Thread{
	MyThread(String name){
		super(name);
		start();
	}
	
	public void run() {
		for(int i = 1; i <= 5; i++) {
			System.out.println("Child Thread : " + i);
		
			try {
				Thread.sleep(500);
			}
			catch(Exception e){
				System.out.println(e);
			}
		}
	
	}
}
public class ThreadDemo {
	public static void main(String[] args) {
		MyThread t = new MyThread("My child thread");
		
		for(int i = 1; i <= 5; i++) {
			System.out.println("Main thread : " + i);
			try {
				Thread.sleep(500);
			}
			catch(Exception e) {
				System.out.println(e);
			}
		}
	}
}
