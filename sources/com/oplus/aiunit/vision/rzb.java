package com.oplus.aiunit.vision;

import android.util.Log;
import com.google.common.net.HttpHeaders;
import com.oplus.log.uploader.IHttpDelegate;
import com.oplus.log.uploader.ResponseWrapper;
import com.platform.usercenter.network.header.HeaderConstant;
import com.usertrace.cdo.usertrace.domain.dto.UserTraceConfigDto;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

/* compiled from: LogHttpDelegate.java */
/* loaded from: classes6.dex */
public final class rzb implements IHttpDelegate {
    @Override // com.oplus.log.uploader.IHttpDelegate
    public final UserTraceConfigDto checkUpload(String str) {
        String str2 = "";
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT, HeaderConstant.HEAD_V_APPLICATION_JSON);
            httpURLConnection.connect();
            Log.d("LogHttpDelegate", "executeByGET_code:" + httpURLConnection.getResponseCode() + ",message:" + httpURLConnection.getResponseMessage());
            InputStream inputStream = httpURLConnection.getInputStream();
            StringBuilder sb = new StringBuilder();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                sb.append(readLine);
            }
            str2 = sb.toString();
            inputStream.close();
            httpURLConnection.disconnect();
        } catch (Exception e) {
            s65.a(e, new StringBuilder("checkUpload Exception "), "LogHttpDelegate");
        }
        return (UserTraceConfigDto) t65.c(UserTraceConfigDto.class, str2);
    }

    @Override // com.oplus.log.uploader.IHttpDelegate
    public final ResponseWrapper uploadCode(String str) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty(HttpHeaders.CONNECTION, HttpHeaders.KEEP_ALIVE);
            httpURLConnection.setRequestProperty("Charset", "UTF-8");
            httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT, HeaderConstant.HEAD_V_APPLICATION_JSON);
            httpURLConnection.connect();
            return new ResponseWrapper(httpURLConnection.getResponseCode());
        } catch (Exception e) {
            el3.b("LogHttpDelegate", "uploadFile e=" + e);
            return null;
        }
    }

    @Override // com.oplus.log.uploader.IHttpDelegate
    public final ResponseWrapper uploadFile(String str, File file) {
        Exception e;
        FileInputStream fileInputStream;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty(HttpHeaders.CONNECTION, HttpHeaders.KEEP_ALIVE);
            httpURLConnection.setRequestProperty("Charset", "UTF-8");
            httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, "application/octet-stream");
            httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT, HeaderConstant.HEAD_V_APPLICATION_JSON);
            if (file != null) {
                DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = fileInputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        dataOutputStream.write(bArr, 0, read);
                    }
                    fileInputStream.close();
                    dataOutputStream.flush();
                    dataOutputStream.close();
                } catch (Exception e2) {
                    e = e2;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    el3.b("LogHttpDelegate", "uploadFile e=" + e);
                    return null;
                }
            } else {
                httpURLConnection.connect();
                fileInputStream = null;
            }
            return new ResponseWrapper(httpURLConnection.getResponseCode());
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        }
    }
}
