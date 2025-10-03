package com.example.demo.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.dto.ProductDTO;
import com.example.demo.model.Category;
import com.example.demo.model.Product;
import com.example.demo.service.CategoryService;
import com.example.demo.service.ProductService;


@Controller
public class ProductController {
	
	public static String uploadDir=System.getProperty("user.dir")+"\\src\\main\\resources\\static\\productImages";
	
	@Autowired
	private ProductService pservice;
	@Autowired
	private CategoryService cservice;

	@RequestMapping("/admin/products")
	public String getProduct(Model model)
	{
		model.addAttribute("products",pservice.getAllProduct());
		return "products";
	}
	
	
	
	@RequestMapping("/admin/products/add")
	public String AddProduct(Model model)
	{
		model.addAttribute("productDTO", new ProductDTO());
		model.addAttribute("categories", cservice.dispCategory());
		return "addProduct";
	}
	
	@RequestMapping("/admin/product/Save")
	public String saveProduct(@ModelAttribute("productDTO") ProductDTO productDTO, 
			@RequestParam("productImage")MultipartFile file,
			@RequestParam("p_ImgName") String p_ImgName) throws IOException
	{
		Product product=new Product();
		product.setP_Id(productDTO.getP_Id());
		product.setName(productDTO.getName());
		product.setCategory(cservice.updateCategoryById(productDTO.getCategoryId()).get());
		product.setPrice(productDTO.getPrice());
		product.setWeight(productDTO.getWeight());
		String  imageUUID;
		
		if(!file.isEmpty())
		{
			imageUUID=file.getOriginalFilename();
			Path fileNameAndPath=Paths.get(uploadDir, imageUUID);
			Files.write(fileNameAndPath, file.getBytes());
		}
		else
		{
			imageUUID=p_ImgName;
		}
		product.setP_ImgName(imageUUID);
		pservice.addProduct(product);

		return "redirect:/admin/products";
	}
	
	//delete category
		@RequestMapping("/admin/product/delete/{p_Id}")
		public String delProduct(@PathVariable int p_Id)
		{
			pservice.delProductById(p_Id);
			return "redirect:/admin/products";
		}

		@RequestMapping("/admin/product/update/{p_Id}")
		public String updateProduct(@PathVariable int p_Id, Model model)
		{
			ProductDTO pdto=new ProductDTO();
			Product p=pservice.updateProductById(p_Id).get();
			pdto.setP_Id(p.getP_Id());
			pdto.setName(p.getName());
			pdto.setCategoryId(p.getCategory().getId());
			pdto.setPrice(p.getPrice());
			pdto.setWeight(p.getWeight());
			pdto.setP_ImgName(p.getP_ImgName());
			
			model.addAttribute("categories",cservice.dispCategory());
			model.addAttribute("productDTO", pdto );
			return "addProduct";
		}
}
