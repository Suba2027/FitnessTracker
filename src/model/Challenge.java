package model;

public class Challenge {
    private int challengeId;
    private int createdBy;
    private String title;
    private String description;

    public Challenge(int createdBy, String title, String description) {
        this.createdBy   = createdBy;
        this.title       = title;
        this.description = description;
    }

    public int getChallengeId()                     { return challengeId; }
    public void setChallengeId(int challengeId)     { this.challengeId = challengeId; }
    public int getCreatedBy()                       { return createdBy; }
    public String getTitle()                        { return title; }
    public String getDescription()                  { return description; }

    @Override
    public String toString() {
        return String.format("Challenge[%d] %s | %s | Created by User-%d",
                challengeId, title, description, createdBy);
    }
}