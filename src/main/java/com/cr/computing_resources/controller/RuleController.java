package com.cr.computing_resources.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cr.computing_resources.common.RequireRole;
import com.cr.computing_resources.common.Result;
import com.cr.computing_resources.dto.RuleAddDTO;
import com.cr.computing_resources.dto.RuleUpdateDTO;
import com.cr.computing_resources.entity.Rule;
import com.cr.computing_resources.exception.BusinessException;
import com.cr.computing_resources.service.RuleService;
import com.cr.computing_resources.vo.RuleVO;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/rule")
public class RuleController {

    private final RuleService ruleService;

    public RuleController(RuleService ruleService) {
        this.ruleService = ruleService;
    }

    @GetMapping("/list")
    public Result<List<RuleVO>> list() {
        List<Rule> rules = ruleService.list();
        List<RuleVO> vos = rules.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    @GetMapping("/detail/{id}")
    public Result<RuleVO> detail(@PathVariable String id) {
        Rule rule = ruleService.getById(id);
        if (rule == null) {
            throw new BusinessException("计费规则不存在");
        }
        return Result.success(convertToVO(rule));
    }

    @GetMapping("/getByEquipmentType/{equipmentType}")
    public Result<RuleVO> getByEquipmentType(@PathVariable String equipmentType) {
        Rule rule = ruleService.getOne(
                new QueryWrapper<Rule>().eq("equipment_type", equipmentType)
        );
        if (rule == null) {
            throw new BusinessException("该设备类型暂无计费规则");
        }
        return Result.success(convertToVO(rule));
    }

    @PostMapping("/add")
    @RequireRole("ADMIN")
    public Result<Void> add(@Valid @RequestBody RuleAddDTO dto) {
        Rule existing = ruleService.getById(dto.getRuleId());
        if (existing != null) {
            throw new BusinessException("计费规则编号已存在");
        }
        Rule rule = new Rule();
        BeanUtils.copyProperties(dto, rule);
        ruleService.save(rule);
        return Result.success();
    }

    @PutMapping("/update")
    @RequireRole("ADMIN")
    public Result<Void> update(@Valid @RequestBody RuleUpdateDTO dto) {
        Rule existing = ruleService.getById(dto.getRuleId());
        if (existing == null) {
            throw new BusinessException("计费规则不存在");
        }
        Rule rule = new Rule();
        BeanUtils.copyProperties(dto, rule);
        ruleService.updateById(rule);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    @RequireRole("ADMIN")
    public Result<Void> delete(@PathVariable String id) {
        Rule existing = ruleService.getById(id);
        if (existing == null) {
            throw new BusinessException("计费规则不存在");
        }
        ruleService.removeById(id);
        return Result.success();
    }

    private RuleVO convertToVO(Rule rule) {
        RuleVO vo = new RuleVO();
        BeanUtils.copyProperties(rule, vo);
        return vo;
    }
}
