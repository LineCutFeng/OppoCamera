package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSViewModel.kt */
/* loaded from: classes8.dex */
public final class i2g extends Lambda implements Function1<List<? extends Uri>, List<? extends Bitmap>> {
    final /* synthetic */ av5 $dragItem;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i2g(av5 av5) {
        super(1);
        this.$dragItem = av5;
    }

    public final List<Bitmap> invoke(List<? extends Uri> list) {
        Intrinsics.checkNotNullParameter(list, "it");
        return CollectionsKt.listOf(this.$dragItem.f2101a);
    }
}
