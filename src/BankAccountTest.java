import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.beans.Transient;

public class BankAccountTest {
BankAccount acc;
@BeforeEach 
void setUp() {
    acc = new BankAccount(1000);  
}
@Test
public void Deposit(){
    double res1=acc.deposit(4000);
    assertEquals(5000, res1);
    assertThrows(IllegalArgumentException.class,()->acc.deposit(-1));
    assertThrows(IllegalArgumentException.class,()->acc.deposit(0));

}
@Test
public void Withdraw(){
   double res1=acc.withdraw(500);
   assertEquals(500, res1);
   assertThrows(ArithmeticException.class,()->acc.withdraw(2000));
    assertThrows(IllegalArgumentException.class,()->acc.withdraw(-1));
    assertThrows(IllegalArgumentException.class,()->acc.withdraw(0));
}
@Test
public void balance(){
    assertEquals(1000, acc.getBalance());
    
}
}