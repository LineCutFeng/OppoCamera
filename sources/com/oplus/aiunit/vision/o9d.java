package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$dimen;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MoveToDrawable.kt */
/* loaded from: classes8.dex */
public final class o9d extends Lambda implements Function0<Float> {
    final /* synthetic */ p9d this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o9d(p9d p9d) {
        super(0);
        this.this$0 = p9d;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Float invoke() {
        return Float.valueOf(this.this$0.f8398a.getResources().getDimension(R$dimen.base_album_small_item_cover_image_corner_radius));
    }
}
