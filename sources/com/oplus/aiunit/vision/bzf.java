package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.b;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class bzf extends Lambda implements Function1<isb, Unit> {
    final /* synthetic */ PhotoLnSSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bzf(PhotoLnSSection photoLnSSection) {
        super(1);
        this.this$0 = photoLnSSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(isb isb) {
        invoke(isb);
        return Unit.INSTANCE;
    }

    public final void invoke(isb isb) {
        Intrinsics.checkNotNullParameter(isb, "it");
        b K = this.this$0.D().K();
        List list = CollectionsKt.toList(this.this$0.d0().f11328a.f);
        K.getClass();
        Intrinsics.checkNotNullParameter(isb, "viewFrameExtractor");
        Intrinsics.checkNotNullParameter(list, "selectedSubIndexes");
        Job unused = BuildersKt__Builders_commonKt.launch$default(K, Dispatchers.getIO(), null, new w1g(K, isb, list, null), 2, null);
    }
}
