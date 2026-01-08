package com.baidu.platform.comapi.map;

import android.util.Log;
import com.oplus.aiunit.vision.lda;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;

/* compiled from: MapTrace.java */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    static boolean f1145a = false;

    public static void a(String str, String str2) {
        if (f1145a) {
            String b = lda.b("MapTrace-", str);
            Log.d(b, "thread:" + Thread.currentThread().getName() + EventType.EventAssociationExtra.JOINT + Thread.currentThread().getId() + "," + str2);
        }
    }
}
