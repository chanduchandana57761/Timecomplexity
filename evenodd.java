class evenodd{
    public static void main(String[]args){
        int a[]= {45,78,60,34,89};

        int even = 0;
        int odd = 0;
          for (int i = 0; i < a.length; i++) {
            if(a[i] % 2 == 0){
                even++;
            }
            else{
                odd++;
            }
        }
        System.out.println("Even: " + even);
        System.out.println("Odd: " + odd);
    }
}