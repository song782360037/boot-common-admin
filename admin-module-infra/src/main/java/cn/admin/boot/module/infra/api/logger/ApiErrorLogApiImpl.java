package cn.admin.boot.module.infra.api.logger;

import cn.admin.boot.framework.common.biz.infra.logger.ApiErrorLogCommonApi;
import cn.admin.boot.framework.common.biz.infra.logger.dto.ApiErrorLogCreateReqDTO;
import cn.admin.boot.module.infra.service.logger.ApiErrorLogService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;

/**
 * API 访问日志的 API 接口
 *
 * @author 芋道源码
 */
@Service
@Validated
public class ApiErrorLogApiImpl implements ApiErrorLogCommonApi {

    @Resource
    private ApiErrorLogService apiErrorLogService;

    @Override
    public void createApiErrorLog(ApiErrorLogCreateReqDTO createDTO) {
        apiErrorLogService.createApiErrorLog(createDTO);
    }

}
