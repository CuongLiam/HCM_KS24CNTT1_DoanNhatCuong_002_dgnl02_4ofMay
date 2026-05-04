package com.company.controller;

import com.company.model.Customer;
import com.company.service.CustomerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    // LIST + SEARCH
    @GetMapping
    public String list(@RequestParam(required = false) String keyword, Model model) {
        List<Customer> customers;

        if (keyword != null && !keyword.isEmpty()) {
            customers = service.search(keyword);
        } else {
            customers = service.findAll();
        }

        model.addAttribute("customers", customers);
        model.addAttribute("keyword", keyword);

        return "customer-list";
    }

    // FORM CREATE
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("customer", new Customer());
        return "customer-form";
    }

    // SAVE
    @PostMapping("/save")
    public String save(@ModelAttribute Customer customer) {
        service.save(customer);
        return "redirect:/customers";
    }

    // FORM EDIT
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("customer", service.findById(id));
        return "customer-form";
    }

    // UPDATE
    @PostMapping("/update")
    public String update(@ModelAttribute Customer customer) {
        service.update(customer);
        return "redirect:/customers";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/customers";
    }
}