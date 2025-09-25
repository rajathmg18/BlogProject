package com.encora.Blogs_project;
import java.util.List;
import java.util.Optional;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
 
 
@RestController
@RequestMapping("/Blogs")
//@Tag(name="products management",description ="products endpoints",
//externalDocs =@ExternalDocumentation(url="https://google.com",description="MORE DETAIL INFO")
//)
public class BloggerController {
 
	@Autowired
	private Blog_Service blogService;
	
 
	@GetMapping
    // Get all products
    public List<Blog_info> getAllBlogs() {
        return blogService.getAllBlogs();
    }
 
    // Get product by ID
    @GetMapping("/{id}")
    public Optional<Blog_info> getProductById(
    		@PathVariable("id") Long Blogid) {
        return blogService.getBlogById(Blogid);
    }
 
    // Add new product
    @PostMapping
    public ResponseEntity<Blog_info> addProduct(@RequestBody Blog_info blog) {
    	Blog_info savedBlog = blogService.addBlog(blog);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBlog);
    }
 
    // Delete product by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBlog(@PathVariable("id") Long BlogId) {
        blogService.deleteBlog(BlogId);
        return ResponseEntity.noContent().build();
    }
	
    //Update product by ID
    @PutMapping("/blogs/{id}")
    public ResponseEntity<Blog_info> updateBlog(@PathVariable("id") Long id, @RequestBody Blog_info blogDetails) {
        Blog_info updatedBlog = blogService.updateBlog(id, blogDetails);
        return ResponseEntity.ok(updatedBlog);
    }
	
	
}