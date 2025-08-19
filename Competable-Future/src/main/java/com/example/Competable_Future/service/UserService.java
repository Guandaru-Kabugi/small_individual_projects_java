package com.example.Competable_Future.service;

import com.example.Competable_Future.model.AppUsers;
import com.example.Competable_Future.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

//    public void saveUsers(MultipartFile file) throws IOException {
//        long start = System.currentTimeMillis();
//        List<AppUsers> users = parseFileData(file);
//        log.info("Save users in {} ms", System.currentTimeMillis() - start);
//        userRepository.saveAll(users);
//        long end = System.currentTimeMillis();
//        log.info("Save users in {} ms", end - start);
//    }
    @Async
    public void saveUsers(MultipartFile file) throws IOException {
        long start = System.currentTimeMillis();
        List<AppUsers> users = parseFileData(file);
        log.info("Save users in {} ms", System.currentTimeMillis() - start);
        userRepository.saveAll(users);
        long end = System.currentTimeMillis();
        log.info("Save users in {} ms", end - start);
        CompletableFuture.completedFuture(users);
    }

    private List<AppUsers> parseFileData(final MultipartFile file) throws IOException {
        List<AppUsers> users = new ArrayList<>();
        try{
            try(final BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream()))){
                String line;
                while ((line = br.readLine()) != null){
                    String[] userData = line.split(",");
                    AppUsers user = new AppUsers();
                    user.setFirstName(userData[0]);
                    user.setLastName(userData[1]);
                    user.setEmail(userData[2]);
                    user.setGender(userData[3]);
                    users.add(user);

                }
                return  users;
            }
        }catch (IOException e){
            log.error(e.getMessage());
            throw new IOException();
        }
    }
}
