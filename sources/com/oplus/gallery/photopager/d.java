package com.oplus.gallery.photopager;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.FloatRange;
import com.oplus.aiunit.vision.ayk;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.gwk;
import com.oplus.aiunit.vision.kxg;
import com.oplus.aiunit.vision.ky8;
import com.oplus.aiunit.vision.ly8;
import com.oplus.aiunit.vision.n85;
import com.oplus.aiunit.vision.qza;
import com.oplus.aiunit.vision.tfg;
import com.oplus.aiunit.vision.tx0;
import com.oplus.aiunit.vision.uug;
import com.oplus.aiunit.vision.xae;
import com.oplus.aiunit.vision.xo;
import com.oplus.aiunit.vision.yo;
import com.oplus.aiunit.vision.zv5;
import com.oplus.gallery.photopager.d;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;

/* compiled from: PhotoSlot.kt */
@SourceDebugExtension({"SMAP\nPhotoSlot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSlot.kt\ncom/oplus/gallery/photopager/PhotoSlot\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,881:1\n1#2:882\n1855#3,2:883\n1855#3,2:885\n1855#3,2:887\n1855#3,2:889\n1855#3,2:891\n1855#3,2:893\n1855#3,2:895\n*S KotlinDebug\n*F\n+ 1 PhotoSlot.kt\ncom/oplus/gallery/photopager/PhotoSlot\n*L\n405#1:883,2\n657#1:885,2\n694#1:887,2\n698#1:889,2\n710#1:891,2\n478#1:893,2\n494#1:895,2\n*E\n"})
/* loaded from: classes10.dex */
public final class d implements ayk {

    /* renamed from: a  reason: collision with root package name */
    public final Context f15190a;
    public SlotContainerView c;
    public ViewGroup d;
    public final gwk e;
    public Object g;
    public Drawable i;
    public zv5<View, Drawable> k;
    public boolean m;
    public boolean s;
    public boolean t;
    public int b = -1;
    public Function2<? super Integer, ? super tx0, Unit> f = n.INSTANCE;
    public final Rect h = new Rect();
    public boolean j = true;
    public c l = c.C0974c.b;
    public final Rect n = new Rect();
    public final LinkedHashSet o = new LinkedHashSet();
    public final b p = new b();
    public final LinkedHashSet q = new LinkedHashSet();
    public final LinkedHashSet r = new LinkedHashSet();

    /* compiled from: PhotoSlot.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void a(int i, Object obj, boolean z, boolean z2);
    }

    /* compiled from: PhotoSlot.kt */
    /* loaded from: classes10.dex */
    public final class b implements xae {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        @Override // com.oplus.aiunit.vision.xae
        public final void a(boolean z) {
            d.m(d.this, false, z, 1);
        }
    }

    /* compiled from: PhotoSlot.kt */
    /* loaded from: classes10.dex */
    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        public final int f15192a;

        /* compiled from: PhotoSlot.kt */
        /* loaded from: classes10.dex */
        public static final class a extends c {
        }

        /* compiled from: PhotoSlot.kt */
        /* loaded from: classes10.dex */
        public static final class b extends c {
            public static final b b = new b();

            public b() {
                super(2);
            }
        }

