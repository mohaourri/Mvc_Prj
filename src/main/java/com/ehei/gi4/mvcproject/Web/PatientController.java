package com.ehei.gi4.mvcproject.Web;

import com.ehei.gi4.mvcproject.Entities.Patient;
import com.ehei.gi4.mvcproject.Repository.PatientRepository;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller

public class PatientController {
    private final PatientRepository patientRepository;
    public PatientController(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }
    @GetMapping(path = "/user/index")
    public String patient ( Model model ,
                            @RequestParam( name="page",defaultValue = "0") int page,
                            @RequestParam( name="size",defaultValue = "5")int size,
                            @RequestParam( name="Keyword",defaultValue = "")String Keyword) {
        Page<Patient>Pagepatients=patientRepository.findByNomContains(Keyword,PageRequest.of(page,size));
        model.addAttribute("patients", Pagepatients.getContent());
        model.addAttribute("pages",new int [Pagepatients.getTotalPages()] );
        model.addAttribute("Keyword",Keyword);
        model.addAttribute("Currentepage",page);
        return "patients";
    }

    @GetMapping("/admin/delete")
    public String delete(@RequestParam int id,
                         @RequestParam (defaultValue = "") String Keyword,
                         @RequestParam(defaultValue = "0") int page) {
        patientRepository.deleteById(id);
        return "redirect:/user/index?page=" + page + "&Keyword=" + Keyword;
    }

    @GetMapping("/")
    public String home() {
        return "home";
    }


    @GetMapping("/patientsjson")
    @ResponseBody
    public List<Patient> getPatients() {
        return patientRepository.findAll();
    }

    @GetMapping("/admin/formPatient")
    public String formPatient(Model model) {
        model.addAttribute("patient", new Patient());
        return "formPatient";
    }
    @PostMapping("/admin/savePatient")
    public String savePatient(Model model, @Valid Patient patient, BindingResult bindingResult, @RequestParam(defaultValue = "")  String keyword, @RequestParam(defaultValue="0") int page) {
        if (bindingResult.hasErrors()) {
            return "formPatient";
        }
        model.addAttribute("page", page);
        model.addAttribute("keyword", keyword);

        patientRepository.save(patient);
        return "redirect:/user/index?page=" + page + "&Keyword=" + keyword;
    }
    @GetMapping ("/admin/editPatient")
    public String editPatient(Model model,int id,String Keyword,int page ) {

        Patient patient=patientRepository.findById(id).orElse(null);
        if (patient==null) throw new RuntimeException("Patient not found");


        model.addAttribute("patient", patient);
        model.addAttribute("keyword", Keyword);
        model.addAttribute("page", page);
        return "editPatient";
    }
}
