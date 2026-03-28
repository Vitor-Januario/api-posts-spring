package exercicio.service;

import exercicio.model.Post;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PostServiceImpl implements PostService {

    private List<Post> posts = new ArrayList<>();

    @Override
    public List<Post> findAll() {
        return posts;
    }

    @Override
    public Post findById(Long id) {
        for (Post p : posts) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    @Override
    public Post add(Post post) {
        posts.add(post);
        return post;
    }

    @Override
    public Post update(Long id, Post novo) {
        for (Post p : posts) {
            if (p.getId().equals(id)) {
                p.setTitulo(novo.getTitulo());
                p.setConteudo(novo.getConteudo());
                return p;
            }
        }
        return null;
    }

    @Override
    public boolean delete(Long id) {
        Post p = findById(id);
        if (p != null) {
            posts.remove(p);
            return true;
        }
        return false;
    }
}