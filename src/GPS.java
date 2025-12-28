public class GPS {
    String xCoordinate;
    String yCoordinate;
    String date;
    String time;
    int daysCrewed;

    public GPS(String xCoordinate, String yCoordinate, String date, String time, int daysCrewed){
        this.xCoordinate = xCoordinate;
        this.yCoordinate = yCoordinate;
        this.date = date;
        this.time = time;
        this.daysCrewed = daysCrewed;
    }

    public String getxCoordinate() {
        return xCoordinate;
    }
    public void setxCoordinate(String xCoordinate) {
        this.xCoordinate = xCoordinate;
    }
    public String getyCoordinate() {
        return yCoordinate;
    }
    public void setyCoordinate(String yCoordinate) {
        this.yCoordinate = yCoordinate;
    }
    public String getDate() {
        return date;
    }
    public void setDate(String date) {
        this.date = date;
    }
    public String getTime() {
        return time;
    }
    public void setTime(String time) {
        this.time = time;
    }
    public int getDaysCrewed() {
        return daysCrewed;
    }
    public void setDaysCrewed(int daysCrewed) {
        this.daysCrewed = daysCrewed;
    }
}
