package com.kevbook.perpustakaan.controller;

import com.kevbook.perpustakaan.model.Member;
import com.kevbook.perpustakaan.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/members")
@CrossOrigin(origins = "*")
public class MemberController {
    
    @Autowired
    private MemberService memberService;
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllMembers() {
        List<Member> members = memberService.getAllMembers();
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", members);
        response.put("total", members.size());
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getMemberById(@PathVariable Long id) {
        return memberService.getMemberById(id)
            .map(member -> {
                Map<String, Object> response = new HashMap<>();
                response.put("success", true);
                response.put("data", member);
                return ResponseEntity.ok(response);
            })
            .orElseGet(() -> {
                Map<String, Object> response = new HashMap<>();
                response.put("success", false);
                response.put("message", "Member tidak ditemukan");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            });
    }
    
    @GetMapping("/active")
    public ResponseEntity<Map<String, Object>> getActiveMembers() {
        List<Member> members = memberService.getActiveMembers();
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", members);
        response.put("total", members.size());
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> searchMembers(@RequestParam String name) {
        List<Member> members = memberService.searchMembersByName(name);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", members);
        response.put("total", members.size());
        return ResponseEntity.ok(response);
    }
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> createMember(@Valid @RequestBody Member member) {
        Member savedMember = memberService.saveMember(member);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Member berhasil ditambahkan");
        response.put("data", savedMember);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateMember(
            @PathVariable Long id, 
            @Valid @RequestBody Member member) {
        return memberService.getMemberById(id)
            .map(existingMember -> {
                member.setId(id);
                Member updatedMember = memberService.saveMember(member);
                Map<String, Object> response = new HashMap<>();
                response.put("success", true);
                response.put("message", "Member berhasil diupdate");
                response.put("data", updatedMember);
                return ResponseEntity.ok(response);
            })
            .orElseGet(() -> {
                Map<String, Object> response = new HashMap<>();
                response.put("success", false);
                response.put("message", "Member tidak ditemukan");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            });
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteMember(@PathVariable Long id) {
        return memberService.getMemberById(id)
            .map(member -> {
                memberService.deleteMember(id);
                Map<String, Object> response = new HashMap<>();
                response.put("success", true);
                response.put("message", "Member berhasil dihapus");
                return ResponseEntity.ok(response);
            })
            .orElseGet(() -> {
                Map<String, Object> response = new HashMap<>();
                response.put("success", false);
                response.put("message", "Member tidak ditemukan");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            });
    }
    
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<Map<String, Object>> deactivateMember(@PathVariable Long id) {
        Member member = memberService.deactivateMember(id);
        if (member != null) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Member berhasil dinonaktifkan");
            response.put("data", member);
            return ResponseEntity.ok(response);
        } else {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "Member tidak ditemukan");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }
}
