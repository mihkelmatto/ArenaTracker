import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import models.Champion;
import store.ChampionStore;
import store.LocalChampionStore;
import utils.exceptions.ArenaException;

public class ArenaTrackerCLI{
    private final ChampionStore championStore;

    public ArenaTrackerCLI(){
        this.championStore = new LocalChampionStore();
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

            case "refresh" -> championStore.refreshFame();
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
        
        refresh                         refresh fame data
        
        show {championname} {c2} ...    show champion info (supports multiple name args)
        show all                        show all champions
        show fame {lvl}                 show champions with the specified level (0-3)
 
        -----
        """);
    }

    private void quit(){
        System.exit(0);
    }

    private void show(String ... input) throws ArenaException{
        if(input.length < 2){
            throw new ArenaException("Invalid command");
        }

        if(input[1].equals("all")){
            print(championStore.getChampions());
            return;
        }

        if(input[1].equals("fame")){
            if(input.length < 3){
                throw new ArenaException("Invalid command");
            }
            try{
                int fame = Integer.valueOf(input[2]);
                if(fame < 0 || fame > 3){
                    throw new ArenaException("Fame must be between 0-3");
                }
                print(championStore.findChampions(fame));
                return;
            }
            catch(NumberFormatException e){
                throw new ArenaException("Fame must be a number");
            }
        }

        List<Champion> champions = championStore.findChampions(Arrays.copyOfRange(input, 1, input.length));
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