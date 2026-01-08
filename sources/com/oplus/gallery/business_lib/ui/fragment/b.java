package com.oplus.gallery.business_lib.ui.fragment;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.bcm;
import com.oplus.aiunit.vision.cph;
import com.oplus.aiunit.vision.ex1;
import com.oplus.aiunit.vision.fvk;
import com.oplus.aiunit.vision.jt1;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.ybm;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.transition.widget.PhotoClipBoundTransitionView;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.gallery.business_lib.timeline.diff.ElementAdapter;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.business_lib.timeline.view.g;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.business_lib.timeline.viewmodel.e;
import com.oplus.gallery.business_lib.timeline.viewmodel.k;
import com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseTimeNodeFragment.kt */
@SourceDebugExtension({"SMAP\nBaseTimeNodeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseTimeNodeFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseTimeNodeFragment$initView$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2057:1\n262#2,2:2058\n1855#3,2:2060\n*S KotlinDebug\n*F\n+ 1 BaseTimeNodeFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseTimeNodeFragment$initView$1\n*L\n544#1:2058,2\n550#1:2060,2\n*E\n"})
/* loaded from: classes8.dex */
public final class b extends Lambda implements Function0<Unit> {
    final /* synthetic */ View $view;
    final /* synthetic */ BaseTimeNodeFragment this$0;

    /* compiled from: BaseTimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a implements TimelineView.f {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ BaseTimeNodeFragment f13708a;

        public a(BaseTimeNodeFragment baseTimeNodeFragment) {
            this.f13708a = baseTimeNodeFragment;
        }

        @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.f
        public final void b(int i) {
            int i2 = BaseTimeNodeFragment.R0;
            TemplateFragment.a aVar = this.f13708a.T;
            if (aVar != null) {
                aVar.V(i);
            }
        }

        @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.f
        public final void c(int i, int i2) {
            if (i == 0) {
                int i3 = BaseTimeNodeFragment.R0;
                BaseTimeNodeFragment baseTimeNodeFragment = this.f13708a;
                TemplateFragment.a aVar = baseTimeNodeFragment.T;
                if (aVar != null) {
                    aVar.E1(i2, baseTimeNodeFragment.P3());
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(BaseTimeNodeFragment baseTimeNodeFragment, View view) {
        super(0);
        this.this$0 = baseTimeNodeFragment;
        this.$view = view;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        BaseTimeNodeFragment baseTimeNodeFragment = this.this$0;
        int i = BaseTimeNodeFragment.R0;
        FragmentActivity activity = baseTimeNodeFragment.getActivity();
        if (activity != null) {
            View findViewById = activity.findViewById(R$id.pre_transition_view_container);
            if (findViewById != null) {
                baseTimeNodeFragment.m0 = (PhotoClipBoundTransitionView) findViewById.findViewById(R$id.pre_transition_view);
            } else {
                findViewById = null;
            }
            baseTimeNodeFragment.l0 = findViewById;
        }
        BaseTimeNodeFragment baseTimeNodeFragment2 = this.this$0;
        View findViewById2 = this.$view.findViewById(com.oplus.gallery.business_lib.R$id.timeline_view);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        TimelineView timelineView = (TimelineView) findViewById2;
        baseTimeNodeFragment2.getClass();
        Intrinsics.checkNotNullParameter(timelineView, "<set-?>");
        baseTimeNodeFragment2.g0 = timelineView;
        this.this$0.P3().setTimelineViewModel(this.this$0.Q3());
        TimelineView P3 = this.this$0.P3();
        BaseTimeNodeFragment.b.a aVar = (BaseTimeNodeFragment.b.a) this.this$0.G0.getValue();
        P3.getClass();
        Intrinsics.checkNotNullParameter(aVar, "listener");
        cph cph = P3.n;
        cph.getClass();
        Intrinsics.checkNotNullParameter(aVar, "listener");
        ArrayList<ElementAdapter.b> arrayList = cph.k;
        if (!arrayList.contains(aVar)) {
            arrayList.add(aVar);
        }
        this.this$0.P3().setOnItemLongClickListener(this.this$0);
        this.this$0.P3().setOnElementClickListener(this.this$0);
        this.this$0.P3().g(new a(this.this$0));
        BaseTimeNodeFragment baseTimeNodeFragment3 = this.this$0;
        View findViewById3 = this.$view.findViewById(com.oplus.gallery.business_lib.R$id.timeline_top_translucent_view);
        if (findViewById3 != null) {
            findViewById3.setAlpha(0.0f);
            findViewById3.setVisibility(0);
        } else {
            findViewById3 = null;
        }
        baseTimeNodeFragment3.I0 = findViewById3;
        List<jt1<?>> g4 = this.this$0.g4();
        int size = g4.size();
        Integer p0 = this.this$0.Q3().p0();
        if (p0 == null || size != p0.intValue()) {
            throw new IllegalStateException("Presentations size should equals to slidingWindows size.");
        }
        BaseTimeNodeFragment baseTimeNodeFragment4 = this.this$0;
        Iterator<T> it = g4.iterator();
        while (it.hasNext()) {
            jt1 jt1 = (jt1) it.next();
            ybm m0 = baseTimeNodeFragment4.Q3().m0(jt1.i.f4628a);
            if (m0 != null) {
                Intrinsics.checkNotNullParameter(m0, "<set-?>");
                jt1.q = m0;
            }
        }
        boolean f3 = this.this$0.f3();
        TimelineView P32 = this.this$0.P3();
        BaseTimeNodeFragment baseTimeNodeFragment5 = this.this$0;
        String I3 = baseTimeNodeFragment5.I3();
        P32.getClass();
        Intrinsics.checkNotNullParameter(baseTimeNodeFragment5, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(g4, "presentations");
        qi8.b("TIMELINE.TimelineView.init", new g(P32, g4, I3, baseTimeNodeFragment5));
        this.this$0.P3().setRevertLayoutDirection(this.this$0.a4() ? f3 : false);
        if (!this.this$0.Z3()) {
            this.this$0.P3().n.d.y = false;
        }
        e eVar = this.this$0.Q3().p;
        if (eVar != null) {
            eVar.a(new fvk(f3));
        }
        BaseTimeNodeFragment baseTimeNodeFragment6 = this.this$0;
        kg8.e(baseTimeNodeFragment6.e0, "initReLoadListener", null);
        TimelineViewModel Q3 = baseTimeNodeFragment6.Q3();
        Q3.o = new ex1(baseTimeNodeFragment6);
        e eVar2 = Q3.p;
        if (eVar2 != null) {
            eVar2.a(new k(Q3));
        }
        if (this.this$0.z4()) {
            TimelineViewModel Q32 = this.this$0.Q3();
            String str = this.this$0.s0;
            Q32.getClass();
            TimeNodeType[] values = TimeNodeType.values();
            int length = values.length;
            for (int i2 = 0; i2 < length; i2++) {
                TimeNodeType timeNodeType = values[i2];
                if (!(timeNodeType == TimeNodeType.PICKED_YEAR || timeNodeType == TimeNodeType.MONTH || timeNodeType == TimeNodeType.YEAR)) {
                    Q32.v.put(timeNodeType, new bcm(timeNodeType, str));
                }
            }
        }
        TimelineViewModel timelineViewModel = this.this$0.P3().getTimelineViewModel();
        BaseTimeNodeFragment baseTimeNodeFragment7 = this.this$0;
        timelineViewModel.k = baseTimeNodeFragment7;
        baseTimeNodeFragment7.U3(this.$view);
    }
}
