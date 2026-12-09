package com.example.internapplication.data;

import com.example.internapplication.Model.InternItem;

import java.util.ArrayList;
import java.util.List;

/**
 * In-memory sample data so the app works completely offline.
 */
public final class InternshipRepository {

    private InternshipRepository() {
    }

    public static List<InternItem> getAll() {
        List<InternItem> items = new ArrayList<>();

        items.add(new InternItem(
                1,
                "PHP Developer Intern", "Bihani Tech", "Chitwan, Nawalpur",
                "Work with a friendly team building web applications using PHP, Laravel and MySQL. "
                        + "Learn real project workflows, code reviews and deployment basics.",
                "REMOTE", "Rs 8,000/mo", "3 months"));

        items.add(new InternItem(
                2,
                "UI/UX Design Intern", "SK Teck", "Gaindakot, Nawalpur",
                "Design clean, modern screens for mobile and web using Figma. "
                        + "Practice wireframes, prototypes and user flows with senior designers.",
                "ON-SITE", "Rs 10,000/mo", "3 months"));

        items.add(new InternItem(
                3,
                "Flutter Developer Intern", "Lumbini Soft", "Bharatpur, Chitwan",
                "Build cross-platform mobile apps with Flutter and Dart. "
                        + "Get hands-on with widgets, state management and app publishing.",
                "MIXED", "Rs 12,000/mo", "4 months"));

        items.add(new InternItem(
                4,
                "Marketing Intern", "Growth Nepal", "Butwal, Rupandehi",
                "Support digital marketing campaigns, content creation and analytics. "
                        + "Learn SEO, social media growth and campaign reporting.",
                "REMOTE", "Rs 6,000/mo", "2 months"));

        items.add(new InternItem(
                5,
                "Laravel Backend Intern", "Yeti Web Studio", "Kathmandu",
                "Develop REST APIs and admin panels in Laravel. "
                        + "Practice database design, authentication, validation and testing.",
                "ON-SITE", "Rs 15,000/mo", "6 months"));

        items.add(new InternItem(
                6,
                "Data Entry Intern", "Jeevan Bikash", "Chitwan, Nawalpur",
                "Handle records, verify data and maintain reports with reliable accuracy. "
                        + "Learn how a local office keeps its data organised.",
                "PART-TIME", "Rs 5,000/mo", "2 months"));

        items.add(new InternItem(
                7,
                "Android Developer Intern", "Himalayan Apps", "Pokhara, Kaski",
                "Ship features in a real Android app using Java and Kotlin. "
                        + "Work with REST APIs, Material UI and Play Store releases.",
                "HYBRID", "Rs 10,000/mo", "3 months"));

        items.add(new InternItem(
                8,
                "Content Writing Intern", "Kathmandu Post Digital", "Kathmandu",
                "Write short, clear stories on technology, startups and student life. "
                        + "Learn editing, SEO basics and fact-checking from working journalists.",
                "REMOTE", "Rs 7,000/mo", "2 months"));

        items.add(new InternItem(
                9,
                "Graphic Design Intern", "Namaste Prints", "Birgunj, Parsa",
                "Create social media creatives, posters and brand kits. "
                        + "Get feedback from a small studio team and build a portfolio.",
                "ON-SITE", "Rs 8,500/mo", "3 months"));

        return items;
    }
}
