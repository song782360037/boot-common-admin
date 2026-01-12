package cn.admin.boot.module.system.controller.admin.logger;

import cn.admin.boot.framework.apilog.core.annotation.ApiAccessLog;
import cn.admin.boot.framework.common.pojo.CommonResult;
import cn.admin.boot.framework.common.pojo.PageParam;
import cn.admin.boot.framework.common.pojo.PageResult;
import cn.admin.boot.framework.common.util.object.BeanUtils;
import cn.admin.boot.framework.excel.core.util.ExcelUtils;
import cn.admin.boot.framework.translate.core.TranslateUtils;
import cn.admin.boot.module.system.controller.admin.logger.vo.operatelog.OperateLogPageReqVO;
import cn.admin.boot.module.system.controller.admin.logger.vo.operatelog.OperateLogRespVO;
import cn.admin.boot.module.system.dal.dataobject.logger.OperateLogDO;
import cn.admin.boot.module.system.service.logger.OperateLogService;
import com.fhs.core.trans.anno.TransMethodResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

import static cn.admin.boot.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.admin.boot.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 操作日志")
@RestController
@RequestMapping("/system/operate-log")
@Validated
public class OperateLogController {

    @Resource
    private OperateLogService operateLogService;

    @GetMapping("/page")
    @Operation(summary = "查看操作日志分页列表")
    @PreAuthorize("@ss.hasPermission('system:operate-log:query')")
    @TransMethodResult
    public CommonResult<PageResult<OperateLogRespVO>> pageOperateLog(@Valid OperateLogPageReqVO pageReqVO) {
        PageResult<OperateLogDO> pageResult = operateLogService.getOperateLogPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, OperateLogRespVO.class));
    }

    @Operation(summary = "导出操作日志")
    @GetMapping("/export-excel")
    @PreAuthorize("@ss.hasPermission('system:operate-log:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportOperateLog(HttpServletResponse response, @Valid OperateLogPageReqVO exportReqVO) throws IOException {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<OperateLogDO> list = operateLogService.getOperateLogPage(exportReqVO).getList();
        ExcelUtils.write(response, "操作日志.xls", "数据列表", OperateLogRespVO.class,
                TranslateUtils.translate(BeanUtils.toBean(list, OperateLogRespVO.class)));
    }

}
