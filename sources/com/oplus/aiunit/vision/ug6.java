package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.oplus.aiunit.vision.vrf;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorEliminateState.kt */
@SourceDebugExtension({"SMAP\nEditorEliminateState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorEliminateState.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/EditorEliminateState\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,298:1\n29#2:299\n29#2:301\n81#3:300\n81#3:302\n*S KotlinDebug\n*F\n+ 1 EditorEliminateState.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/EditorEliminateState\n*L\n77#1:299\n83#1:301\n77#1:300\n83#1:302\n*E\n"})
/* loaded from: classes10.dex */
public final class ug6 extends zd6 {
    public final boolean p = bq4.e("feature_is_support_ai_eliminate", false, 4);
    public final Lazy q;

    /* compiled from: EditorEliminateState.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ ug6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ug6 ug6) {
            super(0);
            this.this$0 = ug6;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            ug6.super.n(null);
        }
    }

    /* compiled from: EditorEliminateState.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<a27> {
        final /* synthetic */ ViewGroup $rootView;
        final /* synthetic */ ug6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ug6 ug6, ViewGroup viewGroup) {
            super(0);
            this.this$0 = ug6;
            this.$rootView = viewGroup;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a27 invoke() {
            ug6 ug6 = this.this$0;
            if (!ug6.p) {
                return null;
            }
            Context context = ug6.e;
            Intrinsics.checkNotNullExpressionValue(context, "access$getMContext$p$s-1098377604(...)");
            return new a27(context, this.$rootView);
        }
    }

    public ug6(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super("EliminatePen", q8h, viewGroup, photoEditorView);
        this.q = LazyKt.lazy(new b(this, viewGroup));
    }

    public static void T(ug6 ug6, View view) {
        Intrinsics.checkNotNullParameter(ug6, "this$0");
        super.n(view);
        vw4.f(0, false);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean B() {
        if (this.d.r0().W()) {
            super.B();
            return true;
        }
        kg8.e("EditorEliminateState", "[onBackPressed] gesture interception", null);
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final RectF D(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "defaultRect");
        if (!this.p) {
            return rectF;
        }
        RectF rectF2 = new RectF(rectF);
        float dimensionPixelSize = (float) this.d.v0().getResources().getDimensionPixelSize(R$dimen.picture3d_eliminate_photo_default_horizontal_margin);
        rectF2.left += dimensionPixelSize;
        rectF2.right -= dimensionPixelSize;
        vrf.b bVar = vrf.l;
        Context context = this.e;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        bVar.getClass();
        if (vrf.b.c(context)) {
            rectF2.bottom -= (float) context.getResources().getDimensionPixelOffset(R$dimen.picture3d_eliminate_preview_margin_bottom_landscape);
        } else {
            rectF2.bottom -= (float) context.getResources().getDimensionPixelSize(R$dimen.picture3d_eliminate_preview_margin_bottom);
            rectF2.top += (float) context.getResources().getDimensionPixelSize(R$dimen.picture3d_eliminate_preview_margin_top);
        }
        return rectF2;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void F(boolean z) {
        super.F(z);
        O(true);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void G() {
        super.G();
        O(false);
    }

    public final y27 V() {
        ljk ljk = this.g;
        if (ljk instanceof y27) {
            return (y27) ljk;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void n(View view) {
        ljk ljk = this.g;
        if (ljk != null) {
            Intrinsics.checkNotNull(ljk);
            if (ljk.z()) {
                Q(this.e, new DialogInterface.OnClickListener(view) { // from class: com.oplus.aiunit.vision.tg6
                    public final /* synthetic */ View b;

                    {
                        this.b = r2;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        ug6.T(ug6.this, this.b);
                    }
                });
                return;
            }
        }
        super.n(view);
        vw4.f(0, false);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void o() {
        super.o();
        vw4.f(0, true);
        pe6 pe6 = this.h;
        if (pe6 != null) {
            ljk ljk = this.g;
            Intrinsics.checkNotNull(ljk);
            if (ljk.z() && (pe6 instanceof zg6)) {
                c9h.e(Integer.parseInt(TrackHelper.VALUE_SOURCE_MESSENGER_0));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v5, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r0v10, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0070, code lost:
        if (r0.d0().f() == true) goto L_0x0074;
     */
    @Override // com.oplus.aiunit.vision.zd6
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void p() {
        /*
        // Method dump skipped, instructions count: 245
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ug6.p():void");
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        return new y27();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        return new zg6(this.d, this.f, this);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Throwable, kotlin.jvm.functions.Function0<kotlin.Unit>] */
    @Override // com.oplus.aiunit.vision.zd6
    public final void t() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        ViewTreeObserver viewTreeObserver;
        super.t();
        a27 a27 = (a27) this.q.getValue();
        if (a27 != null) {
            CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
            b27 b27 = a27.f;
            Context context = a27.f1761a;
            vid.i(context, b27);
            Context applicationContext = context.getApplicationContext();
            th = 0;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(bja.class);
            } else {
                autoCloseable = th;
            }
            bja bja = (bja) autoCloseable;
            if (bja != null) {
                try {
                    bja.R1(context, a27.g);
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            View view = a27.b;
            if (!(view == null || (viewTreeObserver = view.getViewTreeObserver()) == null)) {
                viewTreeObserver.removeOnWindowFocusChangeListener(a27.h);
            }
            a27.e = th;
        }
        zmi.a(this.d.r0(), 0.0f);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return true;
    }
}
