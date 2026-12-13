package core;

import java.io.IOException;
import java.io.FileInputStream;//In loadProgress, to open the save file for reading
import java.io.FileOutputStream; //to open the save file for writing
import java.io.InputStream;//The general type for something can be read from
import java.io.OutputStream;//The general type for something can be written to. FileOutputStream is one kind of it.
import java.util.Properties;//A simple list of name = value pairs that can be stored in a file

public class SaveProgress {

    private String filePath;

    private  int rating;
    private  int weaponLevel;
    private  double balance;
    private  String unlockedBlueprints;
    private  String bestCatch;

    public SaveProgress(String filePath) {

        this.filePath = filePath;
    }
    //writes the progress to the file. Returns false if the file could not be written

    public boolean saveProgress(int rating, int weaponLevel, double balance,
                                String unlockedBlueprints, String bestCatch) {
        Properties data = new Properties();
        data.setProperty("rating", String.valueOf(rating));
        data.setProperty("weaponLevel", String.valueOf(weaponLevel));
        data.setProperty("balance", String.valueOf(balance));
        data.setProperty("blueprints", unlockedBlueprints);
        data.setProperty("bestCatch", bestCatch);

        try (OutputStream out = new FileOutputStream(filePath)) {
            data.store(out, "Dave the Diver save file");
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public boolean loadProgress ()
    {
        Properties data = new Properties();
        try (InputStream in = new FileInputStream(filePath)) {
            data.load(in);
            this.rating = Integer.parseInt(data.getProperty("rating", "0"));
            this.weaponLevel = Integer.parseInt(data.getProperty("weaponLevel", "1"));
            this.balance = Double.parseDouble(data.getProperty("balance", "0.0"));
            this.unlockedBlueprints = data.getProperty("blueprints", "");
            this.bestCatch = data.getProperty("bestCatch", "");
            return true;
        } catch (IOException | NumberFormatException e) {
            return false;
        }
    }

        public int getRating() {
            return rating;
        }

        public int getWeaponLevel() {
            return weaponLevel;
        }

        public double getBalance() {
            return balance;
        }

        public String getUnlockedBlueprints() {
            return unlockedBlueprints;
        }

        public String getBestCatch() {
            return bestCatch;
        }
    }





