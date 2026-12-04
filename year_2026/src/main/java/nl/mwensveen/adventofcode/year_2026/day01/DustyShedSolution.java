package nl.mwensveen.adventofcode.year_2026.day01;

import java.util.List;
import nl.mwensveen.adventofcode.year_2026.AbstractTimedSolution;
import nl.mwensveen.adventofcode.year_2026.FileReadHelper;

public class DustyShedSolution extends AbstractTimedSolution {

    private ContainerCounter containerCounter;
    private List<Integer> input;

    @Override
    protected void init() {
        containerCounter = new ContainerCounter();
        input = FileReadHelper.readLinesAsIntegers("day_01.txt");
    }

    @Override
    protected void part1() {
        Integer result = containerCounter.findContraptionsGizmosApparatuses(input);
        System.out.println("You get this result, if you multiply together the three IDs which appear most often: " + result);
    }

    @Override
    protected void part2() {
        Integer result = containerCounter.findThingamabobsThingamajigsScrews(input);
        System.out.println("You get this result, if you multiply together the three IDs which appear least often: " + result);
    }

    public static void main(String[] args) {
        new DustyShedSolution().run();

    }

}
