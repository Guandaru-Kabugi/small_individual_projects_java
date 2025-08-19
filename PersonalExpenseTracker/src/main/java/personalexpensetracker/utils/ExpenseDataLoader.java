package personalexpensetracker.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import org.springframework.stereotype.Component;
import personalexpensetracker.model.Expense;

import java.io.InputStream;
import java.util.List;


@Component
public class ExpenseDataLoader {
    @Getter
    private static List<Expense> expenses;

    //loads after configuration
    @PostConstruct
    public void init(){
        //we read the serialized json items
        ObjectMapper mapper = new ObjectMapper();
        try{
            //try accessing the json file
            InputStream is = getClass().getResourceAsStream("/expenses.json");
            expenses = mapper.readValue(is, new TypeReference<>() {
            });
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

}
