package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplus.gallery.business.renderer.olive.OLiveRenderer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveSection.kt */
/* loaded from: classes9.dex */
public final class agg extends Lambda implements Function1<zv5<View, Drawable>, Unit> {
    final /* synthetic */ boolean $forcePageBrightenEnable;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public agg(boolean z) {
        super(1);
        this.$forcePageBrightenEnable = z;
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
        OLiveRenderer oLiveRenderer = zv5 instanceof OLiveRenderer ? (OLiveRenderer) zv5 : null;
        if (oLiveRenderer != null) {
            oLiveRenderer.g(this.$forcePageBrightenEnable);
        }
    }
}
