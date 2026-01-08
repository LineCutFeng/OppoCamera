package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.framework.abilities.map.LatLng;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DynamicMapCover.kt */
/* loaded from: classes8.dex */
public final class iz5 extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $bitMap;
    final /* synthetic */ LatLng $position;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iz5(LatLng latLng, Bitmap bitmap) {
        super(0);
        this.$position = latLng;
        this.$bitMap = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "internal BitmapResultCallback invoked position " + this.$position + ", bitmap " + this.$bitMap;
    }
}
