package com.astrocheck.PanweAstro;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/astro") // 🌟 Base Path က ဒါဖြစ်တယ်
@CrossOrigin(origins = "*")
public class PanweAstroController {
    private final PanweAstroRepository repository;

    public PanweAstroController(PanweAstroRepository repository){
        this.repository = repository;
    }

    //Get all 12 signs
    @GetMapping
    public List<PanweAstro> getAll(){
        return repository.findAll();
    }

    //Get by ID
    @GetMapping("/{id}")
    public PanweAstro getById(@PathVariable Long id){
        return repository.findById(id).orElseThrow();
    }

    //Get by element(4E);
    @GetMapping("/element/{element}")
    public List<PanweAstro> getByElement(@PathVariable String element){
        return repository.findByElement(element);
    }

    @PostMapping
    public PanweAstro create(@RequestBody PanweAstro panweastro){
        return repository.save(panweastro);
    }
}
