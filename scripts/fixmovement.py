import glob,re
n=0
for f in glob.glob('app/src/main/java/**/*.java',recursive=True):
    s=open(f).read()
    ns=s.replace('.setOnTouchListener(', '.setMovementMethod(')
    if ns!=s:
        # 仅对 LinkTouchMovementMethod 的行替换
        lines=s.split('\n'); out=[]
        for line in lines:
            if 'LinkTouchMovementMethod()' in line and '.setOnTouchListener(' in line:
                line=line.replace('.setOnTouchListener(', '.setMovementMethod('); n+=1
            out.append(line)
        open(f,'w').write('\n'.join(out))
print('replaced',n)
