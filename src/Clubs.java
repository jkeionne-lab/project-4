import java.util.ArrayList;

public class Clubs extends StudentClub {
    String clubName;
    String schedule;
    String location;
    String mentor;
    ArrayList<clubMember> members = new ArrayList<>();

    public Clubs(String clubName, String schedule, String location, String mentor){
        this.clubName=clubName;
        this.schedule=schedule;
        this.location=location;
        this.mentor=mentor;
    }

    public void clubInfo(){
        System.out.println("Club: " + clubName);
        System.out.println("Schedule: " + schedule);
        System.out.println("Location: " + location);
        System.out.println("Mentor: " + mentor);
        System.out.println("Members: " + members.size());
        for (clubMember m : members) {
            System.out.println(" - " + m.name);
        }
    }

    @Override
    public void addMember(clubMember member) {
        members.add(member);
    }
}

class chessClub extends Clubs {
    public chessClub(String schedule, String location, String mentor){
        super("Chess Club", schedule, location, mentor);
    }
}

class esportsClub extends Clubs {
    public esportsClub(String schedule, String location, String mentor){
        super("Esports Club", schedule, location, mentor);
    }
}

class readingClub extends Clubs {
    public readingClub(String schedule, String location, String mentor){
        super("Reading Club", schedule, location, mentor);
    }
}

class animeClub extends Clubs {
    public animeClub(String schedule, String location, String mentor){
        super("Anime Club", schedule, location, mentor);
    }
}

class clubActivities {
    String devWorkshops;
    String training;
    String guestLectures;
    String devActivities;
    String studentOrg;

    public clubActivities(String devWorkshops,String training,String guestLectures,String devActivities,String studentOrg){
        this.devWorkshops=devWorkshops;
        this.training=training;
        this.guestLectures=guestLectures;
        this.devActivities=devActivities;
        this.studentOrg=studentOrg;
    }
}
