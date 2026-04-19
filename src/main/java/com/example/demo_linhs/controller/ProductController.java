package com.example.demo_linhs.controller;

import com.example.demo_linhs.model.Product;
import com.example.demo_linhs.respository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository repo = new ProductRepository();
    private final String uploadDir = "C:/uploads/";

    @GetMapping
    public String list(@RequestParam(name = "keyword", required = false) String keyword, Model model) {

        List<Product> products;

        if (keyword != null && !keyword.isBlank()) {
            products = repo.search(keyword);
        } else {
            products = repo.findAll();
        }

        model.addAttribute("products", products);
        model.addAttribute("keyword", keyword);
        return "list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("product", new Product());
        return "form";
    }

    @PostMapping("/save")
    public String save(
            @Valid @ModelAttribute("product") Product product,
            BindingResult result,
            @RequestParam("file") MultipartFile file
    ) throws IOException {

        if (result.hasErrors()) {
            return "form";
        }

        // upload ảnh
        if (!file.isEmpty()) {
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
            file.transferTo(new File(uploadDir + fileName));
            product.setImage(fileName);
        } else {
            product.setImage("default.png");
        }

        repo.save(product);
        return "redirect:/products";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable("id") Long id, Model model) {
        model.addAttribute("product", repo.findById(id));
        return "form";
    }

    @PostMapping("/update")
    public String update(
            @Valid @ModelAttribute("product") Product product,
            BindingResult result,
            @RequestParam("file") MultipartFile file
    ) throws IOException {

        if (result.hasErrors()) {
            return "form";
        }

        if (!file.isEmpty()) {
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
            file.transferTo(new File(uploadDir + fileName));
            product.setImage(fileName);
        }

        repo.update(product);
        return "redirect:/products";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        repo.delete(id);
        return "redirect:/products";
    }
}