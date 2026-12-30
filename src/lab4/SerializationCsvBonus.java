package lab4;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class SerializationCsvBonus {
    static class Member implements Serializable {
        String name, role;
        Member(String name, String role) { this.name = name; this.role = role; }
        String toCsv() { return name + "," + role; }
    }

    public static void main(String[] args) throws Exception {
        List<Member> team = List.of(
            new Member("Sinath Naihouy", "PO/BA"),
            new Member("Mony Viseth Setha", "Scrum/DevOps"),
            new Member("Sov Kenkimseng", "Dev/Tester")
        );

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("person.ser"))) {
            out.writeObject(team);
        }

        List<Member> restored;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("person.ser"))) {
            restored = (List<Member>) in.readObject();
        }

        Files.write(Path.of("team.csv"), restored.stream().map(Member::toCsv).toList());
        System.out.println("Saved person.ser & team.csv (" + restored.size() + " members)");
    }
}
