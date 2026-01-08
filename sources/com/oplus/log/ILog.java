package com.oplus.log;

import android.content.Context;
import com.oplus.log.uploader.IHttpDelegate;
import com.oplus.log.uploader.UploadManager;
import java.util.Map;

/* loaded from: classes11.dex */
public interface ILog {
    void checkUpload(String str, Map<String, String> map);

    void d(String str, String str2);

    void d(String str, String str2, boolean z);

    void e(String str, String str2);

    void e(String str, String str2, boolean z);

    void exit();

    void flush(boolean z);

    void i(String str, String str2);

    void i(String str, String str2, boolean z);

    void init(Context context);

    void initUploaderManager(IHttpDelegate iHttpDelegate);

    void setSettings(Settings settings);

    void setUploaderListener(UploadManager.UploaderListener uploaderListener);

    @Deprecated
    void statAppenderFlush(boolean z);

    @Deprecated
    void statAppenderOpen(String str);

    @Deprecated
    void statWrite(String str);

    void upload(String str, String str2, long j, long j2, boolean z);

    void upload(String str, Map<String, String> map, long j, long j2, boolean z, String str2);

    void v(String str, String str2);

    void v(String str, String str2, boolean z);

    void w(String str, String str2);

    void w(String str, String str2, boolean z);
}
