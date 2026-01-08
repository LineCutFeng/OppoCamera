package com.oplus.aiunit.vision;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReceiverData.kt */
/* loaded from: classes9.dex */
public final class ske {

    /* renamed from: a  reason: collision with root package name */
    public WeakReference<Context> f9967a;
    public final String b;
    public final BroadcastReceiver c;

    public ske(WeakReference<Context> weakReference, String str, BroadcastReceiver broadcastReceiver) {
        this.f9967a = weakReference;
        this.b = str;
        this.c = broadcastReceiver;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ske)) {
            return false;
        }
        ske ske = (ske) obj;
        if (TextUtils.equals(this.b, ske.b) && Intrinsics.areEqual(this.c, ske.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = 0;
        String str = this.b;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i3 = i * 31;
        BroadcastReceiver broadcastReceiver = this.c;
        if (broadcastReceiver != null) {
            i2 = broadcastReceiver.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "OriginalReceiver(host=" + this.f9967a + ", hostId=" + this.b + ", receiver=" + this.c + ')';
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ske(java.lang.ref.WeakReference<android.content.Context> r4, android.content.BroadcastReceiver r5) {
        /*
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L_0x000a
            java.lang.Object r1 = r4.get()
            android.content.Context r1 = (android.content.Context) r1
            goto L_0x000b
        L_0x000a:
            r1 = r0
        L_0x000b:
            if (r1 == 0) goto L_0x003a
            boolean r0 = r1 instanceof android.app.Service
            if (r0 == 0) goto L_0x001a
            java.lang.Class r0 = r1.getClass()
            java.lang.String r0 = r0.getName()
            goto L_0x003a
        L_0x001a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r2 = r1.getClass()
            java.lang.String r2 = r2.getName()
            r0.append(r2)
            r2 = 64
            r0.append(r2)
            int r1 = java.lang.System.identityHashCode(r1)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L_0x003a:
            r3.<init>(r4, r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ske.<init>(java.lang.ref.WeakReference, android.content.BroadcastReceiver):void");
    }
}
