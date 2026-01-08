package com.heytap.usercenter.accountsdk.http;

import android.content.Context;
import android.os.AsyncTask;
import android.util.Log;
import com.oplus.aiunit.vision.df1;
import com.platform.usercenter.tools.device.OpenIDHelper;
import java.io.IOException;
import java.util.Map;

/* compiled from: UCHttpTask.java */
@Deprecated
/* loaded from: classes6.dex */
public class c extends AsyncTask<String, Void, UCBaseResult> {

    /* renamed from: a  reason: collision with root package name */
    private final UCRequestCallBack f1588a;
    private String b;
    private Context c;
    private Map<String, String> d;
    private String e;

    public c(Context context, String str, UCRequestCallBack uCRequestCallBack, String str2, Map<String, String> map) {
        this.f1588a = uCRequestCallBack;
        this.b = str2;
        this.c = context;
        this.d = map;
        this.e = str;
    }

    /* renamed from: a */
    public void onPostExecute(UCBaseResult uCBaseResult) {
        super.onPostExecute(uCBaseResult);
        UCRequestCallBack uCRequestCallBack = this.f1588a;
        if (uCRequestCallBack != null) {
            uCRequestCallBack.onReqFinish(uCBaseResult);
        }
    }

    @Override // android.os.AsyncTask
    public void onCancelled() {
        super.onCancelled();
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        super.onPreExecute();
        UCRequestCallBack uCRequestCallBack = this.f1588a;
        if (uCRequestCallBack != null) {
            uCRequestCallBack.onReqStart();
        }
    }

    /* renamed from: a */
    public UCBaseResult doInBackground(String... strArr) {
        byte[] bArr;
        try {
            this.d.putAll(OpenIDHelper.getOpenIdHeader(this.c.getApplicationContext()));
            if ("GET".equalsIgnoreCase(this.e)) {
                bArr = b.a(this.b, this.d);
            } else {
                bArr = b.b(this.b, strArr[0], this.d);
            }
            UCRequestCallBack uCRequestCallBack = this.f1588a;
            if (uCRequestCallBack != null) {
                return (UCBaseResult) uCRequestCallBack.onReqLoading(bArr);
            }
            return null;
        } catch (IOException e) {
            Log.e("HTTPTask", "UCHttpTask doInBackground exception: " + e.getMessage());
            return null;
        } catch (IllegalStateException e2) {
            Log.e("HTTPTask", "UCHttpTask doInBackground exception: " + e2.getMessage());
            return null;
        } catch (Exception e3) {
            df1.a(e3, new StringBuilder("UCHttpTask doInBackground exception: "), "HTTPTask");
            return null;
        }
    }
}
