package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: CommonBean.java */
/* loaded from: classes11.dex */
public final class zl4 extends imm {
    public String d;
    public String e;
    public String f;

    public zl4(@NonNull Context context) {
        super(context);
        this.d = "";
        this.e = "";
        this.f = "";
    }

    @Override // com.oplus.aiunit.vision.imm
    public final int b() {
        return 1006;
    }

    public final void d(Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null && !map.isEmpty()) {
            try {
                for (String str : map.keySet()) {
                    jSONObject.put(str, map.get(str));
                }
            } catch (Exception e) {
                zzb.e("CastUtil", new vf9(e, 3));
            }
        }
        String jSONObject2 = jSONObject.toString();
        this.d = jSONObject2;
        a("logMap", jSONObject2);
    }

    public final String toString() {
        return " type is :1006, tag is :" + this.e + ", eventID is :" + this.f + ", map is :" + this.d;
    }

    public zl4(@NonNull Context context, int i) {
        super(context);
        this.d = "";
        this.e = "001";
        this.f = "chatty_event";
        c("21000");
        a("logTag", this.e);
        a("eventID", this.f);
    }
}
