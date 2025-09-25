package com.encora.Blogs_project;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
 
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
 
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
 
public class BlogsServiceTest {
 
    @Mock
    Blog_repo blogRepository;
 
    @InjectMocks
    Blog_Service blogService;
 
    Blog_info blog1;
    Blog_info blog2;
 
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
 
    @BeforeEach
    public void setup() throws Exception {
        MockitoAnnotations.openMocks(this);
 
        blog1 = new Blog_info();
        blog1.setId(1L);
        blog1.setName("Tech Trends");
        blog1.setDate("2025-09-10");  // Correct Date
 
        blog2 = new Blog_info();
        blog2.setId(2L);
        blog2.setName("Benkiyalli haralida huvu");
        blog2.setDate("2024-01-15");  // Correct Date
    }
 
    @Test
    @DisplayName("TEST OF GET BLOGS")
    public void getProductsTest() {
        when(blogRepository.findAll())
            .thenReturn(new ArrayList<>(List.of(blog1, blog2)));
 
        List<Blog_info> productList = blogService.getAllBlogs();
 
        assertThat(productList).isNotNull();
        assertThat(productList.size()).isEqualTo(2);
        assertThat(productList.get(0).getName()).isEqualTo("Tech Trends");  // Fix name assertion
        assertThat(productList.get(0).getDate()).isEqualTo(blog1.getDate());  // Fix date assertion
    }
 
    @Test
    @DisplayName("TEST GET BLOGS BY ID")
    public void findProductById() {
        when(blogRepository.findById(2L)).thenReturn(Optional.of(blog2));
 
        var foundProd = blogService.getBlogById(2L);
 
        assertThat(foundProd).isNotNull();
        assertThat(foundProd.get().getName()).isEqualTo("Benkiyalli haralida huvu");
        assertThat(foundProd.get().getId()).isEqualTo(2L);
    }
 
    @Test
    @DisplayName("TEST ADD BLOGS")
    public void addProduct() throws Exception {
 
        Blog_info myNewProduct = new Blog_info();
        myNewProduct.setName("Tech Trends");
        String date = "2025-09-12";
        myNewProduct.setDate(date);
 
        when(blogRepository.save(myNewProduct)).thenReturn(myNewProduct);
 
        var saveProduct = blogService.addBlog(myNewProduct);
 
        assertThat(saveProduct).isNotNull();
        assertThat(saveProduct.getName()).isEqualTo("Tech Trends");
        assertThat(saveProduct.getDate()).isEqualTo(date);
 
        verify(blogRepository, times(1)).save(myNewProduct);
    }
 
    @Test
    @DisplayName("TEST DELETE BLOG BY ID")
    public void deleteById() {
        var deleteId = 1L;
        blogService.deleteBlog(deleteId);
        verify(blogRepository, times(1)).deleteById(deleteId);
    }
}

