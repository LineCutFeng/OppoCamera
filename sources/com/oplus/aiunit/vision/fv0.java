package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeatureGetter.kt */
/* loaded from: classes9.dex */
public final class fv0 implements iaa {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4289a;
    public final String b = "oplus.software.gallery.olive";

    public fv0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f4289a = context;
    }

    @Override // com.oplus.aiunit.vision.iaa
    public final Boolean get() {
        String str = this.b;
        if (str != null) {
            return Boolean.valueOf(this.f4289a.getPackageManager().hasSystemFeature(str));
        }
        return Boolean.TRUE;
    }

    public final String toString() {
        String str = this.b;
        if (str == null) {
            return "";
        }
        return str;
    }
}
