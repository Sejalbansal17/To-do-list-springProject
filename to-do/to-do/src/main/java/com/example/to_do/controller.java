package com.example.to_do;

import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
public class controller {

    private final service ser;

    public controller(service ser) {
        this.ser = ser;
    }


    @GetMapping("/todo")
    public String todoList(Model model){
        List<todo>list = ser.getAll();
        model.addAttribute("todos",list);
        return "listall";
    }

    @GetMapping("/deleteTodo/{id}")
    public String deleteItem(@PathVariable int id){
        ser.deleteId(id);
        return "redirect:/todo";
    }

    @GetMapping("/addTodo")
    public String addItem(Model model){
        model.addAttribute("newTodo", new todo());
        return "newItem";
    }

    @PostMapping("/todo")
    public String add(@ModelAttribute("newTodo") todo td){
        ser.newsave(td);
        return "redirect:/todo";
    }

    @GetMapping("/updateTodo/{id}")
    public String edit(@PathVariable Long id,Model model){
        model.addAttribute("editPage",ser.getById(id));
        return "editPage";
    }

    @PostMapping("/updateTodo/{id}")
    public String update(@PathVariable Long id, @ModelAttribute("editPage") todo td) { // 2. Add @PathVariable and @ModelAttribu
        todo t = ser.getById(id);
        t.setDetail(td.getDetail());
        ser.newsave(t);
        return "redirect:/todo";
    }
}
