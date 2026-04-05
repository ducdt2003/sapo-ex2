package com.sapo.edu.demo.controller;

import com.sapo.edu.demo.dto.request.UserRequest;
import com.sapo.edu.demo.dto.response.UserResponse;
import com.sapo.edu.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    public void start() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Đăng ký user");
            System.out.println("2. Đăng nhập");
            System.out.println("3. Danh sách tk");
            System.out.println("0. Thoát");

            System.out.print("Chọn: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    registerUser(sc);
                    break;
                case 2:
                    loginUser(sc);
                    break;
                case 3:
                    showAllUsers();
                    break;
                case 0:
                    System.exit(0);
            }
        }
    }

    private void registerUser(Scanner sc) {
        try {
            System.out.print("Tên: ");
            String name = sc.nextLine();

            System.out.print("SĐT: ");
            String phone = sc.nextLine();

            System.out.print("Ngày sinh (dd/MM/yyyy): ");
            String birthDate = sc.nextLine();

            UserRequest req = new UserRequest();
            req.setName(name);
            req.setPhone(phone);
            req.setBirthDate(birthDate);

            UserResponse res = userService.register(req);

            System.out.println("\n===== KẾT QUẢ =====");
            System.out.println(res);

        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    private void loginUser(Scanner sc) {
        try {
            System.out.print("Nhập SĐT: ");
            String phone = sc.nextLine();

            UserResponse res = userService.login(phone);

            System.out.println("\n===== ĐĂNG NHẬP THÀNH CÔNG =====");
            System.out.println(res);

        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    private void showAllUsers() {
        List<UserResponse> users = userService.getAllUsers();

        System.out.println("\n===== DANH SÁCH USER =====");

        for (UserResponse u : users) {
            System.out.println(u);
        }
    }
}