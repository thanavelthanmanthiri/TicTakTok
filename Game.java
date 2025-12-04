package TicTakTok;
import java.util.*;
public class Game {

	public static void main(String[] args) 
	{
		Scanner read=new Scanner(System.in);
		System.out.print("Enter the size of the board(N X N):");
		int n=read.nextInt();
		
		char[][] board=new char[n][n];
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<n;j++)
				board[i][j]='-';
		}
		
		boolean win=false;
		char cp='X';
		int moves=0;
		while(!win && moves<n*n)
		{
			printboard(board,n);
			System.out.print("Enter the move:");
			int r=read.nextInt();
			int c=read.nextInt();
			
			if(r>=0 && r<n && c>=0 && c<n && board[r][c]=='-')
			{
				
				board[r][c]=cp;
				moves++;
				if(checkrow(board,c,cp)||checkcol(board,r,cp)||checkdiolr(board,cp)||checkdiorl(board,cp))
				{
					printboard(board,n);
					System.out.println("Player "+cp+" is the winner!");
					win=true;
				}
				else
				{
					if(cp=='X')
						cp='O';
					else
						cp='X';
				}
				
			}
			else
			{
				System.out.println("---Illegal move---");
			}
		}
		if(moves==n*n)
		{
			printboard(board,n);
			System.out.println("---Match Draw---");
		}
			
		read.close();
	}

	public static boolean checkdiolr(char[][] board, char cp) 
	{
		for(int i=0;i<board.length;i++)
		{
			if(board[i][i]!=cp)
				return false;
		}
		
		return true;
		
	}

	public static boolean checkdiorl(char[][] board, char cp) 
	{
		int n=board.length-1;
		for(int i=0;i<board.length;i++,n--)
		{
			if(board[i][n]!=cp)
				return false;
		}
		return true;
	}


	public static boolean checkcol(char[][] board, int r, char cp) 
	{
		for(int i=0;i<board.length;i++)
		{
			if(board[r][i]!=cp)
				return false;
		}
		return true;
		
	}

	public static boolean checkrow(char[][] board , int c,char cp)
	{
		
		for(int i=0;i<board.length;i++)
		{
			if(board[i][c]!=cp)
				return false;
		}
		return true;
	}

	public static void printboard(char[][] board,int n) 
	{
		System.out.print(" ");
		for(int i=0;i<n;i++)
			System.out.print(" "+i);
		System.out.println();
		for(int i=0;i<n;i++)
		{
			System.out.print(i+" ");
			for(int j=0;j<n;j++)
				System.out.print(board[i][j]+" ");
			System.out.println();
		}
		
	}

}
