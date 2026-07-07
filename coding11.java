import java.util.ArrayList;
import java.util.Scanner;
public class Main
{
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      ArrayList<String> arr = new ArrayList<>();  //리스트 에서는 int 대신 Integer를 사용한다 (원래 int가 Integer의 줄임말이다)
      
      /*
      System.out.print("숫자를 입력하세요: ");
      int name = sc.nextInt();
      
      int[] arr = {10, 20, 30};
      
      for(int i = 0; i < arr.length; i++){
          System.out.println(arr[i]);
       
       
       
       arr.add("민수");
       arr.add("지우");                        //add = 값 추가하기
       System.out.println(arr.get(0));         //get = 값 꺼내기  (꺼낸다고 쓰여 있지만 리스트에서 꺼내서 사라지는게 아닌 저장되어 
                                               //                 있는 상태에서 값만 보여주는 것이다 )
       arr.set(0, "수민");                     //set = 값 수정
       System.out.println(arr.get(1)); 
       arr.remove(0);                          //remove = 값 제거
       System.out.println(arr.get(0));
       */
        arr.add("민수");
        arr.add("지우");
       arr.add("서연");
       
       for(int i = 0; i < arr.size(); i++) {
           System.out.println(arr.get(i));
       }
       
   }
}