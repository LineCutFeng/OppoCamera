package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.ui.fragment.BaseListFragment;
import com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseListFragment.kt */
/* loaded from: classes8.dex */
public final class ir1 extends Lambda implements Function1<SelectLimitType, Unit> {
    final /* synthetic */ BaseListFragment<MediaObject, uln> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ir1(BaseListFragment<MediaObject, uln> baseListFragment) {
        super(1);
        this.this$0 = baseListFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SelectLimitType selectLimitType) {
        invoke(selectLimitType);
        return Unit.INSTANCE;
    }

    public final void invoke(SelectLimitType selectLimitType) {
        BaseListFragment<MediaObject, uln> baseListFragment = this.this$0;
        Intrinsics.checkNotNull(selectLimitType);
        baseListFragment.d4(selectLimitType);
    }
}
