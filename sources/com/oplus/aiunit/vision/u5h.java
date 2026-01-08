package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PickedDayVideo.kt */
/* loaded from: classes8.dex */
public final class u5h extends lxb {
    @JvmField
    public static final fue r0 = y1l.d;
    public float o0 = -1.0f;
    public int p0 = -1;
    public int q0 = -1;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u5h(Context context, fue fue) {
        super(context, lxb.n0.e(fue.b), false);
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(context, "application");
        fue.j(this);
    }

    @Override // com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final String g() {
        String name = lxb.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // com.oplus.aiunit.vision.lxb
    public final String toString() {
        return "PickedDayVideo{seniorScore: " + this.o0 + ", similarGroupId: " + this.p0 + ", senior version: " + this.q0 + " },\n" + super.toString();
    }
}
