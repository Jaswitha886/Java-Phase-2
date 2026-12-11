public class Test {
	public static void main(String[] args) {
		int[] ids = { 102, 204, 320, 450, 675 };
		for (int id : ids) {
			if (id == 675) {
				System.out.println("student found");
			}
		}
	}
}


//Using hashSet
import java.util.*;
import java.util.Set;
public class Test {
    public static void main(String[] args) {
        Set<Integer> set= new HashSet<>();
        Arrays.asList(101,204,320,450,875);
        System.out.println(set.contains(875));
    }
}
