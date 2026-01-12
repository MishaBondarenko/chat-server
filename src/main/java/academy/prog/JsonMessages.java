package academy.prog;

import java.util.ArrayList;
import java.util.List;

public class JsonMessages {
    private final List<Message> list = new ArrayList<>();
    private int lastIndex = 0;

    public JsonMessages(List<Message> sourceList, int fromIndex, String login) {
        lastIndex = fromIndex;
        for (int i = fromIndex; i < sourceList.size(); i++) {
            if (sourceList.get(i).getTo() == null || sourceList.get(i).getTo().equals(login) || sourceList.get(i).getFrom().equals(login)) {
                list.add(sourceList.get(i));
            }
            lastIndex = i + 1;
        }
    }
}
