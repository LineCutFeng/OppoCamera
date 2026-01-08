package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoCleanModel.kt */
/* loaded from: classes9.dex */
public final class dcf<Data> extends a<Data> {
    public dcf() {
        super(null, 1, null);
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final void registerContentChangedListener(o9e o9e) {
        Intrinsics.checkNotNullParameter(o9e, "listener");
        super.registerContentChangedListener(o9e);
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final void unregisterContentChangedListener(o9e o9e) {
        Intrinsics.checkNotNullParameter(o9e, "listener");
        super.unregisterContentChangedListener(o9e);
    }
}
