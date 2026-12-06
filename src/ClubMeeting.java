import java.util.ArrayList;

public abstract class ClubMeeting {
    public ClubMeeting(String meetingName, String date) {

    }

    public void recordAttendance(clubMember clubMember){

    }

    public void printAttendance() {
    }
}
class clubMember {
    String name;
    String year;
    String club;
    int ID;

    public clubMember(String name, String year,String club, int ID){
        this.name=name;
        this.year=year;
        this.club=club;
        this.ID=ID;
    }

}

class clubOfficer extends clubMember{
    String position;

    public clubOfficer(String name, String year, String club, int ID, String position){
        super(name, year, club, ID);
        this.position=position;
    }
}
class facultyMentor {
    String name;
    String department;
    int ID;
}
import java.util.ArrayList;

abstract class clubMeeting {
    String meetingName;
    String date;
    ArrayList<clubMember> attendees = new ArrayList<>();

    public clubMeeting(String meetingName, String date) {
        this.meetingName = meetingName;
        this.date = date;
    }

    public void recordAttendance(clubMember member) {
        if (attendees.contains(member)) {
            System.out.println(member.name + " is already recorded.");
        } else {
            attendees.add(member);
        }
    }
    public void printAttendance(){
        System.out.println("Attendance for " + meetingName + " (" + date + "):");
        for (clubMember m : attendees) {
            System.out.println(" - " + m.name + " (ID " + m.ID + ")");
        }
        System.out.println("Total: " + attendees.size());
    }
    static class generalMeeting extends ClubMeeting {
        public generalMeeting(String meetingName, String date){
            super(meetingName, date);
        }
    }
    class Main {
        public static void main(String[] args){
            generalMeeting meeting = new generalMeeting("Weekly Meeting", "2026-12-07");

            clubMember m1 = new clubMember("Ana", "Sophomore", "Chess Club", 101);
            clubOfficer o1 = new clubOfficer("Ben", "Senior", "Chess Club", 102, "President");

            meeting.recordAttendance(m1);
            meeting.recordAttendance(o1);
            meeting.recordAttendance(m1);   // duplicate, prints a message

            meeting.printAttendance();
        }
    }
}

