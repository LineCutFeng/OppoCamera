package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class d4m extends Lambda implements Function1<PhotoItemViewData, Unit> {
    final /* synthetic */ Function1<Boolean, Unit> $bindDataReply;
    final /* synthetic */ i4m $thumbLineSlot;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d4m(i4m i4m, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$thumbLineSlot = i4m;
        this.$bindDataReply = function1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoItemViewData photoItemViewData) {
        invoke(photoItemViewData);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoItemViewData photoItemViewData) {
        this.$thumbLineSlot.b = photoItemViewData;
        this.$bindDataReply.invoke(Boolean.valueOf(photoItemViewData != null));
    }
}
