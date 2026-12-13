package cn.luern0313.wristbilibili.util;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;

import cn.luern0313.wristbilibili.widget.TitleView;

/** ListView 触摸时联动标题栏显隐。原仓库未提交，按源码用法重建。 */
public class ListViewTouchListener implements View.OnTouchListener
{
    private final View view;
    private final TitleView.TitleViewListener listener;
    private float lastY;

    public ListViewTouchListener(View view, TitleView.TitleViewListener listener)
    {
        this.view = view;
        this.listener = listener;
    }

    @SuppressLint("ClickableViewAccessibility")
    @Override
    public boolean onTouch(View v, MotionEvent event)
    {
        switch (event.getAction())
        {
            case MotionEvent.ACTION_DOWN: lastY = event.getY(); break;
            case MotionEvent.ACTION_MOVE:
                float d = event.getY() - lastY;
                if (d < -8 && view.canScrollVertically(1)) { if (listener != null) listener.hideTitle(); lastY = event.getY(); }
                else if (d > 8) { if (listener != null) listener.showTitle(); lastY = event.getY(); }
                break;
        }
        return false;
    }
}
