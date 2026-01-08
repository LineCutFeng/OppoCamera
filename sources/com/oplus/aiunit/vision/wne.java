package com.oplus.aiunit.vision;

import android.util.Size;
import androidx.lifecycle.Observer;
import com.coui.appcompat.scrollview.COUIScrollView;
import com.oplus.aiunit.vision.lpf;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.details.PanelStructure;
import com.oplus.gallery.photo_page.ui.section.details.widget.OverlayConstraintLayout;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.PhotoIntelliFuncComponent;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OverlayLayoutManager.kt */
/* loaded from: classes9.dex */
public final class wne {

    /* renamed from: a  reason: collision with root package name */
    public final cla<PhotoFragment, PhotoViewModel> f11782a;
    public final ioe b;
    public final Function1<wne, Unit> c;
    public OverlayConstraintLayout d;
    public PhotoIntelliFuncComponent e;
    public PanelStructure f;
    public COUIScrollView h;
    public Size g = new Size(0, 0);
    public final Lazy i = LazyKt.lazy(new aoe(this));
    public final Lazy j = LazyKt.lazy(new boe(this));
    public final Lazy k = LazyKt.lazy(new zne(this));
    public final Lazy l = LazyKt.lazy(new foe(this));
    public final Lazy m = LazyKt.lazy(new xne(this));

