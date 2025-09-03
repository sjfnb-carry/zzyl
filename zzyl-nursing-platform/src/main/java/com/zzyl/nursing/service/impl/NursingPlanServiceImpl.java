package com.zzyl.nursing.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.common.utils.bean.BeanUtils;
import com.zzyl.nursing.domain.NursingPlan;
import com.zzyl.nursing.domain.NursingProjectPlan;
import com.zzyl.nursing.dto.NursingPlanDto;
import com.zzyl.nursing.mapper.NursingPlanMapper;
import com.zzyl.nursing.mapper.NursingProjectPlanMapper;
import com.zzyl.nursing.service.INursingPlanService;
import com.zzyl.nursing.vo.NursingPlanVo;
import com.zzyl.nursing.vo.NursingProjectPlanVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 护理计划Service业务层处理
 *
 * @author ruoyi
 * @date 2025-08-31
 */
@Service
public class NursingPlanServiceImpl extends ServiceImpl<NursingPlanMapper, NursingPlan> implements INursingPlanService {
    @Autowired
    private NursingPlanMapper nursingPlanMapper;
    @Autowired
    private NursingProjectPlanMapper nursingProjectPlanMapper;

    /**
     * 查询护理计划
     *
     * @param id 护理计划主键
     * @return 护理计划
     */
    @Override
    public NursingPlanVo selectNursingPlanById(Integer id) {
        //查询护理计划信息
        NursingPlan nursingPlan = getById(id);
        NursingPlanVo nursingPlanVo = new NursingPlanVo();
        BeanUtils.copyBeanProp(nursingPlanVo, nursingPlan);
        //查询护理计划对应的护理项目信息
        LambdaQueryWrapper<NursingProjectPlan> qw = new LambdaQueryWrapper<>();
        qw.eq(NursingProjectPlan::getPlanId, id);
        List<NursingProjectPlan> nursingProjectPlans = nursingProjectPlanMapper.selectList(qw);
        List<NursingProjectPlanVo> nursingProjectPlanVoList = nursingProjectPlans.stream().map(nursingProjectPlan -> {
            NursingProjectPlanVo nursingProjectPlanVo = new NursingProjectPlanVo();
            BeanUtils.copyBeanProp(nursingProjectPlanVo, nursingProjectPlan);
            nursingProjectPlanVo.setProjectId(String.valueOf(nursingProjectPlan.getProjectId()));
            nursingProjectPlanVo.setExecuteCycle(String.valueOf(nursingProjectPlan.getExecuteCycle()));
            return nursingProjectPlanVo;
        }).collect(Collectors.toList());
        nursingPlanVo.setProjectPlans(nursingProjectPlanVoList);
        return nursingPlanVo;
    }

    /**
     * 查询护理计划列表
     *
     * @param nursingPlan 护理计划
     * @return 护理计划
     */
    @Override
    public List<NursingPlan> selectNursingPlanList(NursingPlan nursingPlan) {
        return nursingPlanMapper.selectNursingPlanList(nursingPlan);
    }

    /**
     * 新增护理计划
     *
     * @param dto 护理计划
     * @return 结果
     */
    @Override
    @Transactional
    public int insertNursingPlan(NursingPlanDto dto) {
        //新增护理计划
        NursingPlan nursingPlan = new NursingPlan();
        BeanUtils.copyBeanProp(nursingPlan, dto);
        int count = nursingPlanMapper.insert(nursingPlan);

        //新增护理计划和护理项目的关联关系数据
        List<NursingProjectPlan> projectPlans = dto.getProjectPlans();
        for (NursingProjectPlan projectPlan : projectPlans) {
            projectPlan.setPlanId(nursingPlan.getId());
            nursingProjectPlanMapper.insert(projectPlan);
        }
        return count > 0 ? 1 : 0;
//        return save(nursingPlan) ? 1 : 0;
    }

    /**
     * 修改护理计划
     *
     * @param dto 护理计划
     * @return 结果
     */
    @Transactional
    @Override
    public int updateNursingPlan(NursingPlanDto dto) {
        //修改护理计划
        NursingPlan nursingPlan = new NursingPlan();
        BeanUtils.copyBeanProp(nursingPlan, dto);
        int count = nursingPlanMapper.updateNursingPlan(nursingPlan);

        //修改护理计划对应护理项目数据【先删除后新增】
        //1.先全部清空
        LambdaQueryWrapper<NursingProjectPlan> qw = new LambdaQueryWrapper<>();
        qw.eq(NursingProjectPlan::getPlanId, dto.getId());
        nursingProjectPlanMapper.delete(qw);

        //2.有就新增
        List<NursingProjectPlan> projectPlanList = dto.getProjectPlans();
        if (!CollectionUtils.isEmpty(projectPlanList)) {
            projectPlanList.forEach(item -> {
                item.setPlanId(dto.getId());
                nursingProjectPlanMapper.insert(item);
            });
        }

        return count;
    }

    /**
     * 批量删除护理计划
     *
     * @param ids 需要删除的护理计划主键
     * @return 结果
     */

    @Override
    @Transactional
    public int deleteNursingPlanByIds(Integer[] ids) {
        //删除护理计划
        int count = nursingPlanMapper.deleteNursingPlanByIds(ids);

        //删除护理计划对应的护理项目数据
        LambdaQueryWrapper<NursingProjectPlan> qw = new LambdaQueryWrapper<>();
        qw.in(NursingProjectPlan::getPlanId, ids);
        nursingProjectPlanMapper.delete(qw);
        return count > 0 ? 1 : 0;

    }

    /**
     * 删除护理计划信息
     *
     * @param id 护理计划主键
     * @return 结果
     */
    @Override
    public int deleteNursingPlanById(Integer id) {
        return removeById(id) ? 1 : 0;
    }
}
