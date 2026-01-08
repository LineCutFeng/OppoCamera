package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.photo_page.R$dimen;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbnailSeekBar.kt */
/* loaded from: classes8.dex */
public final class e6m extends Lambda implements Function0<Float> {
    final /* synthetic */ Context $context;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e6m(Context context) {
        super(0);
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Float invoke() {
        return Float.valueOf(this.$context.getResources().getDimension(R$dimen.photopage_thumbline_item_drawable_radius));
    }
}
