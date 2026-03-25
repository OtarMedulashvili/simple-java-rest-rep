package com.example.demo.Controller;


import com.example.demo.dto.TestPerson;
import com.example.demo.dto.TestPersonInfo;

@RestController
@RequestMapping("/api/test")

public class testController {
    @GetMapping("/hi")
    public String sayHi(){
        return "hello from server";
    }

    @PostMapping("/call")
    public TestPerson call(@RequestBody TestPerson p){
        p.setFirstName(p.getFirstName()+" From server");
        return p;
    }

    @postMapping("/callRecord")
    public TestPersonInfo CallRecord(@RequestBody TestPersonInfo p){
        System.out.println(p.firstName()+" "+p.lastName()+" "+p.age());
        return p;
    }



}
