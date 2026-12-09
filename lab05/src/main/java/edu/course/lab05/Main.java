package edu.course.lab05;

import java.nio.file.Path;

// Демонстрационная точка входа: загружает файл и показывает результат.
public final class Main {
    private Main() { }

    public static void main(String[] args) {
        Path input = args.length > 0 ? Path.of(args[0]) : Path.of("lab05", "samples.txt");
        LoadResult result = new SampleFileLoader().load(input);

        System.out.println("Loaded samples: " + result.getSamples().size());
        for (DataSample sample : result.getSamples()) {
            System.out.println(sample);
        }
        System.out.println("Validation errors: " + result.getErrors().size());
        for (ValidationError error : result.getErrors()) {
            System.out.println(error);
        }
    }
}
