package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareViewBinding.kt */
/* loaded from: classes10.dex */
public final class dbk extends Lambda implements Function0<String> {
    final /* synthetic */ ListViewModel<qlc, vbb>.a $activeDataInfo;
    final /* synthetic */ Integer $lastTotalCount;
    final /* synthetic */ int $totalCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dbk(int i, Integer num, ListViewModel<qlc, vbb>.a aVar) {
        super(0);
        this.$totalCount = i;
        this.$lastTotalCount = num;
        this.$activeDataInfo = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "refreshGalleryUI. totalCount Changed.new=" + this.$totalCount + ",old=" + this.$lastTotalCount + ",differ=" + this.$activeDataInfo.b;
    }
}
