package com.kob.controller.pk;

import java.util.List;
import java.util.LinkedList;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping("/pk")
public class BotInfoController {
    @RequestMapping("/getBotInfo")
    public List<String> getBotInfo() {
        List<String> list = new LinkedList<>();
        list.add("sword");
        
        return list;
    }
}
