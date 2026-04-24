package com.ss07_01.bai1.controller;


import com.ss07_01.bai1.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/food")
public class FoodController {

    // 👉 lưu tạm trong RAM
    private static final List<Food> foodList = new ArrayList<>();

    @PostMapping("/add")
    public String addFood(
            @RequestParam("name") String name,
            @RequestParam("category") String category,
            @RequestParam("price") double price,
            @RequestParam("image") MultipartFile file
    ) {

        //  1. Check file rỗng
        if (file.isEmpty()) {
            System.out.println("Lỗi: Chưa chọn file ảnh!");
            return "error";
        }

        //  2. Check định dạng
        String filename = file.getOriginalFilename();
        if (filename == null ||
                !(filename.endsWith(".jpg") ||
                        filename.endsWith(".png") ||
                        filename.endsWith(".jpeg"))) {

            System.out.println("Lỗi: Sai định dạng file!");
            return "error";
        }

        //  3. Check giá
        if (price < 0) {
            System.out.println("Lỗi: Giá phải >= 0");
            return "error";
        }

        //  Lưu file
        String uploadDir = "C:/RikkeiFood_Temp/";
        File saveFile = new File(uploadDir + filename);

        try {
            file.transferTo(saveFile);
        } catch (IOException e) {
            e.printStackTrace();
            return "error";
        }

        //  Tạo object
        Food food = new Food(name, category, price, saveFile.getAbsolutePath());

        //  Lưu vào list
        foodList.add(food);

        //  In log
        System.out.println("Đã thêm: " + food.getName());
        System.out.println("Tổng món: " + foodList.size());

        return "success";
    }
}