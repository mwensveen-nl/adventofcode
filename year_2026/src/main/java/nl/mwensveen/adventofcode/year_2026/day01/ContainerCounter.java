package nl.mwensveen.adventofcode.year_2026.day01;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ContainerCounter {

    public Integer findContraptionsGizmosApparatuses(List<Integer> input) {
        // contraptions, gizmos, and apparatuses
        LinkedHashMap<Integer, Long> cgaCounter = collect(count(input).sorted(Map.Entry.<Integer, Long>comparingByValue().reversed()).limit(3));
        for (Iterator<Entry<Integer, Long>> iterator = cgaCounter.entrySet().iterator(); iterator.hasNext();) {
            Entry<Integer, Long> entry = iterator.next();
            System.out.println("contraptions, gizmos, and apparatuses: " + entry.getKey() + ": " + entry.getValue());
        }
        return cgaCounter.entrySet().stream().map(Entry::getKey).reduce(1, (p, e) -> p * e);
    }

    public Integer findThingamabobsThingamajigsScrews(List<Integer> input) {
        // thingamabobs, thingamajigs, and screws
        LinkedHashMap<Integer, Long> ttsCounter = collect(count(input).sorted(Map.Entry.<Integer, Long>comparingByValue()).limit(3));
        for (Iterator<Entry<Integer, Long>> iterator = ttsCounter.entrySet().iterator(); iterator.hasNext();) {
            Entry<Integer, Long> entry = iterator.next();
            System.out.println("contraptions, gizmos, and apparatuses: " + entry.getKey() + ": " + entry.getValue());
        }
        return ttsCounter.entrySet().stream().map(Entry::getKey).reduce(1, (p, e) -> p * e);
    }

    private LinkedHashMap<Integer, Long> collect(Stream<Entry<Integer, Long>> stream) {
        return stream.collect(Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue,
                (e1, e2) -> e1,
                LinkedHashMap<Integer, Long>::new));
    }

    private Stream<Entry<Integer, Long>> count(List<Integer> input) {
        return input.stream()
                .collect(Collectors.groupingBy(n -> n, Collectors.counting()))
                .entrySet()
                .stream();
    }
}
