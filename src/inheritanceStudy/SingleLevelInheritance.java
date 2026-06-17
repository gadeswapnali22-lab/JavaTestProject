package inheritanceStudy;

public class SingleLevelInheritance {
    public static void main(String[] args){
Mother mother = new Mother();
mother.nature();// calling super class method
        Mother.height(); // calling super class method
        System.out.println("===============================");
         Son son = new Son();
         son.weight(); // calling sub class method
         son.hobbies();// calling sub class method
        System.out.println("===============================");
        son.nature();
        Son.hobbies(); // calling super class methd usingsub cass objet
        Son.height();
        System.out.println(son.bloodgroup);
        System.out.println(son.colour);














    }
}
