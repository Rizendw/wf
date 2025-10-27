package com.mountblue.wellfoundclone.service;

import com.mountblue.wellfoundclone.model.Skill;
import com.mountblue.wellfoundclone.repository.SkillRepository;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
public class SkillService {
    private final SkillRepository skillRepository;

    public SkillService(SkillRepository skillRepository) {
        this.skillRepository = skillRepository;
    }

    Optional<Skill> findByNameIgnoreCase(String name) {
        return skillRepository.findByNameIgnoreCase(name);
    }

    public void save(Skill skill) {
        skillRepository.save(skill);
    }

    public Set<Skill> save(Set<String> skills) {
        Set<Skill> saveSkills = new HashSet<>();

       for (String skill : skills) {
           skill = skill.trim();
           if (skill.isEmpty()) {continue;}
           Skill savedSkill = skillRepository.findByNameIgnoreCase(skill).orElse(null);
           if (savedSkill == null) {
               savedSkill = new Skill();
               savedSkill.setName(skill);
               savedSkill =  skillRepository.save(savedSkill);
           }
           saveSkills.add(savedSkill);
       }
       return saveSkills;
    }
}
