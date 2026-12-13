package cn.luern0313.wristbilibili.util;

import android.widget.AbsListView;

/**
 * 列表滚动到底部加载更多。原仓库未提交该类，按源码用法重建：
 * 构造接收 CustomScrollResult，onScroll 到底部且 rule() 为真时回调 result()。
 */
public class ViewScrollListener implements AbsListView.OnScrollListener
{
    public interface CustomScrollResult
    {
        boolean rule();
        void result();
    }

    private final CustomScrollResult result;

    public ViewScrollListener(CustomScrollResult result) { this.result = result; }

    @Override
    public void onScrollStateChanged(AbsListView view, int scrollState) { }

    @Override
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount)
    {
        if (result != null && result.rule() && totalItemCount > 0
                && firstVisibleItem + visibleItemCount >= totalItemCount - 1)
            result.result();
    }
}
