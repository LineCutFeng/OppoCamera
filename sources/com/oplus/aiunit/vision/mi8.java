package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.aiunit.vision.mtl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GStartupLifecycle.kt */
/* loaded from: classes9.dex */
public interface mi8 {

    /* compiled from: GStartupLifecycle.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static void a(Activity activity, wsl wsl) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(wsl, "taskCollector");
        }
    }

    void a(wsl wsl);

    void b(Activity activity, wsl wsl, int i);

    void c(mtl.b bVar);

    void d(mtl.b bVar);
}
