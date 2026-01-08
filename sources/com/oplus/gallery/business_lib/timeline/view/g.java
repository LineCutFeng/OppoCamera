package com.oplus.gallery.business_lib.timeline.view;

import android.view.MotionEvent;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleOwner;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.oplus.aiunit.vision.aza;
import com.oplus.aiunit.vision.cph;
import com.oplus.aiunit.vision.hdm;
import com.oplus.aiunit.vision.hph;
import com.oplus.aiunit.vision.jph;
import com.oplus.aiunit.vision.jt1;
import com.oplus.aiunit.vision.lm5;
import com.oplus.aiunit.vision.lph;
import com.oplus.aiunit.vision.sok;
import com.oplus.aiunit.vision.z62;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.widget.scroller.FastScrollerButtonView;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.support.appcompat.R$attr;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* compiled from: TimelineView.kt */
/* loaded from: classes8.dex */
public final class g extends Lambda implements Function0<Unit> {
    final /* synthetic */ String $defaultType;
    final /* synthetic */ LifecycleOwner $lifecycleOwner;
    final /* synthetic */ List<jt1<?>> $presentations;
    final /* synthetic */ TimelineView this$0;

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function2<String, String, Unit> {
        final /* synthetic */ TimelineView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(TimelineView timelineView) {
            super(2);
            this.this$0 = timelineView;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
            invoke(str, str2);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "oldType");
            Intrinsics.checkNotNullParameter(str2, "newType");
            TimelineViewModel timelineViewModel = this.this$0.getTimelineViewModel();
            TimelineViewModel.b bVar = TimelineViewModel.U;
            timelineViewModel.l0(str2, false);
            Function2<String, String, Unit> switchCallback = this.this$0.getSwitchCallback();
            if (switchCallback != null) {
                switchCallback.invoke(str, str2);
            }
            this.this$0.invalidate();
            FastScrollerButtonView fastScrollerButtonView = this.this$0.q;
            if (fastScrollerButtonView != null) {
                fastScrollerButtonView.setVisibility(8);
            }
            TimelineView timelineView = this.this$0;
            timelineView.setVerticalScrollBarEnabled(timelineView.n.d.h());
        }
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ TimelineView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(TimelineView timelineView) {
            super(1);
            this.this$0 = timelineView;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke(str);
            return Unit.INSTANCE;
        }

        public final void invoke(String str) {
            TimelineView timelineView = this.this$0;
            Intrinsics.checkNotNull(str);
            KProperty<Object>[] kPropertyArr = TimelineView.i0;
            if (Intrinsics.areEqual(timelineView.l(), str) && timelineView.n.d.h) {
                timelineView.postInvalidate();
            }
        }
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function2<Integer, MotionEvent, Boolean> {
        final /* synthetic */ TimelineView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(TimelineView timelineView) {
            super(2);
            this.this$0 = timelineView;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Boolean invoke(Integer num, MotionEvent motionEvent) {
            return invoke(num.intValue(), motionEvent);
        }

        public final Boolean invoke(int i, MotionEvent motionEvent) {
            TimelineView.e eVar = this.this$0.O;
            return Boolean.valueOf(eVar != null ? eVar.h0(i, motionEvent) : false);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.jt1<?>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g(TimelineView timelineView, List<? extends jt1<?>> list, String str, LifecycleOwner lifecycleOwner) {
        super(0);
        this.this$0 = timelineView;
        this.$presentations = list;
        this.$defaultType = str;
        this.$lifecycleOwner = lifecycleOwner;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        TimelineView timelineView = this.this$0;
        ViewCompat.setAccessibilityDelegate(timelineView, timelineView.U);
        cph cph = this.this$0.n;
        List<jt1<?>> list = this.$presentations;
        String str = this.$defaultType;
        cph.getClass();
        Intrinsics.checkNotNullParameter(list, "presentationList");
        if (!list.isEmpty()) {
            LinkedHashMap linkedHashMap = cph.c;
            linkedHashMap.clear();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                jt1 jt1 = (jt1) it.next();
                linkedHashMap.put(jt1.i.f4628a, jt1);
            }
            jt1<?> jt12 = (jt1) linkedHashMap.get(str);
            if (jt12 == null) {
                jt12 = (jt1) CollectionsKt.first((List<? extends Object>) list);
            }
            cph.d = jt12;
            cph.c(new lph(cph));
            jt1<?> jt13 = cph.d;
            if (!jt13.h) {
                jt13.h = true;
                jt13.z();
            }
            cph cph2 = this.this$0.n;
            jt1<?> jt14 = cph2.d;
            Intrinsics.checkNotNullParameter(jt14, "<set-?>");
            cph2.e = jt14;
            TimelineView timelineView2 = this.this$0;
            timelineView2.n.f = new a(timelineView2);
            this.this$0.getTimelineViewModel().d.observe(this.$lifecycleOwner, new TimelineView.w(new b(this.this$0)));
            TimelineView timelineView3 = this.this$0;
            cph cph3 = timelineView3.n;
            cph3.getClass();
            cph3.c(new hph(timelineView3));
            this.this$0.getTimelineViewModel().l0(this.this$0.n.d.i.f4628a, true);
            TimelineView timelineView4 = this.this$0;
            cph cph4 = timelineView4.n;
            sok sok = timelineView4.V;
            cph4.getClass();
            cph4.c(new jph(cph4, sok));
            TimelineView timelineView5 = this.this$0;
            timelineView5.S = new hdm(timelineView5, timelineView5.n, timelineView5.getTimelineViewModel(), new c(this.this$0));
            this.this$0.C();
            float[] fArr = z62.p;
            int color = this.this$0.getContext().getColor(R$color.base_timeline_gray_placeholder_color);
            int a2 = lm5.a(COUIThemeUtils.getThemeAttrColor(this.this$0.getContext(), R$attr.couiColorBackgroundWithCard), this.this$0.getContext());
            ArraysKt___ArraysJvmKt.fill$default(z62.s, color, 3216, 0, 4, (Object) null);
            ArraysKt___ArraysJvmKt.fill$default(z62.t, a2, 3216, 0, 4, (Object) null);
            TimelineView timelineView6 = this.this$0;
            BaseLayouter i = timelineView6.n.d.i();
            aza aza = i instanceof aza ? (aza) i : null;
            timelineView6.D = aza != null ? aza.X : 0;
            return;
        }
        throw new IllegalArgumentException("setPresentations. Can't set empty presentations.");
    }
}
