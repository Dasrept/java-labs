package edu.course.lab06;

import java.util.ArrayList;
import java.util.List;

// Демонстрирует основные возможности Box, Stack, аналитики и Repository.
public final class Main {
    private Main() { }

    public static void main(String[] args) {
        Box<String> note = new Box<>("typed value");
        System.out.println("Box: " + note.get());

        Stack<String> stack = new Stack<>();
        stack.push("first");
        stack.push("last");
        System.out.println("Stack top: " + stack.peek());
        System.out.println("Stack pop: " + stack.pop());

        List<DataSample> samples = new ArrayList<>(List.of(
                new DataSample("S-101", "cat", "camera-1", 128, SampleStatus.READY),
                new DataSample("S-102", "dog", "camera-1", 64, SampleStatus.NEW),
                new DataSample("S-103", "bird", "camera-2", 64, SampleStatus.READY)
        ));
        SampleAnalytics analytics = new SampleAnalytics();
        System.out.println("Counts: " + analytics.countByStatus(samples));
        System.out.println("Sources: " + analytics.uniqueSources(samples));
        System.out.println("Sorted samples: " + analytics.sortedByFeatureCountAndId(samples));

        Repository<String, DataSample> repository = new Repository<>();
        for (DataSample sample : samples) {
            repository.save(sample.getId(), sample);
        }
        System.out.println("Repository size: " + repository.size());
    }
}
