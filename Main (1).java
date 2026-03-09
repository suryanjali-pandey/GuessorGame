import java.util.*;
import java.lang.*;
import java.io.*;

class Guessor {
    int guessingNum() {
        int gnum;
        System.out.println("Guessor, kindly guess a number!");
        Scanner scan = new Scanner(System.in);
         gnum = scan.nextInt();
        return gnum;
    }
}
class Player {
    int pnum;
    int predictingNum() {
        System.out.println("Player, kindly predict a number!");
        Scanner scan = new Scanner(System.in);
        pnum = scan.nextInt();
        return pnum;
    }
}
class Umpire {
    int numFromGuessor;
    int numFromPlayer1;
    int numFromPlayer2;
    int numFromPlayer3;

    void collectingNumFromG() {
        Guessor g = new Guessor();
        numFromGuessor = g.guessingNum();
    };
    void collectingNumFromPlayers() {
        Player p1 = new Player();
        Player p2 = new Player();
        Player p3 = new Player();
        numFromPlayer1 = p1.predictingNum();
        numFromPlayer2 = p2.predictingNum();
        numFromPlayer3 = p3.predictingNum();
    };
    void comparing() {
        if (numFromGuessor == numFromPlayer1) System.out.println("Player1 has won the game!");
        else if (numFromGuessor == numFromPlayer2) System.out.println("Player2 has won the game!");
        else if (numFromGuessor == numFromPlayer3) System.out.println("Player3 has won the game!");
        else System.out.println("Game lost. Try Again!");
    }


}
 class GuesserGameApp
{
    public static void main(String[] args) throws java.lang.Exception
    {
    Umpire u= new Umpire();
    u.collectingNumFromG();
    u.collectingNumFromPlayers();
    u.comparing();

    }
}