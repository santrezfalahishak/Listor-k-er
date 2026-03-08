public class EmailRanker implements Ranker<User> {

    @Override
    public int rank(User a, User b) {
        return a.getEmail().compareTo(b.getEmail());
    }

}
