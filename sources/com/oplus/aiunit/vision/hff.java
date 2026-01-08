package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoConcisePlaybackSection.kt */
/* loaded from: classes8.dex */
public final class hff extends Lambda implements Function1<zv5<View, Drawable>, Unit> {
    public static final hff INSTANCE = new hff();

    public hff() {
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
        sha sha = zv5 instanceof sha ? (sha) zv5 : null;
        if (sha != null) {
            sha.i(0);
        }
    }
}
