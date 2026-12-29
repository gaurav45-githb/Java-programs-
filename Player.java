import java.util.Scanner;
class CricketPlayer {

    String name;
    int no_of_inning;
    int no_of_times_notout;
    int total_runs;
    double bat_avg;

    CricketPlayer(String nm, int inning, int notout, int runs) {
        this.name = nm;
        this.no_of_inning = inning;
        this.no_of_times_notout = notout;
        this.total_runs = runs;
    }

    static void avg(CricketPlayer p[]) {
        for(int i=0; i<p.length; i++){
            p[i].bat_avg = p[i].total_runs / (p[i].no_of_inning - p[i].no_of_times_notout);

            System.out.println("Name : "+p[i].name);
            System.out.println("Batting average : "+p[i].bat_avg); 
        } 
    }
}

public class Player{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no of player : ");
        int n = sc.nextInt();

        CricketPlayer cp[] = new CricketPlayer[n];
        
        for(int i=0; i<n; i++){
            System.out.println("Enter info for Player : "+(i+1)); 
            System.out.print("Enter name : ");
            String nm = sc.next();

            System.out.print("Enter Innings : ");
            int inning = sc.nextInt();

            System.out.print("Enter No_of_Noutout : ");
            int notout = sc.nextInt();

            System.out.print("Enter Total_runs : ");
            int runs = sc.nextInt();

            cp[i] = new CricketPlayer(nm, inning, notout, runs);
        }
        CricketPlayer.avg(cp);
    }
}