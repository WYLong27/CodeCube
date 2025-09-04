package com.codecube.service;

import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.core.service.IService;
import com.codecube.model.dto.app.AppAddRequest;
import com.codecube.model.dto.app.AppQueryRequest;
import com.codecube.model.entity.App;
import com.codecube.model.entity.User;
import com.codecube.model.vo.AppVO;
import reactor.core.publisher.Flux;

import java.util.List;

/**
 * 应用 服务层。
 *
 * @author wyl
 */
public interface AppService extends IService<App> {

    /**
     *
     * @param appId 应用ID
     * @param message 用户消息
     * @param loginUser 登录用户
     * @return
     */
    Flux<String> chatToGenCode(Long appId, String message, User loginUser);


    /**
     * 根据应用ID获取应用
     *
     * @param appId 应用ID
     * @return 应用实体
     */
    String deployApp(Long appId, User loginUser);

    /**
     * 创建应用
     *
     * @param appAddRequest 应用添加请求
     * @param loginUser     登录用户
     * @return 新创建的应用ID
     */
    Long createApp(AppAddRequest appAddRequest, User loginUser);

    /**
     * 异步生成应用截图
     *
     * @param appId 应用ID
     * @param appUrl 应用URL
     */
    void generateAppScreenshotAsync(Long appId, String appUrl);

    /**
     * 根据应用ID获取应用封装类
     *
     * @param app 应用实体
     * @return 应用封装类
     */
    AppVO getAppVO(App app);

    /**
     * 根据应用列表获取应用封装类列表
     *
     * @param appList 应用列表
     * @return 应用封装类列表
     */
    List<AppVO> getAppVOList(List<App> appList);

    /**
     * 构造查询条件
     *
     * @param appQueryRequest 查询请求参数
     * @return QueryWrapper 查询条件包装器
     */
    QueryWrapper getQueryWrapper(AppQueryRequest appQueryRequest);
}
