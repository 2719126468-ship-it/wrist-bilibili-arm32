package cn.luern0313.wristbilibili.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.TextView;

import cn.luern0313.wristbilibili.R;

/**
 * 标题栏控件（兼容原工程 API）。原仓库未提交该类，按源码中的全部调用方式重建。
 */
public class TitleView extends FrameLayout
{
    public static final int MODE_BACK = 0;
    public static final int MODE_MENU = 1;
    public static final int MODE_VIEWPAGER = 2;

    public interface TitleViewListener { boolean hideTitle(); boolean showTitle(); }

    private TextView titleText;
    private View titleLayout;
    private int mode = MODE_BACK;
    private int displayedChild = 0;
    private String[] titles = new String[0];

    public TitleView(Context context) { super(context); init(context); }
    public TitleView(Context context, AttributeSet attrs) { super(context, attrs); init(context); }

    private void init(Context context)
    {
        View v = LayoutInflater.from(context).inflate(R.layout.widget_title, this, true);
        titleText = v.findViewById(R.id.title_title);
        titleLayout = v.findViewById(R.id.title_layout);
    }

    public void setMode(int m) { mode = m; }
    public int getMode() { return mode; }
    public void setTitle(int index, String title)
    {
        if (titleText != null) titleText.setText(title);
    }
    public void setTitle(String title) { if (titleText != null) titleText.setText(title); }
    public void addTitle(String title)
    {
        String[] nt = new String[titles.length + 1];
        System.arraycopy(titles, 0, nt, 0, titles.length);
        nt[titles.length] = title;
        titles = nt;
        if (titleText != null && titles.length == 1) titleText.setText(title);
    }
    public boolean show() { setVisibility(View.VISIBLE); return true; }
    public boolean hide() { setVisibility(View.GONE); return true; }
    public void setInAnimation(Context c, int res) { }
    public void setOutAnimation(Context c, int res) { }
    public void setInAnimation(Animation a) { }
    public void setOutAnimation(Animation a) { }
    public void showNext()
    {
        if (titles.length > 0) { displayedChild = (displayedChild + 1) % titles.length; setTitle(displayedChild, titles[displayedChild]); }
    }
    public void showPrevious()
    {
        if (titles.length > 0) { displayedChild = (displayedChild - 1 + titles.length) % titles.length; setTitle(displayedChild, titles[displayedChild]); }
    }
    public int getDisplayedChild() { return displayedChild; }
    public boolean hasNext() { return titles.length > 0 && displayedChild < titles.length - 1; }
    public boolean hasPrevious() { return displayedChild > 0; }
}
