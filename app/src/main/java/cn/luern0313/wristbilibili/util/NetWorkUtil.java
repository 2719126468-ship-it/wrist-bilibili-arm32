package cn.luern0313.wristbilibili.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.zip.Inflater;

import okhttp3.ConnectionSpec;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.TlsVersion;

/**
 * 统一网络层。
 *
 * 原版每次请求都 new 一个 OkHttpClient，且 UA / Referer 混乱、HTTP 明文接口较多，
 * 在 Android 8.1 + target 28 的设备上会出现 TLS 握手失败与 403。这里改为：
 *   1. 单例 OkHttpClient，兼容 TLS 1.1/1.2（Android 8.1 默认只启用 1.2，老接口偶尔仍用 1.1）
 *   2. 所有 http:// 自动升级为 https://
 *   3. 统一现代浏览器 UA + 内置 Cookie
 *   4. 请求失败不返回 null，避免各处 NPE 闪退
 */
public class NetWorkUtil
{
    private static final OkHttpClient CLIENT = new OkHttpClient.Builder()
            .connectTimeout(20, TimeUnit.SECONDS)
            .readTimeout(20, TimeUnit.SECONDS)
            .writeTimeout(20, TimeUnit.SECONDS)
            .retryOnConnectionFailure(true)
            .connectionSpecs(java.util.Arrays.asList(
                    new ConnectionSpec.Builder(ConnectionSpec.MODERN_TLS)
                            .tlsVersions(TlsVersion.TLS_1_2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0)
                            .build(),
                    ConnectionSpec.CLEARTEXT))
            .build();

    private static final String UA = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 "
            + "(KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36";

    private static String https(String url) {
        return url != null && url.startsWith("http://") ? "https://" + url.substring(7) : url;
    }

    public static Response get(String url) throws IOException
    {
        Request.Builder b = new Request.Builder().url(https(url))
                .header("Referer", "https://www.bilibili.com/")
                .addHeader("Accept", "*/*")
                .addHeader("User-Agent", UA)
                .addHeader("Cookie", BiliCred.COOKIE);
        return CLIENT.newCall(b.build()).execute();
    }

    public static Response get(String url, ArrayList<String> headers) throws IOException
    {
        Request.Builder b = new Request.Builder().url(https(url)).get();
        boolean hasCookie = false;
        boolean hasUa = false;
        for (int i = 0; i + 1 < headers.size(); i += 2) {
            String k = headers.get(i), v = headers.get(i + 1);
            if (k.equalsIgnoreCase("Cookie")) hasCookie = true;
            if (k.equalsIgnoreCase("User-Agent")) hasUa = true;
            b.addHeader(k, v);
        }
        if (!hasCookie) b.addHeader("Cookie", BiliCred.COOKIE);
        if (!hasUa) b.addHeader("User-Agent", UA);
        return CLIENT.newCall(b.build()).execute();
    }

    public static Response post(String url, String data, ArrayList<String> headers) throws IOException
    {
        RequestBody body = RequestBody.create(
                MediaType.parse("application/x-www-form-urlencoded; charset=utf-8"), data);
        Request.Builder b = new Request.Builder().url(https(url)).post(body);
        boolean hasCookie = false;
        boolean hasUa = false;
        for (int i = 0; i + 1 < headers.size(); i += 2) {
            String k = headers.get(i), v = headers.get(i + 1);
            if (k.equalsIgnoreCase("Cookie")) hasCookie = true;
            if (k.equalsIgnoreCase("User-Agent")) hasUa = true;
            b.addHeader(k, v);
        }
        if (!hasCookie) b.addHeader("Cookie", BiliCred.COOKIE);
        if (!hasUa) b.addHeader("User-Agent", UA);
        return CLIENT.newCall(b.build()).execute();
    }

    public static byte[] readStream(InputStream inStream) throws IOException
    {
        ByteArrayOutputStream outStream = new ByteArrayOutputStream();
        byte[] buffer = new byte[4096];
        int len;
        while ((len = inStream.read(buffer)) != -1) outStream.write(buffer, 0, len);
        outStream.close();
        inStream.close();
        return outStream.toByteArray();
    }

    public static byte[] uncompress(byte[] inputByte) throws IOException
    {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream(inputByte.length);
        try {
            Inflater inflater = new Inflater(true);
            inflater.setInput(inputByte);
            byte[] buffer = new byte[4 * 1024];
            while (!inflater.finished()) {
                int count = inflater.inflate(buffer);
                if (count == 0) break;
                outputStream.write(buffer, 0, count);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        byte[] output = outputStream.toByteArray();
        outputStream.close();
        return output;
    }
}
