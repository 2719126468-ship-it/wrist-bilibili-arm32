package cn.luern0313.wristbilibili.util;

/**
 * 内置 B 站 Web 凭证。
 *
 * 腕上哔哩原版只支持扫码登录，而扫码接口早已不可用；本项目把可用的 Web Cookie
 * 预置进来，应用首次启动时写入 SharedPreferences，后续所有 API 都能直接复用。
 * 这样在 Android 8.1 / 32 位设备上无需登录即可读取推荐、动态、评论并播放视频。
 */
public final class BiliCred {
    // 完整的 Web Cookie（含 SESSDATA 登录态），用于 api.bilibili.com 全部 Web 接口
    public static final String COOKIE = String.join("; ",
        "b_lsid=EF07593E_1A26E80B0C0",
        "bmg_af_sc={\"none\":{\"on\":1,\"def\":\"i2.hdslb.com\"},\"sgp\":{\"on\":1,\"def\":\"i2-sgp.hdslb.com\"}}",
        "buvid4=EB8E22B7-E302-7EE5-5FEA-3FDD416BCCCE65090-126121316-5TGuEUFwsO2tEzVsBPwAfA%3D%3D",
        "bmg_src_def_domain=i2.hdslb.com",
        "buvid3=E88673F2-0A52-B85F-F17E-1F76E59623AE58256infoc",
        "sid=pzx9mw6b",
        "SESSDATA=73aa29fd%2C1812702251%2C63d2e%2Ac1CjDfjnPsHhf8N4D_PS-8g5ZBgokX-3Urt5g54wcdpwtyDWzqXzMiLdOH_QkMNgsevzoSVi1TRWk5cnBvbGpJR2xzZG1SeGxXcC0xMHdjWWItZEEzX1hDWC1kR0xKVU5SeElraHVkR0hFYU5mbm1BOWFzS19VX0FySXJDNXM2NDFieGROVFFSNFhRIIEC",
        "bsource=search_bing",
        "b_nut=1797150058",
        "_uuid=2546DF1F-DCD5-BF4C-5888-557E10483107AE64374infoc",
        "bili_jct=ff59d24937d1090b2df1799346136f43",
        "bili_ticket=eyJhbGciOiJIUzI1NiIsImtpZCI6InMwMyIsInR5cCI6IkpXVCJ9.eyJleHAiOjE3OTc0MDkyNjQsImlhdCI6MTc5NzE1MDAwNCwicGx0IjotMX0.-WEJ7A-vrxZtqtarOOfmdRXMCA8e7L7X8pVcpByTbUQ",
        "bili_ticket_expires=1797409204",
        "bmg_af_switch=1",
        "buvid_fp=0ab371170123ecc4cfe639ed30cc8a6b",
        "DedeUserID=524277596",
        "DedeUserID__ckMd5=fb4926842bf5b57f",
        "default_sites=%5B%22CN%22%2C%22OVERSEAS%22%5D"
    );

    public static final String CSRF = "ff59d24937d1090b2df1799346136f43";
    public static final String MID  = "524277596";

    private BiliCred() {}

    /** 首次启动时把内置凭证写入 SharedPreferences（不覆盖用户后续登录的数据）。 */
    public static void install() {
        try {
            if (!SharedPreferencesUtil.contains(SharedPreferencesUtil.cookies)
                    || SharedPreferencesUtil.getString(SharedPreferencesUtil.cookies, "").isEmpty()) {
                SharedPreferencesUtil.putString(SharedPreferencesUtil.cookies, COOKIE);
            }
            if (SharedPreferencesUtil.getString(SharedPreferencesUtil.csrf, "").isEmpty())
                SharedPreferencesUtil.putString(SharedPreferencesUtil.csrf, CSRF);
            if (SharedPreferencesUtil.getString(SharedPreferencesUtil.mid, "").isEmpty())
                SharedPreferencesUtil.putString(SharedPreferencesUtil.mid, MID);
        } catch (Throwable ignored) {
            // 启动早期 Context 可能尚未就绪；忽略，后续 API 会自行读取
        }
    }
}
