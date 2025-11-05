// public class Buysell{


//     public static int find(int[] number){
//          int buyprice=Integer.MAX_VALUE;
//          int maxdiff=0;

//         for(int i=0;i<number.length;i++){

//             if(buyprice<number[i]){
//                 int diff=number[i]-buyprice;
//                 maxdiff=Math.max(diff,maxdiff);
//             }else{
//                 buyprice=number[i];
//             }


           

//         }

//      return maxdiff;

      
//     }
//     public static void main(String arg[]){
//         int [] number = {7,1,5,3,6,4};
//         System.out.println(find(number));

       
//     }
// }

class GFG 
{ 
    

    static int maxProfit(int price[], int n)
    {
    	int profit = 0;

    	for(int i = 1; i < n; i++)
    	{
    		if(price[i] > price[i - 1])
    			profit += price[i] - price[i -1];
    	}
    
    	return profit;
    }


    public static void main(String args[]) 
    { 
       int arr[] =  {7,1,5,3,6,4}, n = 6;

       System.out.println(maxProfit(arr, n));

    } 

}