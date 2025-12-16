package model;

import java.io.*;

public abstract class CsvReader {

    protected String fileName;

    public CsvReader(String fileName) {
        this.fileName = fileName;
    }

    public void readFile() throws Exception {
        BufferedReader br = new BufferedReader(new FileReader(fileName));
        String line;
        while ((line = br.readLine()) != null) {
            parseLine(line);
        }
        br.close();
    }

    protected abstract void parseLine(String line) throws Exception;
}

