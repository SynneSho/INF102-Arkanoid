package no.uib.inf101.Arkanoid.model;

import java.util.ArrayList;
import java.util.List;


//Vurdere om en PLayer kan ha flere properties samtidig, kanskje lettest med en om gangen? 
//I så fall, definer properties her... men trenger kanskje ikke en liste?
//bruke case..?

public class Property {

    char sign;
    List<Character> listOfProps;

    public Property(){
        this.sign = '-';
        this.listOfProps = new ArrayList<>();
    }

    public char getProperty() {
        return this.sign;
    }

    public void addProperty(char newProp) {
        listOfProps.add(newProp);
    }

    public void removeProperty(char removeProp) {
        listOfProps.remove(removeProp);
    }


    

}
