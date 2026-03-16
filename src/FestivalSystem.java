import java.nio.file.*;
import java.util.*;

public class FestivalSystem {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        String eposter = "";
        try {
            // Hela filen läses in som en sträng
            eposter = Files.readString(Path.of("C:\\Users\\theodor.freed\\Documents\\Programmering 2\\Lek11 Uppg2\\src\\epost.txt"));
        }
        catch(Exception e){
            System.out.println("Fel på fil, meddelande: " + e.getMessage());
        }

        String[] eposter_arr = eposter.split(System.lineSeparator()); // Skiten blir till en array

        System.out.println("Antal före rensning: " + eposter_arr.length);

        Set<String> unikaGäster = new HashSet<>(Arrays.asList(eposter_arr)); // Tar bort dubletter

        System.out.println("Antal efter att ha rensat: " + unikaGäster.size() + "\n");

        Set<String> bannlystaSet = läsFilSomSet("C:\\Users\\theodor.freed\\Documents\\Programmering 2\\Lek11 Uppg2\\src\\bannlysta.txt"); // Läser bannlysta.txt och sparar i ett set
        
        System.out.print("\nSkriv e-post att kontrollera: ");
        String sökEpost = scanner.nextLine().trim();

        if (bannlystaSet.contains(sökEpost)) {
            System.out.println("Äeh fan den där jäkeln e bannlyst!");
        }
        else {
            System.out.println("A fan han e inte bannlyst \n");
        }

        Set<String> vips = läsFilSomSet("C:\\Users\\theodor.freed\\Documents\\Programmering 2\\Lek11 Uppg2\\src\\vips.txt"); // Läser in alla vips

        Set<String> volontärer = läsFilSomSet("C:\\Users\\theodor.freed\\Documents\\Programmering 2\\Lek11 Uppg2\\src\\volontärer.txt"); // Läser in volontärer
    
        Set<String> superVolontärer = new HashSet<>(volontärer); // Sparar alla volontärer i en HashSet
        superVolontärer.retainAll(vips); // De är kvar om de finns på vip-listan

        System.out.println("Här är alla SuperVolontärer:");
        for (String namn : superVolontärer) {
            System.out.println(" - " + namn);
        }

        System.out.println();

        Set<String> allaVipOchVolontärer = new HashSet<>(vips); // Innehåller alla vips
        allaVipOchVolontärer.addAll(volontärer); // Lägger till volontärer och dubletter tas bort

        System.out.println("alla VIP och volontärer: ");
        for (String namn : allaVipOchVolontärer) {
            System.out.println(" - " + namn);
        }

        scanner.close();
    }

    public static String läsFil(String filnamn) {
        try {
            return Files.readString(Path.of(filnamn)); // Läser fil och returnerar text
        }
        catch (Exception e) {
            System.out.println("Äeh nu gick något fel fan");

            return ""; // För att se till så att programmet inte kraschar så skickas tillbaka en tom string
        }
    }

    public static Set<String> läsFilSomSet(String filnamn) {
        Set<String> resultat = new HashSet<>(); // Resultaten lagras här

        try { 

            List<String> rader = Files.readAllLines(Path.of(filnamn)); // Läser alla rader i filen till en lista

            for (String rad : rader) { 

                if (!rad.trim().isEmpty()) { 

                    resultat.add(rad.trim()); // Lägger in raden i setet (dubletter tas bort automatiskt)

                }
            }

        } catch (Exception e) { // Om något går fel

            System.out.println("Fel på fil " + filnamn + ": " + e.getMessage()); 

        }

        return resultat; 
    }
}
