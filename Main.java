import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== WELCOME TO THE DUNGEON CRAWLER ===");
        System.out.print("Enter your hero's name: ");
        String playerName = scanner.nextLine();
        
        int playerHP = 100;
        int playerAttackPower = 25;
        int numPotions = 3;
        int potionHealAmount = 30;
        
        String[] enemies = { "Skeleton Warrior", "Goblin Thief", "Feral Shadow Wolf", "Slime Lord" };
        
        boolean running = true;
        
        GAME_LOOP:
        while (running) {
            System.out.println("\n-------------------------------------------");
            String enemy = enemies[(int) (Math.random() * enemies.length)];
            int enemyHP = (int) (Math.random() * 50) + 30;
            System.out.println("\t*** A wild " + enemy + " has appeared! ***\n");
            
            while (enemyHP > 0) {
                System.out.println("\tYour HP: " + playerHP + " | Potions Left: " + numPotions);
                System.out.println("\t" + enemy + "'s HP: " + enemyHP);
                System.out.println("\n\tWhat would you like to do?");
                System.out.println("\t1. Attack");
                System.out.println("\t2. Drink Potion");
                System.out.println("\t3. Run Away!");
                System.out.print("\tYour choice: ");
                
                String input = scanner.nextLine();
                
                if (input.equals("1")) {
                    int damageDealt = (int) (Math.random() * playerAttackPower) + 5;
                    int damageTaken = (int) (Math.random() * 15) + 5;
                    
                    enemyHP -= damageDealt;
                    playerHP -= damageTaken;
                    
                    System.out.println("\n\t> You strike the " + enemy + " for " + damageDealt + " damage!");
                    System.out.println("\t> The " + enemy + " counter-attacks, dealing " + damageTaken + " damage to you!");
                    
                    if (playerHP <= 0) {
                        System.out.println("\n\t>>> You took too much damage... You have perished in the dungeon. <<<");
                        break GAME_LOOP;
                    }
                    
                } else if (input.equals("2")) {
                    if (numPotions > 0) {
                        playerHP += potionHealAmount;
                        if (playerHP > 100) playerHP = 100;
                        numPotions--;
                        System.out.println("\n\t> You chug a health potion! Healed for " + potionHealAmount + " HP.");
                        System.out.println("\t> Current HP: " + playerHP + " | Potions left: " + numPotions);
                    } else {
                        System.out.println("\n\t> Out of potions! You have none left!");
                    }
                    
                } else if (input.equals("3")) {
                    System.out.println("\n\t> You successfully escape from the " + enemy + "!");
                    continue GAME_LOOP;
                    
                } else {
                    System.out.println("\n\tInvalid selection. Choose carefully!");
                }
            }
            
             if (playerHP > 0) {
                System.out.println("-------------------------------------------");
                System.out.println("✔ The " + enemy + " was defeated!");
                System.out.println("What would you like to do now?");
                System.out.println("1. Continue deeper into the dungeon");
                System.out.println("2. Exit the dungeon victoriously");
                System.out.print("Your choice: ");
                
                String choice = scanner.nextLine();
                while (!choice.equals("1") && !choice.equals("2")) {
                    System.out.print("Invalid choice. Type 1 or 2: ");
                    choice = scanner.nextLine();
                }
                
                if (choice.equals("2")) {
                    System.out.println("\n🏆 You exit the dark dungeon safely with your treasures. Congratulations, " + playerName + "!");
                    running = false;
                }
            }
        }
        
        System.out.println("\n=== GAME OVER ===");
        scanner.close();
    }
}