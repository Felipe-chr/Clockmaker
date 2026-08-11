import java.util.ArrayList;
import java.util.List;
public class Main {
    public static void main(String[] args){

        BrClock brClock = new BrClock();
        UsaClock usaClock = new UsaClock();

        brClock.setTime(17, 30, 0);
        usaClock.setTime(17, 30, 0);
        List<Clock> myClocks = new ArrayList<>();
        myClocks.add(brClock);
        myClocks.add(usaClock);

        System.out.println("\n========== INTERNATIONAL CLOCK ==========\n");

        for (Clock clock : myClocks){
            System.out.println(clock.getTime());
        }
        
    }
}
