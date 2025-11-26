import families.Family;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Family nkontonmireFamily = new Family(
                "Nkontonmire", "Mr. Nkont",
                "Mrs. Nkont", "Nkont",
                "Nkont", "Nkont");

        System.out.println("Family Name: " + nkontonmireFamily.getName());
        System.out.println("Father's Name: " + nkontonmireFamily.getFather());
        System.out.println("Mother's Name: " + nkontonmireFamily.getMother());
        System.out.println("Son's Name: " + nkontonmireFamily.getSon());
        System.out.println("Daughter's Name: " + nkontonmireFamily.getDaughter());
        System.out.println("Grandmother's Name: " + nkontonmireFamily.getGrandmother());

    }
}