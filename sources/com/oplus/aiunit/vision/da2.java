package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$string;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class da2 extends Lambda implements Function1<List<cxc>, Unit> {
    public static final da2 INSTANCE = new da2();

    public da2() {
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
        list.add(new cxc(R$string.collage_static_puzzle, false, true));
        list.add(new cxc(R$string.collage_live_puzzle, false, true));
    }
}
