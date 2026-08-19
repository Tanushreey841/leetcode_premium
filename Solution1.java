import java.util.*;

class Solution1 {
  public int distributeCandies(int[] candyType) {
      int candyshecaneat=(candyType.length)/2;
      System.out.println("candyshecaneat is "+candyshecaneat);
      HashSet <Integer> set=new HashSet<>();
      for(int i=0;i<candyType.length;i++)
      {
          set.add(candyType[i]);
      }
      if(candyshecaneat<=set.size())
      {
          return candyshecaneat;
      }
      else
      {
          return 1;
      }
      
  }

public static void main(String[] args) {
  Solution1 s=new Solution1();     
     int candyType[]={1,1,2,2,3,3};
    //  s.distributeCandies(candyType);
     System.out.println(s.distributeCandies(candyType));
     
}
  }

     

