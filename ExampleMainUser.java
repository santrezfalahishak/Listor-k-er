public class ExampleMainUser {

        public static void main(String[] args) {

            User[] users = {
                    new User("Anna", "anna@mail.com"),
                    new User("Carl", "carl@mail.com"),
                    new User("Bob", "bob@mail.com")
            };

            Ranker<User> nameRanker = new NameRanker();
            Ranker<User> emailRanker = new EmailRanker();

            Sorter.sort(users, nameRanker);

            for(User u : users) {
                System.out.println(u);
            }

            System.out.println();

            Sorter.sort(users, emailRanker);

            for(User u : users) {
                System.out.println(u);
            }
        }
    }

