package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveSection.kt */
/* loaded from: classes9.dex */
public final class ahg extends Lambda implements Function1<zv5<View, Drawable>, Unit> {
    final /* synthetic */ boolean $visible;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ahg(boolean z) {
        super(1);
        this.$visible = z;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(zv5<View, Drawable> zv5) {
        invoke(zv5);
        return Unit.INSTANCE;
    }

    public final void invoke(zv5<View, Drawable> zv5) {
        Intrinsics.checkNotNullParameter(zv5, "it");
        int i = this.$visible ? 0 : 4;
        sha sha = zv5 instanceof sha ? (sha) zv5 : null;
        if (sha != null) {
            sha.i(i);
        }
    }
}
