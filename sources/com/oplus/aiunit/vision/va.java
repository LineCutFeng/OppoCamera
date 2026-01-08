package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.template.editor.data.ItemStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIEliminateMenuItemViewUpdater.kt */
/* loaded from: classes10.dex */
public final class va extends Lambda implements Function1<sl6, Unit> {
    public static final va INSTANCE = new va();

    public va() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(sl6 sl6) {
        invoke(sl6);
        return Unit.INSTANCE;
    }

    public final void invoke(sl6 sl6) {
        Intrinsics.checkNotNullParameter(sl6, "it");
        sl6.setStatus(ItemStatus.INSTALLING);
    }
}
