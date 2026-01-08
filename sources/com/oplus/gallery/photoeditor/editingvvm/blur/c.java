package com.oplus.gallery.photoeditor.editingvvm.blur;

import android.graphics.Matrix;
import android.graphics.PointF;
import com.oplus.aiunit.vision.h82;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.i82;
import com.oplus.aiunit.vision.irk;
import com.oplus.aiunit.vision.j82;
import com.oplus.aiunit.vision.k82;
import com.oplus.aiunit.vision.k8i;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.l82;
import com.oplus.aiunit.vision.m82;
import com.oplus.aiunit.vision.n67;
import com.oplus.aiunit.vision.n82;
import com.oplus.aiunit.vision.o82;
import com.oplus.aiunit.vision.p82;
import com.oplus.aiunit.vision.q82;
import com.oplus.aiunit.vision.r82;
import com.oplus.aiunit.vision.s82;
import com.oplus.aiunit.vision.s96;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.t72;
import com.oplus.aiunit.vision.v72;
import com.oplus.aiunit.vision.xpa;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$integer;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.blur.BlurEntry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BlurVM.kt */
@SourceDebugExtension({"SMAP\nBlurVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlurVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/blur/BlurVM\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,495:1\n1855#2,2:496\n*S KotlinDebug\n*F\n+ 1 BlurVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/blur/BlurVM\n*L\n217#1:496,2\n*E\n"})
/* loaded from: classes10.dex */
public final class c extends s96 {
    public k8i<List<sl6>> f;
    public k8i<h82> g;
    public final Lazy h = LazyKt.lazy(new b(this));
    public final a i = new a(this);
    public final d j = new d(this);
    public final C0921c k = new C0921c(this);

    /* compiled from: BlurVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends irk<h82, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ c f14778a;

        /* compiled from: BlurVM.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.blur.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public /* synthetic */ class C0920a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14779a;

