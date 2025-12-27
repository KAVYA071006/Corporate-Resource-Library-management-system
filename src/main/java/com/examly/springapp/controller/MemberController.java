package com.examly.springapp.controller;

import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    @Autowired
    private MemberRepo memberRepo;

    
    @PostMapping
    public ResponseEntity<Member> addMember(@RequestBody Member member) {
        Member saved = memberRepo.save(member);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    
    @GetMapping
    public List<Member> getAllMembers() {
        return memberRepo.findAll();
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<Member> getMemberById(@PathVariable Long id) {
        Optional<Member> member = memberRepo.findById(id);
        return member.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }

    
    @PutMapping("/{id}")
    public ResponseEntity<Member> updateMember(
            @PathVariable Long id,
            @RequestBody Member updated) {

        Optional<Member> existingOpt = memberRepo.findById(id);
        if (existingOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Member existing = existingOpt.get();
        existing.setName(updated.getName());
        existing.setPhone(updated.getPhone());
        existing.setEmail(updated.getEmail());

        return ResponseEntity.ok(memberRepo.save(existing));
    }

    @GetMapping("/phone/{phone}")
public ResponseEntity<?> getMembersByPhone(@PathVariable String phone) {
    List<Member> members = memberRepo.findByPhone(phone);

    if (members.isEmpty()) {
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .body("No member found with phone: " + phone);
    }

    return ResponseEntity.ok(members);
}

       
    @GetMapping("/email/{email}")
    public List<Member> getMembersByEmail(@PathVariable String email) {
        return memberRepo.findByEmail(email);
    }

}
