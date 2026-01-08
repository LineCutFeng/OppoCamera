package com.oplus.aiunit.vision;

import a.a.a.j.a;
import a.a.a.j.b;
import a.a.a.j.c;
import android.text.TextUtils;
import com.oplus.log.Logger;

/* compiled from: LogAppender.java */
/* loaded from: classes.dex */
public final class ndo implements ado {

    /* renamed from: a  reason: collision with root package name */
    public final kdo f7564a;

    public ndo(fdo fdo) {
        kdo kdo = new kdo();
        this.f7564a = kdo;
        try {
            a aVar = new a();
            kdo.f6275a = aVar;
            aVar.f10a = new b(fdo);
            if (Logger.isDebug()) {
                kdo.f6275a.f10a.d.s = new yfj();
            }
        } catch (Throwable th) {
            if (Logger.isDebug()) {
                th.printStackTrace();
            }
        }
    }

    public final void a() {
        c cVar;
        kdo kdo = this.f7564a;
        if (kdo != null) {
            try {
                b bVar = kdo.f6275a.f10a;
                if (bVar == null) {
                    throw new RuntimeException("Please initialize Logan first");
                } else if (!TextUtils.isEmpty(bVar.b) && (cVar = bVar.d) != null) {
                    cVar.b();
                }
            } catch (Exception e) {
                if (Logger.isDebug()) {
                    e.printStackTrace();
                }
            }
        }
    }

    public final void b(String str, String str2, byte b, int i) {
        kdo kdo = this.f7564a;
        if (kdo != null) {
            try {
                kdo.f6275a.b(str, str2, b, i);
            } catch (Exception e) {
                if (Logger.isDebug()) {
                    e.printStackTrace();
                }
            }
        }
    }
}
