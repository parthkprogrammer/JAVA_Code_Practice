class Bitwise {
        public static void main(String []args) {
                int firstvalue=5;
                int secondvalue=3;

                System.out.println("firstvalue:"+(firstvalue));
                System.out.println("secondvalue:"+(secondvalue));
                System.out.println("Bitwise AND:"+(firstvalue)+"&"+(secondvalue)+"="+(firstvalue & secondvalue));
                System.out.println("Bitwise OR:"+(firstvalue)+"|"+(secondvalue)+"="+(firstvalue | secondvalue));
                System.out.println("Bitwise XOR:"+(firstvalue)+"^"+(secondvalue)+"="+(firstvalue ^ secondvalue));
                System.out.println("Left shift:"+(firstvalue)+"<<"+(secondvalue)+"="+(firstvalue << secondvalue));
                System.out.println("Right shift:"+(firstvalue)+">>"+(secondvalue)+"="+(firstvalue >> secondvalue));
        }
}
