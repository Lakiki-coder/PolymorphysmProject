import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class AccountTest {

    private Account customer1;


    @BeforeEach
    public void setUp() {
        customer1 = new Account(2,0,"Lati");


    }

    @Test
    public void testAccountBalanceIs0() {
        assertEquals(0,customer1.getBalance());
    }

    @Test
    public void testThatICanDepositToMyAccount() {
        assertEquals(100,customer1.getBalance());
    }

}