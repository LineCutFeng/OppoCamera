package com.oplus.gallery.business_lib.helper;

import com.oplus.aiunit.vision.cxc;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class i extends Lambda implements Function1<List<cxc>, Unit> {
    final /* synthetic */ ArrayList<cxc> $menuList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i(ArrayList<cxc> arrayList) {
        super(1);
        this.$menuList = arrayList;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<cxc> list) {
        invoke(list);
        return Unit.INSTANCE;
    }

    public final void invoke(List<cxc> list) {
        Intrinsics.checkNotNullParameter(list, "itemList");
        list.addAll(this.$menuList);
    }
}
