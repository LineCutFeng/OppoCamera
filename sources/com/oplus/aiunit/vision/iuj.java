package com.oplus.aiunit.vision;

import androidx.lifecycle.ViewModelStoreOwner;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectionShortcutAlbumSetDataBinding.kt */
/* loaded from: classes8.dex */
public final class iuj extends rjk {
    public final Function0<ViewModelStoreOwner> f;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iuj(xsj xsj, ysj ysj, zsj zsj, atj atj, int i) {
        super(ysj, zsj, null, atj, i);
        Intrinsics.checkNotNullParameter(xsj, "onStoreOwnerGet");
        Intrinsics.checkNotNullParameter(ysj, "onLifecycleOwnerGet");
        Intrinsics.checkNotNullParameter(zsj, "onParentWidthGet");
        Intrinsics.checkNotNullParameter(atj, "onAlbumSetScreenAdapterGet");
        this.f = xsj;
    }
}
