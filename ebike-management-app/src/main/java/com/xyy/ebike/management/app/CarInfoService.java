package com.xyy.ebike.management.app;

import com.xyy.dto.PageDTO;
import com.xyy.dto.PageQuery;
import com.xyy.ebike.management.api.clientobject.CarDetailCo;
import com.xyy.ebike.management.api.clientobject.CarInfoCo;
import com.xyy.ebike.management.api.clientobject.CarResultCO;
import com.xyy.ebike.management.api.clientobject.CheckCarListInServiceIdCo;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.dto.*;
import com.xyy.ebike.management.api.query.CarListQry;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

/**
 * 车辆管理
 *
 * @author wxd
 * @date 2021-10-29 11:37
 */
public interface CarInfoService {

    /**
     * 批量导入新增
     *
     * @param file 表格文件
     * @return 更新条数
     */
    Integer add(MultipartFile file);


    /**
     * 批量导入修改
     *
     * @param file 表格文件
     * @return 更新条数
     */
    Boolean update(CarInfoListCmd cmd);

    /**
     * 新增车辆
     *
     * @param carInfoCmd 参数
     * @return 更新条数
     */
    Integer add(CarInfoCmd carInfoCmd);


    /**
     * 快速生成
     *
     * @param carInfoCmd 入参
     * @return 更新条数
     */
    Integer batch(CarInfoCmd carInfoCmd);

    /**
     * 按日期导出车辆
     *
     * @param time 日期（20211001）
     */
    void export(String time, HttpServletResponse response);

    /**
     * 批量上架
     *
     * @param cmd 入参
     * @return 更新条数
     */
    List<CarResultCO> batchOnline(CarInfoListCmd cmd);

    /**
     * 批量下架
     *
     * @param file 文件
     * @return 更新条数
     */
    List<CarResultCO> batchOffline(CarInfoListCmd cmd);

    /**
     * 绑定设备
     *
     * @param carBindDeviceCmd 入参
     * @return 出参
     */
    void bind(CarBindDeviceCmd carBindDeviceCmd);

    /**
     * 绑定设备-批量
     *
     * @param carBindDeviceListCmd 入参
     * @return 出参
     */
    void bindBatch(CarBindDeviceListCmd carBindDeviceListCmd);

    CarInfoCo getBind(CarBindDeviceCmd carBindDeviceCmd);

    /**
     * 车辆列表查询
     *
     * @param pageQuery 入参
     * @return 出参
     */
    PageDTO<CarDetailCo> page(PageQuery pageQuery);

    /**
     * 批量更新
     *
     * @param list 数据
     * @return 结果
     */
    Boolean update(List<CarInfoUpdateCmd> list);

    /**
     * 发送下载车辆列表的请求
     *
     * @param carDetailCmd 入参
     * @return 出参
     */
    Boolean export(CarDetailCmd carDetailCmd);

    /**
     * 设备解绑
     *
     * @param carBindDeviceCmd 入参
     * @return 出参
     */
    void unbind(CarBindDeviceCmd carBindDeviceCmd);

    /**
     * 获取车辆详情
     *
     * @param cmd 入参
     * @return 出参
     */
    CarInfoCo getCar(CarInfoCmd cmd);

    /**
     * 获取车辆详情list-by imeiList
     *
     * @param cmd 入参
     * @return 出参
     */
    List<CarInfoCo> getListByImei(CarImeiCmd cmd);

    /**
     * 更具电池编号获取车辆信息
     * @param cmd
     * @return
     */
    CarInfoCo getCarByBatterySn(CarInfoCmd cmd);

    List<CarDetailCo> list(CarDetailCmd cmd);

    /**
     * 获取车辆可用配件
     *
     * @param cmd
     * @return
     */
    Map<String, String> getAvailableParts(CarInfoCmd cmd);

    CarInfoCo onlineCheck(CarInfoCheckCmd cmd);

    CarInfoCo offlineCheck(CarInfoCheckCmd cmd);

    Boolean addCarInfoRole(CarInfoListCmd cmd);


    /**
     * 批量切車並上架
     *
     * @param cmd 入参
     * @return 更新条数
     */
    List<CarResultCO> changeServerAndOnline(OnlineCarInfoCmd cmd);

    Integer bindBatterySn(BindBatteryCmd cmd);

    List<CarInfoCo> listBy(CarListQry qry);

    CarInfoCo carPermissionCheck(CarPermissionCheckCmd cmd);

    /**
     * 校验车辆列表是否属于该服务区
     * @param cmd
     * @return
     */
    CheckCarListInServiceIdCo checkCarListInServiceId(CheckCarListInServiceIdCmd cmd);

    /**
     * 创建红包车
     * @param cmd
     * @return
     */
    Boolean createRadPacketCar(RedPackageCarCmd cmd);

    Boolean createRadPacketCars(CreateRadPacketCmd cmd);
    Boolean updateExpirationTime(UpdateExpirationTime cmd);
}
