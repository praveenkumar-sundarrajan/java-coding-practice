
public class Main
{
	public static void main(String[] args)
	{
	        int[][] matrix = {
            { 1,  2,  3,  4 },
            { 5,  6,  7,  8 },
            { 9, 10, 13, 12 },
            {13, 14, 15, 16 }
        };

    int t=11;
    
    int m=matrix.length;
    int n = matrix[0].length;
    
    int s=0;
    int e=m*n-1;
    
    while(s<=e)
    {
        int mid=s+(e-s)/2;
        
         int c=mid/n;
        int d=mid%n;
        
        if(t==matrix[c][d])
        {
            System.out.print(mid);
            break;
        }
        else if(t<matrix[c][d])
        {
            e=mid-1;
        }
        else
        s=mid+1;
    }
    
	}
}
