package com.logate.institut.winter25.controller;

import com.logate.institut.winter25.dto.UserDto;
import com.logate.institut.winter25.dto.UserQuery;
import com.logate.institut.winter25.enitity.User;
import com.logate.institut.winter25.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("api/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final UserService userService;

    @GetMapping("search")
    public ResponseEntity<List<User>> getByNameSurnameAge(UserQuery userQuery) {
        log.info("Polje name je: {}", userQuery.getName());
        log.info("Polje surname je: {}", userQuery.getSurname());
        log.info("Polje age je: {}", userQuery.getAge());
        return new ResponseEntity<>(HttpStatus.OK);
    }

//    @GetMapping
//    public ResponseEntity<List<User>> getByNameSurnameAge(@RequestParam Map<String, Objects> mapping) {
//        log.info("Polje name je: {}", mapping.get("name"));
//        log.info("Polje surname je: {}", mapping.get("surname"));
//        log.info("Polje age je: {}", mapping.get("age"));
//        log.info("Polje random je: {}", mapping.get("random"));
//        return new ResponseEntity<>(HttpStatus.OK);
//    }

    @GetMapping
    public ResponseEntity<List<User>> getAll() {
        List<User> response = userService.getAll();
        if(response.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//            ResponseEntity.notFound();
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
//        return ResponseEntity.ok(response);
    }

    @GetMapping("{id}")
    public ResponseEntity<User> getById(@PathVariable("id") Integer ident) {
       User response = userService.getById(ident);
       if(response == null) {
           return new ResponseEntity<>(HttpStatus.NOT_FOUND);
       }
       return ResponseEntity.ok(response);
    }

    @GetMapping(params = "age")
    public ResponseEntity<List<User>> getByAge(@RequestParam("age") Integer age) {
        List<User> response = userService.getByAge(age);
        if(response.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<User> create(@RequestBody UserDto userDto) {
        User response = userService.create(userDto);
        if(response == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(response);
    }

    @PutMapping("{id}")
    public ResponseEntity<User> update(@PathVariable Integer id,@RequestBody UserDto userDto) {
        User response = userService.update(id,userDto);
        if(response == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Integer id) {
//        userService.deleteById(id);
        log.info("Izbrisali smo user sa id: {}", id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("one-header")
    public ResponseEntity<Void> mappingOneHeader(@RequestHeader("Host") String host,
                                                 @RequestHeader(value = "Custom-header", required = false) String customH) {
        log.info("Header za host: {}", host);
        log.info("Nas custom request header: {}", customH);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("multi-header")
    public ResponseEntity<Void> mappingMultiHeader(@RequestHeader HttpHeaders httpHeaders) {
        log.info("Header za host: {}", httpHeaders.get("Host"));
        log.info("Nas custom request header: {}", httpHeaders.get("Custom-header"));
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("return-header")
    public ResponseEntity<Void> mappingMultiHeader() {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.set("Custom-response-header", "response vrijednost");
        return new ResponseEntity<>(httpHeaders, HttpStatus.NOT_FOUND);
    }



}
