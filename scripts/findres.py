import glob,re,os
# 收集 Java 中 R.xxx.yyy 引用
refs={}
for f in glob.glob('app/src/main/java/**/*.java',recursive=True):
    s=open(f).read()
    for typ,name in re.findall(r'\bR\.(string|id|layout|drawable|color|dimen|attr|style|anim|xml|mipmap|array|integer|bool|raw)\.([A-Za-z0-9_]+)',s):
        refs.setdefault(typ,set()).add(name)
# 收集定义
defs={t:set() for t in refs}
for f in glob.glob('app/src/main/res/**/*.xml',recursive=True):
    s=open(f).read()
    for name in re.findall(r'<string name="([^"]+)"',s): defs['string'].add(name)
    for name in re.findall(r'<color name="([^"]+)"',s): defs['color'].add(name)
    for name in re.findall(r'<dimen name="([^"]+)"',s): defs['dimen'].add(name)
    for name in re.findall(r'<attr name="([^"]+)"',s): defs['attr'].add(name)
    for name in re.findall(r'<style name="([^"]+)"',s): defs['style'].add(name)
    for name in re.findall(r'<string-array name="([^"]+)"',s)+re.findall(r'<integer-array name="([^"]+)"',s): defs['array'].add(name)
    for name in re.findall(r'<item name="([^"]+)" type="id"',s): defs['id'].add(name)
    for name in re.findall(r'@\+id/([A-Za-z0-9_]+)',s): defs['id'].add(name)
    for name in re.findall(r'<item type="id" name="([^"]+)"',s): defs['id'].add(name)
for t in ['string','id','layout','drawable','color','dimen','attr','style','anim','xml','mipmap','array','integer','bool','raw']:
    base='app/src/main/res/'+ (t if t!='string' else 'values') +'*'
    for f in glob.glob(base+'/**/*',recursive=True)+glob.glob(base+'/*'):
        defs.setdefault(t,set()).add(os.path.splitext(os.path.basename(f))[0])
for t in sorted(refs):
    miss=sorted(refs[t]-defs.get(t,set()))
    if miss: print(t,len(miss),miss[:40])
