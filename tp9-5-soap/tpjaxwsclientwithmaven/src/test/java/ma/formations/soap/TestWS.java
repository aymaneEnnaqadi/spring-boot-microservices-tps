package ma.formations.soap;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import stub.Article;
import stub.ArticleSoapController;
import stub.EcommerceWS;

import java.net.InetSocketAddress;
import java.net.Socket;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests du client SOAP. Le serveur tpjaxws doit etre demarre, sinon les tests sont ignores.
 * L'ordre est fixe : dans le document, la suppression de l'article 1 pouvait passer avant sa lecture.
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestWS {
    private static ArticleSoapController proxy;

    @BeforeAll
    static void init() {
        Assumptions.assumeTrue(serverIsUp(), "Serveur tpjaxws non demarre sur le port 9999");
        proxy = new EcommerceWS().getArticleSoapControllerPort();
    }

    private static boolean serverIsUp() {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress("localhost", 9999), 1000);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private static Article article(Long id, String description, Double price, Double quantity) {
        Article article = new Article();
        article.setId(id);
        article.setDescription(description);
        article.setPrice(price);
        article.setQuantity(quantity);
        return article;
    }

    @Test
    @Order(1)
    void testGetAll() {
        assertEquals(5, proxy.getAll().size());
    }

    @ParameterizedTest
    @Order(2)
    @ValueSource(longs = {1, 2, 3, 4, 5})
    void testGetById(Long id) {
        Article result = proxy.getById(id);
        assertAll(
                () -> assertEquals(id, result.getId()),
                () -> assertEquals("Article_" + id, result.getDescription()),
                () -> assertEquals(id * 10.0, result.getQuantity()));
    }

    @Test
    @Order(3)
    void testSaveThenDelete() {
        proxy.saveArticle(article(6L, "Article_6", 32000.0, 55.0));
        Article result = proxy.getById(6L);
        assertAll(
                () -> assertEquals("Article_6", result.getDescription()),
                () -> assertEquals(32000.0, result.getPrice()),
                () -> assertEquals(55.0, result.getQuantity()));
        // remet les donnees du serveur dans leur etat initial
        assertEquals("Article with id=6 is removed with success", proxy.deleteById(6L));
        assertEquals(5, proxy.getAll().size());
    }
}
