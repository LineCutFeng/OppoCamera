package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$string;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class qa2 extends Lambda implements Function1<List<cxc>, Unit> {
    public static final qa2 INSTANCE = new qa2();

    public qa2() {
        super(1);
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
        list.add(new cxc(R$string.base_jigsaw_item, false, true));
    }
}
