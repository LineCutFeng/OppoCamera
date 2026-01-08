package com.oplus.aiunit.vision;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DbAdapter.java */
/* loaded from: classes11.dex */
public final class y65 {
    public static y65 c;

    /* renamed from: a  reason: collision with root package name */
    public final g75 f12426a;
    public final swe b;

    public y65(Context context, String str) {
        if (g75.d == null) {
            g75.d = new g75(str);
        }
        this.f12426a = g75.d;
        this.b = new swe(context);
    }

    public final void a(int i) {
        try {
            this.b.d(this.f12426a.f4446a, new JSONObject().put("value", i));
        } catch (JSONException e) {
            tmm.f10424a.c("DbAdapter", e.toString(), null, new Object[0]);
        }
    }
}
