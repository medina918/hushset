import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        //
        Set<Integer> A = new HashSet<>();
        Set<Integer> B = new HashSet<>();
        Set<Integer> C = new HashSet<>();

        //
        for (int i = 1; i <= 6; i++) A.add(i);      // A = {1, 2, 3, 4, 5, 6}
        for (int i = 4; i <= 9; i++) B.add(i);      // B = {4, 5, 6, 7, 8, 9}
        for (int i = 5; i <= 10; i++) C.add(i);     // C = {5, 6, 7, 8, 9, 10}

        System.out.println("Множество A: " + A);
        System.out.println("Множество B: " + B);
        System.out.println("Множество C: " + C);

        //

        //
        Set<Integer> unionAC = new HashSet<>(A);
        unionAC.addAll(C);

        //
        Set<Integer> intersectionBC = new HashSet<>(B);
        intersectionBC.retainAll(C);

        //
        Set<Integer> result = new HashSet<>(unionAC);
        result.removeAll(intersectionBC);

        //
        System.out.println("\nРезультат компьютерной реализации (A ∪ C) \\ (B ∩ C):");
        System.out.println(result);
    }
}