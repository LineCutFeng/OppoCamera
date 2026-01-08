package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.customer.feedback.sdk.util.LogUtil;
import java.io.File;

/* loaded from: classes4.dex */
public final class bfo implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f2346a;
    public final /* synthetic */ cfo b;

    public bfo(cfo cfo, String str) {
        this.b = cfo;
        this.f2346a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            zeo zeo = zeo.d;
            zeo.getClass();
            String str = "";
            synchronized (zeo) {
                String str2 = zeo.f12967a;
                if (str2 != null) {
                    str = weo.b(currentTimeMillis, str2);
                }
            }
            if (TextUtils.isEmpty(str)) {
                LogUtil.d("feedbackc.feedbackh", "file is not exists");
                return;
            }
            File file = new File(str);
            float length = ((float) file.length()) / 1024.0f;
            if (file.exists() && length != 0.0f) {
                LogUtil.d("feedbackc.feedbackh", "file upload size is " + length);
                byte[] a2 = this.b.a(str, this.f2346a);
                file.delete();
                if (a2 == null) {
                    LogUtil.d("feedbackc.feedbackh", "buf after return  = null");
                    return;
                } else {
                    LogUtil.d("feedbackc.feedbackh", "upload log return json = ".concat(new String(a2, "UTF-8")));
                    return;
                }
            }
            LogUtil.d("feedbackc.feedbackh", "file is not exists or file hasn't content!");
        } catch (Exception unused) {
            LogUtil.e("feedbackc.feedbackh", "startUpload Exception");
        }
    }
}
