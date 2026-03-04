class Demo{
    public static void main(String [] args){
       int n = 4;

       for(int i=1; i<=n; i++){
            for(int j=1; j<=n; j++){
              int sum =i+j;
                if(sum % 2 == 0){
                   System.out.print("*" + " ");  
                }else{
                   System.out.print("#" + " ");
                }
             }
        System.out.println();
       }
    }
}