package com.example.spring_kadai_form.controller;

import org.springframework.core.Conventions;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.spring_kadai_form.form.ContactForm;

@Controller
public class ContactFormController {

    // フォーム画面の表示
    @GetMapping("/form")
    public String showForm(Model model) {
        // リダイレクトで戻ってきたときは、入力値とエラーが入ったインスタンスがすでにある
        if (!model.containsAttribute("contactForm")) {
            model.addAttribute("contactForm", new ContactForm());
        }
        return "contactFormView";
    }

    // 送信ボタン押下 → バリデーション → 確認画面
    @PostMapping("/confirm")
    public String confirm(@Validated ContactForm form, BindingResult result,
            RedirectAttributes redirectAttributes, Model model) {

        // バリデーションNG：フォームへリダイレクト
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("contactForm", form);
            redirectAttributes.addFlashAttribute(BindingResult.MODEL_KEY_PREFIX
                    + Conventions.getVariableName(form), result);
            return "redirect:/form";
        }

        // バリデーションOK：確認画面を表示
        model.addAttribute("contactForm", form);
        return "confirmView";
    }
}