package com.zzyl.nursing.controller;

import com.zzyl.common.annotation.Log;
import com.zzyl.common.core.controller.BaseController;
import com.zzyl.common.core.domain.R;
import com.zzyl.common.core.page.TableDataInfo;
import com.zzyl.common.enums.BusinessType;
import com.zzyl.common.utils.poi.ExcelUtil;
import com.zzyl.nursing.domain.NursingPlan;
import com.zzyl.nursing.service.INursingPlanService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 护理计划Controller
 *
 * @author ruoyi
 * @date 2025-08-30
 */
@RestController
@RequestMapping("/nursing/plan")
@Api(tags = "护理计划管理", description = "护理计划相关接口")
public class NursingPlanController extends BaseController {
    @Autowired
    private INursingPlanService nursingPlanService;

    /**
     * 查询护理计划列表
     */
    @PreAuthorize("@ss.hasPermi('nursing:plan:list')")
    @GetMapping("/list")
    @ApiOperation(value = "查询护理计划列表", notes = "根据条件查询护理计划列表")
    public TableDataInfo<NursingPlan> list(
            @ApiParam(name = "nursingPlan", value = "护理计划查询条件", required = false)
            NursingPlan nursingPlan) {
        startPage();
        List<NursingPlan> list = nursingPlanService.selectNursingPlanList(nursingPlan);
        return getDataTable(list);
    }

    /**
     * 导出护理计划列表
     */
    @PreAuthorize("@ss.hasPermi('nursing:plan:export')")
    @Log(title = "护理计划", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ApiOperation(value = "导出护理计划列表", notes = "导出护理计划数据到Excel文件")
    public void export(
            HttpServletResponse response,
            @ApiParam(name = "nursingPlan", value = "护理计划查询条件", required = false)
            @RequestBody(required = false) NursingPlan nursingPlan) {
        List<NursingPlan> list = nursingPlanService.selectNursingPlanList(nursingPlan);
        ExcelUtil<NursingPlan> util = new ExcelUtil<NursingPlan>(NursingPlan.class);
        util.exportExcel(response, list, "护理计划数据");
    }

    /**
     * 获取护理计划详细信息
     */
    @PreAuthorize("@ss.hasPermi('nursing:plan:query')")
    @GetMapping(value = "/{id}")
    @ApiOperation(value = "获取护理计划详细信息", notes = "根据id获取护理计划详细信息")
    public R<NursingPlan> getInfo(
            @ApiParam(name = "id", value = "护理计划id", required = true)
            @PathVariable("id") Integer id) {
        return R.ok(nursingPlanService.selectNursingPlanById(id));
    }

    /**
     * 新增护理计划
     */
    @PreAuthorize("@ss.hasPermi('nursing:plan:add')")
    @Log(title = "护理计划", businessType = BusinessType.INSERT)
    @PostMapping
    @ApiOperation(value = "新增护理计划", notes = "新增一条护理计划信息")
    public R<String> add(
            @ApiParam(name = "nursingPlan", value = "护理计划信息", required = true)
            @RequestBody NursingPlan nursingPlan) {
        return R.okOrFail(nursingPlanService.insertNursingPlan(nursingPlan));
    }

    /**
     * 修改护理计划
     */
    @PreAuthorize("@ss.hasPermi('nursing:plan:edit')")
    @Log(title = "护理计划", businessType = BusinessType.UPDATE)
    @PutMapping
    @ApiOperation(value = "修改护理计划", notes = "修改护理计划信息")
    public R<String> edit(
            @ApiParam(name = "nursingPlan", value = "护理计划信息", required = true)
            @RequestBody NursingPlan nursingPlan) {
        return R.okOrFail(nursingPlanService.updateNursingPlan(nursingPlan));
    }

    /**
     * 删除护理计划
     */
    @PreAuthorize("@ss.hasPermi('nursing:plan:remove')")
    @Log(title = "护理计划", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    @ApiOperation(value = "删除护理计划", notes = "根据id数组批量删除护理计划")
    public R<String> remove(
            @ApiParam(name = "ids", value = "护理计划id数组", required = true)
            @PathVariable Integer[] ids) {
        return R.okOrFail(nursingPlanService.deleteNursingPlanByIds(ids));
    }

}
