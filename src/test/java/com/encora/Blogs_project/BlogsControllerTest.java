package com.encora.Blogs_project;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
 
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Optional;
 
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
 
 
 
 
@WebMvcTest(BlogControllerIntegrationTest.class)
@WithMockUser
public class BlogsControllerTest {
 
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
 
    @Autowired
    public MockMvc mockmvc;
 
    private Blog_info blogInfo;
 
    @MockBean
    private Blog_Service blogService;
 
    @BeforeEach
    void setup() throws ParseException {
        blogInfo = new Blog_info();
        blogInfo.setId(1L);
        blogInfo.setName("Abhishek na athma kathegalu");
        blogInfo.setDate("2024-01-14");
    }
 
    @Test
    @DisplayName("GET /Blogs")
    public void getProductEndPoint() throws Exception {
        when(blogService.getAllBlogs()).thenReturn(List.of(blogInfo));
 
        mockmvc.perform(get("/Blogs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Abhishek na athma kathegalu"));
    }
 
    @Test
    @DisplayName("GET /Blogs/{id}")
    public void getProductByIdEndPointTest() throws Exception {
        when(blogService.getBlogById(1L)).thenReturn(Optional.of(blogInfo));
 
        mockmvc.perform(get("/Blogs/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Abhishek na athma kathegalu"));
    }
 
    @Test
    @DisplayName("POST /Blogs")
    public void addProductEndpointTest() throws Exception {
    	var myProd = new Blog_info(3L, "Benkiyalli haralida huvu", "2024-01-14","athma kathe","ondu oorina kate");
 
        String jsonRequest = """
            {"name":"Benkiyalli haralida huvu","date":"2024-01-14","content":"athma kathe","topic":"ondu oorina kate"}
            """;
 
        when(blogService.addBlog(any(Blog_info.class))).thenReturn(myProd);
 
        mockmvc.perform(post("/Blogs")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonRequest)
                .with(csrf())       // include CSRF token
        )
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.id").value(3L))
        .andExpect(jsonPath("$.name").value("Benkiyalli haralida huvu"))
        .andExpect(jsonPath("$.date").value("2024-01-13T18:30:00.000+00:00"))
        .andExpect(jsonPath("$.content").value("athma kathe"))
        .andExpect(jsonPath("$.topic").value("ondu oorina kate"));
    }
}


