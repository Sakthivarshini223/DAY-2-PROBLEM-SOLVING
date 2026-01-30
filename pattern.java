public class pattern{
    public static void main(String[] args) {
        int n=4;
       
        for(int i=1;i<=n;i++){
            int pr=i;
            for(int j=0;j<i;j++){
                
                if(i%2==0){
                    System.out.print(pr+" ");
                    pr+=2;
                }
                else{
                    System.out.print(pr+" ");
                    pr+=2;
                }
            }
            System.out.println();
        }
    
    }}
