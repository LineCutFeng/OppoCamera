package com.oplus.aiunit.vision;

import com.baidu.mapapi.http.HttpClient;
import com.customer.feedback.sdk.util.LogUtil;
import com.videoeditor.requestconverter.utils.TimeUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class teo {

    /* renamed from: a  reason: collision with root package name */
    public final long f10318a;
    public final int b;
    public final String c;
    public final String d;

    public teo(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f10318a = ((Long) jSONObject.get("t")).longValue();
            this.b = ((Integer) jSONObject.get("l")).intValue();
            this.c = (String) jSONObject.get("n");
            this.d = (String) jSONObject.get("c");
        } catch (JSONException e) {
            LogUtil.e("FbLogData", "exceptionInfo：" + e);
        }
    }

    public final String a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("t", this.f10318a);
            jSONObject.put("l", this.b);
            jSONObject.put("n", this.c);
            jSONObject.put("c", this.d);
        } catch (JSONException e) {
            LogUtil.e("FbLogData", "exceptionInfo：" + e);
        }
        return jSONObject.toString();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(TimeUtil.FULL_FORMAT);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        sb.append(simpleDateFormat.format(new Date(this.f10318a)));
        sb.append(",");
        String str = "[I]";
        switch (this.b) {
            case 2:
                str = "[V]";
                break;
            case 3:
                str = "[D]";
                break;
            case 5:
                str = "[W]";
                break;
            case 6:
                str = "[E]";
                break;
            case 7:
                str = "[A]";
                break;
        }
        sb.append(str);
        sb.append(",");
        sb.append(this.c);
        sb.append(",");
        return vdo.a(sb, this.d, ",");
    }

    public teo(long j, int i, String str, String str2) {
        this.f10318a = j;
        this.b = i;
        this.c = str;
        str2.replace(HttpClient.NEWLINE, "  ");
        str2.replace("\n", "  ");
        str2.replace("\r", "  ");
        this.d = str2;
    }
}
