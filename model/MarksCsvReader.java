package model;

import java.util.*;

public class MarksCsvReader extends CsvReader {

    private Map<Integer, Student> studentMap;

    public MarksCsvReader(String fileName, Map<Integer, Student> studentMap) {
        super(fileName);
        this.studentMap = studentMap;
    }

    protected void parseLine(String line) throws Exception {
        String[] data = line.split(",");
        int roll = Integer.parseInt(data[0]);
        Student s = studentMap.get(roll);

        for (int i = 1; i < data.length; i++) {
            s.addMark(Integer.parseInt(data[i]));
        }
        s.calculatePerformance();
    }
}

