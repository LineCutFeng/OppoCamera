package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.albumsetpage.R$dimen;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MiddlePickedAlbumSetScreenFactory.kt */
/* loaded from: classes8.dex */
public final class k0d extends j0d implements m3h {
    @Override // com.oplus.aiunit.vision.m3h
    public final float a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDimension(R$dimen.album_set_pick_item_inner_padding_middle);
    }

    @Override // com.oplus.aiunit.vision.m3h
    public final float d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDimension(R$dimen.album_set_pick_item_padding_middle);
    }

    @Override // com.oplus.aiunit.vision.j0d, com.oplus.aiunit.vision.dj0
    public final int f() {
        return 4;
    }
}
