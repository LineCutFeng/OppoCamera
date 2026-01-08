package com.oplus.gallery.basebiz.widget.scroller;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.aiunit.vision.cz2;
import com.oplus.aiunit.vision.dnj;
import com.oplus.aiunit.vision.dq5;
import com.oplus.aiunit.vision.fnj;
import com.oplus.aiunit.vision.fz2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ncc;
import com.oplus.aiunit.vision.pmi;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.w8b;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.R$styleable;
import com.oplus.gallery.basebiz.widget.scroller.RecyclerViewFastScroller$adapterDataObserver$1;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* compiled from: RecyclerViewFastScroller.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b$\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u00107\u001a\u000206\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u000108\u0012\b\b\u0002\u0010:\u001a\u00020\u000b¢\u0006\u0004\b;\u0010<J\u0006\u0010\u0003\u001a\u00020\u0002J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002R*\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8\u0002@BX\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u000e\"\u0004\b\u0015\u0010\u0012R$\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8\u0002@BX\u000e¢\u0006\f\n\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0012R$\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8\u0002@BX\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u000e\"\u0004\b\u001b\u0010\u0012R$\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8\u0002@BX\u000e¢\u0006\f\n\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u0012R*\u0010#\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b \u0010\u000e\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u0012R\u001b\u0010'\u001a\u00020\u000b8BX\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0010R$\u0010,\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b8B@BX\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010/\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b8B@BX\u000e¢\u0006\f\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R\u0014\u00103\u001a\u0002008BX\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00105\u001a\u0002008BX\u0004¢\u0006\u0006\u001a\u0004\b4\u00102¨\u0006="}, d2 = {"Lcom/oplus/gallery/basebiz/widget/scroller/RecyclerViewFastScroller;", "Landroid/widget/RelativeLayout;", "Lcom/oplus/gallery/basebiz/widget/scroller/BaseFastScrollerView;", "getScrollThumbView", "Landroid/view/ViewGroup$LayoutParams;", "params", "", "setLayoutParams", "", "isShow", "setTrackViewVisible", "", "value", "c", "I", "getThumbWidth", "()I", "setThumbWidth", "(I)V", "thumbWidth", "d", "setThumbHeight", "thumbHeight", "e", "setTrackMarginStart", "trackMarginStart", "f", "setTrackMarginEnd", "trackMarginEnd", "g", "setTrackMarginTop", "trackMarginTop", "h", "getTrackMarginBottom", "setTrackMarginBottom", "trackMarginBottom", "o", "Lkotlin/Lazy;", "getFastScrollerMinHeight", "fastScrollerMinHeight", "getScrollerVisibleAnimation", "()Z", "setScrollerVisibleAnimation", "(Z)V", "scrollerVisibleAnimation", "getScrollerVisibleNow", "setScrollerVisibleNow", "scrollerVisibleNow", "", "getTrackLength", "()F", "trackLength", "getThumbLength", "thumbLength", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nRecyclerViewFastScroller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecyclerViewFastScroller.kt\ncom/oplus/gallery/basebiz/widget/scroller/RecyclerViewFastScroller\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,595:1\n260#2:596\n262#2,2:601\n262#2,2:603\n368#2:605\n350#2:606\n329#2,4:608\n262#2,2:612\n55#3,4:597\n1#4:607\n*S KotlinDebug\n*F\n+ 1 RecyclerViewFastScroller.kt\ncom/oplus/gallery/basebiz/widget/scroller/RecyclerViewFastScroller\n*L\n278#1:596\n399#1:601,2\n400#1:603,2\n406#1:605\n406#1:606\n514#1:608,4\n140#1:612,2\n312#1:597,4\n*E\n"})
/* loaded from: classes8.dex */
public final class RecyclerViewFastScroller extends RelativeLayout {
    public static final /* synthetic */ int u = 0;

    /* renamed from: a  reason: collision with root package name */
    public final boolean f13530a;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public BaseFastScrollerView i;
    public LinearLayout j;
    public RecyclerView k;
    public int l;
    public final w8b m;
    public final cz2 n;
    public final Lazy o;
    public boolean p;
    public final boolean q;
    public final RecyclerViewFastScroller$onScrollListener$1 r;
    public final g s;
    public final Lazy<RecyclerViewFastScroller$adapterDataObserver$1.AnonymousClass1> t;

    /* compiled from: RecyclerViewFastScroller.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ RecyclerViewFastScroller this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(RecyclerViewFastScroller recyclerViewFastScroller) {
            super(0);
            this.this$0 = recyclerViewFastScroller;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "init: tryEnable=" + this.this$0.q;
        }
    }

    /* compiled from: RecyclerViewFastScroller.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $needScroller;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z) {
            super(0);
            this.$needScroller = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "checkNeedScrollerRunnable,needScroller:" + this.$needScroller;
        }
    }

    /* compiled from: RecyclerViewFastScroller.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        final /* synthetic */ RecyclerViewFastScroller this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(RecyclerViewFastScroller recyclerViewFastScroller) {
            super(0);
            this.this$0 = recyclerViewFastScroller;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.common_full_screen_scroller_min_height));
        }
    }

    /* compiled from: RecyclerViewFastScroller.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onLayout has a exception";
        }
    }

    /* compiled from: RecyclerViewFastScroller.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ int $h;
        final /* synthetic */ int $oldh;
        final /* synthetic */ int $oldw;
        final /* synthetic */ int $w;
        final /* synthetic */ RecyclerViewFastScroller this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i, int i2, int i3, int i4, RecyclerViewFastScroller recyclerViewFastScroller) {
            super(0);
            this.$oldw = i;
            this.$w = i2;
            this.$oldh = i3;
            this.$h = i4;
            this.this$0 = recyclerViewFastScroller;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onSizeChanged:" + this.$oldw + "->" + this.$w + FileHighlighter.PARAMS_DIVIDER + this.$oldh + "->" + this.$h + ",show=" + this.this$0.getVisibility();
        }
    }

    /* compiled from: RecyclerViewFastScroller.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ ViewGroup.LayoutParams $params;
        final /* synthetic */ RecyclerViewFastScroller this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(RecyclerViewFastScroller recyclerViewFastScroller, ViewGroup.LayoutParams layoutParams) {
            super(0);
            this.this$0 = recyclerViewFastScroller;
            this.$params = layoutParams;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("setLayoutParams:size:[");
            ViewGroup.LayoutParams layoutParams = this.this$0.getLayoutParams();
            Integer num = null;
            sb.append(layoutParams != null ? Integer.valueOf(layoutParams.width) : null);
            sb.append("->");
            ViewGroup.LayoutParams layoutParams2 = this.$params;
            sb.append(layoutParams2 != null ? Integer.valueOf(layoutParams2.width) : null);
            sb.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
            ViewGroup.LayoutParams layoutParams3 = this.this$0.getLayoutParams();
            sb.append(layoutParams3 != null ? Integer.valueOf(layoutParams3.height) : null);
            sb.append("->");
            ViewGroup.LayoutParams layoutParams4 = this.$params;
            if (layoutParams4 != null) {
                num = Integer.valueOf(layoutParams4.height);
            }
            sb.append(num);
            sb.append("],show=");
            sb.append(this.this$0.getVisibility());
            return sb.toString();
        }
    }

    /* compiled from: RecyclerViewFastScroller.kt */
    /* loaded from: classes8.dex */
    public static final class g implements dq5 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ RecyclerViewFastScroller f13532a;

        public g(RecyclerViewFastScroller recyclerViewFastScroller) {
            this.f13532a = recyclerViewFastScroller;
        }

        /* JADX WARNING: Removed duplicated region for block: B:61:0x00ed  */
        /* JADX WARNING: Removed duplicated region for block: B:62:0x00f1  */
        @Override // com.oplus.aiunit.vision.dq5
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void onTouch(android.view.MotionEvent r10) {
            /*
            // Method dump skipped, instructions count: 280
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.basebiz.widget.scroller.RecyclerViewFastScroller.g.onTouch(android.view.MotionEvent):void");
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RecyclerViewFastScroller(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void a(RecyclerViewFastScroller recyclerViewFastScroller) {
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerViewFastScroller, "this$0");
        RecyclerView recyclerView = recyclerViewFastScroller.k;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        float computeVerticalScrollRange = (float) recyclerView.computeVerticalScrollRange();
        RecyclerView recyclerView3 = recyclerViewFastScroller.k;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView2 = recyclerView3;
        }
        if (computeVerticalScrollRange > ((float) recyclerView2.getHeight()) * 5.0f) {
            z = true;
        } else {
            z = false;
        }
        kg8.c("RecyclerViewFastScroller", 3, new b(z));
        if (!z) {
            recyclerViewFastScroller.b = false;
            recyclerViewFastScroller.setScrollerVisibleAnimation(false);
        }
    }

    public static final void b(RecyclerViewFastScroller recyclerViewFastScroller, RecyclerView recyclerView, float f2) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        boolean z3;
        int i3;
        int i4;
        recyclerViewFastScroller.getClass();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        int i5 = 0;
        if (adapter != null) {
            i = adapter.getItemCount();
        } else {
            i = 0;
        }
        float trackLength = recyclerViewFastScroller.getTrackLength() - recyclerViewFastScroller.getThumbLength();
        if (trackLength == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z || Float.isNaN(trackLength)) {
            kg8.c("RecyclerViewFastScroller", 3, new pmi(trackLength));
            return;
        }
        float f3 = f2 / trackLength;
        RecyclerView recyclerView2 = recyclerViewFastScroller.k;
        RecyclerView recyclerView3 = null;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        int computeVerticalScrollRange = recyclerView2.computeVerticalScrollRange();
        RecyclerView recyclerView4 = recyclerViewFastScroller.k;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView4 = null;
        }
        float height = ((float) (computeVerticalScrollRange - recyclerView4.getHeight())) * f3;
        RecyclerView recyclerView5 = recyclerViewFastScroller.k;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView5 = null;
        }
        int roundToInt = MathKt.roundToInt(height - ((float) recyclerView5.computeVerticalScrollOffset()));
        if (layoutManager instanceof LinearLayoutManager) {
            int abs = Math.abs(roundToInt);
            RecyclerView recyclerView6 = recyclerViewFastScroller.k;
            if (recyclerView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView6 = null;
            }
            if (abs > recyclerView6.getHeight()) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                Integer valueOf = Integer.valueOf(linearLayoutManager.findFirstCompletelyVisibleItemPosition());
                int i6 = -1;
                if (valueOf.intValue() != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    valueOf = null;
                }
                if (valueOf != null) {
                    i2 = valueOf.intValue();
                } else {
                    i2 = linearLayoutManager.findFirstVisibleItemPosition();
                }
                Integer valueOf2 = Integer.valueOf(linearLayoutManager.findLastCompletelyVisibleItemPosition());
                if (valueOf2.intValue() != -1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    valueOf2 = null;
                }
                if (valueOf2 != null) {
                    i3 = valueOf2.intValue();
                } else {
                    i3 = linearLayoutManager.findLastVisibleItemPosition();
                }
                if (!(i2 == -1 || i3 == -1)) {
                    i6 = i3 - i2;
                }
                if (i6 >= 0) {
                    int max = Math.max(recyclerViewFastScroller.l, i6);
                    recyclerViewFastScroller.l = max;
                    int i7 = i - (max + 1);
                    if (linearLayoutManager.getReverseLayout()) {
                        i4 = ((Number) tgc.f(Integer.valueOf(i - MathKt.roundToInt(f3 * ((float) (i - i6)))), 0, Integer.valueOf(i))).intValue();
                    } else {
                        i4 = ((Number) tgc.f(Integer.valueOf(MathKt.roundToInt(f3 * ((float) (i - i6)))), 0, Integer.valueOf(i))).intValue();
                    }
                    int min = Math.min(i7, i4);
                    RecyclerView recyclerView7 = recyclerViewFastScroller.k;
                    if (recyclerView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                        recyclerView7 = null;
                    }
                    View childAt = recyclerView7.getChildAt(0);
                    int height2 = (roundToInt % childAt.getHeight()) + childAt.getTop();
                    if (min > 1 && min < i7) {
                        i5 = height2;
                    }
                    j(recyclerView, min, i5);
                    if (min >= i7) {
                        RecyclerView recyclerView8 = recyclerViewFastScroller.k;
                        if (recyclerView8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                        } else {
                            recyclerView3 = recyclerView8;
                        }
                        recyclerView3.post(new fz2(recyclerViewFastScroller, 2));
                        return;
                    }
                    return;
                }
                return;
            }
            RecyclerView recyclerView9 = recyclerViewFastScroller.k;
            if (recyclerView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            } else {
                recyclerView3 = recyclerView9;
            }
            recyclerView3.scrollBy(0, roundToInt);
            return;
        }
        j(recyclerView, MathKt.roundToInt(f3 * ((float) i)), 0);
    }

    private final int getFastScrollerMinHeight() {
        return ((Number) this.o.getValue()).intValue();
    }

    private final boolean getScrollerVisibleAnimation() {
        return g();
    }

    private final boolean getScrollerVisibleNow() {
        return g();
    }

    /* access modifiers changed from: private */
    public final float getThumbLength() {
        BaseFastScrollerView baseFastScrollerView = this.i;
        if (baseFastScrollerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbView");
            baseFastScrollerView = null;
        }
        return (float) baseFastScrollerView.getHeight();
    }

    /* access modifiers changed from: private */
    public final float getTrackLength() {
        LinearLayout linearLayout = this.j;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackView");
            linearLayout = null;
        }
        return (float) linearLayout.getHeight();
    }

    public static void j(RecyclerView recyclerView, int i, int i2) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i, i2);
        } else if (layoutManager != null) {
            layoutManager.scrollToPosition(i);
        }
    }

    private final void setScrollerVisibleAnimation(boolean z) {
        setTrackViewVisible(z);
        k(z, true);
    }

    private final void setScrollerVisibleNow(boolean z) {
        setTrackViewVisible(z);
        k(z, false);
    }

    private final void setThumbHeight(int i) {
        this.d = i;
        BaseFastScrollerView baseFastScrollerView = this.i;
        if (baseFastScrollerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbView");
            baseFastScrollerView = null;
        }
        baseFastScrollerView.setLayoutParams(new LinearLayout.LayoutParams(this.c, this.d));
    }

    private final void setTrackMarginEnd(int i) {
        if (this.f != i) {
            this.f = i;
            i();
        }
    }

    private final void setTrackMarginStart(int i) {
        if (this.e != i) {
            this.e = i;
            i();
        }
    }

    private final void setTrackMarginTop(int i) {
        if (this.g != i) {
            this.g = i;
            i();
        }
    }

    private final void setTrackViewVisible(boolean z) {
        int i;
        LinearLayout linearLayout = this.j;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackView");
            linearLayout = null;
        }
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        linearLayout.setVisibility(i);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void e(RecyclerView recyclerView) {
        this.k = recyclerView;
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.t.getValue());
        }
        RecyclerViewFastScroller$onScrollListener$1 recyclerViewFastScroller$onScrollListener$1 = this.r;
        recyclerView.removeOnScrollListener(recyclerViewFastScroller$onScrollListener$1);
        recyclerView.addOnScrollListener(recyclerViewFastScroller$onScrollListener$1);
        BaseFastScrollerView baseFastScrollerView = this.i;
        BaseFastScrollerView baseFastScrollerView2 = null;
        if (baseFastScrollerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbView");
            baseFastScrollerView = null;
        }
        baseFastScrollerView.getClass();
        g gVar = this.s;
        Intrinsics.checkNotNullParameter(gVar, "listener");
        baseFastScrollerView.f13529a.remove(gVar);
        BaseFastScrollerView baseFastScrollerView3 = this.i;
        if (baseFastScrollerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbView");
        } else {
            baseFastScrollerView2 = baseFastScrollerView3;
        }
        baseFastScrollerView2.getClass();
        Intrinsics.checkNotNullParameter(gVar, "listener");
        baseFastScrollerView2.f13529a.add(gVar);
    }

    public final void f() {
        if (getScrollerVisibleAnimation()) {
            setScrollerVisibleAnimation(false);
        }
    }

    public final boolean g() {
        boolean z;
        boolean z2;
        LinearLayout linearLayout = this.j;
        BaseFastScrollerView baseFastScrollerView = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackView");
            linearLayout = null;
        }
        if (linearLayout.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            BaseFastScrollerView baseFastScrollerView2 = this.i;
            if (baseFastScrollerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thumbView");
            } else {
                baseFastScrollerView = baseFastScrollerView2;
            }
            if (baseFastScrollerView.getVisibility() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    public final BaseFastScrollerView getScrollThumbView() {
        BaseFastScrollerView baseFastScrollerView = this.i;
        if (baseFastScrollerView != null) {
            return baseFastScrollerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("thumbView");
        return null;
    }

    public final int getThumbWidth() {
        return this.c;
    }

    public final int getTrackMarginBottom() {
        return this.h;
    }

    public final void h(RecyclerView recyclerView) {
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int i2;
        boolean z2;
        boolean z3;
        int computeVerticalScrollRange = recyclerView.computeVerticalScrollRange();
        int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        if (((float) computeVerticalScrollRange) > ((float) recyclerView.getHeight()) * 5.0f) {
            z = true;
        } else {
            z = false;
        }
        RecyclerView recyclerView2 = this.k;
        BaseFastScrollerView baseFastScrollerView = null;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        int height = recyclerView2.getHeight();
        LinearLayout linearLayout = this.j;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackView");
            linearLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            i = marginLayoutParams.bottomMargin;
        } else {
            i = 0;
        }
        int i3 = height - i;
        LinearLayout linearLayout2 = this.j;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackView");
            linearLayout2 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = linearLayout2.getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        } else {
            marginLayoutParams2 = null;
        }
        if (marginLayoutParams2 != null) {
            i2 = marginLayoutParams2.topMargin;
        } else {
            i2 = 0;
        }
        int i4 = i3 - i2;
        if (i4 > getFastScrollerMinHeight()) {
            BaseFastScrollerView baseFastScrollerView2 = this.i;
            if (baseFastScrollerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thumbView");
                baseFastScrollerView2 = null;
            }
            getFastScrollerMinHeight();
            baseFastScrollerView2.getClass();
        }
        if (i4 > getFastScrollerMinHeight()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.f13530a) {
            if (computeVerticalScrollOffset < 0 || computeVerticalScrollOffset > computeVerticalScrollRange) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3 && z2) {
                if (z) {
                    this.b = true;
                    if (!getScrollerVisibleAnimation() && recyclerView.getScrollState() != 0) {
                        setScrollerVisibleAnimation(true);
                    }
                    float trackLength = (getTrackLength() - getThumbLength()) * ((Number) tgc.f(Float.valueOf(((float) computeVerticalScrollOffset) / ((float) (computeVerticalScrollRange - recyclerView.getHeight()))), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
                    w8b w8b = this.m;
                    removeCallbacks(w8b);
                    RecyclerView recyclerView3 = this.k;
                    if (recyclerView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                        recyclerView3 = null;
                    }
                    if (recyclerView3.getScrollState() == 0) {
                        postDelayed(w8b, 2000);
                    }
                    BaseFastScrollerView baseFastScrollerView3 = this.i;
                    if (baseFastScrollerView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("thumbView");
                    } else {
                        baseFastScrollerView = baseFastScrollerView3;
                    }
                    baseFastScrollerView.setTranslationY(((Number) tgc.f(Float.valueOf(trackLength), Float.valueOf(0.0f), Float.valueOf(getTrackLength() - getThumbLength()))).floatValue());
                    return;
                } else if (!this.b) {
                    setScrollerVisibleAnimation(false);
                    return;
                } else {
                    cz2 cz2 = this.n;
                    removeCallbacks(cz2);
                    postDelayed(cz2, 50);
                    return;
                }
            }
        }
        setScrollerVisibleAnimation(false);
    }

    public final void i() {
        int i;
        int i2;
        LinearLayout linearLayout = this.j;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackView");
            linearLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            boolean z = true;
            if (getResources().getConfiguration().getLayoutDirection() != 1) {
                z = false;
            }
            if (z) {
                i = this.f;
            } else {
                i = this.e;
            }
            marginLayoutParams.leftMargin = i;
            marginLayoutParams.topMargin = this.g;
            if (z) {
                i2 = this.e;
            } else {
                i2 = this.f;
            }
            marginLayoutParams.rightMargin = i2;
            marginLayoutParams.bottomMargin = this.h;
            linearLayout.setLayoutParams(marginLayoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public final void k(boolean z, boolean z2) {
        int i = 0;
        BaseFastScrollerView baseFastScrollerView = null;
        if (z2) {
            BaseFastScrollerView baseFastScrollerView2 = this.i;
            if (baseFastScrollerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thumbView");
            } else {
                baseFastScrollerView = baseFastScrollerView2;
            }
            if (!z) {
                i = 4;
            }
            baseFastScrollerView.setVisibility(i);
            return;
        }
        BaseFastScrollerView baseFastScrollerView3 = this.i;
        if (baseFastScrollerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbView");
        } else {
            baseFastScrollerView = baseFastScrollerView3;
        }
        if (!z) {
            i = 4;
        }
        baseFastScrollerView.setVisibilityWithoutAnimation(i);
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onAttachedToWindow() {
        RecyclerView recyclerView = this.k;
        if (recyclerView != null) {
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView = null;
            }
            e(recyclerView);
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.l = 0;
        LinearLayout linearLayout = this.j;
        BaseFastScrollerView baseFastScrollerView = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackView");
            linearLayout = null;
        }
        linearLayout.setVisibility(8);
        BaseFastScrollerView baseFastScrollerView2 = this.i;
        if (baseFastScrollerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbView");
        } else {
            baseFastScrollerView = baseFastScrollerView2;
        }
        baseFastScrollerView.setVisibility(8);
        this.p = true;
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        Lazy<RecyclerViewFastScroller$adapterDataObserver$1.AnonymousClass1> lazy = this.t;
        BaseFastScrollerView baseFastScrollerView = null;
        if (lazy.isInitialized()) {
            RecyclerView recyclerView = this.k;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView = null;
            }
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.unregisterAdapterDataObserver(lazy.getValue());
            }
        }
        BaseFastScrollerView baseFastScrollerView2 = this.i;
        if (baseFastScrollerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbView");
            baseFastScrollerView2 = null;
        }
        baseFastScrollerView2.setOnTouchListener(null);
        RecyclerView recyclerView2 = this.k;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        recyclerView2.removeOnScrollListener(this.r);
        BaseFastScrollerView baseFastScrollerView3 = this.i;
        if (baseFastScrollerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbView");
        } else {
            baseFastScrollerView = baseFastScrollerView3;
        }
        baseFastScrollerView.getClass();
        g gVar = this.s;
        Intrinsics.checkNotNullParameter(gVar, "listener");
        baseFastScrollerView.f13529a.remove(gVar);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof RecyclerView) {
                removeView(childAt);
                addView(childAt, 0);
                e((RecyclerView) childAt);
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View, android.view.ViewGroup
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            super.onLayout(z, i, i2, i3, i4);
            RecyclerView recyclerView = this.k;
            RecyclerView recyclerView2 = null;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView = null;
            }
            setTrackMarginTop(recyclerView.getPaddingTop());
            if (this.p) {
                RecyclerView recyclerView3 = this.k;
                if (recyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                } else {
                    recyclerView2 = recyclerView3;
                }
                recyclerView2.post(new dnj(this, 1));
                this.p = false;
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.m("RecyclerViewFastScroller", 3, r1, d.INSTANCE);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        boolean z;
        super.onSizeChanged(i, i2, i3, i4);
        Integer valueOf = Integer.valueOf(i);
        Integer valueOf2 = Integer.valueOf(i2);
        if (!this.q || valueOf == null || valueOf.intValue() != 0 || valueOf2 == null || valueOf2.intValue() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            post(new fnj(this, 1));
            kg8.m("RecyclerViewFastScroller", 3, new Throwable("size is 0 err"), new e(i3, i, i4, i2, this));
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        Integer num;
        boolean z;
        Integer num2 = null;
        if (layoutParams != null) {
            num = Integer.valueOf(layoutParams.width);
        } else {
            num = null;
        }
        if (layoutParams != null) {
            num2 = Integer.valueOf(layoutParams.height);
        }
        if (!this.q || num == null || num.intValue() != 0 || num2 == null || num2.intValue() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            kg8.m("RecyclerViewFastScroller", 3, new Throwable("size is 0 err"), new f(this, layoutParams));
        }
        super.setLayoutParams(layoutParams);
    }

    public final void setThumbWidth(int i) {
        this.c = i;
        BaseFastScrollerView baseFastScrollerView = this.i;
        if (baseFastScrollerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbView");
            baseFastScrollerView = null;
        }
        baseFastScrollerView.setLayoutParams(new LinearLayout.LayoutParams(this.c, this.d));
    }

    public final void setTrackMarginBottom(int i) {
        if (this.h != i) {
            this.h = i;
            i();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RecyclerViewFastScroller(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ RecyclerViewFastScroller(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RecyclerViewFastScroller(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13530a = true;
        this.c = -2;
        this.d = -2;
        this.m = new w8b(this, 1);
        this.n = new cz2(this, 1);
        this.o = LazyKt.lazy(new c(this));
        this.r = new RecyclerViewFastScroller$onScrollListener$1(this);
        this.s = new g(this);
        setMotionEventSplittingEnabled(false);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.CommonRecyclerViewFastScroller, 0, 0);
        View.inflate(getContext(), obtainStyledAttributes.getInt(R$styleable.CommonRecyclerViewFastScroller_common_scroller_style, 0) == 1 ? R$layout.common_fast_scrollbar_thumb_track : R$layout.common_fast_scroll_button_thumb_track, this);
        View findViewById = findViewById(R$id.thumbView);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.i = (BaseFastScrollerView) findViewById;
        View findViewById2 = findViewById(R$id.trackView);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.j = (LinearLayout) findViewById2;
        this.f13530a = obtainStyledAttributes.getBoolean(R$styleable.CommonRecyclerViewFastScroller_common_scroller_enable, true);
        setScrollerVisibleNow(obtainStyledAttributes.getBoolean(R$styleable.CommonRecyclerViewFastScroller_common_scroller_visible, false));
        obtainStyledAttributes.getInt(R$styleable.CommonRecyclerViewFastScroller_common_thumb_visibleDuration, 2000);
        setThumbHeight(obtainStyledAttributes.getDimensionPixelSize(R$styleable.CommonRecyclerViewFastScroller_common_thumb_height, -2));
        setThumbWidth(obtainStyledAttributes.getDimensionPixelSize(R$styleable.CommonRecyclerViewFastScroller_common_thumb_width, -2));
        setTrackMarginStart(obtainStyledAttributes.getDimensionPixelSize(R$styleable.CommonRecyclerViewFastScroller_common_track_marginStart, 0));
        setTrackMarginEnd(obtainStyledAttributes.getDimensionPixelSize(R$styleable.CommonRecyclerViewFastScroller_common_track_marginEnd, 0));
        setTrackMarginTop(obtainStyledAttributes.getDimensionPixelSize(R$styleable.CommonRecyclerViewFastScroller_common_track_marginTop, 0));
        setTrackMarginBottom(obtainStyledAttributes.getDimensionPixelSize(R$styleable.CommonRecyclerViewFastScroller_common_track_marginBottom, 0));
        this.q = obtainStyledAttributes.getBoolean(R$styleable.CommonRecyclerViewFastScroller_common_tryRequestLayoutEnabled, false);
        obtainStyledAttributes.recycle();
        LinearLayout linearLayout = this.j;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackView");
            linearLayout = null;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams.addRule(21);
        linearLayout.setLayoutParams(layoutParams);
        post(new ncc(this, 1));
        kg8.c("RecyclerViewFastScroller", 3, new a(this));
        this.t = LazyKt.lazy(new Function0<RecyclerViewFastScroller$adapterDataObserver$1.AnonymousClass1>(this) { // from class: com.oplus.gallery.basebiz.widget.scroller.RecyclerViewFastScroller$adapterDataObserver$1
            final /* synthetic */ RecyclerViewFastScroller this$0;

            {
                this.this$0 = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final AnonymousClass1 invoke() {
                final RecyclerViewFastScroller recyclerViewFastScroller = this.this$0;
                return new RecyclerView.AdapterDataObserver() { // from class: com.oplus.gallery.basebiz.widget.scroller.RecyclerViewFastScroller$adapterDataObserver$1.1
                    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                    public final void onChanged() {
                        super.onChanged();
                        recyclerViewFastScroller.l = 0;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                    public final void onItemRangeRemoved(int i2, int i3) {
                        super.onItemRangeRemoved(i2, i3);
                        recyclerViewFastScroller.l = 0;
                    }
                };
            }
        });
    }

    private static /* synthetic */ void getThumbViewStyle$annotations() {
    }
}
