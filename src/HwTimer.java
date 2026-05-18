import java.util.Timer;
import java.util.TimerTask;

public class HwTimer {
    Timer myFriends;
    TimerTask myFriendsTask;
    String[] names = {"Zoe","Leah","Ariana","Sophea","Jaylen","Jalissa"};

    public HwTimer() {
        myFriends = new Timer();
        myFriendsTask = new TimerTask() {
        int count = names.length-1;

            @Override
            public void run() {
                if (count >= 0) {
                    System.out.println(names[count--]);
                } else {
                    System.out.println("These are my pals :))");
                    myFriends.cancel();
                }
            }
        };
        myFriends.schedule(myFriendsTask,0,1000);
    }


}
