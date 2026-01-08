package com.oplus.aiunit.vision;

import com.coui.appcompat.poplist.PopupListItem;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageLivePhotoToolViewModel.kt */
/* loaded from: classes8.dex */
public final class qb4 extends Lambda implements Function0<PopupListItem.Builder> {
    final /* synthetic */ PopupListItem.Builder $builder;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qb4(PopupListItem.Builder builder) {
        super(0);
        this.$builder = builder;
    }

    @Override // kotlin.jvm.functions.Function0
    public final PopupListItem.Builder invoke() {
        return this.$builder.setIsEnable(true);
    }
}
