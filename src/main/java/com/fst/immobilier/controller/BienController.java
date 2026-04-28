package com.fst.immobilier.controller;


import java.io.File;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.fst.immobilier.entity.Bien;
import com.fst.immobilier.entity.PhotoBien;
import com.fst.immobilier.entity.StatutBien;
import com.fst.immobilier.service.BienService;

@Controller
@RequestMapping("/biens")
public class BienController {

    private final BienService service;

    public BienController(BienService service) {
        this.service = service;
    }

    
    // 🔹 Liste
    @GetMapping
    public String list(Model model) {
        model.addAttribute("biens", service.getAll());
        return "biens/list";
    }

    // 🔹 Form ajout
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("bien", new Bien());
        model.addAttribute("statuts", StatutBien.values());
        return "biens/form";
    }

    // 🔹 Enregistrer (ajout + modif)
    @PostMapping
    public String save(@ModelAttribute Bien bien) {
        service.save(bien);
        return "redirect:/biens";
    }

    // 🔹 Form modifier
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("bien", service.getById(id));
        model.addAttribute("statuts", StatutBien.values());
        return "biens/form";
    }

    // 🔹 Supprimer
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/biens";
    }
    
    @PostMapping("/upload/{id}")
    public String upload(@PathVariable Long id,
                         @RequestParam("file") MultipartFile file) throws Exception {

        Bien bien = service.getById(id);

        // 📁 dossier upload sécurisé
        String uploadDir = System.getProperty("user.dir") + "/uploads/";
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();

        // 📄 nom unique fichier
        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

        // 💾 sauvegarde fichier
        String path = uploadDir + fileName;
        file.transferTo(new File(path));

        // 🖼 création photo
        PhotoBien photo = new PhotoBien();
        photo.setNomFichier(fileName);
        photo.setBien(bien);

        bien.getPhotos().add(photo);

        service.save(bien);

        return "redirect:/biens";
    }
    
    @GetMapping("/search")
    public String search(@RequestParam(required = false) String ville,
                         @RequestParam(required = false) Double maxPrix,
                         Model model) {

        List<Bien> result = service.search(ville, maxPrix);

        model.addAttribute("biens", result);

        return "biens/list";
    }
}