public non-sealed class UsaClock extends Clock {

    @Override
    public String getTime() {
        int UsaHour = getHour();
        String period = (UsaHour>=12) ? "PM" : "AM";
        if (UsaHour>=12){
            UsaHour = (UsaHour>12) ? UsaHour - 12 : UsaHour;
        }
        UsaHour = (UsaHour==0) ? 12 : UsaHour;

        return String.format("Usa Hour - %02d:%02d:%02d %s", UsaHour, getMinute(), getSecond(), period);
    }
}
