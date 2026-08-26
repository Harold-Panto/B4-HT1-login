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
        int dontCount = 0;
        int arrowCount=0;
        //Validar la existencia de puntos consecutivos
        for (int index=0;index<email.length();index++){
            if(email.charAt(index)== '.')
                dontCount++;
            if(dontCount>1)
               return  false;
        }
        //valida la existencia de solo un unico arroba '@'
        for (int index=0;index<email.length();index++){
            if(email.charAt(index)== '@')
                arrowCount++;  
        }
         if( arrowCount !=1)
                return  false;
        return true;
    }
    
    
    
    
}