package com.baidu.mshield.x0;

import android.content.Context;
import com.baidu.mshield.x0.d.d;
import com.baidu.mshield.x6.a;
import org.json.JSONObject;

/* compiled from: SecBridgeImpl.java */
/* loaded from: classes.dex */
public class b implements a {
    @Override // com.baidu.mshield.x6.a
    public void a(Context context, JSONObject jSONObject) {
        try {
            com.baidu.mshield.x0.g.a.a(context, jSONObject);
        } catch (Throwable th) {
            d.a(th);
        }
    }
}
