package com.oplus.aiunit.vision;

import com.oplus.vfxsdk.common.e;
import com.oplus.vfxsdk.rsview.COERuntimeShaderView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeCoreViewManager.kt */
/* loaded from: classes10.dex */
public final class g1 extends Lambda implements Function1<COERuntimeShaderView, Unit> {
    public static final g1 INSTANCE = new g1();

    public g1() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(COERuntimeShaderView cOERuntimeShaderView) {
        invoke(cOERuntimeShaderView);
        return Unit.INSTANCE;
    }

    public final void invoke(COERuntimeShaderView cOERuntimeShaderView) {
        Intrinsics.checkNotNullParameter(cOERuntimeShaderView, "rsView");
        pi2.a(cOERuntimeShaderView, "FocusSizeScale", 1.0f);
        e.a.a(cOERuntimeShaderView, "default", true, null, 4);
        e.a.a(cOERuntimeShaderView, "focus-in", false, null, 6);
        cOERuntimeShaderView.d();
    }
}
