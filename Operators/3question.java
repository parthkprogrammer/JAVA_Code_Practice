class Logical {
        public static void main(String []args) {
                boolean first_value=true;
                boolean second_value=false;

                System.out.println("first_value:"+(first_value));
                System.out.println("second_value:"+(second_value));
                System.out.println("Logical AND:"+(first_value)+"&&"+(second_value)+"="+(first_value && second_value));
                System.out.println("Logical OR:"+(first_value)+"||"+(second_value)+"="+(first_value || second_value));
                System.out.println("Logical NOT for the first_value:"+"!"+(first_value)+"="+(!first_value));
                System.out.println("Logical NOT for the second_value"+"!"+(second_value)+"="+(!second_value));
        }
}
