for f in ['app/src/main/res/layout/item_list_video.xml','app/src/main/res/layout/item_list_article.xml']:
    b=open(f,'rb').read()
    print('===',f,'len',len(b),'===')
    print(repr(b[-200:]))
