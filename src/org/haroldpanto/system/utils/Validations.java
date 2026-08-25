package org.haroldpanto.system.utils;

public class Validations {
 
    public Validations() {
 
    }
 
    public boolean equalsText(String textOriginal, String textCompare) {
        return textOriginal.equals(textCompare);
    }
 
    public boolean emptyText(String text) {
        boolean isEmpty = false;
 
        if (text.isEmpty() || text.isBlank()) {
            isEmpty = true;
        }
        return isEmpty;
    }
 
    public boolean validateLengthText(String text, int lengthMax) {
        return text.length() <= lengthMax;
    }
    public boolean validateEmail(String email){
        return true;
    }
}