package com.example.session4foodmanagerapp.controller;

import com.example.session4foodmanagerapp.service.TableService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/admin/tables")
public class TableController {

    @Autowired
    private TableService tableService;

    @GetMapping
    public String listTables(@RequestParam(value = "capacity", required = false) Integer capacity, ModelMap modelMap) {
        try {
            modelMap.addAttribute("tables", tableService.searchTables(capacity));
            modelMap.addAttribute("searchedCapacity", capacity);
        } catch (IllegalArgumentException e) {
            modelMap.addAttribute("error", e.getMessage());
            modelMap.addAttribute("tables", tableService.searchTables(null));
        }
        return "table-list";
    }

    @GetMapping("/view/{id}")
    public ModelAndView viewTable(@PathVariable("id") Integer id) {
        ModelAndView mav = new ModelAndView("table-detail");
        mav.addObject("table", tableService.getTableDetails(id));
        return mav;
    }

    @PostMapping("/status")
    public String toggleStatus(@RequestParam("id") Integer id) {
        tableService.toggleStatus(id);
        return "redirect:/admin/tables";
    }

    @PostMapping("/delete")
    public String deleteTable(@RequestParam("id") Integer id, ModelMap modelMap) {
        try {
            tableService.deleteTable(id);
            return "redirect:/admin/tables";
        } catch (IllegalStateException e) {
            modelMap.addAttribute("error", e.getMessage());
            modelMap.addAttribute("tables", tableService.searchTables(null));
            return "table-list";
        }
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ModelAndView handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        ModelAndView mav = new ModelAndView("error-page");
        mav.addObject("errorMessage", "Định dạng ID không hợp lệ. Phải là số nguyên.");
        return mav;
    }
}