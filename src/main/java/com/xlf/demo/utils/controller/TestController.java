package com.xlf.demo.utils.controller;

import com.xlf.utility.BaseResponse;
import com.xlf.utility.mvc.ResultUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;

@RestController
@RequestMapping("/api/v1/test")
public class TestController {

    @GetMapping("/hello")
    public ResponseEntity<BaseResponse<Object>> hello() {
        HashMap<String, String> data = new HashMap<>();
        data.put("message", "你好世界");
        data.put("status", "success");
        return ResultUtil.success("你好世界", data);
    }
}
