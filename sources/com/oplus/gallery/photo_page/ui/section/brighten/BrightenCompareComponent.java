package com.oplus.gallery.photo_page.ui.section.brighten;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.ColorUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.oplus.aiunit.vision.amn;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.brf;
import com.oplus.aiunit.vision.c2b;
import com.oplus.aiunit.vision.c38;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.ehc;
import com.oplus.aiunit.vision.hd2;
import com.oplus.aiunit.vision.id2;
import com.oplus.aiunit.vision.j7l;
import com.oplus.aiunit.vision.jd2;
import com.oplus.aiunit.vision.jj5;
import com.oplus.aiunit.vision.kd2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nd2;
import com.oplus.aiunit.vision.od2;
import com.oplus.aiunit.vision.p8b;
import com.oplus.aiunit.vision.pd2;
import com.oplus.aiunit.vision.qd2;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.rd2;
import com.oplus.aiunit.vision.sd2;
import com.oplus.aiunit.vision.td2;
import com.oplus.aiunit.vision.u38;
import com.oplus.aiunit.vision.ud2;
import com.oplus.aiunit.vision.vd2;
import com.oplus.aiunit.vision.wd2;
import com.oplus.aiunit.vision.xs7;
import com.oplus.aiunit.vision.xx0;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zrf;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.DynamicVisibility;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.q;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: BrightenCompareComponent.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/brighten/BrightenCompareComponent;", "Landroidx/lifecycle/LifecycleOwner;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBrightenCompareComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BrightenCompareComponent.kt\ncom/oplus/gallery/photo_page/ui/section/brighten/BrightenCompareComponent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 4 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 7 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,575:1\n1#2:576\n53#3:577\n55#3:581\n50#4:578\n55#4:580\n107#5:579\n37#6,2:582\n37#6,2:584\n46#7,3:586\n46#7,3:589\n*S KotlinDebug\n*F\n+ 1 BrightenCompareComponent.kt\ncom/oplus/gallery/photo_page/ui/section/brighten/BrightenCompareComponent\n*L\n245#1:577\n245#1:581\n245#1:578\n245#1:580\n245#1:579\n425#1:582,2\n471#1:584,2\n535#1:586,3\n536#1:589,3\n*E\n"})
/* loaded from: classes9.dex */
public final class BrightenCompareComponent implements LifecycleOwner {
    public static final COUIEaseInterpolator l = new COUIEaseInterpolator();

    /* renamed from: a  reason: collision with root package name */
    public final cla<PhotoFragment, PhotoViewModel> f14319a;
    public final Function1<Integer, Unit> b;
    public View c;
    public xs7 d;
    public final Lazy e = LazyKt.lazy(new b(this));
    public final c f = new c(this);
    public final Lazy g = LazyKt.lazy(new d(this));
    public zrf h;
    public p8b<Float> i;
    public boolean j;
    public c2b k;

