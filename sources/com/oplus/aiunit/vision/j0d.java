package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.R$dimen;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MiddleAlbumSetScreenFactory.kt */
/* loaded from: classes8.dex */
public class j0d implements dj0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f5709a;

    public j0d(int i) {
        this.f5709a = i;
    }

    @Override // com.oplus.aiunit.vision.dj0
    public final int b() {
        return this.f5709a;
    }

    @Override // com.oplus.aiunit.vision.dj0
    public final float c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDimension(R$dimen.album_set_item_radius_middle);
    }

    @Override // com.oplus.aiunit.vision.dj0
    public final int e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDimensionPixelSize(R$dimen.album_set_item_spacing_middle);
    }

    @Override // com.oplus.aiunit.vision.dj0
    public int f() {
        return 5;
    }
}
