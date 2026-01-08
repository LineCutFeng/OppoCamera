package com.baidu.mshield.x6.e;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.b.f.e;
import com.baidu.mshield.x6.EngineImpl;
import com.baidu.mshield.x6.f.f;

/* compiled from: HandleImAidCheck.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public Context f1018a;
    public com.baidu.mshield.x6.b.b b;

    public b(Context context) {
        this.f1018a = context;
        this.b = new com.baidu.mshield.x6.b.b(context);
    }

    public void a() {
        try {
            String r = this.b.r();
            String propertyByType = EngineImpl.getInstance(this.f1018a).getPropertyByType("arid");
            TextUtils.isEmpty("");
            if (TextUtils.isEmpty(propertyByType)) {
                propertyByType = "";
            }
            if (TextUtils.isEmpty(r)) {
                String a2 = e.a("" + propertyByType);
                if (!TextUtils.isEmpty(a2)) {
                    this.b.c(a2);
                }
            } else {
                String a3 = e.a("" + propertyByType);
                if (!TextUtils.equals(r, a3)) {
                    this.b.c(a3);
                    h.a(this.f1018a).a(3, true);
                }
            }
            this.b.c(true);
        } catch (Throwable th) {
            f.b(th);
        }
    }
}
