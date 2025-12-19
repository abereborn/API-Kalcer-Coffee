package com.kalcer.api.controller;

import com.kalcer.api.entity.Pegawai;
import com.kalcer.api.entity.User;
import com.kalcer.api.repository.PegawaiRepository;
import com.kalcer.api.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


import java.util.List;

@Controller
public class AuthController {

    private final UserRepository userRepository;
    private final PegawaiRepository pegawaiRepository;

    public AuthController(UserRepository userRepository,
                          PegawaiRepository pegawaiRepository) {
        this.userRepository = userRepository;
        this.pegawaiRepository = pegawaiRepository;
    }

    // ================= LOGIN PAGE =================
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // ================= REGISTER =================
    @PostMapping("/register")
    public String registerProcess(
            @RequestParam String username,
            @RequestParam String password,
            Model model
    ) {
        if (userRepository.findByUsername(username).isPresent()) {
            model.addAttribute("error", "Username sudah digunakan");
            return "login";
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(password); 
        user.setRole("USER");

        userRepository.save(user);

        model.addAttribute("success", "Register berhasil, silakan login");
        return "login";
    }

    // ================= LOGIN PROCESS =================
    @PostMapping("/login")
    public String loginProcess(
            @RequestParam String username,
            @RequestParam String password,
            Model model
    ) {
        return userRepository.findByUsername(username)
                .filter(user -> user.getPassword().equals(password))
                .map(user -> {
                    if ("ADMIN".equalsIgnoreCase(user.getRole())) {
                        return "redirect:/admin/dashboard";
                    } else {
                        return "redirect:/user/dashboard";
                    }
                })
                .orElseGet(() -> {
                    model.addAttribute("error", "Username atau password salah");
                    return "login";
                });
    }

    // ================= USER DASHBOARD =================
    @GetMapping("/user/dashboard")
    public String userDashboard() {
        return "user-dashboard";
    }

    // ================= ADMIN DASHBOARD =================
    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model) {

        List<Pegawai> fullTime =
                pegawaiRepository.findByStatus(Pegawai.Status.FULL_TIME);
        List<Pegawai> partTime =
                pegawaiRepository.findByStatus(Pegawai.Status.PART_TIME);

        model.addAttribute("fullTimeList", fullTime);
        model.addAttribute("partTimeList", partTime);

        return "admin-dashboard";
    }

    // ================= TAMBAH PEGAWAI =================
@PostMapping("/admin/pegawai/add")
public String tambahPegawai(
        @RequestParam String nama,
        @RequestParam String jabatan,
        @RequestParam int umur,
        @RequestParam String domisili,
        @RequestParam Pegawai.Status status,
        RedirectAttributes ra
) {
    Pegawai pegawai = new Pegawai();
    pegawai.setNama(nama);
    pegawai.setJabatan(jabatan);
    pegawai.setUmur(umur);
    pegawai.setDomisili(domisili);
    pegawai.setStatus(status);

    pegawaiRepository.save(pegawai);

    ra.addFlashAttribute("success", "Pegawai berhasil ditambahkan");
    return "redirect:/admin/dashboard";
}

    // ================= HAPUS PEGAWAI =================
@PostMapping("/admin/pegawai/delete/{id}")
public String hapusPegawai(@PathVariable Long id, RedirectAttributes ra) {
    pegawaiRepository.deleteById(id);
    ra.addFlashAttribute("success", "Pegawai berhasil dihapus");
    return "redirect:/admin/dashboard";
}


    // ================= FORM EDIT PEGAWAI =================
@GetMapping("/admin/pegawai/edit/{id}")
public String editPegawaiForm(@PathVariable Long id, Model model) {

    Pegawai pegawai = pegawaiRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("ID Pegawai tidak ditemukan"));

    model.addAttribute("pegawai", pegawai);

    return "edit-pegawai";
}

// ================= UPDATE PEGAWAI =================
@PostMapping("/admin/pegawai/update")
public String updatePegawai(
        @RequestParam Long id,
        @RequestParam String nama,
        @RequestParam String jabatan,
        @RequestParam int umur,
        @RequestParam String domisili,
        @RequestParam Pegawai.Status status,
        RedirectAttributes ra
) {
    Pegawai pegawai = pegawaiRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("ID Pegawai tidak ditemukan"));

    pegawai.setNama(nama);
    pegawai.setJabatan(jabatan);
    pegawai.setUmur(umur);
    pegawai.setDomisili(domisili);
    pegawai.setStatus(status);

    pegawaiRepository.save(pegawai);

    ra.addFlashAttribute("success", "Data pegawai berhasil diupdate");
    return "redirect:/admin/dashboard";
}


}
