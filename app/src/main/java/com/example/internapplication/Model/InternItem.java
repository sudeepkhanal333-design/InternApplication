package com.example.internapplication.Model;

import java.util.Locale;

public class InternItem {

    private int id;
    private String title;
    private String role;
    private String company;
    private String location;
    private String description;
    private String tag;
    private String stipend;
    private String duration;
    private int color;
    private int iconRes;

    private static final int[] PALETTE = {
            0xFF2563EB, 0xFF0F766E, 0xFF7C3AED, 0xFFDB2777,
            0xFFEA580C, 0xFF0891B2, 0xFF4D7C0F, 0xFF4338CA
    };

    public InternItem() {
        this.color = PALETTE[0];
    }

    public InternItem(String title, String company, String location, String description) {
        this.title = title;
        this.role = "";
        this.company = company;
        this.location = location;
        this.description = description;
        this.color = pickColor(company);
    }

    public InternItem(int id, String title, String company, String location, String description) {
        this.id = id;
        this.title = title;
        this.role = "";
        this.company = company;
        this.location = location;
        this.description = description;
        this.color = pickColor(company);
    }

    public InternItem(int id, String title, String company, String location,
                      String description, String tag, String stipend, String duration) {
        this.id = id;
        this.title = title;
        this.role = "";
        this.company = company;
        this.location = location;
        this.description = description;
        this.tag = tag;
        this.stipend = stipend;
        this.duration = duration;
        this.color = pickColor(company);
    }

    private static int pickColor(String key) {
        if (key == null || key.isEmpty()) {
            return PALETTE[0];
        }
        return PALETTE[Math.abs(key.hashCode()) % PALETTE.length];
    }

    public String getInitials() {
        if (company == null || company.isEmpty()) {
            return "IN";
        }
        String trimmed = company.trim();
        String[] parts = trimmed.split("\\s+");
        if (parts.length == 1) {
            return parts[0].substring(0, 1).toUpperCase(Locale.ROOT);
        }
        return (parts[0].substring(0, 1) + parts[1].substring(0, 1)).toUpperCase(Locale.ROOT);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
        this.color = pickColor(company);
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public String getStipend() {
        return stipend;
    }

    public void setStipend(String stipend) {
        this.stipend = stipend;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public int getColor() {
        return color;
    }

    public void setColor(int color) {
        this.color = color;
    }

    public int getIconRes() {
        return iconRes;
    }

    public void setIconRes(int iconRes) {
        this.iconRes = iconRes;
    }
}
