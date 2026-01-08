package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.widget.BlurButtonWrapperView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TabFragment.kt */
@SourceDebugExtension({"SMAP\nTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabFragment.kt\ncom/coloros/gallery3d/app/tab/TabFragment$registerAnimElement$4$2$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,2090:1\n260#2:2091\n*S KotlinDebug\n*F\n+ 1 TabFragment.kt\ncom/coloros/gallery3d/app/tab/TabFragment$registerAnimElement$4$2$1\n*L\n935#1:2091\n*E\n"})
/* loaded from: classes5.dex */
public final class brl extends Lambda implements Function0<Boolean> {
    final /* synthetic */ BlurButtonWrapperView $blurViewWrapper;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public brl(BlurButtonWrapperView blurButtonWrapperView) {
        super(0);
        this.$blurViewWrapper = blurButtonWrapperView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z = true;
        if (!(this.$blurViewWrapper.getVisibility() == 0) || this.$blurViewWrapper.isEnabled()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
