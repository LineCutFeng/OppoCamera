package com.oplus.aiunit.vision;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.business_lib.timeline.diff.ElementAdapter;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.timelinepage.slotcarouse.SlotCarouselView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FilenameUtils;

/* compiled from: SlotCarouselController.kt */
@SourceDebugExtension({"SMAP\nSlotCarouselController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotCarouselController.kt\ncom/oplus/gallery/timelinepage/slotcarouse/SlotCarouselController\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,385:1\n329#2,4:386\n*S KotlinDebug\n*F\n+ 1 SlotCarouselController.kt\ncom/oplus/gallery/timelinepage/slotcarouse/SlotCarouselController\n*L\n315#1:386,4\n*E\n"})
/* loaded from: classes10.dex */
public final class svk {

    /* renamed from: a  reason: collision with root package name */
    public final TimelineView f10104a;
    public final SlotCarouselView b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final e j;
    public final h73 l;
    public xs7 m;
    public final g n;
    public final d o;
    public final f p;
    public final c q;
    public final b r;
    public final LinkedHashMap s;
    public final ArrayList t;
    public final awl u;
    public int g = Integer.MIN_VALUE;
    public int h = Integer.MAX_VALUE;
    public final cj0 i = new cj0();
    public int k = -1;

    /* compiled from: SlotCarouselController.kt */
    /* loaded from: classes10.dex */
    public static final class a implements kbe {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ svk f10105a;

        public a(svk svk) {
            this.f10105a = svk;
        }

        @Override // com.oplus.aiunit.vision.kbe
        public final void a(g73 g73) {
            Pair pair;
            boolean z;
            StringBuilder sb = new StringBuilder("onFocusSourceChanged. source=");
            sb.append(g73);
            sb.append(", pressedCardIndex=");
            svk svk = this.f10105a;
            sb.append(svk.k);
            kg8.e("TIMELINE.SlotCarouselController", sb.toString(), null);
            kg8.e("TIMELINE.SlotCarouselController", "updateSlotCarouselViewPosition. " + g73 + FilenameUtils.EXTENSION_SEPARATOR, null);
            TimelineView timelineView = svk.f10104a;
            SlotCarouselView slotCarouselView = svk.b;
            if (g73 == null) {
                timelineView.setPlaceHolder(null);
                slotCarouselView.setVisibility(4);
                return;
            }
            boolean z2 = false;
            slotCarouselView.setVisibility(0);
            Rect rect = new Rect();
            BaseLayouter i = timelineView.n.d.i();
            int i2 = g73.f4445a;
            i.N(false, i2, rect);
            ViewGroup.LayoutParams layoutParams = slotCarouselView.getLayoutParams();
            if (layoutParams != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.width = rect.width();
                layoutParams2.height = rect.height();
                if (i.E) {
                    pair = new Pair(Integer.valueOf(i.h - rect.left), Integer.valueOf(i.h - rect.right));
                } else {
                    pair = new Pair(Integer.valueOf(rect.left), Integer.valueOf(rect.right));
                }
                layoutParams2.setMargins(((Number) pair.getFirst()).intValue(), rect.top, ((Number) pair.getSecond()).intValue(), rect.bottom);
                slotCarouselView.setLayoutParams(layoutParams2);
                cph cph = timelineView.n;
                float f = cph.d.i.h;
                slotCarouselView.setOutlineProvider(new tvk(slotCarouselView, f));
                if (f > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                slotCarouselView.setClipToOutline(z);
                slotCarouselView.setTranslationY(-((float) (timelineView.getScrollY() + timelineView.n.d.i().A)));
                jt1<?> jt1 = cph.d;
                e68 e68 = new e68();
                int dimensionPixelSize = slotCarouselView.getResources().getDimensionPixelSize(R$dimen.base_timeline_slot_border_width);
                int i3 = e68.b;
                Paint paint = e68.f3561a;
                if (i3 != dimensionPixelSize) {
                    e68.b = dimensionPixelSize;
                    paint.setStrokeWidth((float) dimensionPixelSize);
                }
                int color = slotCarouselView.getContext().getColor(R$color.common_round_drawable_frame_stroke_color);
                if (e68.c != color) {
                    e68.c = color;
                    paint.setColor(color);
                }
                e68.d = jt1.i.h;
                e68.e = true;
                slotCarouselView.setForeground(e68);
                f73 b = svk.b();
                int i4 = g73.b;
                if (b != null) {
                    b.f(i4, i2);
                }
                if (svk.k == i4) {
                    z2 = true;
                }
                svk.l.a(z2);
                timelineView.setPlaceHolder(new TimelineView.k(i2, true));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
    }

    /* compiled from: SlotCarouselController.kt */
    /* loaded from: classes10.dex */
    public static final class b implements View.OnAttachStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ svk f10106a;

        public b(svk svk) {
            this.f10106a = svk;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            Intrinsics.checkNotNullParameter(view, "v");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            Intrinsics.checkNotNullParameter(view, "v");
            svk svk = this.f10106a;
            svk.i.getClass();
            svk.a();
        }
    }

    /* compiled from: SlotCarouselController.kt */
    /* loaded from: classes10.dex */
    public static final class c implements ElementAdapter.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ svk f10107a;

        public c(svk svk) {
            this.f10107a = svk;
        }

        @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter.b
        public final void onFinish() {
            this.f10107a.e(false);
        }

        @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter.b
        public final void onStart() {
            this.f10107a.e(true);
        }
    }

