public class NameRanker implements Ranker<User>{
    @Override
    public int rank(User a, User b) {
        return a.getName().compareTo(b.getName());
    }
}
