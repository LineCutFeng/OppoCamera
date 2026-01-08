package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.tjf;
import com.oplus.aiunit.vision.tt4;
import com.oplus.gallery.business.renderer.olive.OLiveState;
import com.oplus.gallery.foundation.util.lifecycle.SingleLiveEvent;
import com.oplus.gallery.framework.abilities.hardware.g;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photo_page.viewmodel.reactivefold.PhotoReactiveFoldViewModel;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoBrightenViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoBrightenViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoBrightenViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/brighten/PhotoBrightenViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,877:1\n1#2:878\n17#3,6:879\n*S KotlinDebug\n*F\n+ 1 PhotoBrightenViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/brighten/PhotoBrightenViewModel\n*L\n742#1:879,6\n*E\n"})
/* loaded from: classes7.dex */
public final class i9f extends lyg {
    public xs9 D;
    public final MutableLiveData<Boolean> E;
    public boolean H;
    public boolean P;
    public boolean Q;
    public int T;
    public final PhotoViewModel c;
    public final Function1<Integer, qlc> d;
    public final CoroutineScope e;
    public final MutableLiveData<Boolean> g;
    public boolean m;
    public final MutableLiveData<b> f = new MutableLiveData<>();
    public final MutableLiveData<Boolean> h = new MutableLiveData<>();
    public final SingleLiveEvent<Boolean> i = new SingleLiveEvent<>();
    public final Lazy j = LazyKt.lazy(t9f.INSTANCE);
    public final Lazy k = LazyKt.lazy(aaf.INSTANCE);
    public final Lazy l = LazyKt.lazy(new r9f(this));
    public final MutableLiveData<Boolean> n = new MutableLiveData<>();
    public final Lazy o = LazyKt.lazy(new jaf(this));
    public final MutableLiveData<wrf> p = new MutableLiveData<>();
    public final Lazy q = LazyKt.lazy(p9f.INSTANCE);
    public final Lazy r = LazyKt.lazy(new w9f(this));
    public final Lazy s = LazyKt.lazy(s9f.INSTANCE);
    public final Lazy t = LazyKt.lazy(new y9f(this));
    public final Lazy u = LazyKt.lazy(u9f.INSTANCE);
    public final Lazy v = LazyKt.lazy(z9f.INSTANCE);
    public final Lazy w = LazyKt.lazy(o9f.INSTANCE);
    public final Lazy x = LazyKt.lazy(new q9f(this));
    public final Lazy y = LazyKt.lazy(new m9f(this));
    public final Lazy z = LazyKt.lazy(new n9f(this));
    public final Lazy A = LazyKt.lazy(new gaf(this));
    public final Lazy B = LazyKt.lazy(new iaf(this));
    public final Lazy C = LazyKt.lazy(x9f.INSTANCE);
    public final MutableLiveData<Float> F = new MutableLiveData<>(Float.valueOf(1.0f));
    public final MutableLiveData<Boolean> G = new MutableLiveData<>(Boolean.TRUE);
    public final f9f O = new f9f(this);
    public final g9f R = new g9f(this);
    public final h9f S = new h9f(this);
    public final Lazy U = LazyKt.lazy(v9f.INSTANCE);

