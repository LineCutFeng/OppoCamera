package com.oplus.aiunit.vision;

import android.view.View;
import androidx.annotation.IntRange;
import androidx.annotation.UiThread;
import androidx.core.util.Pools;
import com.oplus.gallery.photo_page.R$layout;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.details.PanelStructure;
import com.oplus.gallery.photo_page.ui.section.details.widget.OverlayConstraintLayout;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OverlayViewPreLoadManager.kt */
/* loaded from: classes9.dex */
public final class ioe {

    /* renamed from: a  reason: collision with root package name */
    public final cla<PhotoFragment, PhotoViewModel> f5576a;
    public final int b;
    public boolean e;
    public boolean h;
    public PanelStructure i;
    public final Lazy c = LazyKt.lazy(new b(this));
    public final int d = R$layout.photo_overlay_details;
    public final Lazy f = LazyKt.lazy(new g(this));
    public final int g = R$layout.photo_overlay_details_tablet;

    /* compiled from: OverlayViewPreLoadManager.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5577a;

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
            f5577a = iArr;
        }
    }

    /* compiled from: OverlayViewPreLoadManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Pools.SynchronizedPool<OverlayConstraintLayout>> {
        final /* synthetic */ ioe this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ioe ioe) {
            super(0);
            this.this$0 = ioe;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Pools.SynchronizedPool<OverlayConstraintLayout> invoke() {
            return new Pools.SynchronizedPool<>(this.this$0.b);
        }
    }

    /* compiled from: OverlayViewPreLoadManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<OverlayConstraintLayout> {
        final /* synthetic */ ioe this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ioe ioe) {
            super(0);
            this.this$0 = ioe;
        }

        @Override // kotlin.jvm.functions.Function0
        public final OverlayConstraintLayout invoke() {
            ioe ioe = this.this$0;
            return ioe.a(ioe, ioe.d);
        }
    }

    /* compiled from: OverlayViewPreLoadManager.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<OverlayConstraintLayout> {
        final /* synthetic */ ioe this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(ioe ioe) {
            super(0);
            this.this$0 = ioe;
        }

        @Override // kotlin.jvm.functions.Function0
        public final OverlayConstraintLayout invoke() {
            ioe ioe = this.this$0;
            return ioe.a(ioe, ioe.g);
        }
    }

    /* compiled from: OverlayViewPreLoadManager.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[preload] canLoadDetailsPanel is false. return";
        }
    }

    /* compiled from: OverlayViewPreLoadManager.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ ioe this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(ioe ioe) {
            super(0);
            this.this$0 = ioe;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[preload] preLoadMaxSize = " + this.this$0.b;
        }
    }

    /* compiled from: OverlayViewPreLoadManager.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Pools.SynchronizedPool<OverlayConstraintLayout>> {
        final /* synthetic */ ioe this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(ioe ioe) {
            super(0);
            this.this$0 = ioe;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Pools.SynchronizedPool<OverlayConstraintLayout> invoke() {
            return new Pools.SynchronizedPool<>(this.this$0.b);
        }
    }

    public ioe(cla<PhotoFragment, PhotoViewModel> cla, int i) {
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
        this.f5576a = cla;
        this.b = i;
    }

    public static final OverlayConstraintLayout a(ioe ioe, int i) {
        View inflate = View.inflate(ioe.f5576a.P(), i, null);
        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type com.oplus.gallery.photo_page.ui.section.details.widget.OverlayConstraintLayout");
        return (OverlayConstraintLayout) inflate;
    }

    @UiThread
    public final OverlayConstraintLayout b(@IntRange(from = 1, to = 2) long j) {
        OverlayConstraintLayout overlayConstraintLayout;
        if (j == 1) {
            overlayConstraintLayout = (OverlayConstraintLayout) ((Pools.Pool) this.c.getValue()).acquire();
            if (overlayConstraintLayout == null) {
                overlayConstraintLayout = (OverlayConstraintLayout) qi8.b(lp6.a("OverlayViewPreLoadManager.obtain(", j, ").inflate"), new c(this));
            }
            Intrinsics.checkNotNull(overlayConstraintLayout);
        } else if (j == 2) {
            overlayConstraintLayout = (OverlayConstraintLayout) ((Pools.Pool) this.f.getValue()).acquire();
            if (overlayConstraintLayout == null) {
                overlayConstraintLayout = (OverlayConstraintLayout) qi8.b(lp6.a("OverlayViewPreLoadManager.obtain(", j, ").inflate"), new d(this));
            }
            Intrinsics.checkNotNull(overlayConstraintLayout);
        } else {
            throw new IllegalArgumentException(aw.a("unsupported type = ", j));
        }
        return overlayConstraintLayout;
    }

    public final void c() {
        cla<PhotoFragment, PhotoViewModel> cla = this.f5576a;
        if (!cla.B0().I().i()) {
            kg8.c("OverlayViewPreLoadManager", 3, e.INSTANCE);
            return;
        }
        kg8.c("OverlayViewPreLoadManager", 3, new f(this));
        PanelStructure b2 = zf5.b(cla.w1().k());
        PanelStructure panelStructure = this.i;
        if (panelStructure == b2) {
            kg8.c("OverlayViewPreLoadManager", 3, new joe(panelStructure, b2));
            return;
        }
        this.i = b2;
        int i = a.f5577a[b2.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                return;
            }
            if (this.e) {
                kg8.c("OverlayViewPreLoadManager", 3, moe.INSTANCE);
                return;
            }
            this.e = true;
            qi8.b("OverlayViewPreLoadManager.preload.rootView(normal)", new noe(this));
        } else if (this.h) {
            kg8.c("OverlayViewPreLoadManager", 3, koe.INSTANCE);
        } else {
            this.h = true;
            qi8.b("OverlayViewPreLoadManager.preload.rootView(" + PanelStructure.VERTICAL_SLIDE_UP_DOUBLE + ')', new loe(this));
        }
    }
}
