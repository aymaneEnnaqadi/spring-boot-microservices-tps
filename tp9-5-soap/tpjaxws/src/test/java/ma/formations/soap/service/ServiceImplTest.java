package ma.formations.soap.service;

import ma.formations.soap.service.model.Article;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ServiceImplTest {
    private final IService service = new ServiceImpl();

    @Test
    void saveThenDelete() {
        service.save(Article.builder().id(10L).description("Article_10").price(1.0).quantity(1.0).build());
        assertEquals("Article_10", service.getById(10L).getDescription());
        service.deleteById(10L);
        assertThrows(RuntimeException.class, () -> service.getById(10L));
    }
}