    /* compiled from: SlotCarouselController.kt */
    /* loaded from: classes10.dex */
    public static final class d implements TimelineView.c {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ svk f10108a;

        public d(svk svk) {
            this.f10108a = svk;
        }

        @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.c
        public final void a() {
            kg8.e("TIMELINE.SlotCarouselController", "onHorizontalSliding.", null);
            svk svk = this.f10108a;
            svk.i.getClass();
            svk.a();
        }
    }

    /* compiled from: SlotCarouselController.kt */
    /* loaded from: classes10.dex */
    public static final class e implements TimelineView.f {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ svk f10109a;

        public e(svk svk) {
            this.f10109a = svk;
        }

        @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.f
        public final void b(int i) {
            svk svk = this.f10109a;
            SlotCarouselView slotCarouselView = svk.b;
            TimelineView timelineView = svk.f10104a;
            slotCarouselView.setTranslationY(-((float) (timelineView.getScrollY() + timelineView.n.d.i().A)));
        }

        @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.f
        public final void c(int i, int i2) {
            svk svk = this.f10109a;
            if (i != 0) {
                svk.a();
                return;
            }
            svk.j();
            TimelineView timelineView = svk.f10104a;
            if (Intrinsics.areEqual(timelineView.l(), "PICKED_YEAR")) {
                int e = timelineView.n.d.i().e();
                int J = timelineView.n.d.i().J(e);
                timelineView.n.d.n().l(J);
                StringBuilder sb = new StringBuilder("onScrollStateChanged. IDLE. update focusNodeIndex ");
                sb.append(J);
                sb.append(", ");
                d3c.a(sb, e, "TIMELINE.SlotCarouselController", null);
            }
        }
    }

    /* compiled from: SlotCarouselController.kt */
    /* loaded from: classes10.dex */
    public static final class f implements okl {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ svk f10110a;

        public f(svk svk) {
            this.f10110a = svk;
        }

        @Override // com.oplus.aiunit.vision.okl
        public final void a(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "fromType");
            Intrinsics.checkNotNullParameter(str2, "toType");
            this.f10110a.g(false);
        }

