import java.util.List;
import java.util.ArrayList;
import java.util.*;
import java.util.Scanner;

class Members extends FileInput{
    Scanner input = new Scanner(System.in);
    private List<String> name;
    private List<String> year;
    private List<String> ID;

    public Members(String doc){
        super(doc);
        name = new ArrayList<>(Arrays.asList(super.Members()));
        year = new ArrayList<>(Arrays.asList(super.Years()));
        ID = new ArrayList<>(Arrays.asList(super.IDs()));
    }
    public void getNames(){
        System.out.println(name);
    }
    @Override
    public void getYears(){
        System.out.println(year);
    }
    @Override
    public void getID(){
        System.out.println(ID);
    }
    public void displayInfo(){
        System.out.println(name);
        System.out.println(year);
        System.out.println(ID);
    }
    public void addMember(String student,String year, String Id){
        System.out.println("Enter name, year, and ID of Student one at a time.");
        name.add(student);
        this.year.add(year);
        ID.add(Id);
    }
    public void removeMember(){
        System.out.println("Enter name, year, and ID of Student one at a time.");
        name.remove(input.nextLine());
        this.year.remove(input.nextLine());
        ID.remove(input.nextLine());
    }
    public int clubIndex(){
        System.out.println("Enter ID of Student.");
        int index = ID.indexOf(input.nextLine());
        return index;
    }
    public String whatClub(){
        System.out.println("What club are they joining?");
        String club = input.nextLine();
        return club;
    }
}