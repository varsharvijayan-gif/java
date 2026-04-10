class odd {
    public static void main (String arg[]) {
        int i=1;
         int count=0;
        for(i=1;i<=10;i++) {
         if(i%2==0){
            count++;
         }
        }
        System.out.println("Number of even numbers: " + count);
    }
}