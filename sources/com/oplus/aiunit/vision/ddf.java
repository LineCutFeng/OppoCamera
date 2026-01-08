package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.DrawableKt;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoCommonViewModel.kt */
/* loaded from: classes7.dex */
public final class ddf extends Lambda implements Function1<List<? extends fue>, List<? extends Bitmap>> {
    final /* synthetic */ Drawable $drawable;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ddf(Drawable drawable) {
        super(1);
        this.$drawable = drawable;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ List<? extends Bitmap> invoke(List<? extends fue> list) {
        return invoke((List<fue>) list);
    }

    public final List<Bitmap> invoke(List<fue> list) {
        Intrinsics.checkNotNullParameter(list, "it");
        return CollectionsKt.listOf(DrawableKt.toBitmap$default(this.$drawable, 0, 0, null, 7, null));
    }
}
