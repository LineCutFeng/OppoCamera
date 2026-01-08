package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MapFileEvn.kt */
/* loaded from: classes9.dex */
public final class f7c {

    /* renamed from: a  reason: collision with root package name */
    public final tt7 f4021a;

    public f7c() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        tt7 tt7 = new tt7(new tt7(context.getFilesDir().getAbsolutePath()).b, "mapConfigDownload");
        this.f4021a = tt7;
        if (!tt7.e()) {
            kg8.b("MapFileEvn", 3, x8b.a("MapFileEvn init make dir ", tt7.w(), ", exist ", tt7.e()));
        }
    }
}
