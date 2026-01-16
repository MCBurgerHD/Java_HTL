/**
 * Created: 09.03.2023
 *
 * @author Maximilian Ertl (maxer)
 */
public class Player implements Comparable<Player>{
    private String alias;
    private int yearLastMatch;
    private int monthLastMatch;
    private int dayLastMatch;
    private int scorePerMinute;
    private int wins;
    private int losses;

    public Player() {
        this("",0,0,0,0,0,0);
    }

    public Player(String alias, int yearLastMatch, int monthLastMatch, int dayLastMatch, int scorePerMinute, int wins, int losses) {
        this.alias = alias;
        this.yearLastMatch = yearLastMatch;
        this.monthLastMatch = monthLastMatch;
        this.dayLastMatch = dayLastMatch;
        this.scorePerMinute = scorePerMinute;
        this.wins = wins;
        this.losses = losses;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public int getYearLastMatch() {
        return yearLastMatch;
    }

    public void setYearLastMatch(int yearLastMatch) {
        this.yearLastMatch = yearLastMatch;
    }

    public int getMonthLastMatch() {
        return monthLastMatch;
    }

    public void setMonthLastMatch(int monthLastMatch) {
        this.monthLastMatch = monthLastMatch;
    }

    public int getDayLastMatch() {
        return dayLastMatch;
    }

    public void setDayLastMatch(int dayLastMatch) {
        this.dayLastMatch = dayLastMatch;
    }

    public int getScorePerMinute() {
        return scorePerMinute;
    }

    public void setScorePerMinute(int scorePerMinute) {
        this.scorePerMinute = scorePerMinute;
    }

    public int getWins() {
        return wins;
    }

    public void setWins(int wins) {
        this.wins = wins;
    }

    public int getLosses() {
        return losses;
    }

    public void setLosses(int losses) {
        this.losses = losses;
    }

    @Override
    public int compareTo(Player o) {
        int result = this.compareTo(o);
        if (result != 0) {
            return result;
        }
        return alias.compareTo(o.alias);
    }
}
