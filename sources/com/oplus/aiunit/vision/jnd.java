package com.oplus.aiunit.vision;

import android.util.Log;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class jnd {
    public static void a(Exception exc, StringBuilder sb, String str) {
        sb.append(exc.getMessage());
        Log.e(str, sb.toString());
        exc.printStackTrace();
    }
}