    /* compiled from: OverlayLayoutManager.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11783a;

        static {
            int[] iArr = new int[PanelStructure.values().length];
            try {
                iArr[PanelStructure.VERTICAL_SLIDE_UP_DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PanelStructure.HORIZONTAL_SLIDE_SINGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PanelStructure.VERTICAL_SLIDE_UP_SINGLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f11783a = iArr;
        }
    }

    public wne(cla cla, ioe ioe, lpf.k.a aVar) {
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
        Intrinsics.checkNotNullParameter(ioe, "viewPreLoadManager");
        this.f11782a = cla;
        this.b = ioe;
        this.c = aVar;
    }

    public static final void a(wne wne) {
        OverlayConstraintLayout overlayConstraintLayout = wne.d;
        if (overlayConstraintLayout != null) {
            int i = m1n.f7011a;
            Intrinsics.checkNotNullParameter(overlayConstraintLayout, "<this>");
            woa a2 = m1n.a(overlayConstraintLayout);
            if (a2 != null) {
                a2.b();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0037, code lost:
        if (r6 != 3) goto L_0x004b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0053  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(com.oplus.gallery.photo_page.ui.section.details.PanelStructure r6) {
        /*
            r5 = this;
            com.oplus.gallery.photo_page.ui.section.details.widget.OverlayConstraintLayout r0 = r5.d
            r1 = 0
            if (r0 == 0) goto L_0x000e
            int r2 = com.oplus.gallery.photo_page.R$id.sv_detail
            android.view.View r0 = r0.findViewById(r2)
            com.coui.appcompat.scrollview.COUIScrollView r0 = (com.coui.appcompat.scrollview.COUIScrollView) r0
            goto L_0x000f
        L_0x000e:
            r0 = r1
        L_0x000f:
            if (r0 == 0) goto L_0x0016
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            goto L_0x0017
        L_0x0016:
            r2 = r1
        L_0x0017:
            boolean r3 = r2 instanceof androidx.constraintlayout.widget.ConstraintLayout.LayoutParams
            if (r3 == 0) goto L_0x001e
            r1 = r2
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r1 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r1
        L_0x001e:
            if (r1 != 0) goto L_0x0026
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r1 = new androidx.constraintlayout.widget.ConstraintLayout$LayoutParams
            r2 = -2
            r1.<init>(r2, r2)
        L_0x0026:
            int[] r2 = com.oplus.aiunit.vision.wne.a.f11783a
            int r6 = r6.ordinal()
            r6 = r2[r6]
            r2 = 1
            r3 = -1
            r4 = 0
            if (r6 == r2) goto L_0x0043
            r2 = 2
            if (r6 == r2) goto L_0x003a
            r2 = 3
            if (r6 == r2) goto L_0x0043
            goto L_0x004b
        L_0x003a:
            r1.startToStart = r3
            r1.topToTop = r4
            r1.endToEnd = r4
            r1.bottomToBottom = r4
            goto L_0x004b
        L_0x0043:
            r1.startToStart = r4
            r1.topToTop = r3
            r1.endToEnd = r4
            r1.bottomToBottom = r4
        L_0x004b:
            if (r0 != 0) goto L_0x004e
            goto L_0x0051
        L_0x004e:
            r0.setLayoutParams(r1)
        L_0x0051:
            if (r0 == 0) goto L_0x0056
            r0.requestLayout()
        L_0x0056:
            r5.h = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wne.b(com.oplus.gallery.photo_page.ui.section.details.PanelStructure):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0037, code lost:
        if (r5 != 3) goto L_0x004d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(com.oplus.gallery.photo_page.ui.section.details.PanelStructure r5) {
        /*
            r4 = this;
            com.oplus.gallery.photo_page.ui.section.details.widget.OverlayConstraintLayout r4 = r4.d
            r0 = 0
            if (r4 == 0) goto L_0x000e
            int r1 = com.oplus.gallery.photo_page.R$id.vs_intelli_func
            android.view.View r4 = r4.findViewById(r1)
            com.oplus.gallery.photo_page.ui.section.intelliRecommend.FuncRecyclerView r4 = (com.oplus.gallery.photo_page.ui.section.intelliRecommend.FuncRecyclerView) r4
            goto L_0x000f
        L_0x000e:
            r4 = r0
        L_0x000f:
            if (r4 == 0) goto L_0x0016
            android.view.ViewGroup$LayoutParams r1 = r4.getLayoutParams()
            goto L_0x0017
        L_0x0016:
            r1 = r0
        L_0x0017:
            boolean r2 = r1 instanceof androidx.constraintlayout.widget.ConstraintLayout.LayoutParams
            if (r2 == 0) goto L_0x001e
            r0 = r1
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r0 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r0
        L_0x001e:
            if (r0 != 0) goto L_0x0026
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r0 = new androidx.constraintlayout.widget.ConstraintLayout$LayoutParams
            r1 = -2
            r0.<init>(r1, r1)
        L_0x0026:
            int[] r1 = com.oplus.aiunit.vision.wne.a.f11783a
            int r5 = r5.ordinal()
            r5 = r1[r5]
            r1 = 1
            r2 = 0
            r3 = -1
            if (r5 == r1) goto L_0x0043
            r1 = 2
            if (r5 == r1) goto L_0x003a
            r1 = 3
            if (r5 == r1) goto L_0x0043
            goto L_0x004d
        L_0x003a:
            r0.endToEnd = r3
            r0.startToStart = r2
            r0.bottomToTop = r3
            r0.bottomToBottom = r2
            goto L_0x004d
        L_0x0043:
            r0.endToEnd = r2
            r0.startToStart = r3
            r0.bottomToBottom = r3
            int r5 = com.oplus.gallery.photo_page.R$id.sv_detail
            r0.bottomToTop = r5
        L_0x004d:
            if (r4 != 0) goto L_0x0050
            goto L_0x0053
        L_0x0050:
            r4.setLayoutParams(r0)
        L_0x0053:
            if (r4 == 0) goto L_0x0058
            r4.requestLayout()
        L_0x0058:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wne.c(com.oplus.gallery.photo_page.ui.section.details.PanelStructure):void");
    }

    public final void d() {
        PhotoViewModel B0 = this.f11782a.B0();
        B0.S().C.removeObserver(new Object() { // from class: com.oplus.aiunit.vision.wne.b
            public final boolean equals(Object obj) {
                if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                    return false;
                }
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function<?> getFunctionDelegate() {
                return new FunctionReferenceImpl(1, wne.this, wne.class, "tryRecoverTraversalLimiter", "tryRecoverTraversalLimiter(Ljava/lang/Object;)V", 0);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }

            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                wne.a(wne.this);
            }
        });
        B0.S().v.removeObserver(new Object() { // from class: com.oplus.aiunit.vision.wne.c
            public final boolean equals(Object obj) {
                if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                    return false;
                }
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function<?> getFunctionDelegate() {
                return new FunctionReferenceImpl(1, wne.this, wne.class, "tryRecoverTraversalLimiter", "tryRecoverTraversalLimiter(Ljava/lang/Object;)V", 0);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }

            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                wne.a(wne.this);
            }
        });
        B0.I().t.removeObserver(new Object() { // from class: com.oplus.aiunit.vision.wne.d
            public final boolean equals(Object obj) {
                if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                    return false;
                }
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function<?> getFunctionDelegate() {
                return new FunctionReferenceImpl(1, wne.this, wne.class, "tryRecoverTraversalLimiter", "tryRecoverTraversalLimiter(Ljava/lang/Object;)V", 0);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }

            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                wne.a(wne.this);
            }
        });
    }
}
