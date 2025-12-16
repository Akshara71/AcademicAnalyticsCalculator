package model;

import java.util.*;

public class StudentCsvReader extends CsvReader {

    private Map<Integer, Student> studentMap;

    public StudentCsvReader(String fileName, Map<Integer, Student> studentMap) {
        super(fileName);
        this.studentMap = studentMap;
    }

    protected void parseLine(String line) {
        String[] data = line.split(",");
        int roll = Integer.parseInt(data[0]);
        String name = data[1];
        studentMap.put(roll, new Student(roll, name));
    }
}
