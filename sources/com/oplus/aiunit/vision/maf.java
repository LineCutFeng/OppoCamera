package com.oplus.aiunit.vision;

import com.oplus.gallery.business.renderer.olive.OLiveState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoBrightenViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoBrightenViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoBrightenViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/brighten/PhotoBrightenViewModel$subscribeLiveDataFromViewModel$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,877:1\n1#2:878\n*E\n"})
/* loaded from: classes7.dex */
public final class maf extends Lambda implements Function1<OLiveState, Unit> {
    final /* synthetic */ i9f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public maf(i9f i9f) {
        super(1);
        this.this$0 = i9f;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(OLiveState oLiveState) {
        invoke(oLiveState);
        return Unit.INSTANCE;
    }

    public final void invoke(OLiveState oLiveState) {
        if (oLiveState != null) {
            this.this$0.x();
        }
    }
}
