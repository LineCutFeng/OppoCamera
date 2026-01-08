package com.baidu.vi;

import android.content.Context;

/* loaded from: classes.dex */
public class VIContext {

    /* renamed from: a  reason: collision with root package name */
    static Context f1227a;

    public static Context getContext() {
        return f1227a;
    }

    public static void init(Context context) {
        f1227a = context;
    }
}
