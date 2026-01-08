package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.R$dimen;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LargeAlbumSetScreenFactory.kt */
/* loaded from: classes8.dex */
public class ekb implements dj0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f3726a;

    public ekb(int i) {
        this.f3726a = i;
    }

    @Override // com.oplus.aiunit.vision.dj0
    public final int b() {
        return this.f3726a;
    }

    @Override // com.oplus.aiunit.vision.dj0
    public final float c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDimension(R$dimen.album_set_item_radius_large);
    }

    @Override // com.oplus.aiunit.vision.dj0
    public final int e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDimensionPixelSize(R$dimen.album_set_item_spacing_large);
    }

    @Override // com.oplus.aiunit.vision.dj0
    public int f() {
        return 7;
    }
}
