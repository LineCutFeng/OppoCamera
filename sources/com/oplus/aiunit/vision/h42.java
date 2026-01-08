package com.oplus.aiunit.vision;

import android.graphics.BitmapFactory;
import androidx.annotation.RequiresApi;
import com.oplus.utils.reflect.RefBoolean;
import com.oplus.utils.reflect.RefClass;

/* compiled from: BitmapFactoryNative.java */
/* loaded from: classes7.dex */
public final class h42 {

    /* compiled from: BitmapFactoryNative.java */
    /* loaded from: classes7.dex */
    public static class a {
        private static RefBoolean inPostProc;

        static {
            RefClass.load(a.class, BitmapFactory.Options.class);
        }
    }

    @RequiresApi(api = 29)
    public static void a(BitmapFactory.Options options) {
        int i = kbn.f6254a;
        a.inPostProc.set(options, true);
    }
}
