import html
strings=['about_app_name','animation_timeline_date_date','dynamic_filter_title','img_tab_download_done','img_tab_download_error','img_tab_download_loading','img_title','join_qq_number','join_qq_number_full','lottery_desc','lottery_gift_num','lottery_gift_num_split','lottery_gift_num_split_last','lottery_join_done','lottery_join_tip','lottery_limit_at_display','lottery_limit_at_do','lottery_limit_follow','lottery_limit_post','lottery_result_lose','lottery_result_winning','main_tip_voice_input','menu_coin','menu_lv','order_menu_title','popular_weekly_issue_title','popular_weekly_update_cycle','ranking_pickup_date','reply_show_more','reply_show_more_up','reply_sort_sign_hot','reply_sort_sign_time','tail_reply_apply_confirm','tail_reply_apply_success','tail_reply_sort_sign_hot','tail_reply_sort_sign_time','tail_reply_toolbar_send_err','tail_reply_toolbar_send_tip','tail_reply_toolbar_total_comment']
arrays=['animation_timeline_date_empty_array','animation_timeline_day_of_week','dynamic_filter','join_qq_list','lottery_range','lottery_ranking','menu_icon','menu_title','region_list_title']
ids=['circle_button_img','circle_button_progress_img','circle_button_progress_img_bg','circle_button_progress_progress','circle_button_progress_text','circle_button_text','dy_nologin','dy_nonthing','dy_noweb','fme_exception','logs_nologin','rk_noweb','rk_pu_date','rk_pu_date_click','rk_pu_date_date','text1','wid_dy_send','wid_dy_title_title']
drawables=['icon_bg_circle_button','icon_bg_circle_button_checked','shape_bg_circle_burron_fill']
layouts=['widget_circle_button','widget_circle_button_progress','widget_ranking_toolbar','activity_region_list']
anims=['slide_in_left','slide_out_right']
with open('app/src/main/res/values/extra_java_strings.xml','w') as o:
    o.write('<?xml version="1.0" encoding="utf-8"?>\n<resources>\n')
    for n in strings: o.write('    <string name="%s">%s</string>\n'%(n,html.escape(n.replace('_',' '))))
    for n in arrays: o.write('    <string-array name="%s"><item>占位</item></string-array>\n'%n)
    o.write('    <color name="gray_80">#FF808080</color>\n')
    o.write('</resources>\n')
with open('app/src/main/res/values/ids.xml','w') as o:
    o.write('<?xml version="1.0" encoding="utf-8"?>\n<resources>\n')
    for n in ids: o.write('    <item name="%s" type="id" />\n'%n)
    o.write('</resources>\n')
import os
for n in drawables:
    open('app/src/main/res/drawable/'+n+'.xml','w').write('<?xml version="1.0" encoding="utf-8"?>\n<shape xmlns:android="http://schemas.android.com/apk/res/android"><solid android:color="#FFFB7299"/></shape>\n')
for n in layouts:
    open('app/src/main/res/layout/'+n+'.xml','w').write('<?xml version="1.0" encoding="utf-8"?>\n<FrameLayout xmlns:android="http://schemas.android.com/apk/res/android" android:layout_width="match_parent" android:layout_height="match_parent"/>\n')
for n in anims:
    open('app/src/main/res/anim/'+n+'.xml','w').write('<?xml version="1.0" encoding="utf-8"?>\n<alpha xmlns:android="http://schemas.android.com/apk/res/android" android:fromAlpha="0.0" android:toAlpha="1.0" android:duration="200"/>\n')
print('done')
