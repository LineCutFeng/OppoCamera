package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.gson.JsonObject;

/* compiled from: InfoHelper.java */
/* loaded from: classes11.dex */
public final class d1b {
    public static final d1b c = new d1b();

    /* renamed from: a  reason: collision with root package name */
    public dei[] f3082a = null;
    public long b;

    public final JsonObject a() {
        JsonObject jsonObject = new JsonObject();
        try {
            dei[] deiArr = this.f3082a;
            for (dei dei : deiArr) {
                if (Thread.currentThread().isInterrupted()) {
                    break;
                }
                dei.d(jsonObject);
            }
        } catch (Exception e) {
            pu8.c(e.toString());
        }
        return jsonObject;
    }

    public final void b(Context context) {
        this.b = System.currentTimeMillis();
        dei[] deiArr = {new ool(), new lh5(), new ehd(), new ub7(), new pn9(), new ele()};
        this.f3082a = deiArr;
        for (int i = 0; i < 6; i++) {
            try {
                dei dei = deiArr[i];
                if (!Thread.currentThread().isInterrupted()) {
                    System.currentTimeMillis();
                    dei.c(context);
                    System.currentTimeMillis();
                } else {
                    return;
                }
            } catch (Exception e) {
                pu8.c(e.toString());
                return;
            }
        }
    }
}
