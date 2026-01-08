package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.widget.MultiLayerImageView;
import com.oplus.gallery.timelinepage.TimelineTabFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineTabFragment.kt */
/* loaded from: classes10.dex */
public final class hem extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ MultiLayerImageView $filterButton;
    final /* synthetic */ TimelineTabFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hem(TimelineTabFragment timelineTabFragment, MultiLayerImageView multiLayerImageView) {
        super(1);
        this.this$0 = timelineTabFragment;
        this.$filterButton = multiLayerImageView;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        TimelineTabFragment timelineTabFragment = this.this$0;
        MultiLayerImageView multiLayerImageView = this.$filterButton;
        int i = TimelineTabFragment.W1;
        timelineTabFragment.Z4(multiLayerImageView, z);
        bda I4 = this.this$0.I4();
        if (I4 != null) {
            I4.b0(this.this$0.S4(), this.this$0.Q4(), z);
        }
    }
}
