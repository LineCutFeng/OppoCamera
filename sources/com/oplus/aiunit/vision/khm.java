package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: TingleVerifier.java */
/* loaded from: classes11.dex */
public final class khm {

    /* renamed from: a  reason: collision with root package name */
    public final Context f6320a;
    public final od1 b;

    public khm(Context context) {
        this.f6320a = context;
        this.b = new od1(context);
    }

    public static void a(int i, String str, String str2, boolean z) {
        String str3;
        StringBuilder sb = new StringBuilder("Tingle verity ");
        if (z) {
            str3 = "SUCCESS";
        } else {
            str3 = "FAILED";
        }
        ydo.a(sb, str3, " Caller : [", str, "] Descriptor : [");
        sb.append(str2);
        sb.append("] Method : [");
        sb.append(gzj.a(i, str2));
        sb.append("]");
        soe.b(sb.toString());
    }

    public final boolean b(String str, String str2) {
        qwe qwe;
        rd1 rd1 = this.b.f7991a.get(str2);
        if (!(rd1 == null || (qwe = (qwe) rd1.e.get("tingle")) == null)) {
            CopyOnWriteArrayList copyOnWriteArrayList = qwe.f9198a;
            if (copyOnWriteArrayList.size() != 0) {
                return copyOnWriteArrayList.contains(str);
            }
        }
        return false;
    }
}
