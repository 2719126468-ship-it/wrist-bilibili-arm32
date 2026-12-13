import re
f='app/src/main/res/layout/item_list_article.xml'
s=open(f).read()
# 统计开闭标签
for tag in ['LinearLayout','RelativeLayout','androidx.cardview.widget.CardView','androidx.constraintlayout.widget.ConstraintLayout','TextView','ImageView']:
    o=len(re.findall(r'<'+tag+r'\b',s)); c=len(re.findall(r'</'+tag+r'>',s))
    print(tag,'open',o,'close',c)
# 检查是否有未闭合的自闭合标签
print('last 200:',repr(s[-200:]))
