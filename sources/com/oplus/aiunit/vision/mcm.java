package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.helper.NetworkFloatingViewHelper;
import com.oplus.gallery.basebiz.widget.FloatingTipsView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TimelineNetworkFloatingView.kt */
@SourceDebugExtension({"SMAP\nTimelineNetworkFloatingView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineNetworkFloatingView.kt\ncom/oplus/gallery/timelinepage/childview/TimelineNetworkFloatingView$networkFloatingViewAsync$1\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,124:1\n142#2,8:125\n*S KotlinDebug\n*F\n+ 1 TimelineNetworkFloatingView.kt\ncom/oplus/gallery/timelinepage/childview/TimelineNetworkFloatingView$networkFloatingViewAsync$1\n*L\n61#1:125,8\n*E\n"})
/* loaded from: classes10.dex */
public final class mcm extends Lambda implements Function0<FloatingTipsView> {
    final /* synthetic */ ncm this$0;

    /* compiled from: TimelineNetworkFloatingView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<NetworkFloatingViewHelper.ClickType, Unit> {
        final /* synthetic */ ncm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ncm ncm) {
            super(1);
            this.this$0 = ncm;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(NetworkFloatingViewHelper.ClickType clickType) {
            invoke(clickType);
            return Unit.INSTANCE;
        }

        public final void invoke(NetworkFloatingViewHelper.ClickType clickType) {
            Intrinsics.checkNotNullParameter(clickType, "<anonymous parameter 0>");
            this.this$0.a();
            this.this$0.c.b();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mcm(ncm ncm) {
        super(0);
        this.this$0 = ncm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final FloatingTipsView invoke() {
        Context context = this.this$0.f7544a.getContext();
        if (context == null) {
            return null;
        }
        FloatingTipsView a2 = NetworkFloatingViewHelper.a(NetworkFloatingViewHelper.TipsType.TIME_LINE, context, new a(this.this$0));
        ncm ncm = this.this$0;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 81;
        int dimensionPixelSize = a2.getResources().getDimensionPixelSize(R$dimen.main_floating_network_margin_horizontal);
        layoutParams.setMargins(dimensionPixelSize, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, dimensionPixelSize, ncm.b.b());
        ncm.c.a(a2, layoutParams);
        return a2;
    }
}
