package hazem.lambda;

import java.util.function.Predicate;

public class lam {
    Predicate<String> hasLeftBrace=str->str.startsWith("{");
    Predicate<String> hasRightBrace=str->str.endsWith("}");
    Predicate<String> hasLeftAndRight=hasLeftBrace.and(hasRightBrace);
    boolean result =hasLeftAndRight.test("{key:value}");

}
