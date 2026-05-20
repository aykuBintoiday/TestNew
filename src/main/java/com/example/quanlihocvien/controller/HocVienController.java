package com.example.quanlihocvien.controller;

import com.example.quanlihocvien.dto.HocVienForm;
import com.example.quanlihocvien.model.HocVien;
import com.example.quanlihocvien.repository.HoanthanhkhoahocRepository;
import com.example.quanlihocvien.repository.HocvienRepository;
import com.example.quanlihocvien.repository.KhoahocRepository;
import com.example.quanlihocvien.repository.LinhvucRepository;
import com.example.quanlihocvien.repository.VieclamRepository;
import com.example.quanlihocvien.service.HocVienService;

import javax.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class HocVienController {
    private final HocVienService hocVienService;
    private final HocvienRepository hocVienRepository;
    private final HoanthanhkhoahocRepository hoanThanhKhoaHocRepository;
    private final KhoahocRepository khoaHocRepository;
    private final LinhvucRepository linhVucRepository;
    private final VieclamRepository viecLamRepository;

    public HocVienController(HocVienService hocVienService, HocvienRepository hocvienRepository,
            HoanthanhkhoahocRepository hoanthanhkhoahocRepository, KhoahocRepository khoahocRepository,
            LinhvucRepository linhvucRepository, VieclamRepository vieclamRepository) {
        this.hocVienService = hocVienService;
        this.hocVienRepository = hocvienRepository;
        this.hoanThanhKhoaHocRepository = hoanthanhkhoahocRepository;
        this.khoaHocRepository = khoahocRepository;
        this.linhVucRepository = linhvucRepository;
        this.viecLamRepository = vieclamRepository;
    }

    @GetMapping("/")
    public String danhSach(Model model) {
        model.addAttribute("hocviens", hocVienService.findAll());
        return "danhsach";
    }

    @GetMapping("/them")
    public String showForm(Model model) {
        model.addAttribute("hocVienForm", new HocVienForm());
        model.addAttribute("khoaHocs", khoaHocRepository.findAll());
        return "form-sinhvien";
    }

    @PostMapping("/luu")
    public String saveForm(@Valid @ModelAttribute("hocVienForm") HocVienForm form,
                           BindingResult result,
                           Model model) {

        if (result.hasErrors()) {
            model.addAttribute("khoaHocs", khoaHocRepository.findAll());
            return "form-sinhvien";
        }

        hocVienService.save(form);
        return "redirect:/";
    }

    @GetMapping("/sua/{soCCCD}")
    public String showEditForm(@PathVariable String soCCCD, Model model) {
        HocVien hocVien = hocVienService.findById(soCCCD).orElse(null);

        if (hocVien == null) {
            return "redirect:/";
        }

        model.addAttribute("hocVien", hocVien);
        return "sua-sinhvien";
    }

    @PostMapping("/capnhat/{soCCCD}")
    public String updateStudent(@PathVariable String soCCCD,
                                @ModelAttribute HocVien hocVien) {
        hocVienService.update(soCCCD, hocVien);
        return "redirect:/";
    }

    @GetMapping("/xoa/{soCCCD}")
    public String deleteStudent(@PathVariable String soCCCD) {
        hocVienService.delete(soCCCD);
        return "redirect:/";
    }

    @GetMapping("/timkiem-coban")
public String showSearchBasic() {
    return "timkiem-coban";
}

@GetMapping("/timkiem-coban/ketqua")
public String searchBasic(@RequestParam String keyword, Model model) {
    model.addAttribute("keyword", keyword);
    model.addAttribute("results", hocVienRepository.searchBasic(keyword));
    return "timkiem-coban";
}

@GetMapping("/timkiem-totnghiep-vieclam")
public String showSearchGraduationAndJob() {
    return "timkiem-totnghiep-vieclam";
}

@GetMapping("/timkiem-totnghiep-vieclam/ketqua")
public String searchGraduationAndJob(@RequestParam String keyword, Model model) {
    model.addAttribute("keyword", keyword);
    model.addAttribute("results", hoanThanhKhoaHocRepository.searchGraduationAndJob(keyword));
    return "timkiem-totnghiep-vieclam";
}
}
