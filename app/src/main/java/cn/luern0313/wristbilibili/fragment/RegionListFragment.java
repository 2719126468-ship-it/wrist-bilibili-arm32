package cn.luern0313.wristbilibili.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import cn.luern0313.wristbilibili.R;

/** 分区列表页（原仓库未提交，占位避免首页 ViewPager 崩溃）。 */
public class RegionListFragment extends Fragment
{
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState)
    {
        return inflater.inflate(R.layout.fragment_aniremind, container, false);
    }
}
