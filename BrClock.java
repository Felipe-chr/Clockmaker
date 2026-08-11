public non-sealed class BrClock extends Clock {

@Override
public String getTime(){
    return String.format("Br Clock: %s", super.getTime());
}

}
