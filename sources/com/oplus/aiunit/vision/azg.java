package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoSuperTextViewModel.kt */
/* loaded from: classes8.dex */
public final class azg extends lyg {
    public final Function1<Integer, qlc> c;
    public final Lazy d = LazyKt.lazy(zyg.INSTANCE);
    public final Lazy e = LazyKt.lazy(yyg.INSTANCE);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public azg(PhotoViewModel photoViewModel, d3g d3g) {
        super(photoViewModel);
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(d3g, "mediaItemGetter");
        this.c = d3g;
    }
}
