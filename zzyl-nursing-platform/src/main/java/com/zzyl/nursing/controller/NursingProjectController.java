package com.zzyl.nursing.controller;

import com.zzyl.common.annotation.Log;
import com.zzyl.common.core.controller.BaseController;
import com.zzyl.common.core.domain.R;
import com.zzyl.common.core.page.TableDataInfo;
import com.zzyl.common.enums.BusinessType;
import com.zzyl.common.utils.poi.ExcelUtil;
import com.zzyl.nursing.domain.NursingProject;
import com.zzyl.nursing.service.INursingProjectService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 护理项目Controller
 *
 * @author ruoyi
 * @date 2025-08-28
 */
@RestController
@RequestMapping("/nursing/project")
@Api(tags = "护理项目管理")
public class NursingProjectController extends BaseController {
    @Autowired
    private INursingProjectService nursingProjectService;

    /**
     * 查询护理项目列表
     */
    @PreAuthorize("@ss.hasPermi('nursing:project:list')")
    @GetMapping("/list")
    @ApiOperation(value = "查询护理项目列表", notes = "根据条件查询护理项目列表")
    public TableDataInfo<NursingProject> list(
            @ApiParam(name = "nursingProject", value = "护理项目查询条件", required = false)
            NursingProject nursingProject) {
        startPage();
        List<NursingProject> list = nursingProjectService.selectNursingProjectList(nursingProject);
        return getDataTable(list);
    }

    /**
     * 导出护理项目列表
     */
    @PreAuthorize("@ss.hasPermi('nursing:project:export')")
    @Log(title = "护理项目", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ApiOperation(value = "导出护理项目列表", notes = "导出护理项目数据到Excel文件")
    public void export(
            HttpServletResponse response,
            @ApiParam(name = "nursingProject", value = "护理项目导出条件", required = false)
            @RequestBody NursingProject nursingProject) {
        List<NursingProject> list = nursingProjectService.selectNursingProjectList(nursingProject);
        ExcelUtil<NursingProject> util = new ExcelUtil<NursingProject>(NursingProject.class);
        util.exportExcel(response, list, "护理项目数据");
    }

    /**
     * 获取护理项目详细信息
     */
    @PreAuthorize("@ss.hasPermi('nursing:project:query')")
    @GetMapping(value = "/{id}")
    @ApiOperation(value = "获取护理项目详细信息", notes = "根据id获取护理项目详细信息")
    public R<NursingProject> getInfo(
            @ApiParam(name = "id", value = "护理项目唯一标识符", required = true)
            @PathVariable("id") Long id) {
        return R.ok(nursingProjectService.selectNursingProjectById(id));
    }

    /**
     * 新增护理项目
     */
    @PreAuthorize("@ss.hasPermi('nursing:project:add')")
    @Log(title = "护理项目", businessType = BusinessType.INSERT)
    @PostMapping
    @ApiOperation(value = "新增护理项目", notes = "新增一条护理项目信息")
    public R<String> add(
            @ApiParam(name = "nursingProject", value = "待新增的护理项目信息", required = true)
            @RequestBody NursingProject nursingProject) {
        int i = nursingProjectService.insertNursingProject(nursingProject);
        return i > 0 ? R.ok() : R.fail();
    }

    /**
     * 修改护理项目
     */
    @PreAuthorize("@ss.hasPermi('nursing:project:edit')")
    @Log(title = "护理项目", businessType = BusinessType.UPDATE)
    @PutMapping
    @ApiOperation(value = "修改护理项目", notes = "修改护理项目信息")
    public R<String> edit(
            @ApiParam(name = "nursingProject", value = "更新后的护理项目信息", required = true)
            @RequestBody NursingProject nursingProject) {
        return R.okOrFail(nursingProjectService.updateNursingProject(nursingProject));
    }

    /**
     * 删除护理项目
     */
    @PreAuthorize("@ss.hasPermi('nursing:project:remove')")
    @Log(title = "护理项目", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    @ApiOperation(value = "删除护理项目", notes = "根据id数组批量删除护理项目")
    public R<String> remove(
            @ApiParam(name = "ids", value = "需要删除的护理项目ID数组", required = true)
            @PathVariable Long[] ids) {
        return R.okOrFail(nursingProjectService.deleteNursingProjectByIds(ids));
    }

}
