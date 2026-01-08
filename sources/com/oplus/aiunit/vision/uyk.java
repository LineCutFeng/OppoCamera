package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.R$dimen;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SmallAlbumSetScreenFactory.kt */
/* loaded from: classes8.dex */
public class uyk implements dj0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f11032a;

    public uyk(int i) {
        this.f11032a = i;
    }

    @Override // com.oplus.aiunit.vision.dj0
    public final int b() {
        return this.f11032a;
    }

    @Override // com.oplus.aiunit.vision.dj0
    public final float c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDimension(R$dimen.album_set_item_radius_small);
    }

    @Override // com.oplus.aiunit.vision.dj0
    public final int e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDimensionPixelSize(R$dimen.album_set_item_spacing_small);
    }

    @Override // com.oplus.aiunit.vision.dj0
    public final int f() {
        return 3;
    }
}
