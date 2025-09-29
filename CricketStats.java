import java.util.Scanner;

public class CricketStats {

     public static void main(String[] args) {
        //Declarations
       String [] stadium = {"KINGSMEAD", "ST GEORGES", "WANDERERS"};
       int [][] runs = new int [3][9];
       Scanner src = new Scanner(System.in);




    for (int n = 0; n < 3; n++) {
        
    //Prompting the user
        System.out.print("Enter The Number of runs scored by Jacques Kallis at KINGSMEAD:"); 
        runs[n][0] = src.nextInt();
        System.out.print("Enter The Number of runs scored by Hashim Alma at KINGSMEAD: "); 
        runs[n][1] = src.nextInt();
        System.out.print("Enter The Number of runs scored by AB De Viliers at KINGSMEAD: "); 
        runs[n][2] = src.nextInt();
        System.out.print("Enter The Number of runs scored by Jacques Kallis at ST GEORGES: "); 
        runs[n][3] = src.nextInt();
        System.out.print("Enter The Number of runs scored by Hashim Alma at ST GEORGES: "); 
        runs[n][4] = src.nextInt();
        System.out.print("Enter The Number of runs scored by AB De Viliers at ST GEORGES: "); 
        runs[n][5] = src.nextInt();
        System.out.print("Enter The Number of runs scored by Jacques Kallis at WANDERERS: "); 
        runs[n][6] = src.nextInt();
        System.out.print("Enter The Number of runs scored by Hashim Alma at WANDERERS: "); 
        runs[n][7] = src.nextInt();
        System.out.print("Enter The Number of runs scored by AB De Viliers at WANDERERS: "); 
        runs[n][8] = src.nextInt();
    }
      
        System.out.println("********************************");
        System.out.println("RUNS SCORED REPORT");
        System.out.println("********************************");
        System.out.println("\t\t\t"
                + "Jacques Kallis  \t\tHashim Amla  \t\tAB De Viliers");
        //Displaying everything
        for (int a = 0; a < stadium.length; a++) {
             System.out.print(stadium[a]);
             for (int inner = 0; inner < runs[a].length; inner++) {
                 System.out.print("\t\t" + runs[a][inner] );
              
            }
             System.out.println("");
        }
       System.out.println("**********************************");
        System.out.println("TOTAL RUNS AT STADIUMS");
        System.out.println("**********************************");
        int sum =0;
        for(int u = 0; u < runs.length; u++){
        sum = runs[u][0] + runs[u][1];
       System.out.println(stadium[u] + " " + sum);
        } 
    }
    
}












    
    

