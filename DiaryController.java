package com.springboot.controller;

import com.springboot.model.DiaryPage;
import com.springboot.service.DiaryService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Controller
public class DiaryController {

    private final DiaryService service;
    
    private final String UPLOAD_DIR = "uploads/diary-images/";

    public DiaryController(DiaryService service) {
        this.service = service;
        createUploadDirectory();
    }
    
    private void createUploadDirectory() {
        try {
            Path path = Paths.get(UPLOAD_DIR);
            if (!Files.exists(path)) {
                Files.createDirectories(path);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @GetMapping("/diary")
    public String diary(
            @RequestParam(defaultValue = "1") int page,
            HttpSession session,
            Model model
    ) {
        Boolean isLoggedIn = (Boolean) session.getAttribute("login");
        if (isLoggedIn == null || !isLoggedIn) {
            return "redirect:/login";
        }

        int totalPages = service.totalPages();
        if (page < 1) {
            page = 1;
        }
        DiaryPage currentPage = service.getPage(page);

        model.addAttribute("diary", currentPage);
        model.addAttribute("diaryPages", service.getAllPages());
        model.addAttribute("page", page);
        model.addAttribute("total", totalPages);

        return "diary";
    }
    
    @PostMapping("/diary/upload")
    public String uploadDiaryPage(
            @RequestParam("title") String title,
            @RequestParam("content") String content,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "image", required = false) MultipartFile image,
            HttpSession session
    ) {
        Boolean isLoggedIn = (Boolean) session.getAttribute("login");
        if (isLoggedIn == null || !isLoggedIn) {
            return "redirect:/login";
        }
        
        String imagePath = null;

        if (image != null && !image.isEmpty()) {
            try {
                String originalFilename = image.getOriginalFilename();
                String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
                String newFilename = UUID.randomUUID().toString() + extension;

                Path filePath = Paths.get(UPLOAD_DIR + newFilename);
                Files.write(filePath, image.getBytes());
                
                imagePath = UPLOAD_DIR + newFilename;
                
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        service.addPage(new DiaryPage(title, content, imagePath, date));

        return "redirect:/diary?page=" + service.totalPages();
    }
}