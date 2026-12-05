package Problema1_Dictionary.testInterfaces;

import Problema1_Dictionary.exceptions.AlreadyDefinedException;
import Problema1_Dictionary.exceptions.NotDefinedException;
import org.junit.jupiter.api.Test;

public interface EmptyDictionaryInterfaceTest {

    @Test
    void getInexistentWordExceptionTest();

    @Test
    void addNewWordTest() throws AlreadyDefinedException, NotDefinedException;

    @Test
    void addWordWithMultipleDefinitionsTest() throws AlreadyDefinedException, NotDefinedException;
}
