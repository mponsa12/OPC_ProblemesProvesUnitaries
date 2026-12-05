package Problema1_Dictionary.testInterfaces;

import Problema1_Dictionary.exceptions.AlreadyDefinedException;
import Problema1_Dictionary.exceptions.NotDefinedException;
import org.junit.jupiter.api.Test;

public interface DictionaryInterfaceTest {

    @Test
    void getExistendWordExceptionTest();

    @Test
    void addDefinitionToExistingWordTest() throws AlreadyDefinedException, NotDefinedException;
}
