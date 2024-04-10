package no.uib.inf101.Arkanoid.model;

import java.util.ArrayList;
import java.util.List;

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
