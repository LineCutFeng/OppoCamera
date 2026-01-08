package com.oplus.gallery.timelinepage.slotcarouse;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Choreographer;
import android.view.SurfaceView;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.aiunit.vision.b1e;
import com.oplus.aiunit.vision.bp;
import com.oplus.aiunit.vision.c73;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.g73;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.kbe;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mq0;
import com.oplus.aiunit.vision.rhn;
import com.oplus.aiunit.vision.sum;
import com.oplus.aiunit.vision.u61;
import com.oplus.aiunit.vision.ub5;
import com.oplus.aiunit.vision.uvk;
import com.oplus.aiunit.vision.vl3;
import com.oplus.aiunit.vision.vvk;
import com.oplus.aiunit.vision.wvk;
import com.oplus.aiunit.vision.xua;
import com.oplus.gallery.basebiz.R$drawable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FilenameUtils;

/* compiled from: SlotCarouselView.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u00105\u001a\u000204\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u000106\u0012\b\b\u0002\u00108\u001a\u00020\u001e¢\u0006\u0004\b9\u0010:J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0014\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\b\u0010\n\u001a\u0004\u0018\u00010\u0007J\u0012\u0010\r\u001a\u00020\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00148BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001d\u001a\u0004\u0018\u00010\u00198BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u001b\u0010\u001cR$\u0010$\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8\u0002@BX\u000e¢\u0006\f\n\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R'\u00103\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0-8BX\u0002¢\u0006\f\n\u0004\b0\u0010\u0010\u001a\u0004\b1\u00102¨\u0006;"}, d2 = {"Lcom/oplus/gallery/timelinepage/slotcarouse/SlotCarouselView;", "Landroid/widget/FrameLayout;", "Landroidx/lifecycle/LifecycleOwner;", "owner", "", "setLifecycleOwner", "", "Lcom/oplus/aiunit/vision/g73;", "sources", "setSourceList", "getFocusSource", "Lcom/oplus/aiunit/vision/kbe;", "listener", "setOnStateChangeListener", "Landroid/widget/ImageView;", "b", "Lkotlin/Lazy;", "getImageView", "()Landroid/widget/ImageView;", "imageView", "Landroid/view/SurfaceView;", "c", "getSurfaceView", "()Landroid/view/SurfaceView;", "surfaceView", "Landroid/graphics/Bitmap;", "d", "getMaskBitmap", "()Landroid/graphics/Bitmap;", "maskBitmap", "", "value", "i", "I", "setFocusSourceIndex", "(I)V", "focusSourceIndex", "", "l", "Z", "getLooping", "()Z", "setLooping", "(Z)V", "looping", "", "Lcom/oplus/gallery/timelinepage/slotcarouse/SourceType;", "Lcom/oplus/aiunit/vision/bp;", "m", "getPlayerMap", "()Ljava/util/Map;", "playerMap", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "timelinepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSlotCarouselView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotCarouselView.kt\ncom/oplus/gallery/timelinepage/slotcarouse/SlotCarouselView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,449:1\n1726#2,3:450\n1#3:453\n215#4,2:454\n215#4,2:456\n*S KotlinDebug\n*F\n+ 1 SlotCarouselView.kt\ncom/oplus/gallery/timelinepage/slotcarouse/SlotCarouselView\n*L\n140#1:450,3\n329#1:454,2\n340#1:456,2\n*E\n"})
/* loaded from: classes10.dex */
public final class SlotCarouselView extends FrameLayout {
    public static final /* synthetic */ int n = 0;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f15599a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final mq0 e;
    public kbe f;
    public final c73 g;
    public final vl3 h;
    public int i;
    public boolean j;
    public SourceType k;
    public boolean l;
    public final Lazy m;

