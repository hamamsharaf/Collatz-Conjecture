import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int t=in.nextInt();
        while (t-->0){
            int k=in.nextInt();
            int x=in.nextInt();
            long current=x;
            for(int i=0;i<k;i++){
          long optionA=current*2;
          long optionB=-1;
          if((current-1)%3==0&&(current-1)/3%2==1){
              optionB=(current-1)/3;
          }
          if(optionB!=-1&&optionB>optionA){
              current=optionB;
          }else {
              current=optionA;
          }
            }
            System.out.println(current);
        }

    }
}