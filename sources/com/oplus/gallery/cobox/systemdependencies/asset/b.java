package com.oplus.gallery.cobox.systemdependencies.asset;

import android.net.Uri;
import com.oplus.aiunit.vision.d81;
import com.oplus.aiunit.vision.h81;
import com.oplus.aiunit.vision.r71;
import kotlin.jvm.functions.Function0;

/* compiled from: AssetManager.kt */
/* loaded from: classes8.dex */
public interface b {

    /* compiled from: AssetManager.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static int a(AssetsCtrl assetsCtrl, d81 d81, r71 r71) {
            return assetsCtrl.b(d81, r71, c.INSTANCE);
        }
    }

    h81.a a(int i);

    int b(d81 d81, a aVar, Function0 function0);

    int d(Uri uri, r71 r71);

    int getCount();
}
