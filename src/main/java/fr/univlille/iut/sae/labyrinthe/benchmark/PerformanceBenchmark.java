package fr.univlille.iut.sae.labyrinthe.benchmark;

import fr.univlille.iut.sae.labyrinthe.model.Maze;
import fr.univlille.iut.sae.labyrinthe.model.Player;
import fr.univlille.iut.sae.labyrinthe.model.GenerationType;

/**
 * Classe pour mesurer les performances de génération des labyrinthes.
 * Permet de comparer les temps de génération selon la taille et le type.
 */
public class PerformanceBenchmark {

    private static final int MAX_ATTEMPTS = 1000; // Limite pour éviter les blocages infinis
    private static final long TIMEOUT_MS = 30000; // Timeout de 30 secondes par test

    public static void main(String[] args) {
        System.out.println("=== BENCHMARK DE PERFORMANCE DES LABYRINTHES ===\n");
        
        /*// Test 1 : Labyrinthes aléatoires
        benchmarkRandomMazes();
        
        System.out.println("\n" + "=".repeat(70) + "\n");*/
        
        // Test 2 : Labyrinthes parfaits
        benchmarkPerfectMazes();
        
        System.out.println("\n" + "=".repeat(70) + "\n");
        
        // Test 3 : Comparaison détaillée
        compareWithBooleanArrays();
    }

    /**
     * Mesure les performances pour les labyrinthes aléatoires
     */
    public static void benchmarkRandomMazes() {
        System.out.println("LABYRINTHES ALÉATOIRES - Temps de génération (ms)\n");
        System.out.println("Format : (n, n×2) avec différents pourcentages de murs");
        System.out.println("-".repeat(70));
        System.out.printf("%-10s | %-15s | %-15s | %-15s%n", 
                         "Taille (n)", "20% murs", "30% murs", "50% murs");
        System.out.println("-".repeat(70));

        int[] sizes = {10, 20, 30, 50, 75, 100, 150, 200};
        int[] percentages = {20, 30, 50};
        int iterations = 5; // Nombre de tests par configuration

        for (int n : sizes) {
            int width = n;
            int height = n * 2;
            
            System.out.printf("%-10s | ", n + " (" + width + "×" + height + ")");

            for (int percent : percentages) {
                long totalTime = 0;
                boolean timeout = false;
                int successfulRuns = 0;
                
                for (int i = 0; i < iterations; i++) {
                    Player player = new Player("Test");
                    
                    long startTime = System.nanoTime();
                    long testStart = System.currentTimeMillis();
                    
                    try {
                        // Génération avec timeout
                        Maze maze = generateWithTimeout(percent, width, height, player, 
                                                       GenerationType.RANDOM, testStart);
                        
                        if (maze != null) {
                            long endTime = System.nanoTime();
                            totalTime += (endTime - startTime);
                            successfulRuns++;
                        } else {
                            timeout = true;
                            break;
                        }
                    } catch (Exception e) {
                        System.err.println("Erreur: " + e.getMessage());
                        timeout = true;
                        break;
                    }
                }
                
                if (timeout || successfulRuns == 0) {
                    System.out.printf("%-15s | ", "TIMEOUT");
                } else {
                    double avgTime = totalTime / (successfulRuns * 1_000_000.0);
                    System.out.printf("%-15.2f | ", avgTime);
                }
            }
            System.out.println();
        }
        
        System.out.println("-".repeat(70));
        System.out.println("Note : Moyenne sur " + iterations + " exécutions par configuration");
        System.out.println("       'TIMEOUT' = génération dépassant 30 secondes");
    }

    /**
     * Génère un labyrinthe avec timeout pour éviter les blocages infinis
     */
    private static Maze generateWithTimeout(int percent, int width, int height, 
                                           Player player, GenerationType type, 
                                           long startTime) {
        int attempts = 0;
        Maze maze = null;
        
        while (attempts < MAX_ATTEMPTS) {
            // Vérifier le timeout
            if (System.currentTimeMillis() - startTime > TIMEOUT_MS) {
                return null; // Timeout atteint
            }
            
            attempts++;
            maze = new Maze(percent, width, height, player, type);
            
            if (type == GenerationType.RANDOM) {
                if (Maze.estPossible(maze)) {
                    break;
                }
            } else {
                break; // Les labyrinthes parfaits sont toujours valides
            }
        }
        
        return maze;
    }

    /**
     * Mesure les performances pour les labyrinthes parfaits
     */
    public static void benchmarkPerfectMazes() {
        System.out.println("LABYRINTHES PARFAITS - Temps de génération (ms)\n");
        System.out.println("Format : (n, n×2) avec algorithme Path Merging");
        System.out.println("-".repeat(90));
        System.out.printf("%-10s | %-15s | %-15s | %-15s | %-15s%n", 
                         "Taille (n)", "20% murs", "30% murs", "50% murs", "Nb essais aléa");
        System.out.println("-".repeat(90));

        int[] sizes = {10, 20, 30, 50, 75, 100, 150, 200};
        int[] percentages = {20, 30, 50};
        int iterations = 5;

        for (int n : sizes) {
            int width = n;
            int height = n * 2;
            
            System.out.printf("%-10s | ", n + " (" + width + "×" + height + ")");

            // Test avec labyrinthes parfaits
            for (int percent : percentages) {
                long totalTime = 0;
                
                for (int i = 0; i < iterations; i++) {
                    Player player = new Player("Test");
                    
                    long startTime = System.nanoTime();
                    Maze maze = new Maze(percent, width, height, player, GenerationType.PATH_MERGING);
                    long endTime = System.nanoTime();
                    
                    totalTime += (endTime - startTime);
                }
                
                double avgTime = totalTime / (iterations * 1_000_000.0);
                System.out.printf("%-15.2f | ", avgTime);
            }
            
            // Comparaison : nombre moyen d'essais pour génération aléatoire
            System.out.printf("%-15s", estimateRandomAttempts(width, height, 30));
            System.out.println();
        }
        
        System.out.println("-".repeat(90));
        System.out.println("Note : Moyenne sur " + iterations + " exécutions par configuration");
        System.out.println("       'Nb essais aléa' = estimation du nombre de régénérations nécessaires");
    }

