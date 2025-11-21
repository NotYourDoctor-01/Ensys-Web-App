package com.ensys.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;

import com.ensys.model.CashPayment;
import com.ensys.model.Installment;
import com.ensys.model.PaymentType;
import com.ensys.repository.CashPaymentRepo;
import com.ensys.repository.InstallmentRepo;
import com.ensys.repository.PaymentTypeRepo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class PaymentController {

    @Autowired
    private CashPaymentRepo cashPaymentRepo;

    @Autowired
    private InstallmentRepo installmentRepo;

    @Autowired
    private PaymentTypeRepo paymentTypeRepo;

    @GetMapping("/payment")
    public String showPaymentOptions(Model model) {
        return "payment";
    }

    @GetMapping("/pay/cash")
    public String payCash(@ModelAttribute CashPayment cashPayment, Model model) {
        model.addAttribute("cashPayment", new CashPayment());
        return "cash";
    }

    @GetMapping("/pay/card")
    public String payCard(@ModelAttribute CashPayment cashPayment, Model model) {
        model.addAttribute("cardPayment", new CashPayment());
        return "card";
    }

    @PostMapping("/submit-payment")
    public String submitCashPayment(@ModelAttribute CashPayment cashPayment, Model model) {
        cashPaymentRepo.save(cashPayment);

        CashPayment lastCashPayment = cashPaymentRepo.findTopByOrderByIdDesc();

        int paid = lastCashPayment.getCashMoney();
        double totalDue = 4000;

        if (paid >= 4000) {
            double change = paid - 4000;
            model.addAttribute("change", change);
            return "paid";
        } else {
            return "notEnough";
        }
    }

    @GetMapping("/pay/choose-cash-installment-period")
    public String installmentPeriodCash(@ModelAttribute Installment installment, Model model) {
        model.addAttribute("installment", new Installment());
        return "installmentPeriodCash";
    }

    @GetMapping("/pay/choose-card-installment-period")
    public String installmentPeriodCard(@ModelAttribute Installment installment, Model model) {
        model.addAttribute("installment", new Installment());
        return "installmentPeriodCard";
    }

    @PostMapping("/pay/cash-installment")
    public String calcCashInstallment(@ModelAttribute Installment installment, Model model) {
        installmentRepo.save(installment);

        int period = installment.getPeriod();
        double monthlyPay = 0;
        double total = 0;

        switch (period) {
            case 2:
                monthlyPay = (4000 + (4000 * 0.1)) / period;
                break;
            case 3:
                monthlyPay = (4000 + (4000 * 0.15)) / period;
                break;
            case 5:
                monthlyPay = (4000 + (4000 * 0.2)) / period;
                break;
        }
        total = monthlyPay * period;

        installment.setMonthlyPay(monthlyPay);
        installment.setTotalPay(total);
        installmentRepo.save(installment);

        model.addAttribute("installment", installment);
        return "cashInst";
    }

    @PostMapping("/pay/card-installment")
    public String calcCardInstallment(@ModelAttribute Installment installment, Model model) {
        installmentRepo.save(installment);

        int period = installment.getPeriod();
        double monthlyPay = 0;
        double total = 0;

        switch (period) {
            case 2:
                monthlyPay = (4000 + (4000 * 0.1)) / period;
                break;
            case 3:
                monthlyPay = (4000 + (4000 * 0.15)) / period;
                break;
            case 5:
                monthlyPay = (4000 + (4000 * 0.2)) / period;
                break;
        }
        total = monthlyPay * period;

        installment.setMonthlyPay(monthlyPay);
        installment.setTotalPay(total);
        installmentRepo.save(installment);

        model.addAttribute("installment", installment);
        return "cardInst";
    }

    @PostMapping("/submit/installment")
    public String submitInstallment(@ModelAttribute Installment installment, Model model) {
        double paid = installment.getMoney();
        double due = installment.getMonthlyPay();

        if (paid >= due) {
            double change = paid - due;
            model.addAttribute("change", change);
            return "paid";
        } else {
            model.addAttribute("installment", installment);
            return "notEnough";
        }
    }
}
