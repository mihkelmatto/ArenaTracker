import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import logic.ChampionService;
import models.Champion;
import utils.exceptions.ArenaException;

public class ArenaTrackerCLI{
    private ChampionService championService;

    public ArenaTrackerCLI(){
        this.championService = new ChampionService();
    }

    public static void main(String[] args) {
        ArenaTrackerCLI tracker = new ArenaTrackerCLI();
        tracker.run();
    }

    public void run(){
        try(
            Scanner sc = new Scanner(System.in);
        ){
            showHelp();
            
            while(true){
                String line = sc.nextLine().strip().toLowerCase();

                if(line.isBlank()){
                    System.out.println("Enter a command");
                    continue;
                }
                
                String[] input = line.split(" ");

                for(int i = 0; i < input.length; i++){
                    input[i] = input[i].replace(",", " ");
                }

                System.out.println();
                try{
                    processCmd(input);
                }
                catch(ArenaException e){
                    System.out.println(e.getMessage());
                }
            }

        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    private void processCmd(String ... input) throws ArenaException{
        switch (input[0]) {
            case "h" -> showHelp();
            case "q" -> quit();

            case "set" -> set(input);
            case "nick" -> nick(input);
            case "show" -> show(input);
            
            default -> System.out.println("Invalid command");
        }
    }

    private void showHelp(){
        System.out.println("""
        -----
        Enter a command (use comma "," as space within keywords):

        h                               show this message
        q                               save and exit the program
        
        set {championname} {lvl}        set a champion's level

        nick {championname} {nick}      set a champion's nickname (one per champion, can be used as a name for any command)
        nick {championname} clear       clear a champion's nickname
        
        show {championname} {c2} ...    show champion info (supports multiple name args)
        show all                        show all champions
        show fame {lvl}                 show champions with the specified level (0-3)
 
        -----
        """);
    }

    private void quit(){
        System.exit(0);
    }

    private void set(String ... input) throws ArenaException{
        try{
            if(input.length != 3) throw new ArenaException("Invalid command");

            String name = input[1];
            int lvl = Integer.valueOf(input[2]);

            championService.setFame(name, lvl);
        }
        catch(NumberFormatException e){
            System.out.println("fame must be a number");
        }

    }

    private void nick(String ... input) throws ArenaException{
        if(input.length != 3){
            throw new ArenaException("Invalid command");
        }

        String name = input[1];

        if(input[2].equals("clear")){
            String actualName = this.championService.clearNickname(name);
            System.out.printf("%s's nickname cleared", actualName);
            return;
        }

        String nickname = input[2];

        String actualName = this.championService.setNickname(name, nickname);
        System.out.printf("%s's nickname set to %s\n", actualName, nickname);      
    }

    private void show(String ... input) throws ArenaException{
        if(input.length < 2){
            throw new ArenaException("Invalid command");
        }

        if(input[1].equals("all")){
            print(this.championService.getChampions());
            return;
        }

        if(input[1].equals("fame")){
            if(input.length < 3){
                throw new ArenaException("Invalid command");
            }
            try{
                int lvl = Integer.valueOf(input[2]);
                print(this.championService.findChampions(lvl));
                return;
            }
            catch(NumberFormatException e){
                throw new ArenaException("Fame must be a number");
            }
        }

        List<Champion> champions = this.championService.findChampions(Arrays.copyOfRange(input, 1, input.length));
        print(champions);
    }

    private void print(List<Champion> champions){
        int[] levelcount = new int[4];
        int total = 0;
        
        StringBuilder sb = new StringBuilder();
        
        sb.append("-----\n");
        sb.append("Champion stats:\n\n");
        
        for(Champion c : champions){
            sb.append(c.toString() + "\n");
            levelcount[c.getFame()]++;
            total++;
        }

        if(champions.size() == 0){
            sb.append("No matches\n");
        }

        sb.append(String.format("""

            levels:        0|   1|   2|   3|total
                        %4s|%4s|%4s|%4s|%5s
            -----

            """, levelcount[0], levelcount[1], levelcount[2], levelcount[3], total));

        System.out.println(sb.toString());
    }
}