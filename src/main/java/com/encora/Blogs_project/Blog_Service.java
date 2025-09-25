package com.encora.Blogs_project;

import java.util.List;
import java.util.Optional;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
 
@Service
public class Blog_Service {
 
	 @Autowired
	    private Blog_repo  Blogrepository;
	
	    // Get all products
	    public List<Blog_info> getAllBlogs() {
	        return Blogrepository.findAll();
	    }
	
	    // Get product by ID
	    public Optional<Blog_info> getBlogById(Long id) {
	        return Blogrepository.findById(id);
	    }
	
	    // Add product
	    public Blog_info addBlog(Blog_info prod) {
	        return Blogrepository.save(prod);
	    }
	
	    // Delete product by ID
	    public void deleteBlog(Long id) {
	        Blogrepository.deleteById(id);
	    }
	    
	    
	 // Update blog by ID
	    public Blog_info updateBlog(Long id, Blog_info updatedBlog) {
	        Optional<Blog_info> optionalBlog = Blogrepository.findById(id);
 
	        if (optionalBlog.isPresent()) {
	            Blog_info existingBlog = optionalBlog.get();
	            existingBlog.setName(updatedBlog.getName());
	            existingBlog.setDate(updatedBlog.getDate());
	            existingBlog.setTopic(updatedBlog.getTopic());
	            existingBlog.setContent(updatedBlog.getContent());
 
	            // Save and return the updated blog
	            return Blogrepository.save(existingBlog);
	        } else {
	            // Optionally throw an exception or handle the case when blog is not found
	            throw new RuntimeException("Blog not found with id: " + id);
	        }
	    }
	    
	
}
