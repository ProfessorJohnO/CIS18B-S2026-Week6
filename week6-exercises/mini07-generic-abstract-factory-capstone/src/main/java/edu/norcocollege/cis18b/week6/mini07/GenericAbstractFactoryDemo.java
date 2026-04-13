package edu.norcocollege.cis18b.week6.mini07;

public class GenericAbstractFactoryDemo {

    public static void main(String[] args) {
        String campusLine = ScreenRenderer.render(new CampusUIFactory());
        String mobileLine = ScreenRenderer.render(new MobileUIFactory());
        // new family derived from interface Button
        String InfoLine = ScreenRenderer.render(new InfoUIFactory());

        System.out.println("Campus UI: " + campusLine);
        System.out.println("Mobile UI: " + mobileLine);
        // Assembles Info button
        System.out.println("Info UI: "+ InfoLine);
    }
}
