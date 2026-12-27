package ma.formations.rest.tp2rest.dao;

import ma.formations.rest.tp2rest.service.model.Article;
import java.util.List;

public interface IDao {
    Article findById(Long id);
    List<Article> findAll();
    void save(Article article);
    void deleteById(Long id);
}
