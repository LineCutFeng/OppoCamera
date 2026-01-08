package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.albumsetpage.R$dimen;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SmallPickedAlbumSetScreenFactory.kt */
/* loaded from: classes8.dex */
public final class wyk extends uyk implements m3h {
    @Override // com.oplus.aiunit.vision.m3h
    public final float a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDimension(R$dimen.album_set_pick_item_inner_padding_small);
    }

    @Override // com.oplus.aiunit.vision.m3h
    public final float d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDimension(R$dimen.album_set_pick_item_padding_small);
    }
}
