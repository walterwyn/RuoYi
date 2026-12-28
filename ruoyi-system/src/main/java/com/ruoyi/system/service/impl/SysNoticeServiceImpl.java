package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.html.EscapeUtil;
import com.ruoyi.system.domain.SysNotice;
import com.ruoyi.system.mapper.SysNoticeMapper;
import com.ruoyi.system.service.ISysNoticeService;

/**
 * 公告 服务层实现
 * 
 * @author ruoyi
 * @date 2018-06-25
 */
@Service
public class SysNoticeServiceImpl implements ISysNoticeService
{
    @Autowired
    private SysNoticeMapper noticeMapper;

    /**
     * 查询公告信息
     * 
     * @param noticeId 公告ID
     * @return 公告信息
     */
    @Override
    public SysNotice selectNoticeById(Long noticeId)
    {
        return sanitizeNotice(noticeMapper.selectNoticeById(noticeId));
    }

    /**
     * 查询公告列表
     * 
     * @param notice 公告信息
     * @return 公告集合
     */
    @Override
    public List<SysNotice> selectNoticeList(SysNotice notice)
    {
        List<SysNotice> list = noticeMapper.selectNoticeList(notice);
        if (list != null)
        {
            for (SysNotice item : list)
            {
                sanitizeNotice(item);
            }
        }
        return list;
    }

    /**
     * 新增公告
     * 
     * @param notice 公告信息
     * @return 结果
     */
    @Override
    public int insertNotice(SysNotice notice)
    {
        sanitizeNotice(notice);
        return noticeMapper.insertNotice(notice);
    }

    /**
     * 修改公告
     * 
     * @param notice 公告信息
     * @return 结果
     */
    @Override
    public int updateNotice(SysNotice notice)
    {
        sanitizeNotice(notice);
        return noticeMapper.updateNotice(notice);
    }

    /**
     * 消毒公告标题和内容，去掉脚本和危险 HTML
     */
    private SysNotice sanitizeNotice(SysNotice notice)
    {
        if (notice == null)
        {
            return null;
        }
        if (notice.getNoticeTitle() != null)
        {
            notice.setNoticeTitle(EscapeUtil.clean(notice.getNoticeTitle()));
        }
        if (notice.getNoticeContent() != null)
        {
            notice.setNoticeContent(EscapeUtil.clean(notice.getNoticeContent()));
        }
        return notice;
    }

    /**
     * 删除公告对象
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deleteNoticeByIds(String ids)
    {
        return noticeMapper.deleteNoticeByIds(Convert.toStrArray(ids));
    }
}
