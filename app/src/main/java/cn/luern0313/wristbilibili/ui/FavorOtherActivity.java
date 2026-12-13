package cn.luern0313.wristbilibili.ui;

import android.os.Bundle;

/**
 * 收藏夹（番剧/专栏等其他类型）占位页。原仓库未提交该类，
 * 保留跳转入口并显示提示，避免点击收藏夹时闪退。
 */
public class FavorOtherActivity extends BaseActivity
{
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setTitle("收藏夹");
    }
}
