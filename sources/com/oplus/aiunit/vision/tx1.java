package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* compiled from: BaseTimeNodeFragment.kt */
/* loaded from: classes8.dex */
public final class tx1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ BaseTimeNodeFragment this$0;

    /* compiled from: BaseTimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Presentations size should equals to slidingWindows size.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tx1(BaseTimeNodeFragment baseTimeNodeFragment) {
        super(0);
        this.this$0 = baseTimeNodeFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.Q3().o0(this.this$0.h4());
        List<jt1<?>> g4 = this.this$0.g4();
        int size = g4.size();
        Integer p0 = this.this$0.Q3().p0();
        if (p0 != null && size == p0.intValue()) {
            TimelineView P3 = this.this$0.P3();
            KProperty<Object>[] kPropertyArr = TimelineView.i0;
            P3.P(g4, true, false);
            if (this.this$0.P3().n.d.h) {
                this.this$0.t4();
            }
            this.this$0.P3().getLayoutRunnable().run();
            return;
        }
        kg8.H("BaseTimeNodeFragment", 3, a.INSTANCE);
    }
}
