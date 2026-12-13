import glob,re,collections
c=collections.Counter()
for f in glob.glob('app/src/main/res/values/*.xml'):
    s=open(f).read()
    for m in re.findall(r'<attr name="([^"]+)"\s+format',s): c[m]+=1
for k,v in sorted(c.items()):
    if v>1: print('DUP',k,v)
print('checked')
