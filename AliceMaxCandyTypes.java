import java.util.Arrays;

class AliceMaxCandyTypes {
    public int distributeCandies(int[] candyType) {
        int candyshecaneat=(candyType.length)/2;
        // HashSet <Integer> set=new HashSet<>();
        int count=1;
        Arrays.sort(candyType);
        for(int i=1;i<candyType.length;i++)
        {
            if(candyType[i-1]!=candyType[i])
            {
                count++;
            }
        }
        
        return Math.min(count,candyshecaneat);
        
    }

    public static void main(String[] args) {
        AliceMaxCandyTypes obj = new AliceMaxCandyTypes();

        int[] candyType = {1, 1, 2, 2, 3, 3};

        int result = obj.distributeCandies(candyType);

        System.out.println(result);
    }
}