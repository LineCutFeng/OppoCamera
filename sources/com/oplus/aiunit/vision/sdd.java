package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MultiWindowModeManager.java */
/* loaded from: classes10.dex */
public final class sdd {

    /* renamed from: a  reason: collision with root package name */
    public volatile WindowManager f9856a;
    public final Context c;
    public int d = 0;
    public final DisplayMetrics b = new DisplayMetrics();

    public sdd(Context context) {
        this.c = context;
    }

    public final boolean a() {
        if (this.d != 0) {
            return false;
        }
        Lazy lazy = vgd.f11253a;
        Context context = this.c;
        Intrinsics.checkNotNullParameter(context, "ctx");
        if (!vgd.b()) {
            return false;
        }
        return ((aea) vgd.b.getValue()).b(context);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00a7, code lost:
        if (r9.bottom == r3.heightPixels) goto L_0x00c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00bc, code lost:
        if (r9.top == 0) goto L_0x00be;
     */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0106  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0109 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(boolean r9) {
        /*
        // Method dump skipped, instructions count: 290
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sdd.b(boolean):boolean");
    }
}
