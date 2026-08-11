public sealed abstract class Clock permits BrClock, UsaClock {
    protected int hour;
    protected int minute;
    protected int second;

    public void setTime(int hour, int minute, int second){
         if (hour < 0 || hour >= 24 || minute < 0 || minute >= 60 || second < 0 || second >= 60) {
            System.out.println("ERROR. Enter an allowed time.");
        } else {
            setHour(hour);
            setMinute(minute);
            setSecond(second);
        }
    }
    public String getTime(){
        return String.format("%02d:%02d:%02d", this.hour, this.minute, this.second);
    }

    public int getHour() {
        return hour;
    }
    public void setHour(int hour) {
        if(hour < 0 || hour >= 24 ){
            System.out.println("ERROR. Enter an allowed hour.");
        }
        else this.hour = hour;
            
        
    }
    public int getMinute() {
        return minute;
    }
    public void setMinute(int minute) {
        if( minute < 0 || minute >= 60 ){
            System.out.println("ERROR. Enter an allowed minute.");
        }
        else this.minute = minute;
        
    }
    public int getSecond() {
        return second;
    }
    public void setSecond(int second) {
        if( second < 0 || second >= 60){
            System.out.println("ERROR. Enter an allowed second.");
        }
        else this.second = second;

    }

    

}
