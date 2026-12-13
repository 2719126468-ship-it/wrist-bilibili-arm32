package cn.luern0313.wristbilibili.models;

import java.io.Serializable;
import java.util.ArrayList;

import cn.luern0313.lson.annotation.field.LsonPath;
import lombok.Getter;
import lombok.Setter;

/** 番剧相关推荐（原仓库未提交）。 */
@Getter
@Setter
public class BangumiRecommendModel implements Serializable
{
    @LsonPath private ArrayList<ListBangumiModel> list;
}