    /* compiled from: BrightenCompareComponent.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $extBottomPadding;
        final /* synthetic */ int $marginStart;
        final /* synthetic */ BrightenCompareComponent this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, BrightenCompareComponent brightenCompareComponent, int i2) {
            super(0);
            this.$marginStart = i;
            this.this$0 = brightenCompareComponent;
            this.$extBottomPadding = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[adaptScreen], start:");
            sb.append(this.$marginStart);
            sb.append(", defaultBottomMargin:");
            BrightenCompareComponent brightenCompareComponent = this.this$0;
            COUIEaseInterpolator cOUIEaseInterpolator = BrightenCompareComponent.l;
            sb.append(brightenCompareComponent.d());
            sb.append(", extBottomPadding:");
            sb.append(this.$extBottomPadding);
            return sb.toString();
        }
    }

    /* compiled from: BrightenCompareComponent.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ BrightenCompareComponent this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BrightenCompareComponent brightenCompareComponent) {
            super(0);
            this.this$0 = brightenCompareComponent;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context;
            Resources resources;
            View view = this.this$0.c;
            if (view == null || (context = view.getContext()) == null || (resources = context.getResources()) == null) {
                return null;
            }
            return Integer.valueOf(resources.getDimensionPixelSize(R$dimen.photopage_pro_xdr_height));
        }
    }

    /* compiled from: BrightenCompareComponent.kt */
    /* loaded from: classes9.dex */
    public static final class c implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ BrightenCompareComponent f14322a;

        public c(BrightenCompareComponent brightenCompareComponent) {
            this.f14322a = brightenCompareComponent;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            int action = motionEvent.getAction();
            BrightenCompareComponent brightenCompareComponent = this.f14322a;
            if (action == 0) {
                View view2 = brightenCompareComponent.c;
                if (view2 != null) {
                    view2.setPressed(true);
                }
                xs7 xs7 = brightenCompareComponent.d;
                if (xs7 != null) {
                    xs7.a(true);
                }
            } else if (action == 1 || action == 3) {
                View view3 = brightenCompareComponent.c;
                if (view3 != null) {
                    view3.setPressed(false);
                }
                xs7 xs72 = brightenCompareComponent.d;
                if (xs72 != null) {
                    xs72.a(false);
                }
            }
            brightenCompareComponent.b.invoke(Integer.valueOf(motionEvent.getAction()));
            return true;
        }
    }

    /* compiled from: BrightenCompareComponent.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Flow<? extends jj5>> {
        final /* synthetic */ BrightenCompareComponent this$0;

        /* compiled from: BrightenCompareComponent.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function2<jj5, jj5, Boolean> {
            public static final a INSTANCE = new a();

            public a() {
                super(2);
            }

            public final Boolean invoke(jj5 jj5, jj5 jj52) {
                PhotoItemViewData photoItemViewData;
                PhotoItemViewData photoItemViewData2;
                Integer num = null;
                Integer valueOf = (jj52 == null || (photoItemViewData2 = jj52.b) == null) ? null : Integer.valueOf(photoItemViewData2.i);
                if (!(jj52 == null || (photoItemViewData = jj52.f5920a) == null)) {
                    num = Integer.valueOf(photoItemViewData.i);
                }
                return Boolean.valueOf(Intrinsics.areEqual(valueOf, num));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(BrightenCompareComponent brightenCompareComponent) {
            super(0);
            this.this$0 = brightenCompareComponent;
        }

        /* Return type fixed from 'kotlinx.coroutines.flow.Flow<com.oplus.aiunit.vision.jj5>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Flow<? extends jj5> invoke() {
            return FlowKt.distinctUntilChanged(e7j.c(this.this$0.f14319a.B0().H()), a.INSTANCE);
        }
    }

    /* compiled from: BrightenCompareComponent.kt */
    /* loaded from: classes9.dex */
    public static final class e implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14323a;

        public e(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f14323a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14323a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14323a;
        }

        public final int hashCode() {
            return this.f14323a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14323a.invoke(obj);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public BrightenCompareComponent(cla<PhotoFragment, PhotoViewModel> cla, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
        Intrinsics.checkNotNullParameter(function1, "onItemTouchEvent");
        this.f14319a = cla;
        this.b = function1;
    }

    public static final void a(BrightenCompareComponent brightenCompareComponent, DynamicVisibility dynamicVisibility) {
        boolean z;
        DynamicVisibility dynamicVisibility2;
        Pair pair;
        qlc.c cVar;
        View view;
        brightenCompareComponent.getClass();
        DynamicVisibility dynamicVisibility3 = dynamicVisibility;
        kg8.i("BrightenCompareComponent", new td2(dynamicVisibility3), 2);
        if (j7l.a(dynamicVisibility) && (view = brightenCompareComponent.c) != null) {
            brightenCompareComponent.b(view);
        }
        p8b<Float> p8b = brightenCompareComponent.i;
        if (p8b != null) {
            p8b.d();
        }
        View view2 = brightenCompareComponent.c;
        if (view2 != null) {
            view2.removeCallbacks(brightenCompareComponent.k);
        }
        boolean a2 = j7l.a(dynamicVisibility);
        boolean z2 = false;
        cla<PhotoFragment, PhotoViewModel> cla = brightenCompareComponent.f14319a;
        if (a2 && !cla.w1().i2() && !brf.j(cla.B0().I())) {
            Boolean value = cla.B0().C().g.getValue();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(value, bool)) {
                boolean areEqual = Intrinsics.areEqual(cla.B0().S().f0.getValue(), bool);
                if (areEqual) {
                    dynamicVisibility3 = DynamicVisibility.SHOW;
                }
                if (dynamicVisibility3 == DynamicVisibility.SHOW_IMMEDIATELY) {
                    View view3 = brightenCompareComponent.c;
                    if (view3 != null) {
                        view3.setAlpha(1.0f);
                    }
                    brightenCompareComponent.j = true;
                    View view4 = brightenCompareComponent.c;
                    if (view4 != null) {
                        view4.setVisibility(0);
                        return;
                    }
                    return;
                }
                PhotoItemViewData f = e7j.f(cla.B0().H());
                if (areEqual) {
                    pair = new Pair(bool, 350L);
                } else {
                    Integer num = 0;
                    if (!(f == null || !ehc.i(f.f(), 8192) || (cVar = f.m) == null)) {
                        qlc.b bVar = (qlc.b) cVar;
                        Integer c2 = bVar.c(TrackHelper.VALUE_SOURCE_MESSENGER_1);
                        Integer num2 = null;
                        if (c2 == null) {
                            kg8.K("BrightenCompareComponent", "getOrLog: isFocusItemUltraHD.extra.width is null.", null);
                            c2 = null;
                        }
                        if (c2 == null) {
                            c2 = num;
                        }
                        int intValue = c2.intValue();
                        Integer c3 = bVar.c(TrackHelper.VALUE_SOURCE_MESSENGER_2);
                        if (c3 == null) {
                            kg8.K("BrightenCompareComponent", "getOrLog: isFocusItemUltraHD.extra.height is null.", null);
                        } else {
                            num2 = c3;
                        }
                        if (num2 != null) {
                            num = num2;
                        }
                        int intValue2 = num.intValue();
                        int max = Math.max(intValue, intValue2);
                        int i = intValue * intValue2;
                        if (max >= 7680 && i >= 33177600) {
                            z2 = true;
                        }
                    }
                    if (z2) {
                        pair = new Pair(bool, 100L);
                    } else {
                        pair = new Pair(Boolean.FALSE, 0L);
                    }
                }
                boolean booleanValue = ((Boolean) pair.component1()).booleanValue();
                long longValue = ((Number) pair.component2()).longValue();
                c2b c2b = new c2b(brightenCompareComponent, 3);
                if (booleanValue) {
                    brightenCompareComponent.k = c2b;
                    View view5 = brightenCompareComponent.c;
                    if (view5 != null) {
                        view5.postDelayed(c2b, longValue);
                        return;
                    }
                    return;
                }
                c2b.run();
                return;
            }
        }
        View view6 = brightenCompareComponent.c;
        if (view6 == null || view6.isShown()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            dynamicVisibility2 = DynamicVisibility.HIDE_IMMEDIATELY;
            kg8.i("BrightenCompareComponent", ud2.INSTANCE, 2);
        } else if (brf.j(cla.B0().I())) {
            dynamicVisibility2 = DynamicVisibility.HIDE_IMMEDIATELY;
            kg8.i("BrightenCompareComponent", vd2.INSTANCE, 2);
        } else {
            dynamicVisibility2 = dynamicVisibility3;
        }
        if (dynamicVisibility2 == DynamicVisibility.HIDE_IMMEDIATELY) {
            View view7 = brightenCompareComponent.c;
            if (view7 != null) {
                view7.setVisibility(4);
            }
            brightenCompareComponent.j = false;
            View view8 = brightenCompareComponent.c;
            if (view8 != null) {
                view8.setAlpha(0.0f);
                return;
            }
            return;
        }
        wd2 wd2 = new wd2(brightenCompareComponent);
        hd2 hd2 = hd2.INSTANCE;
        View view9 = brightenCompareComponent.c;
        if (view9 != null) {
            if (!brightenCompareComponent.j) {
                hd2.invoke();
                wd2.invoke();
                return;
            }
            p8b<Float> p8b2 = brightenCompareComponent.i;
            if (p8b2 != null) {
                p8b.a.a(p8b2, new xx0(180, 0, CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(1.0f), Float.valueOf(0.0f)}).toArray(new Float[0]), null, l, null, null, 0.0f, 0.0f, 0, 1002), new c38(), new id2(hd2, brightenCompareComponent, view9), new jd2(view9, wd2), null, 48);
            }
        }
    }

    public final void b(View view) {
        int i;
        boolean z;
        boolean z2;
        Context context = view.getContext();
        boolean e2 = ResourceUtils.e(view.getContext());
        boolean z3 = true;
        cla<PhotoFragment, PhotoViewModel> cla = this.f14319a;
        if (e2) {
            i = cla.w1().k1(true);
        } else {
            i = cla.w1().O0(true);
        }
        int dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(R$dimen.photopage_pro_xdr_margin_start) + i;
        PhotoItemViewData f = e7j.f(cla.B0().H());
        int i2 = 0;
        if (f == null || !f.n()) {
            z = false;
        } else {
            z = true;
        }
        PhotoInputArgumentsViewModel.c value = cla.B0().J().n.getValue();
        if (value == null || !value.v) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 || !cla.B0().S().c0.getValue().booleanValue()) {
            if (z) {
                PhotoInputArgumentsViewModel.c value2 = cla.B0().J().n.getValue();
                if (value2 == null || !value2.b) {
                    z3 = false;
                }
                if (z3) {
                    i2 = context.getResources().getDimensionPixelSize(R$dimen.photopage_playback_thumbnail_seekbar_height);
                }
            }
            if (z) {
                i2 = context.getResources().getDimensionPixelSize(R$dimen.photopage_playback_normal_seekbar_height);
            }
        } else {
            i2 = q.c(cla.B0().S());
        }
        zln.r(view, dimensionPixelSize, 0, 0, d() + i2, 6);
        kg8.i("BrightenCompareComponent", new a(dimensionPixelSize, this, i2), 2);
    }

    public final void c() {
        Float f;
        zrf zrf = this.f14319a.B0().S().f.b.getValue().e;
        if (!Intrinsics.areEqual(zrf, this.h)) {
            this.h = zrf;
            View view = this.c;
            if (view != null) {
                int color = view.getContext().getColor(zrf.f13111a);
                int color2 = view.getContext().getColor(zrf.d);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setColor(color);
                gradientDrawable.setStroke(1, color2);
                Integer num = (Integer) this.e.getValue();
                ImageView imageView = null;
                if (num != null) {
                    f = Float.valueOf(((float) num.intValue()) / 2.0f);
                } else {
                    f = null;
                }
                if (f != null) {
                    gradientDrawable.setCornerRadius(f.floatValue());
                }
                view.setBackground(gradientDrawable);
                ShadowUtils.clearShadow(view);
                int color3 = view.getContext().getColor(zrf.b);
                amn.b(view);
                amn.a(color3, view);
                if (view instanceof ImageView) {
                    imageView = (ImageView) view;
                }
                if (imageView != null) {
                    imageView.setImageTintList(ColorStateList.valueOf(ColorUtils.setAlphaComponent(imageView.getContext().getColor(zrf.c), 255)));
                }
            }
        }
    }

    public final int d() {
        boolean z;
        int b2 = q.b(this.f14319a.B0().S());
        View view = this.c;
        int i = 0;
        if (view != null) {
            Integer valueOf = Integer.valueOf(view.getHeight());
            if (valueOf.intValue() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                valueOf = null;
            }
            if (valueOf == null) {
                valueOf = (Integer) this.e.getValue();
            }
            if (valueOf != null) {
                i = valueOf.intValue();
            }
        }
        return b2 - (i / 2);
    }

    public final void e(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View inflate = ((ViewStub) view.findViewById(R$id.vs_proxdr)).inflate();
        if (inflate != null) {
            this.c = inflate;
            inflate.setVisibility(4);
            inflate.setOnTouchListener(this.f);
            this.d = new xs7(inflate, 0);
            c();
        }
        cla<PhotoFragment, PhotoViewModel> cla = this.f14319a;
        bd2.g(cla.B0().C().G, Boolean.TRUE);
        cla.B0().C().g.observe(this, new e(new kd2(this)));
        u38.a((Flow) this.g.getValue(), this, new nd2(this));
        cla.B0().S().b0.observe(this, new e(new od2(this)));
        u38.a(new Flow<zrf>(cla.B0().S().f.b) { // from class: com.oplus.gallery.photo_page.ui.section.brighten.BrightenCompareComponent$subscribeLiveDataFromViewModel$$inlined$map$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Flow f14320a;

            {
                this.f14320a = r1;
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation] */
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(final FlowCollector<? super zrf> flowCollector, Continuation continuation) {
                Object collect = this.f14320a.collect(new FlowCollector() { // from class: com.oplus.gallery.photo_page.ui.section.brighten.BrightenCompareComponent$subscribeLiveDataFromViewModel$$inlined$map$1.2
                    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
                    /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        /*
                            r4 = this;
                            boolean r0 = r6 instanceof com.oplus.gallery.photo_page.ui.section.brighten.BrightenCompareComponent$subscribeLiveDataFromViewModel$$inlined$map$1.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L_0x0013
                            r0 = r6
                            com.oplus.gallery.photo_page.ui.section.brighten.BrightenCompareComponent$subscribeLiveDataFromViewModel$$inlined$map$1$2$1 r0 = (com.oplus.gallery.photo_page.ui.section.brighten.BrightenCompareComponent$subscribeLiveDataFromViewModel$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L_0x0013
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L_0x0018
                        L_0x0013:
                            com.oplus.gallery.photo_page.ui.section.brighten.BrightenCompareComponent$subscribeLiveDataFromViewModel$$inlined$map$1$2$1 r0 = new com.oplus.gallery.photo_page.ui.section.brighten.BrightenCompareComponent$subscribeLiveDataFromViewModel$$inlined$map$1$2$1
                            r0.<init>(r4, r6)
                        L_0x0018:
                            java.lang.Object r6 = r0.result
                            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L_0x0031
                            if (r2 != r3) goto L_0x0029
                            kotlin.ResultKt.throwOnFailure(r6)
                            goto L_0x0043
                        L_0x0029:
                            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                            r4.<init>(r5)
                            throw r4
                        L_0x0031:
                            kotlin.ResultKt.throwOnFailure(r6)
                            com.oplus.aiunit.vision.klg r5 = (com.oplus.aiunit.vision.klg) r5
                            com.oplus.aiunit.vision.zrf r5 = r5.e
                            r0.label = r3
                            kotlinx.coroutines.flow.FlowCollector r4 = r2
                            java.lang.Object r4 = r4.emit(r5, r0)
                            if (r4 != r1) goto L_0x0043
                            return r1
                        L_0x0043:
                            kotlin.Unit r4 = kotlin.Unit.INSTANCE
                            return r4
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.brighten.BrightenCompareComponent$subscribeLiveDataFromViewModel$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }, continuation);
                if (collect == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return collect;
                }
                return Unit.INSTANCE;
            }
        }, this, new pd2(this));
        u38.a(cla.B0().S().c0, this, new qd2(this));
        cla.B0().S().f0.observe(this, new e(new rd2(this)));
        cla.B0().C().G.observe(this, new e(new sd2(this)));
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.f14319a.d();
    }
}