        /* compiled from: PhotoSlot.kt */
        /* renamed from: com.oplus.gallery.photopager.d$c$c  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0974c extends c {
            public static final C0974c b = new C0974c();

            public C0974c() {
                super(0);
            }
        }

        /* compiled from: PhotoSlot.kt */
        /* renamed from: com.oplus.gallery.photopager.d$c$d  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0975d extends c {
            public static final C0975d b = new C0975d();

            public C0975d() {
                super(1);
            }
        }

        public c(int i) {
            this.f15192a = i;
        }

        public final boolean a(c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "other");
            int i = this.f15192a;
            int i2 = cVar.f15192a;
            if ((i & i2) == i2) {
                return true;
            }
            return false;
        }

        public final boolean equals(Object obj) {
            c cVar;
            if (obj instanceof c) {
                cVar = (c) obj;
            } else {
                cVar = null;
            }
            if (cVar == null || this.f15192a != cVar.f15192a) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return this.f15192a;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("RenderingStatus(0x");
            String num = Integer.toString(this.f15192a, CharsKt.checkRadix(16));
            Intrinsics.checkNotNullExpressionValue(num, "toString(this, checkRadix(radix))");
            sb.append(num);
            sb.append(')');
            return sb.toString();
        }
    }

    /* compiled from: PhotoSlot.kt */
    /* renamed from: com.oplus.gallery.photopager.d$d  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public interface AbstractC0976d {
        void r(int i, Object obj, c cVar, c cVar2);
    }

    /* compiled from: PhotoSlot.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function2<Integer, Integer, Unit> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(d dVar) {
            super(2);
            this.this$0 = dVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
            invoke(num.intValue(), num2.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i, int i2) {
            this.this$0.f().setContentSize(new Size(i, i2));
        }
    }

    /* compiled from: PhotoSlot.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function4<Integer, Integer, Integer, Integer, Unit> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(d dVar) {
            super(4);
            this.this$0 = dVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Integer num3, Integer num4) {
            invoke(num.intValue(), num2.intValue(), num3.intValue(), num4.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i, int i2, int i3, int i4) {
            gwk gwk = this.this$0.e;
            ky8 ky8 = gwk.m;
            qza qza = ky8.g;
            if (qza.f9220a == i && qza.b == i2 && qza.c == i3 && qza.d == i4) {
                n85.d("AbsScrollerAnimControl", new yo(i, i2, i3, i4));
            } else {
                n85.d("AbsScrollerAnimControl", new xo(i, i2, i3, i4));
                qza qza2 = ky8.g;
                qza qza3 = new qza(qza2.f9220a, qza2.b, qza2.c, qza2.d);
                float floatValue = ky8.G.invoke().floatValue();
                ky8.E.invoke().floatValue();
                ky8.r();
                qza qza4 = new qza(i, i2, i3, i4);
                ky8.g = qza4;
                ky8.o(qza3, qza4, floatValue);
                ky8.s("setConstraintArea");
            }
            gwk.h();
        }
    }

    /* compiled from: PhotoSlot.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function2<Integer, Integer, Unit> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(d dVar) {
            super(2);
            this.this$0 = dVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
            invoke(num.intValue(), num2.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:27:0x00e6, code lost:
            if (r10 != false) goto L_0x00ea;
         */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x00d7  */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x00ee  */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x00fa  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(int r10, int r11) {
            /*
            // Method dump skipped, instructions count: 264
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photopager.d.g.invoke(int, int):void");
        }
    }

    /* compiled from: PhotoSlot.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[attachSlotOverlay] ignore, slotOverlay has been attached";
        }
    }

    /* compiled from: PhotoSlot.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(d dVar) {
            super(0);
            this.this$0 = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "slot: " + this.this$0.b;
        }
    }

    /* compiled from: PhotoSlot.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[?]";
        }
    }

    /* compiled from: PhotoSlot.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[detachSlotOverlay] ignore, slotOverlay not attached";
        }
    }

    /* compiled from: PhotoSlot.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<Integer> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(d dVar) {
            super(0);
            this.this$0 = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.b);
        }
    }

    /* compiled from: PhotoSlot.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function1<tx0, Unit> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(d dVar) {
            super(1);
            this.this$0 = dVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(tx0 tx0) {
            invoke(tx0);
            return Unit.INSTANCE;
        }

        public final void invoke(tx0 tx0) {
            Intrinsics.checkNotNullParameter(tx0, "it");
            d dVar = this.this$0;
            dVar.o(dVar.b, dVar.f(), tx0);
        }
    }

    /* compiled from: PhotoSlot.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function2<Integer, tx0, Unit> {
        public static final n INSTANCE = new n();

        public n() {
            super(2);
        }

        public final void invoke(int i, tx0 tx0) {
            Intrinsics.checkNotNullParameter(tx0, "<anonymous parameter 1>");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, tx0 tx0) {
            invoke(num.intValue(), tx0);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PhotoSlot.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(d dVar) {
            super(0);
            this.this$0 = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[setSlotOverlayInset] slot="), this.this$0.b, ", is repetition. ignore");
        }
    }

    public d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f15190a = context;
        gwk gwk = new gwk(context);
        l lVar = new l(this);
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        gwk.e = lVar;
        m mVar = new m(this);
        Intrinsics.checkNotNullParameter(mVar, "<set-?>");
        gwk.f = mVar;
        this.e = gwk;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r10v9, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r10v14, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r10v15, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2, types: [T, com.oplus.gallery.photopager.d$c$c] */
    /* JADX WARN: Type inference failed for: r10v11, types: [T, com.oplus.gallery.photopager.d$c$a] */
    public static void m(d dVar, boolean z, boolean z2, int i2) {
        int i3 = i2 & 1;
        c.C0975d dVar2 = c.C0975d.b;
        if (i3 != 0) {
            z = dVar.l.a(dVar2);
        }
        int i4 = i2 & 2;
        c.b bVar = c.b.b;
        if (i4 != 0) {
            z2 = dVar.l.a(bVar);
        }
        c cVar = dVar.l;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = c.C0974c.b;
        if (z) {
            Intrinsics.checkNotNullParameter(dVar2, "other");
            objectRef.element = new c.a(1);
        }
        if (z2) {
            c cVar2 = (c) objectRef.element;
            cVar2.getClass();
            Intrinsics.checkNotNullParameter(bVar, "other");
            int i5 = cVar2.f15192a;
            int i6 = 2 | i5;
            T t = cVar2;
            if (i6 != i5) {
                t = new c.a(i6);
            }
            objectRef.element = t;
        }
        if (!Intrinsics.areEqual(objectRef.element, cVar)) {
            dVar.l = (c) objectRef.element;
            dVar.f().postOnAnimation(new Runnable(dVar.b, dVar.g, cVar, objectRef) { // from class: com.oplus.aiunit.vision.tug
                public final /* synthetic */ int b;
                public final /* synthetic */ Object c;
                public final /* synthetic */ d.c d;
                public final /* synthetic */ Ref.ObjectRef e;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    d dVar3 = d.this;
                    Intrinsics.checkNotNullParameter(dVar3, "this$0");
                    d.c cVar3 = this.d;
                    Intrinsics.checkNotNullParameter(cVar3, "$oldRenderingStatus");
                    Ref.ObjectRef objectRef2 = this.e;
                    Intrinsics.checkNotNullParameter(objectRef2, "$newRenderingStatus");
                    for (d.AbstractC0976d dVar4 : CollectionsKt.toSet(dVar3.q)) {
                        dVar4.r(this.b, this.c, cVar3, (d.c) objectRef2.element);
                    }
                }
            });
        }
    }

