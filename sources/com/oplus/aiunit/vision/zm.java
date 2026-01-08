package com.oplus.aiunit.vision;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsIntArrayStatusStore.kt */
/* loaded from: classes8.dex */
public abstract class zm {

    /* renamed from: a  reason: collision with root package name */
    public final String f13051a;
    public final String b;
    public final int c;
    public final int[] d;

    public zm(String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, "dataKey");
        this.f13051a = str;
        this.b = str2;
        this.c = i;
        this.d = new int[i];
    }

    public abstract void a(xj9 xj9, int[] iArr);

    public abstract void b(xj9 xj9, int[] iArr);

    public final void c(xj9 xj9, LinkedHashMap linkedHashMap) {
        int[] iArr;
        Intrinsics.checkNotNullParameter(xj9, "gxRuntime");
        Intrinsics.checkNotNullParameter(linkedHashMap, "store");
        Object obj = linkedHashMap.get(this.b);
        if (obj instanceof int[]) {
            iArr = (int[]) obj;
        } else {
            iArr = null;
        }
        if (iArr != null) {
            if (iArr.length < this.c) {
                cj.g(this.f13051a, null, new ym(this, iArr));
                return;
            }
            a(xj9, iArr);
        }
    }

    public final void d(xj9 xj9, LinkedHashMap linkedHashMap) {
        Intrinsics.checkNotNullParameter(xj9, "gxRuntime");
        Intrinsics.checkNotNullParameter(linkedHashMap, "store");
        String str = this.b;
        int[] iArr = this.d;
        linkedHashMap.put(str, iArr);
        b(xj9, iArr);
    }
}
