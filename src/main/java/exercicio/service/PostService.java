package exercicio.service;

import exercicio.model.Post;
import java.util.List;

public interface PostService {

    List<Post> findAll();
    Post findById(Long id);
    Post add(Post post);
    Post update(Long id, Post post);
    boolean delete(Long id);
}