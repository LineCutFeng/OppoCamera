package com.oplus.aiunit.vision;

import com.oplus.gallery.sharepage.GalleryShareActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryShareActivity.kt */
/* loaded from: classes10.dex */
public final class dt8 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ GalleryShareActivity this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dt8(GalleryShareActivity galleryShareActivity) {
        super(1);
        this.this$0 = galleryShareActivity;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        if (i == 2 || i == 3) {
            this.this$0.finish();
        }
    }
}