    /**
     * Estime le nombre moyen d'essais nécessaires pour générer un labyrinthe aléatoire valide
     */
    private static String estimateRandomAttempts(int width, int height, int percent) {
        int totalAttempts = 0;
        int maxTests = 10;
        int successfulTests = 0;
        
        for (int i = 0; i < maxTests; i++) {
            Player player = new Player("Test");
            int count = 0;
            boolean found = false;
            long startTime = System.currentTimeMillis();
            
            while (!found && count < MAX_ATTEMPTS) {
                // Timeout de sécurité
                if (System.currentTimeMillis() - startTime > 5000) {
                    break;
                }
                
                count++;
                Maze maze = new Maze(percent, width, height, player, GenerationType.RANDOM);
                if (Maze.estPossible(maze)) {
                    found = true;
                }
            }
            
            if (found) {
                totalAttempts += count;
                successfulTests++;
            }
        }
        
        if (successfulTests == 0) {
            return ">1000 essais";
        }
        
        return String.format("~%d essais", totalAttempts / successfulTests);
    }

    /**
     * Version détaillée avec analyse de complexité
     */
    public static void detailedAnalysis() {
        System.out.println("\n=== ANALYSE DÉTAILLÉE DE COMPLEXITÉ ===\n");
        
        System.out.println("CROISSANCE DU TEMPS EN FONCTION DE LA TAILLE");
        System.out.println("-".repeat(50));
        System.out.printf("%-15s | %-15s | %-15s%n", "Taille", "Aléatoire", "Parfait");
        System.out.println("-".repeat(50));

        int[] testSizes = {25, 50, 100, 200};
        
        for (int n : testSizes) {
            Player p1 = new Player("Test");
            Player p2 = new Player("Test");
            
            // Mesure aléatoire avec timeout
            long startRandom = System.nanoTime();
            long testStart = System.currentTimeMillis();
            Maze mazeRandom = generateWithTimeout(30, n, n * 2, p1, GenerationType.RANDOM, testStart);
            long timeRandom = System.nanoTime() - startRandom;
            
            // Mesure parfait
            long startPerfect = System.nanoTime();
            new Maze(30, n, n * 2, p2, GenerationType.PATH_MERGING);
            long timePerfect = System.nanoTime() - startPerfect;
            
            String randomTime = (mazeRandom == null) ? "TIMEOUT" : 
                               String.format("%.2f", timeRandom / 1_000_000.0);
            
            System.out.printf("%-15s | %-15s | %-15.2f%n", 
                             n + "×" + (n*2),
                             randomTime,
                             timePerfect / 1_000_000.0);
        }
        
        System.out.println("-".repeat(50));
    }

    /**
     * Compare avec la structure à deux tableaux de booléens (TP2)
     */
    public static void compareWithBooleanArrays() {
        System.out.println("\n=== COMPARAISON : Cellule[][] vs boolean[][] ===\n");
        System.out.println("Structure actuelle : Cellule[][] (objet avec type et ID)");
        System.out.println("Structure TP2     : boolean[] vertical + boolean[] horizontal");
        System.out.println();
        
        System.out.println("Analyse théorique :");
        System.out.println("-".repeat(70));
        System.out.println("Cellule[][] :");
        System.out.println("  • Mémoire : n×m objets Cellule (~32-64 bytes chacun)");
        System.out.println("  • Accès   : O(1) direct");
        System.out.println("  • Avantages : Flexible, extensible, orienté objet");
        System.out.println();
        System.out.println("boolean[][] (TP2) :");
        System.out.println("  • Mémoire : 2 tableaux de booléens (~1 byte chacun)");
        System.out.println("  • Accès   : O(1) mais nécessite deux tableaux séparés");
        System.out.println("  • Avantages : Très compact en mémoire");
        System.out.println("-".repeat(70));
        
        // Test pratique
        int n = 100;
        System.out.println("\nTest pratique sur labyrinthe " + n + "×" + (n*2) + " :");
        
        Player player = new Player("Test");
        long start = System.nanoTime();
        Maze maze = new Maze(30, n, n*2, player, GenerationType.PATH_MERGING);
        long time = System.nanoTime() - start;
        
        System.out.printf("Temps avec Cellule[][] : %.2f ms%n", time / 1_000_000.0);
        System.out.println("\nConclusion : La structure Cellule[][] est plus lente et");
        System.out.println("consomme plus de mémoire, mais offre une meilleure maintenabilité");
        System.out.println("et extensibilité pour un jeu complexe avec items/obstacles.");
        
        // Estimation mémoire
        System.out.println("\nEstimation mémoire pour " + n + "×" + (n*2) + " :");
        int cells = n * n * 2;
        int celluleMemory = cells * 48; // ~48 bytes par objet Cellule
        int booleanMemory = cells * 2;  // 2 bytes pour structure TP2
        System.out.printf("  Cellule[][] : ~%d KB%n", celluleMemory / 1024);
        System.out.printf("  boolean[][] : ~%d KB%n", booleanMemory / 1024);
        System.out.printf("  Ratio       : ×%.1f%n", (double)celluleMemory / booleanMemory);
    }
}