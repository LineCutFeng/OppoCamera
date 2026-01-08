package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.l10;
import com.oplus.aiunit.vision.ljk;
import com.oplus.aiunit.vision.na1;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.wp4;
import com.oplus.aiunit.vision.zd6;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.pictureeditorpage.app.aifilter.ui.AiFilterMenuAdapter;
import com.oplus.photoeditor.aifilter.transform.ColorTransformProcessor;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* compiled from: AiFilterSheet.kt */
/* loaded from: classes10.dex */
public final class a40 extends ljk implements m2a {
    public Job s;
    public ub6 t;
    public l10 u;
    public boolean v;
    public tz1 x;
    public List<Integer> r = new ArrayList();
    public final u51 w = new u51();

    /* compiled from: AiFilterSheet.kt */
    /* loaded from: classes10.dex */
    public static final class a implements re8.a<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final a40 f1777a;

        public a(a40 a40) {
            this.f1777a = a40;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final boolean a(re8.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "jc");
            if (this.f1777a != null) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final Object b(re8.c cVar) {
            a40 a40;
            tz1 tz1;
            Intrinsics.checkNotNullParameter(cVar, "jc");
            if (!(cVar.b || (a40 = this.f1777a) == null || (tz1 = a40.x) == null)) {
                tz1.d();
            }
            return null;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final boolean onRelease() {
            return false;
        }
    }

    /* compiled from: AiFilterSheet.kt */
    /* loaded from: classes10.dex */
    public static final class b implements j2a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ a40 f1778a;

        /* compiled from: AiFilterSheet.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ a40 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(a40 a40) {
                super(0);
                this.this$0 = a40;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.this$0.e.j.a(0);
            }
        }

        public b(a40 a40) {
            this.f1778a = a40;
        }

        @Override // com.oplus.aiunit.vision.j2a
        public final void a() {
            a40 a40 = this.f1778a;
            u51 u51 = a40.w;
            if (u51.c) {
                a40.a0(a40, u51.f10646a, u51.b, new a(a40));
                a40.w.c = false;
            }
        }
    }

    /* compiled from: AiFilterSheet.kt */
    /* loaded from: classes10.dex */
    public static final class c implements i2a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ a40 f1779a;

        /* compiled from: AiFilterSheet.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ a40 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(a40 a40) {
                super(0);
                this.this$0 = a40;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.this$0.e.j.a(0);
            }
        }

        public c(a40 a40) {
            this.f1779a = a40;
        }

        @Override // com.oplus.aiunit.vision.i2a
        public final void a(int i, int i2) {
            a40 a40 = this.f1779a;
            a40.e.j.e(0);
            a40.a0(a40, i, i2, new a(a40));
        }
    }

    /* compiled from: AiFilterSheet.kt */
    /* loaded from: classes10.dex */
    public static final class d implements n2a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ a40 f1780a;

        public d(a40 a40) {
            this.f1780a = a40;
        }

        @Override // com.oplus.aiunit.vision.n2a
        public final void a(int i) {
            l10 l10 = this.f1780a.u;
            if (l10 != null) {
                if (l10.b.c.f7693a.a(new l10.d(i, l10.g, l10.h, l10.e), null) == null) {
                    kg8.s("AiFilterManager", 3, null, z20.INSTANCE, 4);
                }
            }
        }
    }

