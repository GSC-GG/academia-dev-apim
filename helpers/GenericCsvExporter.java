package academiadev.helpers;

import java.lang.reflect.Field;
import academiadev.users.*;
import java.util.HashMap;

public class GenericCsvExporter {

    public String getCsv(Default d, Object obj) throws IllegalAccessException {

        Class classe = obj.getClass();
        Field[] fields = classe.getDeclaredFields();

        String csv = classe.getName();
        int i = 1;
        for (Field field : fields) {
            csv += "\t";
            csv += field.getName();
        }

        HashMap<Integer, Student> hm = d.getStudents();
        for (Student user : hm.values()) {
            csv += i++;
            for (Field field : fields) {
                csv += "\t";
                csv += field.get(user);
            }
        }
        return csv;
    }
}
