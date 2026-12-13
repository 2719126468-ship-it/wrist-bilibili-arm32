import re,glob
defined=set()
for f in glob.glob('app/src/main/res/values*/*.xml'):
    s=open(f).read()
    defined |= set(re.findall(r'<string name="([^"]+)"',s))
    defined |= set(re.findall(r'<color name="([^"]+)"',s))
    defined |= set(re.findall(r'<attr name="([^"]+)"',s))
    defined |= set(re.findall(r'<dimen name="([^"]+)"',s))
    defined |= set(re.findall(r'<declare-styleable name="([^"]+)"',s))
used=set()
for f in glob.glob('app/src/main/res/**/*.xml',recursive=True):
    s=open(f).read()
    used |= set(re.findall(r'@string/([A-Za-z0-9_]+)',s))
    used |= set(re.findall(r'@color/([A-Za-z0-9_]+)',s))
    used |= set(re.findall(r'@dimen/([A-Za-z0-9_]+)',s))
    # 自定义命名空间属性
    used |= set(re.findall(r'app:([A-Za-z0-9_]+)=',s))
print('DEFINED',len(defined),'USED',len(used))
print('MISSING:', sorted(used-defined))
