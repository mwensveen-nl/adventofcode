package nl.mwensveen.adventofcode.year_2026.day01;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContainerCounterTest {

    String input = """
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
                    """;

    @Test
    public void findContraptionsGizmosApparatuses() {
        var ints = input.lines().map(Integer::valueOf).toList();
        var result = (new ContainerCounter()).findContraptionsGizmosApparatuses(ints);
        assertEquals(186276, result);
    }

    @Test
    public void findThingamabobsThingamajigsScrews() {
        var ints = input.lines().map(Integer::valueOf).toList();
        var result = (new ContainerCounter()).findThingamabobsThingamajigsScrews(ints);
        assertEquals(193050, result);
    }

}
