package com.oplus.aiunit.vision;

import com.oplus.vfxsdk.naive.COETextureView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CollagePopoutAnimationViewBinder.kt */
@SourceDebugExtension({"SMAP\nCollagePopoutAnimationViewBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollagePopoutAnimationViewBinder.kt\ncom/oplus/gallery/collagepage/ui/popout/CollagePopoutAnimationViewBinder$bind$popoutDisturbanceAnimation$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,150:1\n262#2,2:151\n*S KotlinDebug\n*F\n+ 1 CollagePopoutAnimationViewBinder.kt\ncom/oplus/gallery/collagepage/ui/popout/CollagePopoutAnimationViewBinder$bind$popoutDisturbanceAnimation$1\n*L\n69#1:151,2\n*E\n"})
/* loaded from: classes8.dex */
public final class xc4 extends Lambda implements Function0<Unit> {
    final /* synthetic */ COETextureView $disturbanceView;

    /* compiled from: CollagePopoutAnimationViewBinder.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onAnimationStarted]";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xc4(COETextureView cOETextureView) {
        super(0);
        this.$disturbanceView = cOETextureView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.c("CollagePopoutAnimationViewBinder", 3, a.INSTANCE);
        COETextureView cOETextureView = this.$disturbanceView;
        Intrinsics.checkNotNullExpressionValue(cOETextureView, "$disturbanceView");
        cOETextureView.setVisibility(0);
    }
}
