package Unit1;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Objects;

public class PugSaver {

	// Moves every dog whose breed is "Pug" in the list to the back of the list
	public static void rescuePugs(ArrayList<Dog> list) {
		ArrayList<Dog> Pug = new ArrayList<Dog>();
		ArrayList<Dog> Other = new ArrayList<Dog>();
		for (int i = 0; i < list.size(); i++) {
			if (list.get(i).getBreed().equals("Pug")) {
				Pug.add(list.get(i));
			} else {
				Other.add(list.get(i));
			}
		}		
		list.clear();
		for (int i = 0; i < Other.size(); i++) {
			list.add(Other.get(i));
		}
		for (int j = 0; j < Pug.size(); j++) {
			list.add(Pug.get(j));
		}
	}

}

