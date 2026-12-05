package Problema1_Dictionary;

import Problema1_Dictionary.exceptions.AlreadyDefinedException;
import Problema1_Dictionary.exceptions.NotDefinedException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DictionaryImpl implements Dictionary {

    private final Map<String, List<String>> dictionary;

    public DictionaryImpl() {
        dictionary = new HashMap<>();
    }

    @Override
    public void defineWord(String word, String definition) throws AlreadyDefinedException {

        if (!dictionary.containsKey(word)) {
            dictionary.put(word, new ArrayList<>());
        }

        if (dictionary.get(word).contains(definition)){
            throw new AlreadyDefinedException("Aquesta definició ja existeix!");
        }

        dictionary.get(word).add(definition);
    }

    @Override
    public List<String> getDefinitions(String word) throws NotDefinedException {
        if (!dictionary.containsKey(word)){
            throw new NotDefinedException("La paraula " + word + " no està al diccionari!");
        }

        return dictionary.get(word);
    }
}
