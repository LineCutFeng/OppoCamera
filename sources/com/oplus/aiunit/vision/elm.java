package com.oplus.aiunit.vision;

import java.util.LinkedHashMap;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TrackAdapter.kt */
/* loaded from: classes6.dex */
public abstract class elm {
    @JvmField
    public static boolean b;

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f3750a = new LinkedHashMap();

    public final void a(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "key");
        if (str2 != null) {
            this.f3750a.put(str, str2);
        }
    }

    public final LinkedHashMap b() {
        return this.f3750a;
    }

    public abstract void c();
}
