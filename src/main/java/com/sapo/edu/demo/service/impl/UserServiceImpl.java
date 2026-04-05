package com.sapo.edu.demo.service.impl;



import com.sapo.edu.demo.dto.request.UserRequest;
import com.sapo.edu.demo.dto.response.UserResponse;
import com.sapo.edu.demo.entity.User;
import com.sapo.edu.demo.exception.InvalidInputException;
import com.sapo.edu.demo.exception.NotFoundException;
import com.sapo.edu.demo.repository.UserRepository;
import com.sapo.edu.demo.service.UserService;
import com.sapo.edu.demo.util.ValidateUtil;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.time.StopWatch;
import org.apache.commons.lang.time.DateUtils;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    // lưu tạm bằng ArrayUtils
    private User[] tempUsers = new User[0];

    @Override
    public UserResponse register(UserRequest request) throws Exception {

        StopWatch sw = new StopWatch();
        sw.start();

        // ===== 1. Validate =====
        ValidateUtil.validate(request);
        // ===== Check trùng SĐT =====
        if (userRepository.findByPhone(request.getPhone()).isPresent()) {
            throw new InvalidInputException("SĐT đã tồn tại");
        }
        // ===== 2. Xử lý String =====
        String name = StringUtils.capitalize(request.getName().trim());

        // ===== 3. Parse Date =====
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Date birthDate = sdf.parse(request.getBirthDate());

        // ===== 4. DateUtils (demo) =====
        birthDate = DateUtils.addDays(birthDate, 0);

        // ===== 5. Tạo entity =====
        User user = User.builder()
                .name(name)
                .phone(request.getPhone())
                .birthDate(birthDate)
                .build();

        // ===== 6. Lưu DB =====
        userRepository.save(user);

        // ===== 7. Lưu tạm (ArrayUtils) =====
        tempUsers = ArrayUtils.add(tempUsers, user);


        // ===== 8. StopWatch =====
        sw.stop();
        System.out.println("Thời gian xử lý: " + sw.getTime() + " ms");

        System.out.println("\nDanh sách user tạm:");

        for (User u : tempUsers) {
            System.out.println(u);
        }

        // ===== 9. Convert response =====
        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .phone(user.getPhone())
                .birthDate(sdf.format(user.getBirthDate()))
                .build();
    }

    @Override
    public UserResponse login(String phone) throws Exception {

        StopWatch sw = new StopWatch();
        sw.start();

        ValidateUtil.validatePhone(phone);

        // ===== Tìm user =====
        User user = userRepository.findByPhone(phone)
                .orElseThrow(() -> new NotFoundException("SĐT chưa đăng ký"));

        sw.stop();
        System.out.println("Thời gian xử lý: " + sw.getTime() + " ms");

        // ===== Convert response =====
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .phone(user.getPhone())
                .birthDate(sdf.format(user.getBirthDate()))
                .build();
    }

    @Override
    public List<UserResponse> getAllUsers() {

        List<User> users = userRepository.findAll();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        return users.stream().map(user -> UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .phone(user.getPhone())
                .birthDate(sdf.format(user.getBirthDate()))
                .build()
        ).collect(Collectors.toList());
    }
}