package demo.wrappers;

public class Films {
    long Epochtime;
    String Title;
    String Nomination;
    String Awards;
    Boolean isWinnerFlag;

    public Films(long Epochtime, String Title, String Nomination,String Awards, Boolean isWinnerFlag)
    {
         this.Epochtime = Epochtime;
         this.Title =  Title;
        this.Nomination=  Nomination;
        this.Awards =  Awards;
        this.isWinnerFlag =  isWinnerFlag;
    }

    public long getEpochtime() {
        return Epochtime;
    }

    public String getTitle() {
        return Title;
    }

    public String getNomination() {
        return Nomination;
    }

    public String getAwards() {
        return Awards;
    }

    public Boolean getIsWinnerFlag() {
        return isWinnerFlag;
    }
    
}
