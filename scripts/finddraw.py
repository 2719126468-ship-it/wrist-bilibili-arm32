import re,glob,os
defined=set()
for f in glob.glob('app/src/main/res/drawable*/*'):
    defined.add(os.path.splitext(os.path.basename(f))[0])
used=set()
for f in glob.glob('app/src/main/res/**/*.xml',recursive=True):
    s=open(f).read()
    used |= set(re.findall(r'@drawable/([A-Za-z0-9_]+)',s))
print('MISSING DRAWABLES:',sorted(used-defined))