    /* compiled from: AiFilterSheet.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ List<e10> $list;
        final /* synthetic */ a40 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(a40 a40, List<e10> list) {
            super(0);
            this.this$0 = a40;
            this.$list = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            ub6 ub6 = this.this$0.t;
            if (ub6 != null) {
                List<e10> list = this.$list;
                ArrayList a2 = k90.a(list, "entryList");
                for (e10 e10 : list) {
                    a2.add(new sl6(e10.f3500a, true, true, false, 0, e10.b, 0, -1, e10.c, null, 0, false, false, false, false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16776704, null));
                }
                AiFilterMenuAdapter aiFilterMenuAdapter = ub6.D;
                AiFilterMenuAdapter aiFilterMenuAdapter2 = null;
                if (aiFilterMenuAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("menuAdapter");
                    aiFilterMenuAdapter = null;
                }
                aiFilterMenuAdapter.O(a2);
                AiFilterMenuAdapter aiFilterMenuAdapter3 = ub6.D;
                if (aiFilterMenuAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("menuAdapter");
                    aiFilterMenuAdapter3 = null;
                }
                AiFilterMenuAdapter aiFilterMenuAdapter4 = ub6.D;
                if (aiFilterMenuAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("menuAdapter");
                } else {
                    aiFilterMenuAdapter2 = aiFilterMenuAdapter4;
                }
                aiFilterMenuAdapter2.getClass();
                aiFilterMenuAdapter3.L(1);
            }
        }
    }

    public a40() {
        this.h = true;
    }

    public static final void a0(a40 a40, int i, int i2, Function0 function0) {
        boolean z;
        a40.getClass();
        kg8.A("AiFilterSheet", "apply id=" + i);
        l10 l10 = a40.u;
        int i3 = 1;
        int i4 = 0;
        if (l10 != null) {
            boolean a2 = l10.i.a();
            u51 u51 = a40.w;
            if (!a2) {
                u51.f10646a = i;
                u51.b = i2;
                u51.c = true;
                return;
            }
            u51.c = false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        boolean z2 = a40.c.m;
        l10 l102 = a40.u;
        if (l102 != null) {
            List<Integer> list = a40.r;
            c40 c40 = new c40(a40, function0, currentTimeMillis, i2, i);
            Intrinsics.checkNotNullParameter(c40, Constants.METHOD_CALLBACK);
            if (list != null) {
                for (Integer num : list) {
                    kg8.c("AiFilterManager", 3, new o20(num.intValue()));
                }
            }
            List<Integer> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                for (Integer num2 : list) {
                    int intValue = num2.intValue();
                    if (intValue == 2 || intValue == 3 || intValue == 4) {
                        z4 = true;
                    } else if (intValue != 85 && intValue != 86) {
                        switch (intValue) {
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                                z5 = true;
                                break;
                            default:
                                switch (intValue) {
                                    case 73:
                                    case 74:
                                    case 75:
                                    case 76:
                                        z5 = true;
                                        break;
                                }
                        }
                    } else {
                        z3 = true;
                    }
                }
                if (!z3) {
                    if (z4) {
                        i3 = 3;
                    } else if (z5) {
                        i3 = 2;
                    } else {
                        i3 = 0;
                    }
                }
                i4 = i3;
            }
            if (i == 0) {
                c40.b(i4, l102.f6574a);
                return;
            }
            if (l102.b.c(new l10.c(i, l102.g), new na1.c(c40, l102, i4, z2) { // from class: com.oplus.aiunit.vision.i10

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ h2a f5313a;
                public final /* synthetic */ l10 b;
                public final /* synthetic */ int c;
                public final /* synthetic */ boolean d;

                {
                    this.f5313a = r1;
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // com.oplus.aiunit.vision.na1.c
                public final void a(Object obj) {
                    int i5 = this.c;
                    boolean z6 = this.d;
                    byte[] bArr = (byte[]) obj;
                    h2a h2a = this.f5313a;
                    Intrinsics.checkNotNullParameter(h2a, "$callback");
                    l10 l103 = this.b;
                    Intrinsics.checkNotNullParameter(l103, "this$0");
                    if (bArr == null) {
                        kg8.s("AiFilterManager", 3, null, q20.INSTANCE, 4);
                        h2a.a();
                        return;
                    }
                    d10 d10 = l103.i;
                    Bitmap bitmap = l103.f6574a;
                    r20 r20 = new r20(h2a);
                    d10.getClass();
                    Intrinsics.checkNotNullParameter(bitmap, "contentBmp");
                    Intrinsics.checkNotNullParameter(r20, "resultListener");
                    boolean z7 = d10.c;
                    if (!z7 || !d10.a()) {
                        kg8.e("AiFilterEngine", "transform: isPrepared = " + d10.a() + " , isReady = " + z7, null);
                        r20.a();
                        return;
                    }
                    boolean z8 = true;
                    if (i5 != 1) {
                        z8 = false;
                    }
                    nl.f("transform: isPortrait = ", z8, "AiFilterEngine", null);
                    ColorTransformProcessor colorTransformProcessor = d10.b;
                    if (z8) {
                        Bitmap c2 = colorTransformProcessor.c(bitmap, bArr, i5, d10.f3077a.c(bitmap), z6);
                        if (c2 != null) {
                            r20.b(i5, c2);
                        } else {
                            r20.a();
                        }
                    } else {
                        Bitmap c3 = colorTransformProcessor.c(bitmap, bArr, i5, null, z6);
                        if (c3 != null) {
                            r20.b(i5, c3);
                        } else {
                            r20.a();
                        }
                    }
                }
            }) == null) {
                kg8.s("AiFilterManager", 3, null, p20.INSTANCE, 4);
                c40.a();
            }
        }
    }

    public static final void b0(a40 a40, int i) {
        if (i == 1) {
            kim.h(a40.t().getString(R$string.picture3d_ai_filter_toast_pic_format_unsupport));
        } else if (i != 2) {
            a40.getClass();
            kim.g(R$string.picture3d_ai_filter_toast_add_failed);
        } else {
            kim.h(a40.t().getString(R$string.picture3d_ai_filter_toast_pic_size_unsupport));
        }
    }

    public static void c0(Function0 function0) {
        if (s6o.j()) {
            function0.invoke();
        } else {
            t3c.a().post(new l6f(1, function0));
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void A(q8h q8h, PhotoEditorView photoEditorView, zd6 zd6, vn6 vn6) {
        super.A(q8h, photoEditorView, zd6, vn6);
        this.s = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault())), null, null, new f40(vn6.f, vn6.d, this, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void D() {
        super.D();
        this.c.e();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void F() {
        ub6 ub6;
        super.F();
        if (t() != null) {
            zd6 zd6 = this.e;
            if (zd6 instanceof pb6) {
                pe6 pe6 = zd6.h;
                if (pe6 instanceof ub6) {
                    ub6 = (ub6) pe6;
                } else {
                    ub6 = null;
                }
                this.t = ub6;
                Bitmap w = w(true);
                if (w != null) {
                    Context t = t();
                    Intrinsics.checkNotNullExpressionValue(t, "getContext(...)");
                    rtl rtl = this.f;
                    Intrinsics.checkNotNullExpressionValue(rtl, "mLoader");
                    l10 l10 = new l10(t, w, rtl);
                    this.u = l10;
                    b bVar = new b(this);
                    Intrinsics.checkNotNullParameter(bVar, "callBack");
                    Job unused = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault())), null, null, new t20(l10, bVar, null), 3, null);
                    l10 l102 = this.u;
                    if (l102 != null) {
                        Intrinsics.checkNotNullParameter(this, Constants.METHOD_CALLBACK);
                        synchronized (l10.j) {
                            l102.e.clear();
                            Unit unit = Unit.INSTANCE;
                        }
                        if (l102.b.c(new l10.b(l102.d, l102.f6574a, l102.f, l102.g, l102.h, l102.e), new na1.c() { // from class: com.oplus.aiunit.vision.j10
                            @Override // com.oplus.aiunit.vision.na1.c
                            public final void a(Object obj) {
                                List<e10> list = (List) obj;
                                m2a m2a = m2a.this;
                                Intrinsics.checkNotNullParameter(m2a, "$callback");
                                if (list == null) {
                                    kg8.s("AiFilterManager", 3, null, y20.INSTANCE, 4);
                                    m2a.c();
                                    return;
                                }
                                m2a.m(list);
                            }
                        }) == null) {
                            kg8.s("AiFilterManager", 3, null, x20.INSTANCE, 4);
                            c();
                        }
                    }
                    ub6 ub62 = this.t;
                    if (ub62 != null) {
                        ub62.A = new c(this);
                    }
                    if (ub62 != null) {
                        ub62.B = new d(this);
                        return;
                    }
                    return;
                }
                kg8.o("AiFilterSheet", "[onCreate] loadFilters failed! srcBitmap or aiFilterManager is null!", null);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void G() {
        super.G();
        Job job = this.s;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        l10 l10 = this.u;
        if (l10 != null) {
            d10 d10 = l10.i;
            if (d10.c) {
                d10.f3077a.b();
                d10.b.b();
            }
        }
        this.f.a(new a(this));
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int T(zd6.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "listener");
        if (B()) {
            Bitmap j = this.c.j();
            if (j != null) {
                Y(new yyl(j), new ljk.d(bVar) { // from class: com.oplus.aiunit.vision.z30
                    public final /* synthetic */ zd6.b b;

                    {
                        this.b = r2;
                    }

                    @Override // com.oplus.aiunit.vision.ljk.d
                    public final void a(boolean z, Bitmap bitmap, yyl yyl) {
                        a40 a40 = a40.this;
                        Intrinsics.checkNotNullParameter(a40, "this$0");
                        zd6.b bVar2 = this.b;
                        Intrinsics.checkNotNullParameter(bVar2, "$listener");
                        a40.q(bVar2, z);
                    }
                });
                return 0;
            }
            q(bVar, false);
            return 4;
        }
        Y(this.c.b.f, new ljk.d(bVar) { // from class: com.oplus.aiunit.vision.y30
            public final /* synthetic */ zd6.b b;

            {
                this.b = r2;
            }

            @Override // com.oplus.aiunit.vision.ljk.d
            public final void a(boolean z, Bitmap bitmap, yyl yyl) {
                a40 a40 = a40.this;
                Intrinsics.checkNotNullParameter(a40, "this$0");
                zd6.b bVar2 = this.b;
                Intrinsics.checkNotNullParameter(bVar2, "$listener");
                a40.q(bVar2, z);
            }
        });
        return 0;
    }

    @Override // com.oplus.aiunit.vision.m2a
    public final void c() {
        c0(new e40(this, 5));
    }

    @Override // com.oplus.aiunit.vision.m2a
    public final void m(List<e10> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!list.isEmpty() && this.n) {
            c0(new e(this, list));
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void q(zd6.b bVar, boolean z) {
        super.q(bVar, z);
        this.c.e();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void s(re8.c cVar) {
        yyl yyl;
        if (this.h) {
            yyl = this.c.f(cVar, this.l);
        } else {
            yyl = this.c.d();
        }
        if (yyl != null) {
            this.g = yyl;
            this.d.d0(yyl);
            return;
        }
        kg8.e("AiFilterSheet", "generateTexture, postEffectTexture is null!", null);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final Bitmap v() {
        Bitmap j = this.c.j();
        if (this.h && j != null) {
            int i = this.l;
            if (i <= 0) {
                i = wp4.c.f11804a;
            }
            j = w52.w(j, i, true);
        }
        if (j != null) {
            this.e.J(true);
        }
        return j;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final String x() {
        return "AiFilterSheet";
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final boolean z() {
        StringBuilder sb = new StringBuilder("hasModified: mShowPreview = ");
        sb.append(this.h);
        sb.append(" , hasModified = ");
        k3c.a(sb, this.v, "AiFilterSheet", null);
        if (!this.h || !this.v) {
            return false;
        }
        return true;
    }
}
