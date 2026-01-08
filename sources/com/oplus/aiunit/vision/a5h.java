package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PickedDayImage.kt */
/* loaded from: classes8.dex */
public final class a5h extends uvb {
    @JvmField
    public static final fue u0 = y1l.c;
    @JvmField
    public static final int v0 = 42;
    @JvmField
    public static final int w0 = 43;
    @JvmField
    public static final int x0 = 44;
    public static final String[] y0 = {GalleryOpenProvider.COLUMN_SENIOR_SCORE, "similar_group_id", "version"};
    public float r0 = -1.0f;
    public int s0 = -1;
    public int t0 = -1;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a5h(Context context, fue fue) {
        super(context, uvb.q0.e(fue.b), false);
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(context, "application");
        fue.j(this);
    }

    @Override // com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final String g() {
        String name = uvb.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // com.oplus.aiunit.vision.uvb
    public final String toString() {
        return "PickedDayImage{seniorScore: " + this.r0 + ", similarGroupId: " + this.s0 + ", senior version: " + this.t0 + " },\n" + super.toString();
    }
}
