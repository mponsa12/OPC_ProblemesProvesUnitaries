package Problema1_Dictionary;

import Problema1_Dictionary.exceptions.AlreadyDefinedException;
import Problema1_Dictionary.exceptions.NotDefinedException;

import java.util.List;

public interface Dictionary {
    void defineWord(String word, String definition) throws AlreadyDefinedException;
    List<String> getDefinitions(String word) throws NotDefinedException;
}
