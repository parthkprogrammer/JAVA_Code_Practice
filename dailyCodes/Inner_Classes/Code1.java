class Outer {

	int x = 10;

	void fun() {

		int x = 20;

		class Inner {

			int x =30;

			void gun() {

				System.out.println(Outer.this.x);
				System.out.println(this.this$0.x);
				System.out.println(x);
			}
		}
		Inner Innobj = new Inner();
                Innobj.gun();
	}
	public static void main(String []args ) {

		Outer Outobj = new Outer();
		Outobj.fun();
	}
}