    /* compiled from: SlotCarouselView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1<ub5, Unit> $completeAction;
        final /* synthetic */ int $retryCount;
        final /* synthetic */ g73 $source;
        final /* synthetic */ SlotCarouselView $this_run;

        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.ub5, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SlotCarouselView slotCarouselView, g73 g73, int i, Function1<? super ub5, Unit> function1) {
            super(0);
            this.$this_run = slotCarouselView;
            this.$source = g73;
            this.$retryCount = i;
            this.$completeAction = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Function1<ub5, Unit> function1 = this.$completeAction;
            int i = SlotCarouselView.n;
            this.$this_run.g(this.$source, this.$retryCount - 1, function1);
        }
    }

    /* compiled from: SlotCarouselView.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<ImageView> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return new ImageView(this.$context);
        }
    }

    /* compiled from: SlotCarouselView.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Bitmap> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Bitmap invoke() {
            Drawable drawable = ContextCompat.getDrawable(this.$context, R$drawable.base_album_picked_year_month_mask_repeat);
            BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
            if (bitmapDrawable != null) {
                return bitmapDrawable.getBitmap();
            }
            return null;
        }
    }

    /* compiled from: SlotCarouselView.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<ub5, Unit> {
        final /* synthetic */ g73 $source;
        final /* synthetic */ SlotCarouselView this$0;

        /* compiled from: SlotCarouselView.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ g73 $source;
            final /* synthetic */ SlotCarouselView this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(SlotCarouselView slotCarouselView, g73 g73) {
                super(0);
                this.this$0 = slotCarouselView;
                this.$source = g73;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                SlotCarouselView.b(this.this$0, this.$source);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SlotCarouselView slotCarouselView, g73 g73) {
            super(1);
            this.this$0 = slotCarouselView;
            this.$source = g73;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ub5 ub5) {
            invoke(ub5);
            return Unit.INSTANCE;
        }

        public final void invoke(ub5 ub5) {
            if (ub5 != null) {
                kbe kbe = this.this$0.f;
                if (kbe != null) {
                    kbe.a(this.$source);
                }
                int i = this.$source.d;
                bp bpVar = (bp) this.this$0.getPlayerMap().get(this.$source.e);
                if (bpVar != null) {
                    bpVar.f();
                }
                this.this$0.getImageView().setVisibility(0);
                if (this.$source.h) {
                    SlotCarouselView slotCarouselView = this.this$0;
                    if (slotCarouselView.k == SourceType.VIDEO) {
                        PathInterpolator pathInterpolator = mq0.k;
                        slotCarouselView.e.b(0, null);
                    }
                    SlotCarouselView slotCarouselView2 = this.this$0;
                    slotCarouselView2.e.a(ub5, i, new a(slotCarouselView2, this.$source));
                    return;
                }
                this.this$0.e.b(i, ub5);
                SlotCarouselView.b(this.this$0, this.$source);
            }
        }
    }

    /* compiled from: SlotCarouselView.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Map<SourceType, ? extends bp>> {
        final /* synthetic */ Context $context;
        final /* synthetic */ SlotCarouselView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context, SlotCarouselView slotCarouselView) {
            super(0);
            this.$context = context;
            this.this$0 = slotCarouselView;
        }

        /* Return type fixed from 'java.util.Map<com.oplus.gallery.timelinepage.slotcarouse.SourceType, com.oplus.aiunit.vision.bp>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Map<SourceType, ? extends bp> invoke() {
            return MapsKt.mapOf(TuplesKt.to(SourceType.IMAGE, new xua()), TuplesKt.to(SourceType.VIDEO, new rhn(this.$context, this.this$0.getSurfaceView())), TuplesKt.to(SourceType.OLIVE, new b1e(this.$context, this.this$0.getSurfaceView())));
        }
    }

    /* compiled from: SlotCarouselView.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<SurfaceView> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SurfaceView invoke() {
            return new SurfaceView(this.$context);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SlotCarouselView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void a(SlotCarouselView slotCarouselView) {
        Intrinsics.checkNotNullParameter(slotCarouselView, "this$0");
        kg8.e("TIMELINE.SlotCarouselView", "hideMask.", null);
        slotCarouselView.getImageView().setVisibility(8);
    }

    public static final void b(SlotCarouselView slotCarouselView, g73 g73) {
        boolean z;
        if (slotCarouselView.i < slotCarouselView.f15599a.size() || slotCarouselView.l) {
            g73 focusSource = slotCarouselView.getFocusSource();
            if (focusSource == null || focusSource.f4445a != g73.f4445a) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                bp bpVar = slotCarouselView.getPlayerMap().get(g73.e);
                if (bpVar != null) {
                    bpVar.e(false);
                }
                slotCarouselView.l();
                Map<SourceType, bp> playerMap = slotCarouselView.getPlayerMap();
                SourceType sourceType = g73.e;
                bp bpVar2 = playerMap.get(sourceType);
                if (bpVar2 != null) {
                    bpVar2.b(g73, new uvk(g73, slotCarouselView));
                }
                slotCarouselView.k = sourceType;
                slotCarouselView.g.a(new vvk(slotCarouselView), g73.g);
                return;
            }
        }
        kg8.e("TIMELINE.SlotCarouselView", "doMultiLoopPlay stop. " + g73 + ", " + slotCarouselView.i, null);
        slotCarouselView.o();
    }

    /* access modifiers changed from: private */
    public final ImageView getImageView() {
        return (ImageView) this.b.getValue();
    }

    private final Bitmap getMaskBitmap() {
        return (Bitmap) this.d.getValue();
    }

    /* access modifiers changed from: private */
    public final Map<SourceType, bp> getPlayerMap() {
        return (Map) this.m.getValue();
    }

    /* access modifiers changed from: private */
    public final SurfaceView getSurfaceView() {
        return (SurfaceView) this.c.getValue();
    }

    /* access modifiers changed from: private */
    public final void setFocusSourceIndex(int i) {
        boolean z;
        kbe kbe;
        ArrayList arrayList = this.f15599a;
        if (arrayList.isEmpty() || this.i % arrayList.size() != i % arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = new StringBuilder("focusSourceIndex from:");
        u61.b(sb, this.i, ", to:", i, "  ");
        k3c.a(sb, z, "TIMELINE.SlotCarouselView", null);
        this.i = i;
        if (z && (kbe = this.f) != null) {
            kbe.a(getFocusSource());
        }
    }

    public final void g(g73 g73, int i, Function1<? super ub5, Unit> function1) {
        Unit unit;
        Bitmap bitmap = g73.c.c;
        if (bitmap != null) {
            ub5 ub5 = new ub5(bitmap);
            Bitmap maskBitmap = getMaskBitmap();
            if (!Intrinsics.areEqual(ub5.e, maskBitmap)) {
                ub5.e = maskBitmap;
                ub5.d();
            }
            function1.invoke(ub5);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            sum.a("findDrawable. bitmap is null. try again. retryCount:", i, "TIMELINE.SlotCarouselView", null);
            if (i > 0) {
                this.g.a(new a(this, g73, i, function1), 200);
                return;
            }
            kg8.o("TIMELINE.SlotCarouselView", "findDrawable. bitmap is null. try again max. return", null);
            kbe kbe = this.f;
            if (kbe != null) {
                kbe.a(null);
            }
            function1.invoke(null);
        }
    }

    public final g73 getFocusSource() {
        return h(this.i);
    }

    public final boolean getLooping() {
        return this.l;
    }

    public final g73 h(int i) {
        ArrayList arrayList = this.f15599a;
        if (!arrayList.isEmpty() && i >= 0) {
            return (g73) arrayList.get(i % arrayList.size());
        }
        kg8.K("TIMELINE.SlotCarouselView", "getFocusSource. No source.", null);
        return null;
    }

    public final void i() {
        g73 focusSource = getFocusSource();
        if (focusSource != null) {
            kg8.e("TIMELINE.SlotCarouselView", "multiLoopPlay. start play. index=" + this.i + ", source=" + focusSource, null);
            g(focusSource, 15, new d(this, focusSource));
        }
    }

    public final void j() {
        bp bpVar;
        k3c.a(new StringBuilder("pause. isPaused："), this.j, "TIMELINE.SlotCarouselView", null);
        if (!this.j) {
            this.j = true;
            c73 c73 = this.g;
            c73.e = true;
            Choreographer.getInstance().removeFrameCallback(c73);
            c73.c = -1;
            mq0 mq0 = this.e;
            mq0.getClass();
            kg8.e("CarouselComposeDrawable", "cancelTransition.", null);
            mq0.j.cancel();
            g73 focusSource = getFocusSource();
            if (focusSource != null && (bpVar = getPlayerMap().get(focusSource.e)) != null) {
                bpVar.a();
            }
        }
    }

    public final void k() {
        kg8.e("TIMELINE.SlotCarouselView", "release.", null);
        this.f15599a.clear();
        o();
        for (Map.Entry<SourceType, bp> entry : getPlayerMap().entrySet()) {
            entry.getValue().c();
        }
    }

    public final void l() {
        getSurfaceView().setVisibility(4);
        getSurfaceView().setVisibility(0);
    }

    public final void m() {
        bp bpVar;
        StringBuilder sb = new StringBuilder("resume. isPaused:");
        sb.append(this.j);
        sb.append(", focusSourceIndex:");
        d3c.a(sb, this.i, "TIMELINE.SlotCarouselView", null);
        if (this.j) {
            this.j = false;
            c73 c73 = this.g;
            c73.e = false;
            Choreographer.getInstance().removeFrameCallback(c73);
            Choreographer.getInstance().postFrameCallback(c73);
            g73 focusSource = getFocusSource();
            if (focusSource != null && (bpVar = getPlayerMap().get(focusSource.e)) != null) {
                bpVar.d();
            }
        }
    }

    public final boolean n() {
        kg8.e("TIMELINE.SlotCarouselView", "start.  isPaused:" + this.j + ". focusSourceIndex:" + this.i + FilenameUtils.EXTENSION_SEPARATOR, null);
        c73 c73 = this.g;
        c73.getClass();
        kg8.e("Timer", "resetTiming.", null);
        c73.f2663a = 0;
        c73.b = 0;
        c73.c = -1;
        c73.d = null;
        ArrayList arrayList = this.f15599a;
        if (arrayList.isEmpty() || this.i < 0) {
            kg8.K("TIMELINE.SlotCarouselView", "start. No source to play. skip.", null);
            return false;
        }
        getSurfaceView().setVisibility(0);
        setFocusSourceIndex(this.i % arrayList.size());
        if (arrayList.size() > 1) {
            i();
        } else {
            g73 focusSource = getFocusSource();
            if (focusSource != null) {
                kg8.e("TIMELINE.SlotCarouselView", "singleLoopPlay. start play. index=" + this.i + ", " + focusSource, null);
                g(focusSource, 15, new wvk(this, focusSource));
            }
        }
        c73.e = false;
        Choreographer.getInstance().removeFrameCallback(c73);
        Choreographer.getInstance().postFrameCallback(c73);
        this.j = false;
        return true;
    }

    public final void o() {
        kg8.e("TIMELINE.SlotCarouselView", "stop.", null);
        p();
        c73 c73 = this.g;
        c73.getClass();
        kg8.e("Timer", "resetTiming.", null);
        c73.f2663a = 0;
        c73.b = 0;
        c73.c = -1;
        c73.d = null;
        c73.e = true;
        Choreographer.getInstance().removeFrameCallback(c73);
        c73.c = -1;
    }

    public final void p() {
        Integer num;
        Integer num2;
        kbe kbe;
        g73 focusSource = getFocusSource();
        if (focusSource != null) {
            num = Integer.valueOf(focusSource.b);
        } else {
            num = null;
        }
        g73 h = h(this.i + 1);
        if (h != null) {
            num2 = Integer.valueOf(h.b);
        } else {
            num2 = null;
        }
        if ((!Intrinsics.areEqual(num, num2)) && (kbe = this.f) != null) {
            kbe.a(null);
        }
        mq0 mq0 = this.e;
        mq0.getClass();
        kg8.e("CarouselComposeDrawable", "cancelTransition.", null);
        mq0.j.cancel();
        for (Map.Entry<SourceType, bp> entry : getPlayerMap().entrySet()) {
            entry.getValue().f();
        }
    }

    public final void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        b1e b1e;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        bp bpVar = getPlayerMap().get(SourceType.OLIVE);
        if (bpVar instanceof b1e) {
            b1e = (b1e) bpVar;
        } else {
            b1e = null;
        }
        if (b1e != null) {
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner);
            Intrinsics.checkNotNullParameter(lifecycleScope, "scope");
            b1e.e = lifecycleScope;
        }
    }

    public final void setLooping(boolean z) {
        this.l = z;
    }

    public final void setOnStateChangeListener(kbe kbe) {
        this.f = kbe;
    }

    public final void setSourceList(List<g73> list) {
        Intrinsics.checkNotNullParameter(list, "sources");
        kg8.e("TIMELINE.SlotCarouselView", "setSourceList. sources size :" + list.size(), null);
        ArrayList arrayList = this.f15599a;
        arrayList.clear();
        arrayList.addAll(list);
        setFocusSourceIndex(0);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SlotCarouselView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ SlotCarouselView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SlotCarouselView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f15599a = new ArrayList();
        this.b = LazyKt.lazy(new b(context));
        this.c = LazyKt.lazy(new f(context));
        this.d = LazyKt.lazy(new c(context));
        mq0 mq0 = new mq0();
        this.e = mq0;
        this.g = new c73();
        this.h = new vl3(this, 7);
        this.k = SourceType.VIDEO;
        this.m = LazyKt.lazy(new e(context, this));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(getSurfaceView(), layoutParams);
        addView(getImageView(), -1, -1);
        getImageView().setImageDrawable(mq0);
        getImageView().setScaleType(ImageView.ScaleType.FIT_XY);
    }
}
