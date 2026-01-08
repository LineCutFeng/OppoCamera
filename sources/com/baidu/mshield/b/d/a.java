package com.baidu.mshield.b.d;

import android.content.Context;
import android.os.Handler;

/* compiled from: BaseEngine.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public b f961a;
    public Context b;

    public a(Context context, Handler handler) {
        try {
            this.b = context;
            this.f961a = new b(context, handler);
        } catch (Throwable th) {
            com.baidu.mshield.b.c.a.a(th);
        }
    }

    public String a() {
        return this.f961a.a();
    }

    public String a(String str, byte[] bArr) {
        if (str == null) {
            throw new IllegalArgumentException("postToServerForm request null");
        } else if (!com.baidu.mshield.b.e.a.d(this.b)) {
            return "";
        } else {
            return this.f961a.a(str, bArr);
        }
    }
}