            static {
                int[] iArr = new int[BlurBeanId.values().length];
                try {
                    iArr[BlurBeanId.SET_DEFAULT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[BlurBeanId.SELECTED_INDEX.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[BlurBeanId.CIRCLE_PROGRESS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[BlurBeanId.LINEAR_PROGRESS.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f14779a = iArr;
            }
        }

        public a(c cVar) {
            this.f14778a = cVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(h82 h82) {
            h82 h822;
            h82 h823;
            h82 h824;
            h82 h825 = h82;
            Intrinsics.checkNotNullParameter(h825, BusinessConstants.PARAM_ARG);
            int i = C0920a.f14779a[h825.f4953a.ordinal()];
            c cVar = this.f14778a;
            if (i == 1) {
                cVar.getClass();
                kg8.c("BlurVM", 3, r82.INSTANCE);
                int i2 = cVar.o().get(0).h;
                h82 h826 = new h82(null, 0, i2, i2, 49);
                BlurBeanId blurBeanId = BlurBeanId.SET_DEFAULT;
                Intrinsics.checkNotNullParameter(blurBeanId, "<set-?>");
                h826.f4953a = blurBeanId;
                kg8.c("BlurVM", 3, new s82(h826));
                k8i<h82> k8i = cVar.g;
                if (k8i != null) {
                    k8i.a(h826);
                }
            } else if (i == 2) {
                int i3 = h825.b;
                cVar.getClass();
                kg8.c("BlurVM", 3, new m82(i3));
                xpa xpa = cVar.c;
                if (xpa == null || (h822 = (h82) han.b(xpa, "BlurVM/UiState")) == null) {
                    h822 = new h82(null, 0, 0, 0, 63);
                }
                if (h822.b == i3) {
                    kg8.H("BlurVM", 3, n82.INSTANCE);
                } else {
                    BlurBeanId blurBeanId2 = BlurBeanId.SELECTED_INDEX;
                    Intrinsics.checkNotNullParameter(blurBeanId2, "<set-?>");
                    h822.f4953a = blurBeanId2;
                    h822.b = i3;
                    k8i<h82> k8i2 = cVar.g;
                    if (k8i2 != null) {
                        k8i2.a(h822);
                    }
                }
            } else if (i == 3) {
                int i4 = h825.c;
                xpa xpa2 = cVar.c;
                if (xpa2 == null || (h823 = (h82) han.b(xpa2, "BlurVM/UiState")) == null) {
                    h823 = new h82(null, 0, 0, 0, 63);
                }
                if (h823.c == i4) {
                    kg8.H("BlurVM", 3, j82.INSTANCE);
                } else {
                    cVar.o().get(0).h = i4;
                    BlurBeanId blurBeanId3 = BlurBeanId.CIRCLE_PROGRESS;
                    Intrinsics.checkNotNullParameter(blurBeanId3, "<set-?>");
                    h823.f4953a = blurBeanId3;
                    h823.c = i4;
                    h823.e = ((float) i4) / ((float) (cVar.o().get(0).b - cVar.o().get(0).i));
                    k8i<h82> k8i3 = cVar.g;
                    if (k8i3 != null) {
                        k8i3.a(h823);
                    }
                }
            } else if (i != 4) {
                kg8.H("BlurVM", 3, new d(h825));
            } else {
                int i5 = h825.d;
                cVar.getClass();
                kg8.c("BlurVM", 3, new k82(i5));
                xpa xpa3 = cVar.c;
                if (xpa3 == null || (h824 = (h82) han.b(xpa3, "BlurVM/UiState")) == null) {
                    h824 = new h82(null, 0, 0, 0, 63);
                }
                if (h824.d == i5) {
                    kg8.H("BlurVM", 3, l82.INSTANCE);
                } else {
                    cVar.o().get(1).h = i5;
                    BlurBeanId blurBeanId4 = BlurBeanId.LINEAR_PROGRESS;
                    Intrinsics.checkNotNullParameter(blurBeanId4, "<set-?>");
                    h824.f4953a = blurBeanId4;
                    h824.d = i5;
                    h824.f = ((float) i5) / ((float) (cVar.o().get(1).b - cVar.o().get(1).i));
                    k8i<h82> k8i4 = cVar.g;
                    if (k8i4 != null) {
                        k8i4.a(h824);
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: BlurVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<List<? extends BlurEntry>> {
        final /* synthetic */ c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(c cVar) {
            super(0);
            this.this$0 = cVar;
        }

        /* Return type fixed from 'java.util.List<com.oplus.gallery.photoeditor.editingvvm.blur.BlurEntry>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends BlurEntry> invoke() {
            BlurEntry.BlurAttr blurAttr;
            c cVar = this.this$0;
            cVar.getClass();
            kg8.c("BlurVM", 3, o82.INSTANCE);
            EditingVM editingVM = cVar.f9810a;
            ArrayList<sl6> o = kw6.o(editingVM.getApplication(), R$array.picture3d_editor_array_blurring_state_id_array, R$array.picture3d_editor_array_blurring_state_icon_array, R$array.picture3d_editor_array_blurring_state_text_array);
            k8i<List<sl6>> k8i = cVar.f;
            if (k8i != null) {
                k8i.a(o);
            }
            ArrayList arrayList = new ArrayList();
            editingVM.getApplication().getResources().getInteger(R$integer.picture3d_rule_scroller_view_default_start_value);
            int integer = editingVM.getApplication().getResources().getInteger(R$integer.picture3d_rule_scroller_view_default_end_value);
            int integer2 = editingVM.getApplication().getResources().getInteger(R$integer.picture3d_rule_scroller_view_blurring_default_value);
            Iterator<sl6> it = o.iterator();
            while (it.hasNext()) {
                int viewId = it.next().getViewId();
                if (viewId == R$id.picture3d_editor_id_blurring_circular) {
                    blurAttr = BlurEntry.BlurAttr.RADIAL;
                } else if (viewId == R$id.picture3d_editor_id_blurring_linear) {
                    blurAttr = BlurEntry.BlurAttr.GRADIENT;
                } else {
                    kg8.H("BlurVM", 3, p82.INSTANCE);
                    blurAttr = null;
                }
                if (blurAttr != null) {
                    arrayList.add(new BlurEntry(blurAttr, integer, integer2));
                }
            }
            return arrayList;
        }
    }

    /* compiled from: BlurVM.kt */
    /* renamed from: com.oplus.gallery.photoeditor.editingvvm.blur.c$c  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C0921c extends n67<BlurEntry> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ c f14780a;

        public C0921c(c cVar) {
            this.f14780a = cVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final BlurEntry b() {
            h82 h82;
            c cVar = this.f14780a;
            xpa xpa = cVar.c;
            if (xpa == null || (h82 = (h82) han.b(xpa, "BlurVM/UiState")) == null) {
                h82 = new h82(null, 0, 0, 0, 63);
            }
            return cVar.o().get(h82.b);
        }
    }

    /* compiled from: BlurVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends irk<t72, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ c f14781a;

        public d(c cVar) {
            this.f14781a = cVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(t72 t72) {
            h82 h82;
            int i;
            h82 h822;
            v72 v72;
            t72 t722 = t72;
            Intrinsics.checkNotNullParameter(t722, BusinessConstants.PARAM_ARG);
            c cVar = this.f14781a;
            xpa xpa = cVar.c;
            if (xpa == null || (h82 = (h82) han.b(xpa, "BlurVM/UiState")) == null) {
                h82 = new h82(null, 0, 0, 0, 63);
            }
            BlurEntry blurEntry = cVar.o().get(h82.b);
            if (h82.b == 1) {
                i = h82.d;
            } else {
                i = h82.c;
            }
            kg8.c("BlurVM", 3, new q82(t722, i));
            blurEntry.a(t722.f10235a, t722.b, t722.c, t722.d, t722.e, i);
            if (xpa == null || (h822 = (h82) han.b(xpa, "BlurVM/UiState")) == null) {
                h822 = new h82(null, 0, 0, 0, 63);
            }
            int i2 = h822.b;
            if (1 == i2) {
                float f = ((float) blurEntry.h) * 0.25f;
                float width = blurEntry.g.width();
                float height = blurEntry.g.height();
                double d = (double) 2;
                float sqrt = (float) Math.sqrt((double) (((float) Math.pow((double) width, d)) + ((float) Math.pow((double) height, d))));
                float f2 = (blurEntry.d * width) - (width / 2.0f);
                float f3 = (blurEntry.e * height) - (height / 2.0f);
                float width2 = (blurEntry.g.width() * blurEntry.c) / 2.0f;
                float f4 = f2 - sqrt;
                float f5 = f3 - width2;
                float f6 = sqrt + f2;
                float f7 = width2 + f3;
                PointF pointF = new PointF(f2, f3);
                kg8.c("BlurVM", 3, new i82(f4, f5, f6, f7, pointF));
                v72 = new v72(i2, f, null, null, CollectionsKt.arrayListOf(c.q(c.p(new PointF(f4, f5), pointF, blurEntry.f), width, height), c.q(c.p(new PointF(f6, f5), pointF, blurEntry.f), width, height), c.q(c.p(new PointF(f6, f7), pointF, blurEntry.f), width, height), c.q(c.p(new PointF(f4, f7), pointF, blurEntry.f), width, height)), 12);
            } else {
                v72 = new v72(i2, ((float) blurEntry.h) * 0.25f, new PointF((blurEntry.d * 2.0f) - 1.0f, (blurEntry.e * 2.0f) - 1.0f), new PointF(blurEntry.c, (blurEntry.g.width() * blurEntry.c) / blurEntry.g.height()), null, 16);
            }
            s96.g(cVar, v72, null, false, null, 14);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
    }

    public static PointF p(PointF pointF, PointF pointF2, float f) {
        float[] fArr = {pointF.x, pointF.y};
        Matrix matrix = new Matrix();
        matrix.setRotate(f, pointF2.x, pointF2.y);
        matrix.mapPoints(fArr);
        return new PointF(fArr[0], fArr[1]);
    }

    public static PointF q(PointF pointF, float f, float f2) {
        return new PointF(pointF.x / (f / 2.0f), pointF.y / (f2 / 2.0f));
    }

    public final List<BlurEntry> o() {
        return (List) this.h.getValue();
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        xpa xpa = this.c;
        if (xpa != null) {
            this.g = xpa.k("BlurVM/UiState", this.i);
            this.f = xpa.j(null, "BlurVM/MenuItemList");
            xpa.o("BlurVM/UpdateBlur", this.j);
            xpa.o("BlurVM/GetCurrentEntry", this.k);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        xpa xpa = this.c;
        if (xpa != null) {
            han.n(xpa, "BlurVM/UiState", this.i, this.g);
            han.p(xpa, "BlurVM/MenuItemList", this.f);
            xpa.b("BlurVM/UpdateBlur", this.j);
            xpa.b("BlurVM/GetCurrentEntry", this.k);
        }
    }
}
