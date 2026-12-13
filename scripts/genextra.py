import re,glob,html
defined=set()
for f in glob.glob('app/src/main/res/values*/*.xml'):
    s=open(f).read()
    defined |= set(re.findall(r'<(?:string|color|attr|dimen|style|declare-styleable) name="([^"]+)"',s))
used_str=set(); used_col=set(); used_dim=set()
for f in glob.glob('app/src/main/res/**/*.xml',recursive=True):
    s=open(f).read()
    used_str |= set(re.findall(r'@string/([A-Za-z0-9_]+)',s))
    used_col |= set(re.findall(r'@color/([A-Za-z0-9_]+)',s))
    used_dim |= set(re.findall(r'@dimen/([A-Za-z0-9_]+)',s))
miss_str=sorted(used_str-defined)
miss_col=sorted(used_col-defined)
miss_dim=sorted(used_dim-defined)
with open('app/src/main/res/values/extra_strings.xml','w') as o:
    o.write('<?xml version="1.0" encoding="utf-8"?>\n<resources>\n')
    for n in miss_str: o.write('    <string name="%s">%s</string>\n'%(n,html.escape(n.replace('_',' '))))
    o.write('</resources>\n')
with open('app/src/main/res/values/extra_colors.xml','w') as o:
    o.write('<?xml version="1.0" encoding="utf-8"?>\n<resources>\n')
    for n in miss_col: o.write('    <color name="%s">#00000000</color>\n'%n)
    o.write('</resources>\n')
with open('app/src/main/res/values/extra_dimens.xml','w') as o:
    o.write('<?xml version="1.0" encoding="utf-8"?>\n<resources>\n')
    for n in miss_dim: o.write('    <dimen name="%s">1dp</dimen>\n'%n)
    o.write('</resources>\n')
print('strings',len(miss_str),'colors',len(miss_col),'dimens',len(miss_dim))
print('colors:',miss_col)
print('dimens:',miss_dim)
