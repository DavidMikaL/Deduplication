package app.main;

import app.io.CSVReader;
import app.io.SampleDupPrint;
import app.model.Dup;
import app.model.StorageDevice;

import java.io.File;
import java.util.ArrayList;

public class Main {
    static final String CURRENT_DIR = System.getProperty("user.dir");
    static final String FILE_1 = CURRENT_DIR + "/data/Z2.csv";
    static final String FILE_2 = CURRENT_DIR + "/data/ZY2.csv";
    static final String OUT_1 = CURRENT_DIR + "/dataSample/Z2.csv";
    static final String OUT_2 = CURRENT_DIR + "/dataSample/ZY2.csv";

    public static void main(String[] args) {
        System.out.println("Hello and welcome!");


        CSVReader fr = new CSVReader(new File(OUT_1).getAbsolutePath());
        CSVReader dr = new CSVReader(CURRENT_DIR + "/data/partitions_dup.csv");

        ArrayList<StorageDevice> storageDevices = fr.read(StorageDevice.class);
        ArrayList<Dup> duplicates = dr.read(Dup.class);


        SampleDupPrint.showSamples(50, 5000, FILE_1, FILE_2, StorageDevice.class);
    }
}