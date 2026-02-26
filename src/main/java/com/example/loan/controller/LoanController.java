
package com.example.loan.controller;

import com.example.loan.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.loan.entity.Loan;
import com.example.loan.repository.LoanRepository;

@RestController
@RequestMapping("/loan")
public class LoanController {

    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private EmailService emailService;

    @PostMapping("/apply")
    public Loan applyLoan(@RequestBody Loan loan) {

        loan.setStatus("PENDING");
        Loan savedLoan = loanRepository.save(loan);

        emailService.sendWelcomeMail(savedLoan.getEmail(), savedLoan.getApplicantName());

        return savedLoan;
    }

    @GetMapping("/all")
    public Object getAll() {
        return loanRepository.findAll();
    }
}