    public final void a() {
        if (this.c != null) {
            View view = null;
            if (this.k == null) {
                f().setContentView(null);
                return;
            }
            SlotContainerView f2 = f();
            zv5<View, Drawable> zv5 = this.k;
            if (zv5 != null) {
                view = zv5.v();
            }
            f2.setContentView(view);
            View contentView = f().getContentView();
            if (contentView != null) {
                contentView.setForceDarkAllowed(false);
            }
            zv5<View, Drawable> zv52 = this.k;
            if (zv52 != null) {
                zv52.L(new e(this));
            }
        }
    }

    public final void b() {
        SlotContainerView f2 = f();
        gwk gwk = this.e;
        if (!Intrinsics.areEqual(gwk.b, f2)) {
            SlotContainerView slotContainerView = gwk.b;
            fwk fwk = gwk.o;
            if (slotContainerView != null) {
                slotContainerView.removeOnLayoutChangeListener(fwk);
            }
            gwk.b = f2;
            if (f2 != null) {
                f2.addOnLayoutChangeListener(fwk);
            }
        }
        f().setOnConstrainAreaChanged(new f(this));
        f().setOnContentSizeChanged(new g(this));
    }

    public final void c(kxg kxg) {
        Intrinsics.checkNotNullParameter(kxg, "slotOverlay");
        LinkedHashSet linkedHashSet = this.o;
        if (linkedHashSet.contains(kxg)) {
            n85.g("PhotoSlot", h.INSTANCE);
            return;
        }
        linkedHashSet.add(kxg);
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            kxg.c(viewGroup);
        }
        int i2 = this.n.left;
        kxg.b();
    }

    public final void d(kxg kxg) {
        Intrinsics.checkNotNullParameter(kxg, "slotOverlay");
        LinkedHashSet linkedHashSet = this.o;
        if (!linkedHashSet.contains(kxg)) {
            n85.g("PhotoSlot", k.INSTANCE);
            return;
        }
        linkedHashSet.remove(kxg);
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            kxg.d(viewGroup);
        }
    }

    public final ly8 e() {
        return this.e.m.C;
    }

    public final SlotContainerView f() {
        SlotContainerView slotContainerView = this.c;
        if (slotContainerView != null) {
            return slotContainerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException(TtmlNode.RUBY_CONTAINER);
        return null;
    }

    public final int g() {
        if (this.c != null) {
            return f().getHeight();
        }
        return 0;
    }

    public final String h() {
        return "PhotoSlot#" + this.b;
    }

    public final void i(@androidx.annotation.Size(2) int[] iArr) {
        Unit unit;
        Intrinsics.checkNotNullParameter(iArr, "outLocation");
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            viewGroup.getLocationInWindow(iArr);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            iArr[0] = 0;
            iArr[1] = 0;
        }
    }

    public final void j(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "outRect");
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            viewGroup.getLocalVisibleRect(rect);
        } else {
            rect.setEmpty();
        }
    }

    public final int l() {
        if (this.c != null) {
            return f().getWidth();
        }
        return 0;
    }

    public final void n(boolean z) {
        gwk gwk = this.e;
        if (z) {
            o(this.b, f(), gwk.m);
        } else if (this.j) {
            gwk.m.A(0.0f, 0.0f);
        }
        zv5<View, Drawable> zv5 = this.k;
        if (zv5 != null) {
            zv5.G(z);
        }
    }

    public final void o(int i2, SlotContainerView slotContainerView, tx0 tx0) {
        View view;
        zv5<View, Drawable> zv5;
        Function3<Integer, View, tx0, Unit> E;
        for (kxg kxg : this.o) {
            Matrix matrix = slotContainerView.getMatrix();
            Intrinsics.checkNotNullExpressionValue(matrix, "containerView.matrix");
            kxg.e(matrix);
        }
        this.f.invoke(Integer.valueOf(i2), tx0);
        ViewParent parent = slotContainerView.getParent();
        if (parent instanceof View) {
            view = (View) parent;
        } else {
            view = null;
        }
        if (!(view == null || (zv5 = this.k) == null || (E = zv5.E()) == null)) {
            E.invoke(Integer.valueOf(i2), view, tx0);
        }
    }

    public final void p(ViewGroup viewGroup) {
        if (!Intrinsics.areEqual(viewGroup, this.d)) {
            ViewGroup viewGroup2 = this.d;
            LinkedHashSet<kxg> linkedHashSet = this.o;
            if (viewGroup2 != null) {
                for (kxg kxg : linkedHashSet) {
                    kxg.d(viewGroup2);
                }
            }
            this.d = viewGroup;
            if (viewGroup != null) {
                for (kxg kxg2 : linkedHashSet) {
                    kxg2.c(viewGroup);
                }
            }
        }
    }

    public final void q(zv5<View, Drawable> zv5) {
        Function2<RectF, Rect, Unit> function2;
        if (!Intrinsics.areEqual(zv5, this.k)) {
            zv5<View, Drawable> zv52 = this.k;
            boolean z = false;
            this.p.a(false);
            f().a(false);
            this.k = zv5;
            a();
            b();
            zv5<View, Drawable> zv53 = this.k;
            if (zv53 == null || (function2 = zv53.F()) == null) {
                function2 = uug.INSTANCE;
            }
            gwk gwk = this.e;
            gwk.getClass();
            Intrinsics.checkNotNullParameter(function2, "<set-?>");
            gwk.g = function2;
            gwk.h();
            zv5<View, Drawable> zv54 = this.k;
            if (zv54 != null) {
                zv54.z(f());
            }
            zv5<View, Drawable> zv55 = this.k;
            if (zv55 != null) {
                zv55.z(this.p);
            }
            zv5<View, Drawable> zv56 = this.k;
            if (zv56 != null) {
                zv56.y(f());
            }
            zv5<View, Drawable> zv57 = this.k;
            if (zv57 != null) {
                zv57.K(new i(this));
            }
            if (this.k != null) {
                z = true;
            }
            boolean z2 = this.m;
            this.m = z;
            f().post(new Runnable(this.b, this.g, z2) { // from class: com.oplus.aiunit.vision.sug
                public final /* synthetic */ int b;
                public final /* synthetic */ Object c;
                public final /* synthetic */ boolean d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    d dVar = d.this;
                    Intrinsics.checkNotNullParameter(dVar, "this$0");
                    for (d.a aVar : CollectionsKt.toSet(dVar.r)) {
                        boolean z3 = dVar.m;
                        aVar.a(this.b, this.c, this.d, z3);
                    }
                }
            });
            if (zv52 != null) {
                SlotContainerView f2 = f();
                Intrinsics.checkNotNullParameter(f2, "listener");
                synchronized (zv52.d) {
                    zv52.d.remove(f2);
                    Unit unit = Unit.INSTANCE;
                }
            }
            if (zv52 != null) {
                b bVar = this.p;
                Intrinsics.checkNotNullParameter(bVar, "listener");
                synchronized (zv52.d) {
                    zv52.d.remove(bVar);
                    Unit unit2 = Unit.INSTANCE;
                }
            }
            if (zv52 != null) {
                SlotContainerView f3 = f();
                Intrinsics.checkNotNullParameter(f3, "listener");
                synchronized (zv52.e) {
                    zv52.e.remove(f3);
                    Unit unit3 = Unit.INSTANCE;
                }
            }
            if (zv52 != null) {
                zv52.J();
            }
            if (zv52 != null) {
                zv52.K(j.INSTANCE);
            }
        }
    }

    public final void r(int i2) {
        if (this.c != null) {
            n85.a("PhotoSlot", "<setContentVisibility> slot=" + this.b + " targetVisibility=" + i2);
            f().setContentVisibility(i2);
        }
    }

    public final void s(tfg tfg) {
        Intrinsics.checkNotNullParameter(tfg, "value");
        gwk gwk = this.e;
        gwk.getClass();
        Intrinsics.checkNotNullParameter(tfg, "<set-?>");
        gwk.c = tfg;
    }

    public final void t(int i2, int i3, int i4, int i5) {
        Rect rect = this.n;
        if (rect.left == i2 && rect.top == i3 && rect.right == i4 && rect.bottom == i5) {
            n85.b("PhotoSlot", new o(this));
            return;
        }
        rect.set(i2, i3, i4, i5);
        for (kxg kxg : this.o) {
            kxg.b();
        }
    }

    public final String toString() {
        return h();
    }

    @Override // com.oplus.aiunit.vision.ayk
    public final int u() {
        throw null;
    }

    public final void v(Drawable drawable) {
        boolean z;
        this.i = drawable;
        if (drawable != null) {
            f().setThumbnailDrawable(drawable);
        }
        if (this.i != null) {
            z = true;
        } else {
            z = false;
        }
        m(this, z, false, 2);
    }

    public final void w(@FloatRange(from = 0.0d, to = 1.0d) float f2) {
        if (this.c != null) {
            f().setThumbnailAlpha(f2);
        }
    }
}
