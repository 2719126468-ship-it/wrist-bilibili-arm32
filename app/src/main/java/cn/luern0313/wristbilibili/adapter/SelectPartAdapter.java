package cn.luern0313.wristbilibili.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

/** 分 P 选择列表适配器（原仓库未提交，按 SelectPartActivity 用法重建）。 */
public class SelectPartAdapter extends BaseAdapter
{
    public interface SelectPartListener { void onClick(int id, int position); }

    private final LayoutInflater inflater;
    private final String[] options;
    private final SelectPartListener listener;

    public SelectPartAdapter(LayoutInflater inflater, String[] options, SelectPartListener listener)
    {
        this.inflater = inflater;
        this.options = options;
        this.listener = listener;
    }

    @Override public int getCount() { return options == null ? 0 : options.length; }
    @Override public Object getItem(int position) { return options[position]; }
    @Override public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent)
    {
        View v = convertView;
        if (v == null) v = inflater.inflate(android.R.layout.simple_list_item_1, parent, false);
        TextView tv = v.findViewById(android.R.id.text1);
        tv.setText(options[position]);
        final int p = position;
        v.setOnClickListener(view -> { if (listener != null) listener.onClick(p, p); });
        return v;
    }
}
