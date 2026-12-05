package Problema1_Dictionary;

import Problema1_Dictionary.exceptions.AlreadyDefinedException;
import Problema1_Dictionary.exceptions.NotDefinedException;
import Problema1_Dictionary.testInterfaces.DictionaryInterfaceTest;
import Problema1_Dictionary.testInterfaces.EmptyDictionaryInterfaceTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PlentyDictionaryTest implements EmptyDictionaryInterfaceTest, DictionaryInterfaceTest {

    private DictionaryImpl dictionary;

    @BeforeEach
    void setUp() throws AlreadyDefinedException {
        dictionary = new DictionaryImpl();
        dictionary.defineWord("Ratolí", "Dispositiu per controlar el cursor de l'ordinador.");
        dictionary.defineWord("Banc", "Entitat que gestiona diners.");
        dictionary.defineWord("Banc", "Conjunt de peixos que neden junts.");
    }

    @Override
    @Test
    public void getExistendWordExceptionTest() {
        assertThrows(AlreadyDefinedException.class, () -> dictionary.defineWord("Banc", "Entitat que gestiona diners."));
    }

    @Override
    @Test
    public void addDefinitionToExistingWordTest() throws AlreadyDefinedException, NotDefinedException {
        List<String> definitions = new ArrayList<>();
        definitions.add("Entitat que gestiona diners.");
        definitions.add("Conjunt de peixos que neden junts.");
        definitions.add("Seient per a diverses persones.");

        dictionary.defineWord("Banc", definitions.get(2));

        assertEquals(definitions, dictionary.getDefinitions("Banc"));
    }

    @Override
    @Test
    public void getInexistentWordExceptionTest() {
        assertThrows(NotDefinedException.class, () -> dictionary.getDefinitions("Ordinador"));
    }

    @Override
    @Test
    public void addNewWordTest() throws AlreadyDefinedException, NotDefinedException {
        List<String> definitions = new ArrayList<>();
        definitions.add("Dispositiu per introduir dades.");

        dictionary.defineWord("Teclat", "Dispositiu per introduir dades.");

        assertEquals(definitions, dictionary.getDefinitions("Teclat"));
    }

    @Override
    @Test
    public void addWordWithMultipleDefinitionsTest() throws AlreadyDefinedException, NotDefinedException {
        List<String> definitions = new ArrayList<>();
        definitions.add("Mamífer felí domèstic.");
        definitions.add("Eina per aixecar vehicles.");

        dictionary.defineWord("Gat", "Mamífer felí domèstic.");
        dictionary.defineWord("Gat", "Eina per aixecar vehicles.");

        assertEquals(definitions, dictionary.getDefinitions("Gat"));
    }
}
