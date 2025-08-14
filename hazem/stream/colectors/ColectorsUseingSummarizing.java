package hazem.stream.colectors;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

public class ColectorsUseingSummarizing {
    public static void main(String[] args) {
        List<Integer>numbers= Arrays.asList(10,20,30,40,50);
        IntSummaryStatistics stats=numbers.stream()
                .collect(Collectors.summarizingInt(num->num));
        System.out.println(stats.getCount());
        System.out.println(stats.getSum());
        System.out.println(stats.getMax());
        System.out.println(stats.getMin());
        System.out.println(stats.getAverage());
    }
}
