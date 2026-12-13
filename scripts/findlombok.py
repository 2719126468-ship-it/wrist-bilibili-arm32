import glob,re
for f in sorted(glob.glob('app/src/main/java/cn/luern0313/wristbilibili/models/**/*.java',recursive=True)):
    s=open(f).read()
    has_getter='lombok.Getter' in s or '@Getter' in s
    # 有 class 且字段 private
    if 'class ' in s and 'private ' in s and not has_getter:
        print(f)
