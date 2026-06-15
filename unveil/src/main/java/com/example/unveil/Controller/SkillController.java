package com.example.unveil.Controller;


import com.example.unveil.DTO.SkillDTO.SkillRequestDTO;
import com.example.unveil.DTO.SkillDTO.SkillResponseDTO;
import com.example.unveil.Service.SkillService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class SkillController {

    private final SkillService skillService;

    public SkillController(SkillService skillService)
    {
        this.skillService = skillService;
    }

    @PostMapping("/add/{userId}")
    public ResponseEntity<SkillResponseDTO> addskill(@PathVariable Long userId, @RequestBody SkillRequestDTO dto)
    {
        SkillResponseDTO skilldto = skillService.adduser(userId,dto);
        return ResponseEntity.ok(skilldto);
    }

    @GetMapping("/get/{userId}")
    public ResponseEntity<List<SkillResponseDTO>> getSkillByUserId(@PathVariable Long userId)
    {
        List<SkillResponseDTO> skill = skillService.getSkillByUserId(userId);
        return ResponseEntity.ok(skill);
    }

    @DeleteMapping("/delete/{skillId}")
    public String DeleteById(@PathVariable Long skillId)
    {
        return skillService.deleteSkillById(skillId);
    }

    @PutMapping("/update/{skillId}")
    public ResponseEntity<SkillResponseDTO> updateSkillById(@PathVariable Long skillId,@RequestBody SkillRequestDTO dto)
    {
        SkillResponseDTO skill = skillService.updateSkillById(skillId,dto);
        return ResponseEntity.ok(skill);
    }
}
