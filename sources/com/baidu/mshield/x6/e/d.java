package com.baidu.mshield.x6.e;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.b.f.e;
import com.baidu.mshield.x6.b.b;
import com.baidu.mshield.x6.c.a;
import com.baidu.mshield.x6.f.f;

/* compiled from: HandleSimState.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public Context f1020a;

    public d(Context context) {
        this.f1020a = context;
    }

    public void a() {
        try {
            b bVar = new b(this.f1020a);
            String a2 = a.a(this.f1020a);
            String b = a.b(this.f1020a);
            String O = bVar.O();
            String N = bVar.N();
            if (!TextUtils.isEmpty(O)) {
                O = e.a(O);
                bVar.o(O);
            }
            if (!TextUtils.isEmpty(N)) {
                N = e.a(N);
                bVar.n(N);
            }
            if (!TextUtils.isEmpty(a2)) {
                if (!TextUtils.isEmpty(b)) {
                    if (!O.equals(e.a(a2)) || !N.equals(e.a(b))) {
                        bVar.e(true);
                        bVar.o(e.a(a2));
                        bVar.n(e.a(b));
                    }
                } else if (!O.equals(e.a(a2))) {
                    bVar.e(true);
                    bVar.o(e.a(a2));
                    bVar.n("");
                }
            } else if (!TextUtils.isEmpty(b)) {
                if (!N.equals(e.a(b))) {
                    bVar.e(true);
                    bVar.o("");
                    bVar.n(e.a(b));
                }
            } else if (!TextUtils.isEmpty(O)) {
                bVar.e(true);
                bVar.o("");
                bVar.n("");
            }
        } catch (Throwable th) {
            f.b(th);
        }
    }
}
