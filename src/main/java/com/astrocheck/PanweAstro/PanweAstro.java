package com.astrocheck.PanweAstro;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "panweastro")
public class PanweAstro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String nameMm;

    private String element;
    private String elementMm;

    private String symbol;
    private String dataRange;

    private String description;
    @Column(columnDefinition = "TEXT")
    private String descriptionMm;

    // 🌟 🆕 "Reveal Your Real Self" အတွက် Field အသစ် ၆ ခု တိုးလိုက်ခြင်း
    private String title;         // Eng Title (e.g., The Fearless Trailblazer)
    private String titleMm;       // MM Title (e.g., မိဿရာသီ - သတ်မှတ်ချက်)

    @Column(columnDefinition = "TEXT")
    private String strength;      // Eng Strength

    @Column(columnDefinition = "TEXT")
    private String strengthMm;    // MM Strength

    @Column(columnDefinition = "TEXT")
    private String weakness;      // Eng Weakness (Blind spot)

    @Column(columnDefinition = "TEXT")
    private String weaknessMm;    // MM Weakness (Blind spot)

    // Default Constructor
    public PanweAstro() {}

    // 🌟 DataLoader အတွက် Constructor အသစ် (Field အသစ်များ အားလုံး ပါဝင်ပြီးသားဖြစ်သည်)
    public PanweAstro(String name, String nameMm, String element, String elementMm, String symbol,
                      String dataRange, String description, String descriptionMm,
                      String title, String titleMm, String strength, String strengthMm,
                      String weakness, String weaknessMm) {
        this.name = name;
        this.nameMm = nameMm;
        this.element = element;
        this.elementMm = elementMm;
        this.symbol = symbol;
        this.dataRange = dataRange;
        this.description = description;
        this.descriptionMm = descriptionMm;
        this.title = title;
        this.titleMm = titleMm;
        this.strength = strength;
        this.strengthMm = strengthMm;
        this.weakness = weakness;
        this.weaknessMm = weaknessMm;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PanweAstro that = (PanweAstro) o;
        return Objects.equals(id, that.id) &&
                Objects.equals(name, that.name) &&
                Objects.equals(nameMm, that.nameMm) &&
                Objects.equals(element, that.element) &&
                Objects.equals(elementMm, that.elementMm) &&
                Objects.equals(symbol, that.symbol) &&
                Objects.equals(dataRange, that.dataRange) &&
                Objects.equals(description, that.description) &&
                Objects.equals(descriptionMm, that.descriptionMm) &&
                Objects.equals(title, that.title) &&
                Objects.equals(titleMm, that.titleMm) &&
                Objects.equals(strength, that.strength) &&
                Objects.equals(strengthMm, that.strengthMm) &&
                Objects.equals(weakness, that.weakness) &&
                Objects.equals(weaknessMm, that.weaknessMm);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, nameMm, element, elementMm, symbol, dataRange,
                description, descriptionMm, title, titleMm, strength, strengthMm, weakness, weaknessMm);
    }

    // --- 🌟 GETTERS AND SETTERS အားလုံး (အသစ်ရော အဟောင်းရော ပါပြီးသားပါ) ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getNameMm() { return nameMm; }
    public void setNameMm(String nameMm) { this.nameMm = nameMm; }

    public String getElement() { return element; }
    public void setElement(String element) { this.element = element; }

    public String getElementMm() { return elementMm; }
    public void setElementMm(String elementMm) { this.elementMm = elementMm; }

    public String getSymbol() { return symbol; }
    public void setSymbol(String symbol) { this.symbol = symbol; }

    public String getDataRange() { return dataRange; }
    public void setDataRange(String dataRange) { this.dataRange = dataRange; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getDescriptionMm() { return descriptionMm; }
    public void setDescriptionMm(String descriptionMm) { this.descriptionMm = descriptionMm; }

    // New Getters & Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getTitleMm() { return titleMm; }
    public void setTitleMm(String titleMm) { this.titleMm = titleMm; }

    public String getStrength() { return strength; }
    public void setStrength(String strength) { this.strength = strength; }

    public String getStrengthMm() { return strengthMm; }
    public void setStrengthMm(String strengthMm) { this.strengthMm = strengthMm; }

    public String getWeakness() { return weakness; }
    public void setWeakness(String weakness) { this.weakness = weakness; }

    public String getWeaknessMm() { return weaknessMm; }
    public void setWeaknessMm(String weaknessMm) { this.weaknessMm = weaknessMm; }
}