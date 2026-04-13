package edu.norcocollege.cis18b.week6.mini07;

public class InfoUIFactory implements UIFactory<InfoButton, InfoDialog> {
    // Returns new object for each Info piece
    public InfoButton createButton() {
        return new InfoButton();
    }

    public InfoDialog createDialog() {
        return new InfoDialog();
    }
}
