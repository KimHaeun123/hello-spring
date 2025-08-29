package hello.hello_spring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController {
    @GetMapping("hello")
    public String Hello(Model model) {
        model.addAttribute("data", "Hello!!");
        return "hello";
    }
    @GetMapping("hello-mvc")
    public String helloMvc(@RequestParam("name") String name, Model model){
        model.addAttribute("name", name);
        return "hello-template";
    }
    @GetMapping("hello-string")
    @ResponseBody
    public String helloString(@RequestParam("name") String name){
        return "hello" + name;
    }

    @GetMapping("hello-api")
    @ResponseBody //스프링은 객체 반환할 때 json으로 반환하는 게 기본
    public Hello helloApi(@RequestParam("name") String name){
        Hello hello = new Hello();
        hello.setName(name);
        return hello; //name:spring
    }

    static class Hello{
        private String name;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
}

/*
1. 정적 컨텐츠
>파일을 그대로 내려줌
2. mvc와 템플릿 엔진
> 템플릿 엔진을 모델뷰컨트롤러방식으로 쪼개고 뷰를 템플릿 엔진으로 렌더링한 클라이언트에게 전달
3. api
>객체 반환. http메시지 컨버터를 통해서 json으로 변환 후 반환. 뷰같은거 없이 바로 http response에다 값을 넣어서 반환(response body사용방식)
 */