    /* compiled from: PhotoBrightenViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class a {
        public static boolean a(tt4 tt4) {
            boolean z;
            boolean z2;
            tt4 tt42;
            Intrinsics.checkNotNullParameter(tt4, "<this>");
            if (Intrinsics.areEqual(tt4, tt4.c.f10503a)) {
                z = true;
            } else {
                z = Intrinsics.areEqual(tt4, tt4.e.f10505a);
            }
            if (z) {
                z2 = true;
            } else {
                z2 = Intrinsics.areEqual(tt4, tt4.d.f10504a);
            }
            if (z2) {
                return true;
            }
            if (!(tt4 instanceof tt4.h) || (tt42 = ((tt4.h) tt4).f10508a) == null || !a(tt42)) {
                return false;
            }
            return true;
        }
    }

    /* compiled from: PhotoBrightenViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f5402a;
        public final long b;
        public final Drawable c;
        public final Drawable d;

        public b(int i, long j, Drawable drawable, Drawable drawable2) {
            this.f5402a = i;
            this.b = j;
            this.c = drawable;
            this.d = drawable2;
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f5402a == (bVar = (b) obj).f5402a && this.b == bVar.b && Intrinsics.areEqual(this.c, bVar.c) && Intrinsics.areEqual(this.d, bVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int a2 = u8b.a(this.b, Integer.hashCode(this.f5402a) * 31, 31);
            int i2 = 0;
            Drawable drawable = this.c;
            if (drawable == null) {
                i = 0;
            } else {
                i = drawable.hashCode();
            }
            int i3 = (a2 + i) * 31;
            Drawable drawable2 = this.d;
            if (drawable2 != null) {
                i2 = drawable2.hashCode();
            }
            return i3 + i2;
        }

        public final String toString() {
            return "PreviewLoadingStatus(mediaId=" + this.f5402a + ", animStartTime=" + this.b + ", startDrawable=" + this.c + ", endDrawable=" + this.d + ')';
        }
    }

    /* compiled from: PhotoBrightenViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class c implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f5403a;

        public c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f5403a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f5403a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f5403a;
        }

        public final int hashCode() {
            return this.f5403a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f5403a.invoke(obj);
        }
    }

    /* compiled from: PhotoBrightenViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ i9f this$0;

        /* compiled from: PhotoBrightenViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[updateHdrImageCompareViewVisibility] show compareView";
            }
        }

        /* compiled from: PhotoBrightenViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[updateHdrImageCompareViewAvailable] brightenCompareSwitchEnabled is false, hide compareView";
            }
        }

        /* compiled from: PhotoBrightenViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ i9f this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(i9f i9f) {
                super(0);
                this.this$0 = i9f;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[updateHdrImageCompareViewAvailable] contentQuality(");
                PhotoItemViewData f = e7j.f(this.this$0.c.H());
                sb.append(f != null ? f.a() : null);
                sb.append(") is not HIGH, hide compareView");
                return sb.toString();
            }
        }

        /* compiled from: PhotoBrightenViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.i9f$d$d  reason: collision with other inner class name */
        /* loaded from: classes7.dex */
        public static final class C0245d extends Lambda implements Function0<String> {
            public static final C0245d INSTANCE = new C0245d();

