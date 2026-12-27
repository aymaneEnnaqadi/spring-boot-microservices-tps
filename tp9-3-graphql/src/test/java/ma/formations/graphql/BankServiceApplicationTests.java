package ma.formations.graphql;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.graphql.test.autoconfigure.tester.AutoConfigureGraphQlTester;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.graphql.test.tester.GraphQlTester;

@SpringBootTest
@AutoConfigureGraphQlTester
class BankServiceApplicationTests {
    @Autowired
    private GraphQlTester tester;

    @Test
    void returnsCustomerWithAccounts() {
        tester.document("{ customerByIdentity(identity: \"A100\") { username bankAccounts { rib } } }").execute()
                .path("customerByIdentity.username").entity(String.class).isEqualTo("user1")
                .path("customerByIdentity.bankAccounts").entityList(Object.class).hasSize(2);
    }

    @Test
    void duplicateIdentityIsRejected() {
        tester.document("mutation { createCustomer(dto: {username: \"x\", identityRef: \"A100\"}) { message } }").execute()
                .errors().satisfy(errors -> org.assertj.core.api.Assertions.assertThat(errors.get(0).getMessage())
                        .contains("Customer with the same identity [A100] exist"));
    }
}
