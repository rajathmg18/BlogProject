package com.encora.Blogs_project;

import static org.assertj.core.api.Assertions.assertThat;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Optional;
 
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
 
@DataJpaTest
public class BlogRepositoryTest {
 
    @Autowired
    private Blog_repo blogRepository;
 
    @Autowired
    private TestEntityManager entityManager;
 
    private final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
 
    private Blog_info blog;
 
    @BeforeEach
    public void setup() throws Exception {
        blog = new Blog_info();
        blog.setName("Test Blog");
        blog.setTopic("Testing Topic");
        blog.setContent("This is a test content.");
        blog.setDate("2024-01-14");
    }
 
    @Test
    @DisplayName("Integration Test - Save Blog")
    public void testSaveBlog() {
        Blog_info saved = blogRepository.save(blog);
        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isNotNull();
    }
 
    @Test
    @DisplayName("Integration Test - Find by ID")
    public void testFindById() {
        Blog_info saved = entityManager.persistFlushFind(blog);
        Optional<Blog_info> found = blogRepository.findById(saved.getId());
 
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("Test Blog");
    }
 
    @Test
    @DisplayName("Integration Test - Find by Name (Custom Query)")
    public void testFilterByName() {
        blog.setName("Unique Blog Name");
        entityManager.persistAndFlush(blog);
 
        List<Blog_info> filtered = blogRepository.filterByName("Unique Blog Name");
 
        assertThat(filtered).hasSize(1);
        assertThat(filtered.get(0).getName()).isEqualTo("Unique Blog Name");
    }
 
    @Test
    @DisplayName("Integration Test - Delete by ID")
    public void testDeleteById() {
        Blog_info saved = entityManager.persistAndFlush(blog);
        blogRepository.deleteById(saved.getId());
 
        Optional<Blog_info> found = blogRepository.findById(saved.getId());
        assertThat(found).isEmpty();
    }
}

