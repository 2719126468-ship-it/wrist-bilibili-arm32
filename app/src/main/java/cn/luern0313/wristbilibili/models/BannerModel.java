package cn.luern0313.wristbilibili.models;

import java.io.Serializable;

import cn.luern0313.lson.annotation.field.LsonPath;
import lombok.Getter;
import lombok.Setter;

/** 首页横幅配置（原仓库未提交，按 BannerView 用法重建）。 */
@Getter
@Setter
public class BannerModel implements Serializable
{
    @LsonPath("current_time") private long currentTime;
    @LsonPath("end_time") private long bannerEndTime;
    @LsonPath private String text;
    @LsonPath("image_urls") private String[] imageUrls;
    @LsonPath("jump_url") private String jumpUrl;
}
