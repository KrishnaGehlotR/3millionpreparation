package org.dev.krg.programming;

public class StocksProblem {
    public static int maxProfit(int[] proces)
    {
        int minPrice=Integer.MAX_VALUE;
        int maxProfit=0;	//start with 0 profit
        for(int  proce:proces)
        {
            if(proce<minPrice)
            {
                minPrice=proce;
            }
            else
            {
                int profit=proce-minPrice;
                //
                maxProfit=Math.max(maxProfit,profit);
            }
        }
        return maxProfit;
    }
    public static void main (String[] args )
    {
        int[] prices = {7,1,5,3,6,4,9};
        System.out.println(maxProfit(prices));
    }
}