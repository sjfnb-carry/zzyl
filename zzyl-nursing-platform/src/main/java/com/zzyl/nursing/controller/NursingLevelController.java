package com.zzyl.nursing.controller;

import com.zzyl.common.annotation.Log;
import com.zzyl.common.core.controller.BaseController;
import com.zzyl.common.core.domain.R;
import com.zzyl.common.core.page.TableDataInfo;
import com.zzyl.common.enums.BusinessType;
import com.zzyl.common.utils.poi.ExcelUtil;
import com.zzyl.nursing.domain.NursingLevel;
import com.zzyl.nursing.service.INursingLevelService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 护理等级Controller
 *
 * @author ruoyi
 * @date 2025-08-30
 */
@RestController
@RequestMapping("/nursing/level")
@Api(tags = "护理等级管理")
public class NursingLevelController extends BaseController {
    @Autowired
    private INursingLevelService nursingLevelService;

    /**
     * 查询护理等级列表
     */
    @PreAuthorize("@ss.hasPermi('nursing:level:list')")
    @GetMapping("/list")
    @ApiOperation(value = "查询护理等级列表", notes = "根据条件查询护理等级列表")
    public TableDataInfo<NursingLevel> list(
            @ApiParam(name = "nursingLevel", value = "护理等级查询条件", required = false)
            NursingLevel nursingLevel) {
        startPage();
        List<NursingLevel> list = nursingLevelService.selectNursingLevelList(nursingLevel);
        return getDataTable(list);
    }

    /**
     * 导出护理等级列表
     */
    @PreAuthorize("@ss.hasPermi('nursing:level:export')")
    @Log(title = "护理等级", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ApiOperation(value = "导出护理等级列表", notes = "导出护理等级数据到Excel文件")
    public void export(
            HttpServletResponse response,
            @ApiParam(name = "nursingLevel", value = "护理等级查询条件", required = false)
            @RequestBody(required = false) NursingLevel nursingLevel) {
        List<NursingLevel> list = nursingLevelService.selectNursingLevelList(nursingLevel);
        ExcelUtil<NursingLevel> util = new ExcelUtil<NursingLevel>(NursingLevel.class);
        util.exportExcel(response, list, "护理等级数据");
    }

    /**
     * 获取护理等级详细信息
     */
    @PreAuthorize("@ss.hasPermi('nursing:level:query')")
    @GetMapping(value = "/{id}")
    @ApiOperation(value = "获取护理等级详细信息", notes = "根据id获取护理等级详细信息")
    public R<NursingLevel> getInfo(
            @ApiParam(name = "id", value = "护理等级id", required = true)
            @PathVariable("id") Long id) {
        return R.ok(nursingLevelService.selectNursingLevelById(id));
    }

    /**
     * 新增护理等级
     */
    @PreAuthorize("@ss.hasPermi('nursing:level:add')")
    @Log(title = "护理等级", businessType = BusinessType.INSERT)
    @PostMapping
    @ApiOperation(value = "新增护理等级", notes = "新增一条护理等级信息")
    public R<String> add(
            @ApiParam(name = "nursingLevel", value = "护理等级信息", required = true)
            @RequestBody NursingLevel nursingLevel) {
        return R.okOrFail(nursingLevelService.insertNursingLevel(nursingLevel));
    }

    /**
     * 修改护理等级
     */
    @PreAuthorize("@ss.hasPermi('nursing:level:edit')")
    @Log(title = "护理等级", businessType = BusinessType.UPDATE)
    @PutMapping
    @ApiOperation(value = "修改护理等级", notes = "修改护理等级信息")
    public R<String> edit(
            @ApiParam(name = "nursingLevel", value = "护理等级信息", required = true)
            @RequestBody NursingLevel nursingLevel) {
        return R.okOrFail(nursingLevelService.updateNursingLevel(nursingLevel));
    }

    /**
     * 删除护理等级
     */
    @PreAuthorize("@ss.hasPermi('nursing:level:remove')")
    @Log(title = "护理等级", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    @ApiOperation(value = "删除护理等级", notes = "根据id数组批量删除护理等级")
    public R<String> remove(
            @ApiParam(name = "ids", value = "护理等级id数组", required = true)
            @PathVariable Long[] ids) {
        return R.okOrFail(nursingLevelService.deleteNursingLevelByIds(ids));
    }
}
