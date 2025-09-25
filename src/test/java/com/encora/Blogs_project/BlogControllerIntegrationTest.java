package com.encora.Blogs_project;


import static org.assertj.core.api.Assertions.assertThat;

import java.text.SimpleDateFormat;
import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class BlogControllerIntegrationTest {

   @Autowired
   private TestRestTemplate restTemplate;

   private final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

   @Test
   @DisplayName("Integration test - POST, GET all, GET by ID, DELETE blog through REST API")
   public void blogCrudOperationsTest() throws Exception {
       // Create a blog object
       Blog_info blog = new Blog_info();
       blog.setName("Integration Test Blog");
       blog.setTopic("Integration Testing");
       blog.setContent("This blog is created during integration testing.");
       blog.setDate("2024-01-14");

       // POST the blog
       ResponseEntity<Blog_info> postResponse = restTemplate.postForEntity("/Blogs", blog, Blog_info.class);
       assertThat(postResponse.getStatusCode()).isEqualTo(HttpStatus.CREATED);

       Blog_info createdBlog = postResponse.getBody();
       assertThat(createdBlog).isNotNull();
       assertThat(createdBlog.getName()).isEqualTo("Integration Test Blog");
       assertThat(createdBlog.getTopic()).isEqualTo("Integration Testing");


       // GET all blogs
       ResponseEntity<Blog_info[]> getAllResponse = restTemplate.getForEntity("/Blogs", Blog_info[].class);
       assertThat(getAllResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
       assertThat(Arrays.stream(getAllResponse.getBody())
                        .anyMatch(b -> b.getId().equals(createdBlog.getId()))).isTrue();

//       // GET the blog by ID
//       ResponseEntity<BlogInfo> getResponse = restTemplate.getForEntity("/Blogs/" + createdBlog.getId(), BlogInfo.class);
//       assertThat(getResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
//       assertThat(getResponse.getBody().getName()).isEqualTo("Integration Test Blog");
//       assertThat(getResponse.getBody().getTopic()).isEqualTo("Integration Testing");

       // DELETE the blog by ID
       restTemplate.delete("/Blogs/" + createdBlog.getId());

       // Verify blog no longer exists by trying to GET it again
       ResponseEntity<String> getAfterDeleteResponse = restTemplate.getForEntity("/Blogs/" + createdBlog.getId(), String.class);
       assertThat(getAfterDeleteResponse.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);

   }
}

