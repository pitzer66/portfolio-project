import components.sequence.Sequence;

public interface ValidatorKernel {
    void require(Condition c);

    void allow(Condition c);

    void changeLength(int len);

    void clearRequires();

    prepare(String input);

    boolean validate(Sequence<char> input);

    Sequence<Condition> getRequirements();

    public static enum Condition {
        UPPERCASE,
        LOWERCASE,
        NO_QUOTES,
        NO_SPACE,
        NO_SYMBOLS_HARD,
        NO_SYMBOLS_SOFT,
        NO_NUMBERS,
        NO_LETTERS,
        LENGTH_REQUIREMENT

        private Condition() {
        }
   }
}
