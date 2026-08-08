class Demo {
    public static void main(String[] args) {
	StringBuilder sb = new StringBuilder();
        sb.append("Parth");
        sb.append("Kedar");
        System.out.println(System.identityHashCode(sb));
        System.out.println(sb); // Calls StringBuilder's toString()
	System.out.println(System.identityHashCode(sb));
        System.out.println(sb.toString()); // Same as above
	System.out.println(System.identityHashCode(sb));
	//sb.toString();
	sb = sb.toString();
	System.out.println(System.identityHashCode(sb));
    }
}
