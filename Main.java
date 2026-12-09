//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

Book book=new Book("Java",100,"James");
Movie movie=new Movie("A Haunting in Venice",90,"Agatha Christie");
Book book2=new Book("Spring boot",150,"Phil Webb");
Movie movie2=new Movie("Harry Potter",100,"J. K. Rowling");

System.out.println("\nInformation of Book1------------------------------------------\n");
System.out.println("Name: "+book.getName()+
        "\nPrise= "+book.getPrise()+
        "\nAuthor: "+book.getAuthor()+
        "\nDiscount= "+book.getDiscount());

    System.out.println("\nInformation of Movie1--------------------------------------\n");
    System.out.println("Name: "+movie.getName()+
            "\nPrise= "+movie.getPrise()+
            "\nDirector: "+movie.getDirector()+
            "\nDiscount= "+movie.getDiscount());

    System.out.println("\nInformation of Book2----------------------------------------\n");
    System.out.println("Name: "+book2.getName()+
            "\nPrise= "+book2.getPrise()+
            "\nAuthor: "+book2.getAuthor()+
            "\nDiscount= "+book2.getDiscount());

    System.out.println("\nInformation of Movie2--------------------------------------\n");
    System.out.println("Name: "+movie2.getName()+
            "\nPrise= "+movie2.getPrise()+
            "\nDirector: "+movie2.getDirector()+
            "\nDiscount= "+movie2.getDiscount());

}
