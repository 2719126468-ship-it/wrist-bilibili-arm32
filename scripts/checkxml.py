import glob, xml.etree.ElementTree as ET, sys
bad=[]
for f in glob.glob('app/src/main/res/**/*.xml',recursive=True)+glob.glob('app/src/main/*.xml'):
    try: ET.parse(f)
    except Exception as e: bad.append((f,str(e)))
for f,e in bad: print(f,'::',e)
print('TOTAL BAD',len(bad))
