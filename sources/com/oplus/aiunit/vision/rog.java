package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class rog extends Lambda implements Function1<zv5<View, Drawable>, Unit> {
    public static final rog INSTANCE = new rog();

    public rog() {
        super(1);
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
        vja vja = zv5 instanceof vja ? (vja) zv5 : null;
        if (vja != null) {
            vja.e();
        }
    }
}
