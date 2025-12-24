package ru.filatov.webforms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;
import ru.filatov.webforms.dao.AcademicGroupRepository;
import ru.filatov.webforms.entity.AcademicGroup;

import java.util.Optional;

@Controller
public class AcademicGroupController {

    @Autowired
    private AcademicGroupRepository groupRepository;

    @GetMapping("/listgroups")
    public ModelAndView listGroups() {
        ModelAndView mav = new ModelAndView("list-groups");
        mav.addObject("groups", groupRepository.findAll());
        return mav;
    }

    @GetMapping("/addGroupForm")
    public ModelAndView addGroupForm() {
        ModelAndView mav = new ModelAndView("add-group-form");
        AcademicGroup group = new AcademicGroup();
        mav.addObject("group", group);
        return mav;
    }

    @PostMapping("/savegroup")
    public RedirectView saveGroup(@ModelAttribute AcademicGroup group) {
        groupRepository.save(group);
        return new RedirectView("/listgroups");
    }

    @PostMapping("/deletegroup")
    public RedirectView deleteGroup(@ModelAttribute Long groupId) {
        groupRepository.deleteById(groupId);
        return new RedirectView("/listgroups");
    }

    // Обновление (редактирование)
    @GetMapping("/showUpdateGroupForm")
    public ModelAndView showUpdateGroupForm(@RequestParam Long groupId) {
        ModelAndView mav = new ModelAndView("add-group-form");
        Optional<AcademicGroup> optionalGroup = groupRepository.findById(groupId);
        AcademicGroup group = new AcademicGroup();
        if (optionalGroup.isPresent()) {
            group = optionalGroup.get();
        }
        mav.addObject("group", group);
        return mav;
    }

}
