package com.busanit501.real_first_project.controller;

import com.busanit501.real_first_project.dto.InquiryDTO;
import com.busanit501.real_first_project.dto.InquiryListReplyCountDTO;
import com.busanit501.real_first_project.dto.PageRequestDTO;
import com.busanit501.real_first_project.dto.PageResponseDTO;
import com.busanit501.real_first_project.service.InquiryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/inquiry")
@Log4j2
@RequiredArgsConstructor
public class InquiryController {

    private final InquiryService inquiryService;

    // 1. 문의사항 목록 (답변 개수 포함 버전)
    @GetMapping("/list")
    public String list(PageRequestDTO pageRequestDTO, Model model) {
        log.info(">>>> Inquiry list 진입...");
        // Board처럼 답변 개수가 같이 나오는 DTO 리스트를 사용합니다.
        PageResponseDTO<InquiryListReplyCountDTO> responseDTO = inquiryService.listWithReplyCount(pageRequestDTO);
        model.addAttribute("responseDTO", responseDTO);
        return "inquiry/list";
    }

    // 2. 문의사항 등록 화면
    @GetMapping("/register")
    public String registerGet() {
        return "inquiry/register";
    }

    // 3. 문의사항 등록 처리
    @PostMapping("/register")
    public String registerPost(@Valid InquiryDTO inquiryDTO,
                               BindingResult bindingResult,
                               Model model) {

        System.out.println("🔥 컨트롤러 들어옴");
        System.out.println("🔥 DTO 값: " + inquiryDTO);
        System.out.println("🔥 에러 여부: " + bindingResult.hasErrors());
        System.out.println("🔥 에러 내용: " + bindingResult.getAllErrors());

        if(bindingResult.hasErrors()) {
            model.addAttribute("errors", bindingResult.getAllErrors());
            return "inquiry/register";
        }

        Long ino = inquiryService.register(inquiryDTO);
        System.out.println("🔥 저장된 ino: " + ino);

        return "redirect:/inquiry/list";
    }

    // 4. 상세 조회 및 수정 화면 (ino 사용)
    @GetMapping({"/read", "/modify"})
    public void read(@RequestParam("ino") Long ino, PageRequestDTO pageRequestDTO, Model model) {
        log.info(">>>> Inquiry read/modify - ino: " + ino);
        InquiryDTO inquiryDTO = inquiryService.readOne(ino);
        model.addAttribute("dto", inquiryDTO);
    }

    // 5. 수정 처리
    @PostMapping("/modify")
    public String modify(@Valid InquiryDTO inquiryDTO, BindingResult bindingResult, PageRequestDTO pageRequestDTO, RedirectAttributes redirectAttributes) {
        if(bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("errors", bindingResult.getAllErrors());
            redirectAttributes.addAttribute("ino", inquiryDTO.getIno());
            return "redirect:/inquiry/modify?" + pageRequestDTO.getLink();
        }
        inquiryService.modify(inquiryDTO);
        redirectAttributes.addFlashAttribute("result", "modified");
        redirectAttributes.addAttribute("ino", inquiryDTO.getIno());
        return "redirect:/inquiry/read";
    }

    // 6. 삭제 처리
    @PostMapping("/remove")
    public String remove(@RequestParam("ino") Long ino, RedirectAttributes redirectAttributes) {
        inquiryService.remove(ino);
        redirectAttributes.addFlashAttribute("result", "removed");
        return "redirect:/inquiry/list";
    }
}