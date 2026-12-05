package Problema1_Dictionary;

import Problema1_Dictionary.exceptions.AlreadyDefinedException;
import Problema1_Dictionary.exceptions.NotDefinedException;
import Problema1_Dictionary.testInterfaces.EmptyDictionaryInterfaceTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class EmptyDictionaryTest implements EmptyDictionaryInterfaceTest {

    private Dictionary dictionary;

    @BeforeEach
    void setUp() {
        dictionary = new DictionaryImpl();
    }

    @Override
    @Test
    public void getInexistentWordExceptionTest() {
        assertThrows(NotDefinedException.class, () -> dictionary.getDefinitions("Banc"));
    }

    @Override
    @Test
    public void addNewWordTest() throws AlreadyDefinedException, NotDefinedException {
        List<String> definitions = new ArrayList<>();
        definitions.add("Entitat que gestiona diners.");

        dictionary.defineWord("Banc", "Entitat que gestiona diners.");

        assertEquals(definitions, dictionary.getDefinitions("Banc"));
    }

    @Override
    @Test
    public void addWordWithMultipleDefinitionsTest() throws AlreadyDefinedException, NotDefinedException {
        List<String> definitions = new ArrayList<>();
        definitions.add("Entitat que gestiona diners.");
        definitions.add("Conjunt de peixos que neden junts.");
        definitions.add("Seient per a diverses persones.");

        dictionary.defineWord("Banc", "Entitat que gestiona diners.");
        dictionary.defineWord("Banc", "Conjunt de peixos que neden junts.");
        dictionary.defineWord("Banc", "Seient per a diverses persones.");

        assertEquals(definitions, dictionary.getDefinitions("Banc"));
    }

}
