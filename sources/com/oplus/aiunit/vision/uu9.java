package com.oplus.aiunit.vision;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.standard_lib.ui.toolbar.behavior.HeaderTipScrollBehavior;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HeaderTipScrollBehavior.kt */
@SourceDebugExtension({"SMAP\nHeaderTipScrollBehavior.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeaderTipScrollBehavior.kt\ncom/oplus/gallery/standard_lib/ui/toolbar/behavior/HeaderTipScrollBehavior$canScrollHead$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,542:1\n260#2:543\n*S KotlinDebug\n*F\n+ 1 HeaderTipScrollBehavior.kt\ncom/oplus/gallery/standard_lib/ui/toolbar/behavior/HeaderTipScrollBehavior$canScrollHead$1\n*L\n175#1:543\n*E\n"})
/* loaded from: classes10.dex */
public final class uu9 extends Lambda implements Function0<String> {
    final /* synthetic */ int $dy;
    final /* synthetic */ boolean $isHeightNormalRange;
    final /* synthetic */ boolean $scrollEnable;
    final /* synthetic */ View $view;
    final /* synthetic */ int $viewHeight;
    final /* synthetic */ HeaderTipScrollBehavior this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uu9(boolean z, int i, HeaderTipScrollBehavior headerTipScrollBehavior, boolean z2, int i2, View view) {
        super(0);
        this.$scrollEnable = z;
        this.$dy = i;
        this.this$0 = headerTipScrollBehavior;
        this.$isHeightNormalRange = z2;
        this.$viewHeight = i2;
        this.$view = view;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[canScrollHead] scrollEnable=");
        sb.append(this.$scrollEnable);
        sb.append(" dy=");
        sb.append(this.$dy);
        sb.append(" lastScrollY=");
        sb.append(this.this$0.l);
        sb.append(" isHeightNormalRange=");
        sb.append(this.$isHeightNormalRange);
        sb.append(" viewHeight=");
        sb.append(this.$viewHeight);
        sb.append(" scrollState=");
        RecyclerView recyclerView = this.this$0.b;
        sb.append(recyclerView != null ? Integer.valueOf(recyclerView.getScrollState()) : null);
        sb.append(" isVisible=");
        sb.append(this.$view.getVisibility() == 0);
        sb.append(" headerTipHeight=");
        sb.append(this.this$0.e);
        return sb.toString();
    }
}