            public C0245d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[updateHdrImageCompareViewAvailable] it is in power save mode, hide compareView";
            }
        }

        /* compiled from: PhotoBrightenViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class e extends Lambda implements Function0<String> {
            public static final e INSTANCE = new e();

            public e() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[updateHdrImageCompareViewAvailable] isFocusSupportHdrImage is false, hide compareView";
            }
        }

        /* compiled from: PhotoBrightenViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class f extends Lambda implements Function0<String> {
            public static final f INSTANCE = new f();

            public f() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[updateHdrImageCompareViewAvailable] photoPageTransitionState is not presented, hide compareView";
            }
        }

        /* compiled from: PhotoBrightenViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class g extends Lambda implements Function0<String> {
            public static final g INSTANCE = new g();

            public g() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[updateHdrImageCompareViewAvailable]brightnessToggleStateEnabled is false and forceDisableBrightnessByUser is false, hide compareView";
            }
        }

        /* compiled from: PhotoBrightenViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class h extends Lambda implements Function0<String> {
            public static final h INSTANCE = new h();

            public h() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[updateHdrImageCompareViewAvailable] it is underImmersionInteractive, hide compareView";
            }
        }

        /* compiled from: PhotoBrightenViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class i extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $canIgnoreCoverState;
            final /* synthetic */ boolean $isOliveVideoState;
            final /* synthetic */ i9f this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public i(boolean z, boolean z2, i9f i9f) {
                super(0);
                this.$isOliveVideoState = z;
                this.$canIgnoreCoverState = z2;
                this.this$0 = i9f;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[updateHdrImageCompareViewVisibility] focusSlotOLiveState is VIDEO (isOliveVideoState: " + this.$isOliveVideoState + ", canIgnoreCoverState: " + this.$canIgnoreCoverState + ",value:" + this.this$0.c.M().h.getValue() + "), hide compareView";
            }
        }

        /* compiled from: PhotoBrightenViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class j extends Lambda implements Function0<String> {
            public static final j INSTANCE = new j();

            public j() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[updateHdrImageCompareViewVisibility] in detail mode, hide compareView";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(i9f i9f) {
            super(0);
            this.this$0 = i9f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            i9f i9f = this.this$0;
            if (!i9f.P) {
                kg8.x("PhotoBrightenViewModel", 3, b.INSTANCE);
                bd2.g(this.this$0.g, Boolean.FALSE);
                return;
            }
            PhotoItemViewData f2 = e7j.f(i9f.c.H());
            if ((f2 != null ? f2.a() : null) != PhotoItemViewData.ContentQuality.HIGH) {
                kg8.x("PhotoBrightenViewModel", 3, new c(this.this$0));
                bd2.g(this.this$0.g, Boolean.FALSE);
                return;
            }
            i9f i9f2 = this.this$0;
            if (i9f2.Q) {
                kg8.x("PhotoBrightenViewModel", 3, C0245d.INSTANCE);
                bd2.g(this.this$0.g, Boolean.FALSE);
            } else if (!i9f2.m()) {
                kg8.x("PhotoBrightenViewModel", 3, e.INSTANCE);
                bd2.g(this.this$0.g, Boolean.FALSE);
            } else if (this.this$0.c.S().C.getValue() != PhotoPageManagementViewModel.PageTransitionState.PRESENTED) {
                kg8.x("PhotoBrightenViewModel", 3, f.INSTANCE);
                bd2.g(this.this$0.g, Boolean.FALSE);
            } else {
                Boolean value = this.this$0.E.getValue();
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.areEqual(value, bool) && !this.this$0.j()) {
                    kg8.x("PhotoBrightenViewModel", 3, g.INSTANCE);
                    bd2.g(this.this$0.g, Boolean.FALSE);
                } else if (Intrinsics.areEqual(this.this$0.c.S().A.getValue(), bool)) {
                    kg8.x("PhotoBrightenViewModel", 3, h.INSTANCE);
                    bd2.g(this.this$0.g, Boolean.FALSE);
                } else {
                    boolean z = true;
                    boolean z2 = this.this$0.c.M().h.getValue() == OLiveState.VIDEO;
                    com.oplus.gallery.business.renderer.olive.b bVar = this.this$0.c.M().w;
                    if (!(bVar != null ? !Intrinsics.areEqual(bVar.c, Boolean.FALSE) : false) || this.this$0.c.M().h.getValue() != OLiveState.COVER) {
                        z = false;
                    }
                    if (z2 || z) {
                        kg8.x("PhotoBrightenViewModel", 3, new i(z2, z, this.this$0));
                        bd2.g(this.this$0.g, Boolean.FALSE);
                    } else if (brf.j(this.this$0.c.I())) {
                        kg8.x("PhotoBrightenViewModel", 3, j.INSTANCE);
                        bd2.g(this.this$0.g, Boolean.FALSE);
                    } else {
                        kg8.c("PhotoBrightenViewModel", 3, a.INSTANCE);
                        bd2.f(this.this$0.g, bool);
                    }
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i9f(PhotoViewModel photoViewModel, d3g d3g, iwh iwh, CoroutineScope coroutineScope) {
        super(photoViewModel);
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(d3g, "mediaItemGetter");
        Intrinsics.checkNotNullParameter(iwh, "workSession");
        Intrinsics.checkNotNullParameter(coroutineScope, "workScope");
        this.c = photoViewModel;
        this.d = d3g;
        this.e = coroutineScope;
        Boolean bool = Boolean.FALSE;
        this.g = new MutableLiveData<>(bool);
        this.E = new MutableLiveData<>(bool);
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void b() {
        boolean z;
        g a7;
        Boolean l6;
        if (n()) {
            long currentTimeMillis = System.currentTimeMillis();
            boolean e = bq4.e("feature_is_support_local_hdr_on_sub_display", false, 4);
            bd2.f(this.n, Boolean.valueOf(e));
            kg8.c("PhotoBrightenViewModel", 3, new l9f(e));
            kg8.c("PhotoBrightenViewModel", 3, new k9f(System.currentTimeMillis() - currentTimeMillis));
            h7a h = h();
            g9f g9f = this.R;
            if (h != null) {
                h.Y7("brighten_compare_switch", g9f);
            }
            h7a h2 = h();
            if (h2 == null || (l6 = h2.l6("brighten_compare_switch", false)) == null) {
                z = false;
            } else {
                z = l6.booleanValue();
            }
            if (this.P != z) {
                this.P = z;
                x();
            }
            this.m = bq4.e("local_hdr_switch_read", false, 6);
            h7a h3 = h();
            if (h3 != null) {
                h3.Y7("local_hdr_switch", g9f);
            }
            pba pba = (pba) this.z.getValue();
            if (!(pba == null || (a7 = pba.a7()) == null)) {
                g.a d2 = a7.d();
                d2.getClass();
                boolean z2 = !Intrinsics.areEqual(d2, g.a.c.b);
                if (this.Q != z2) {
                    this.Q = z2;
                    x();
                }
                a7.a(this.S);
            }
            PhotoViewModel photoViewModel = this.c;
            photoViewModel.S().C.observeForever(new c(new kaf(this)));
            photoViewModel.S().A.observeForever(new c(new laf(this)));
            photoViewModel.M().h.observeForever(new c(new maf(this)));
            photoViewModel.I().t.observeForever(new c(new naf(this)));
            photoViewModel.E().o.observeForever(new c(new oaf(this)));
            photoViewModel.S().v.observeForever(new c(new paf(this)));
        }
    }

    public final h7a h() {
        return (h7a) this.y.getValue();
    }

    public final boolean i() {
        return ((Boolean) this.o.getValue()).booleanValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean j() {
        /*
            r4 = this;
            com.oplus.aiunit.vision.xs9 r0 = r4.D
            r1 = 0
            if (r0 == 0) goto L_0x0010
            java.lang.Integer r0 = r0.a()
            if (r0 == 0) goto L_0x0010
            int r0 = r0.intValue()
            goto L_0x0011
        L_0x0010:
            r0 = r1
        L_0x0011:
            r2 = 1
            r0 = r0 & r2
            if (r0 == r2) goto L_0x0034
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = r4.c
            com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel r0 = r0.J()
            androidx.lifecycle.MutableLiveData<android.view.Window> r0 = r0.t
            java.lang.Object r0 = r0.getValue()
            android.view.Window r0 = (android.view.Window) r0
            if (r0 == 0) goto L_0x002e
            int r0 = r0.getColorMode()
            r3 = 2
            if (r0 != r3) goto L_0x002e
            r0 = r2
            goto L_0x002f
        L_0x002e:
            r0 = r1
        L_0x002f:
            if (r0 == 0) goto L_0x0032
            goto L_0x0034
        L_0x0032:
            r0 = r1
            goto L_0x0035
        L_0x0034:
            r0 = r2
        L_0x0035:
            if (r0 == 0) goto L_0x0062
            com.oplus.aiunit.vision.xs9 r0 = r4.D
            if (r0 == 0) goto L_0x0043
            boolean r0 = r0.d()
            if (r0 != r2) goto L_0x0043
            r0 = r2
            goto L_0x0044
        L_0x0043:
            r0 = r1
        L_0x0044:
            if (r0 == 0) goto L_0x0062
            androidx.lifecycle.MutableLiveData<java.lang.Float> r4 = r4.F
            java.lang.Object r4 = r4.getValue()
            java.lang.Float r4 = (java.lang.Float) r4
            if (r4 != 0) goto L_0x0056
            r4 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
        L_0x0056:
            float r4 = r4.floatValue()
            r0 = 1065361605(0x3f8020c5, float:1.001)
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 <= 0) goto L_0x0062
            r1 = r2
        L_0x0062:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.i9f.j():boolean");
    }

    public final boolean m() {
        boolean z;
        Drawable drawable;
        Bitmap a2;
        Boolean bool;
        boolean z2;
        PhotoViewModel photoViewModel = this.c;
        PhotoItemViewData f = e7j.f(photoViewModel.H());
        if (f == null) {
            return false;
        }
        boolean booleanValue = ((Boolean) this.U.getValue()).booleanValue();
        Boolean bool2 = null;
        Bundle bundle = f.l;
        if (booleanValue) {
            if (bundle != null) {
                bool = Boolean.valueOf(ehc.i(bundle.getLong("key_tag_flags"), 262144));
            } else {
                bool = null;
            }
            Boolean bool3 = Boolean.TRUE;
            if (!Intrinsics.areEqual(bool, bool3) || !t()) {
                if (bundle != null) {
                    bundle.getLong("key_tag_flags");
                    if (ehc.i(f.f(), 2097152) || ehc.i(f.f(), 536870912)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    bool2 = Boolean.valueOf(z2);
                }
                if (!Intrinsics.areEqual(bool2, bool3) || !v()) {
                    return false;
                }
            }
            return true;
        }
        tjf.c value = photoViewModel.E().o.getValue();
        if (value == null || (drawable = value.b) == null || (a2 = xv5.a(drawable)) == null || !a42.j(a2)) {
            z = false;
        } else {
            z = true;
        }
        if (bundle != null) {
            bool2 = Boolean.valueOf(ehc.i(bundle.getLong("key_tag_flags"), 262144));
        }
        if (((Intrinsics.areEqual(bool2, Boolean.TRUE) || z) && t()) || (z && v())) {
            return true;
        }
        return false;
    }

    public final boolean n() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }

    public final boolean o(int i) {
        boolean z;
        boolean z2;
        if (!((Boolean) this.U.getValue()).booleanValue()) {
            return false;
        }
        PhotoInputArgumentsViewModel.f value = this.c.J().g.getValue();
        if (value == null || value.f14609a != i) {
            z = false;
        } else {
            z = true;
        }
        if (!z || !value.g) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!((Boolean) this.x.getValue()).booleanValue() || !((Boolean) this.w.getValue()).booleanValue() || !z2) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onCreate() {
        if (n()) {
            this.D = new xs9(((Boolean) this.C.getValue()).booleanValue(), this.c.J().s.getValue());
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new daf(this, null), 2, null);
        }
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onDestroy() {
        g a7;
        h7a h = h();
        g9f g9f = this.R;
        if (h != null) {
            h.i8("brighten_compare_switch", g9f);
        }
        h7a h2 = h();
        if (h2 != null) {
            h2.i8("local_hdr_switch", g9f);
        }
        Lazy lazy = this.z;
        pba pba = (pba) lazy.getValue();
        if (!(pba == null || (a7 = pba.a7()) == null)) {
            a7.c(this.S);
        }
        bd2.f(this.h, Boolean.FALSE);
        h7a h3 = h();
        if (h3 != null) {
            h3.close();
        }
        pba pba2 = (pba) lazy.getValue();
        if (pba2 != null) {
            pba2.close();
        }
        dka dka = (dka) this.A.getValue();
        if (dka != null) {
            dka.close();
        }
        yla yla = (yla) this.B.getValue();
        if (yla != null) {
            yla.close();
        }
        if (n()) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new eaf(this, null), 2, null);
        }
    }

    public final boolean p() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    public final boolean q() {
        return ((Boolean) this.r.getValue()).booleanValue();
    }

    public final boolean r() {
        if (t() || v()) {
            return true;
        }
        return false;
    }

    public final boolean t() {
        boolean z;
        boolean z2;
        Lazy lazy = this.j;
        if (!((Boolean) lazy.getValue()).booleanValue() || !this.m) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            PhotoReactiveFoldViewModel.a value = this.c.W().e.getValue();
            if (value == null || value.a()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                return Intrinsics.areEqual(this.n.getValue(), Boolean.TRUE);
            }
        }
        if (!((Boolean) lazy.getValue()).booleanValue() || !this.m) {
            return false;
        }
        return true;
    }

    public final boolean u(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        if ((!vlc.p(qlc) || !p()) && (!vlc.w(qlc) || !w())) {
            return false;
        }
        return true;
    }

    public final boolean v() {
        boolean z;
        boolean z2;
        Lazy lazy = this.k;
        if (!((Boolean) lazy.getValue()).booleanValue() || !this.m) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            PhotoReactiveFoldViewModel.a value = this.c.W().e.getValue();
            if (value == null || value.a()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                return Intrinsics.areEqual(this.n.getValue(), Boolean.TRUE);
            }
        }
        if (!((Boolean) lazy.getValue()).booleanValue() || !this.m) {
            return false;
        }
        return true;
    }

    public final boolean w() {
        return ((Boolean) this.v.getValue()).booleanValue();
    }

    public final void x() {
        qi8.b("PhotoBrightenViewModel-fun-updateHdrImageCompareViewAvailable", new d(this));
    }
}
