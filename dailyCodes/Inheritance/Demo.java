class Demo {

	Demo() {
		System.out.println("no arg constructor");
	}
	Demo(int x) {
                System.out.println("no arg constructor");
        }
	Demo(int x,int y) {
                System.out.println("no arg constructor");
        }
}
class client {
	public static void main(String[] args) {
		Demo obj1 = new Demo();
		Demo obj2 = new Demo(10.5);
		Demo obj3 = new Demo(10,20);
	}
}
