import com.expensesplitter.model.User;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EqualSplitStrategy implements SplitStrategy {

    @Override
    public Map<User, Double> split(double amount, List<User> participants) {
        Map<User, Double> result = new HashMap<>();
        double share = amount / participants.size();

        for (User user : participants) {
            result.put(user, share);
        }

        return result;
    }
}