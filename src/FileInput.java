import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FileInput {

    static String[] name;
    static String[] year;
    static String[] ID;

    public FileInput(String doc){
        Pattern pat = Pattern.compile("\\d+");
        int count = 0;
        try {
            File input = new File(doc);
            Scanner scan = new Scanner(input);

            while (scan.hasNextLine()) {
                String line = scan.nextLine();
                count++;
            }
            scan.close();
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        }
        name = new String[count];
        year = new String[count];
        ID = new String[count];

        File input = new File(doc);
        Scanner scann = null;
        try {
            scann = new Scanner(input);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        count = 0;
        while(scann.hasNextLine()) {
            String line = scann.nextLine();
            String[] properties = line.split(" ");
            String arr = properties[0];
            String arr2 = properties[1];
            String arr3 = properties[2];

            name[count] = arr;
            year[count] = arr2;
            ID[count] = arr3;

            Matcher matcher = pat.matcher(line);
            while (matcher.find()) {

                String cleanedName = line.replaceAll("\\d+", "").trim();

            }
            count++;
        }
        scann.close();
    }
    public String[] Members(){
        String[] list = new String[name.length];
        for(int i = 0; i<= list.length-1; i++){
            list[i] = name[i];
        }
        return list;
    }
    public String[] Years(){
        String[] list = new String[year.length];
        for(int i = 0; i<= list.length-1; i++){
            list[i] = year[i];
        }
        return list;
    }
    public String[] IDs(){
        String[] list = new String[ID.length];
        for(int i = 0; i<= list.length-1; i++){
            list[i] = ID[i];
        }
        return list;
    }
    public void getMembers(){
        System.out.println(Members());
    }
    public void getYears(){
        System.out.println(Years());
    }
    public void getID(){
        System.out.println(IDs());
    }
}
