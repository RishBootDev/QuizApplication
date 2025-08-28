package org.rishbootdev.quizapp.controller;


import org.rishbootdev.quizapp.model.Root;
import org.rishbootdev.quizapp.service.ResultService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/answer")
@CrossOrigin
public class ResultController {

    @Autowired
    private ResultService serv;

    @PostMapping("/getResult")
    public Root getResult(@RequestBody Root root) {

        return serv.result(root);
    }
}

