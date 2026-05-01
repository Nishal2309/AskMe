package com.sahil.org.AskMe.controller;


import com.sahil.org.AskMe.dto.AiRequest;
import com.sahil.org.AskMe.dto.AiResponse;
import com.sahil.org.AskMe.service.GeminiService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequiredArgsConstructor
public class AiController {

    private final GeminiService geminiService;

   @GetMapping("/")
    public String home(){
        return  "index";
    }

    @PostMapping("/ask")
    @ResponseBody
    public AiResponse ask(@RequestBody AiRequest request){
       String answer= geminiService.askGemini(request.getQuestion());

       return  new AiResponse(answer);
    }














}