        @Override // com.oplus.aiunit.vision.okl
        public final void b(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "fromType");
            Intrinsics.checkNotNullParameter(str2, "toType");
            this.f10110a.g(true);
        }
    }

    /* compiled from: SlotCarouselController.kt */
    @SourceDebugExtension({"SMAP\nSlotCarouselController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotCarouselController.kt\ncom/oplus/gallery/timelinepage/slotcarouse/SlotCarouselController$touchEventListener$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,385:1\n1#2:386\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class g implements TimelineView.h {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ svk f10111a;

        public g(svk svk) {
            this.f10111a = svk;
        }

        @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.h
        public final void onTouchEvent(MotionEvent motionEvent) {
            boolean z;
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            svk svk = this.f10111a;
            if (!svk.f) {
                TimelineView timelineView = svk.f10104a;
                if (Intrinsics.areEqual(timelineView.l(), "PICKED_MONTH") || Intrinsics.areEqual(timelineView.l(), "PICKED_YEAR")) {
                    if (motionEvent.getAction() == 0 && motionEvent.getPointerCount() == 1) {
                        h73 h73 = svk.l;
                        svk.m = new xs7(h73, 0);
                        int intValue = ((Number) BaseLayouter.s(timelineView.n.d.i(), (int) motionEvent.getX(), (int) motionEvent.getY(), null, false, false, 60).component2()).intValue();
                        kg8.e("TIMELINE.SlotCarouselController", "onTouchEvent. pressedCardIndex=" + svk.k, null);
                        f73 b = svk.b();
                        if (b != null) {
                            svk.k = b.c(intValue);
                        }
                        g73 focusSource = svk.b.getFocusSource();
                        if (focusSource == null || svk.k != focusSource.b) {
                            z = false;
                        } else {
                            z = true;
                        }
                        h73.a(z);
                    }
                    if (motionEvent.getPointerCount() != 1) {
                        xs7 xs7 = svk.m;
                        if (xs7 != null) {
                            xs7.a(false);
                        }
                    } else {
                        xs7 xs72 = svk.m;
                        if (xs72 != null) {
                            bt7.c(xs72, motionEvent);
                        }
                    }
                    if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && svk.k != -1) {
                        svk.j();
                        svk.k = -1;
                    }
                }
            }
        }
    }

    public svk(TimelineView timelineView, TimelineViewModel timelineViewModel, SlotCarouselView slotCarouselView) {
        Intrinsics.checkNotNullParameter(timelineView, "timelineView");
        Intrinsics.checkNotNullParameter(timelineViewModel, "timelineViewModel");
        Intrinsics.checkNotNullParameter(slotCarouselView, "slotCarouselView");
        this.f10104a = timelineView;
        this.b = slotCarouselView;
        this.d = timelineView.w();
        this.f = !timelineViewModel.isResumed();
        e eVar = new e(this);
        this.j = eVar;
        this.l = new h73(slotCarouselView);
        g gVar = new g(this);
        this.n = gVar;
        d dVar = new d(this);
        this.o = dVar;
        f fVar = new f(this);
        this.p = fVar;
        c cVar = new c(this);
        this.q = cVar;
        b bVar = new b(this);
        this.r = bVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("PICKED_DAY", new x4h(timelineView, timelineViewModel));
        linkedHashMap.put("PICKED_MONTH", new a6h(timelineView, timelineViewModel));
        linkedHashMap.put("PICKED_YEAR", new p6h(timelineView, timelineViewModel));
        this.s = linkedHashMap;
        timelineView.g(eVar);
        timelineView.h(gVar);
        timelineView.i(fVar);
        Intrinsics.checkNotNullParameter(cVar, "listener");
        cph cph = timelineView.n;
        cph.getClass();
        Intrinsics.checkNotNullParameter(cVar, "listener");
        ArrayList<ElementAdapter.b> arrayList = cph.k;
        if (!arrayList.contains(cVar)) {
            arrayList.add(cVar);
        }
        Intrinsics.checkNotNullParameter(dVar, "listener");
        ArrayList arrayList2 = timelineView.g0;
        if (!arrayList2.contains(dVar)) {
            arrayList2.add(dVar);
        }
        slotCarouselView.setLooping(true);
        slotCarouselView.addOnAttachStateChangeListener(bVar);
        slotCarouselView.setOnStateChangeListener(new a(this));
        this.t = new ArrayList();
        this.u = new awl(this, 5);
    }

    public final void a() {
        boolean z;
        Handler handler;
        StringBuilder sb = new StringBuilder("clearFocusIndices. focusIndices: ");
        ArrayList arrayList = this.t;
        sb.append(arrayList);
        kg8.e("TIMELINE.SlotCarouselController", sb.toString(), null);
        TimelineView timelineView = this.f10104a;
        Handler handler2 = timelineView.getHandler();
        awl awl = this.u;
        if (handler2 == null || !handler2.hasCallbacks(awl)) {
            z = false;
        } else {
            z = true;
        }
        if (z && (handler = timelineView.getHandler()) != null) {
            handler.removeCallbacks(awl);
        }
        if (!arrayList.isEmpty()) {
            arrayList.clear();
            c(CollectionsKt.emptyList());
        }
    }

    public final f73 b() {
        return (f73) this.s.get(this.f10104a.n.d.i.f4628a);
    }

    public final void c(List<Integer> list) {
        List<g73> list2;
        boolean z;
        kg8.e("TIMELINE.SlotCarouselController", "onFocusIndicesChanged. list: " + list, null);
        f73 b2 = b();
        if (b2 == null || (list2 = b2.a(list)) == null) {
            list2 = CollectionsKt.emptyList();
        }
        SlotCarouselView slotCarouselView = this.b;
        slotCarouselView.getClass();
        Intrinsics.checkNotNullParameter(list2, "sources");
        StringBuilder sb = new StringBuilder("isSameList. last: ");
        ArrayList arrayList = slotCarouselView.f15599a;
        sb.append(arrayList);
        sb.append(", now: ");
        sb.append(list2);
        kg8.e("TIMELINE.SlotCarouselView", sb.toString(), null);
        boolean z2 = false;
        if (list2.size() == arrayList.size()) {
            List<Pair> zip = CollectionsKt.zip(list2, arrayList);
            if (!(zip instanceof Collection) || !zip.isEmpty()) {
                for (Pair pair : zip) {
                    if (((g73) pair.component1()).f4445a == ((g73) pair.component2()).f4445a) {
                        z = true;
                        continue;
                    } else {
                        z = false;
                        continue;
                    }
                    if (!z) {
                        break;
                    }
                }
            }
            z2 = true;
            nl.f("isSameList. result -> ", z2, "TIMELINE.SlotCarouselView", null);
        }
        if (!z2) {
            slotCarouselView.o();
            slotCarouselView.setSourceList(list2);
            if (!slotCarouselView.n()) {
                slotCarouselView.setVisibility(4);
            }
        }
    }

    public final void d() {
        kg8.e("TIMELINE.SlotCarouselController", "release.", null);
        this.i.getClass();
        TimelineView timelineView = this.f10104a;
        timelineView.setPlaceHolder(null);
        Handler handler = timelineView.getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.u);
        }
        e eVar = this.j;
        Intrinsics.checkNotNullParameter(eVar, "listener");
        timelineView.e0.remove(eVar);
        g gVar = this.n;
        Intrinsics.checkNotNullParameter(gVar, "listener");
        timelineView.d0.remove(gVar);
        f fVar = this.p;
        Intrinsics.checkNotNullParameter(fVar, "listener");
        com.oplus.gallery.business_lib.timeline.presentation.b bVar = timelineView.o;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(fVar, "listener");
        bVar.e.remove(fVar);
        c cVar = this.q;
        Intrinsics.checkNotNullParameter(cVar, "listener");
        cph cph = timelineView.n;
        cph.getClass();
        Intrinsics.checkNotNullParameter(cVar, "listener");
        cph.k.remove(cVar);
        d dVar = this.o;
        Intrinsics.checkNotNullParameter(dVar, "listener");
        timelineView.g0.remove(dVar);
        SlotCarouselView slotCarouselView = this.b;
        slotCarouselView.removeOnAttachStateChangeListener(this.r);
        slotCarouselView.k();
        slotCarouselView.setVisibility(8);
    }

    public final void e(boolean z) {
        this.e = z;
        kg8.e("TIMELINE.SlotCarouselController", "isElementAnimating. changed. value=" + this.e, null);
        j();
    }

    public final void f(boolean z) {
        this.f = z;
        k3c.a(new StringBuilder("isPaused. changed. value="), this.f, "TIMELINE.SlotCarouselController", null);
        SlotCarouselView slotCarouselView = this.b;
        if (z) {
            slotCarouselView.j();
        } else {
            slotCarouselView.m();
        }
        j();
    }

    public final void g(boolean z) {
        this.c = z;
        kg8.e("TIMELINE.SlotCarouselController", "isPresentationSwitching. changed. value=" + this.c, null);
        j();
    }

    public final void h(boolean z) {
        this.d = z;
        kg8.e("TIMELINE.SlotCarouselController", "isSelectionMode. changed. value=" + this.d, null);
        j();
    }

    public final void i() {
        TimelineView timelineView = this.f10104a;
        timelineView.setPlaceHolder(null);
        this.i.getClass();
        timelineView.post(new bf8(this, 7));
    }

    public final void j() {
        if (this.c || this.d || this.e) {
            StringBuilder sb = new StringBuilder("isPresentationSwitching=");
            sb.append(this.c);
            sb.append(", isSelectionMode=");
            sb.append(this.d);
            sb.append(", isElementAnimating=");
            sb.append(this.e);
            sb.append(", isPaused=");
            k3c.a(sb, this.f, "TIMELINE.SlotCarouselController", null);
            this.i.getClass();
            a();
        } else if (!this.f) {
            TimelineView timelineView = this.f10104a;
            Handler handler = timelineView.getHandler();
            awl awl = this.u;
            if (handler != null) {
                handler.removeCallbacks(awl);
            }
            Handler handler2 = timelineView.getHandler();
            if (handler2 != null) {
                handler2.postDelayed(awl, 300);
            }
        }
    }
}
