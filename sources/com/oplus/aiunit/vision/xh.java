package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.template.editor.data.ItemStatus;
import com.oplus.gallery.photoeditor.R$drawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIUnitModelMenuItemViewUpdater.kt */
/* loaded from: classes10.dex */
public final class xh extends Lambda implements Function1<sl6, Unit> {
    public static final xh INSTANCE = new xh();

    public xh() {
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
        ItemStatus status = sl6.getStatus();
        ItemStatus itemStatus = ItemStatus.READY_LOAD;
        if (status != itemStatus) {
            sl6.setStatus(itemStatus);
            sl6.setNonDefaultStatusIconResId(R$drawable.ic_editor_download);
        }
    }
}
