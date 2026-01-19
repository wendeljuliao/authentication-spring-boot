package com.wendel.authentication.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/test")
public class TestController {
  @GetMapping("/ping")
  public ResponseEntity<String> ping() {
      return ResponseEntity.ok("pong");
  }
}
