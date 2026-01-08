package com.videoeditor.requestconverter.utils;

import android.annotation.SuppressLint;
import android.content.Context;

/* loaded from: classes4.dex */
public class ContextUtil {
    @SuppressLint({"StaticFieldLeak"})
    private static Context sContext;

    public static Context getContext() {
        return sContext;
    }

    public static void setContext(Context context) {
        sContext = context.getApplicationContext();
    }
}
