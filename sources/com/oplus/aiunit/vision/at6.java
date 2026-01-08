package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.aiunit.vision.vn6;
import com.oplus.aiunit.vision.wp4;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorSuperTextAdjustState.kt */
/* loaded from: classes10.dex */
public final class at6 extends zd6 {
    public dt6 p;
    public mhl q;
    public boolean r = true;
    public final c s = new c(this);

    /* compiled from: EditorSuperTextAdjustState.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<yvl, Object> {
        final /* synthetic */ at6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(at6 at6) {
            super(1);
            this.this$0 = at6;
        }

        public final Object invoke(yvl yvl) {
            mhl mhl = this.this$0.q;
            if (mhl == null) {
                return null;
            }
            if (mhl.w && !mhl.j && !mhl.x) {
                mhl.v = yvl;
                mhl.b0(new fg8(1, mhl, yvl));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public at6(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super("SuperTextAdjust", q8h, viewGroup, photoEditorView);
        Intrinsics.checkNotNullParameter(q8h, "pictureContext");
        Intrinsics.checkNotNullParameter(photoEditorView, "photoEditorView");
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final RectF D(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "defaultRect");
        float f = (float) wp4.d.f;
        rectF.left += f;
        rectF.right -= f;
        return rectF;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void M() {
        int i;
        super.M();
        mhl mhl = this.q;
        if (mhl != null) {
            pil pil = mhl.s;
            if (pil != null) {
                i = pil.d.e;
            } else {
                i = 0;
            }
            yvl a2 = xvl.a(i);
            if (mhl.w && !mhl.j && !mhl.x) {
                mhl.v = a2;
                mhl.b0(new fg8(1, mhl, a2));
            }
        }
        c9h.j(MapsKt.mapOf(TuplesKt.to("oper_type", "0")));
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void N(boolean z) {
        super.N(z);
        this.c.g0 = false;
        S(this.r);
        this.r = false;
    }

    public final void T() {
        boolean z;
        ljk ljk = this.g;
        Intrinsics.checkNotNull(ljk, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.supertext.adjust.SuperTextAdjustSheet");
        Bitmap bitmap = ((mhl) ljk).t;
        if (bitmap == null || !bitmap.isRecycled()) {
            z = false;
        } else {
            z = true;
        }
        wed wed = null;
        if (z) {
            kg8.K("EditorSuperTextAdjustState", "animateExit: srcBmp is null or has been recycled.", null);
            return;
        }
        PhotoEditorView photoEditorView = this.c;
        photoEditorView.g0 = true;
        photoEditorView.X();
        if (bitmap != null) {
            wed = new wed(bitmap);
        }
        photoEditorView.b0(wed, false);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void k() {
        c9h.j(MapsKt.mapOf(TuplesKt.to("oper_type", "2")));
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void n(View view) {
        T();
        super.n(view);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void o() {
        if (this.q == null) {
            kg8.K("EditorSuperTextAdjustState", "clickDone: sheet is null", null);
            return;
        }
        P(false);
        O(false);
        dt6 dt6 = this.p;
        if (dt6 != null) {
            dt6.A0();
        }
        this.c.g0 = true;
        mhl mhl = this.q;
        if (mhl != null) {
            mhl.b0(new w9(2, mhl, this));
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void p() {
        super.p();
        this.c.M(this.s);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        mhl mhl = this.q;
        if (mhl != null) {
            return mhl;
        }
        return new mhl();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        q8h q8h = this.d;
        Intrinsics.checkNotNullExpressionValue(q8h, "mPictureContext");
        dt6 dt6 = new dt6(q8h, this.f, this);
        b bVar = new b(this);
        Intrinsics.checkNotNullParameter(bVar, "listener");
        dt6.S = bVar;
        this.p = dt6;
        return dt6;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void t() {
        super.t();
        this.c.P(this.s);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void w(q8h q8h, PhotoEditorView photoEditorView, r86 r86) {
        sua sua;
        pil pil;
        cjl cjl;
        pil pil2;
        Bitmap bitmap;
        vn6 vn6;
        vn6.g gVar;
        mhl mhl = new mhl();
        pil pil3 = null;
        if (r86 == null || (vn6 = r86.G) == null || (gVar = vn6.b) == null) {
            sua = null;
        } else {
            sua = gVar.f11340a;
        }
        if (sua instanceof pil) {
            pil = (pil) sua;
        } else {
            pil = null;
        }
        if (pil != null) {
            cjl = pil.c();
        } else {
            cjl = null;
        }
        if (cjl != null) {
            pil2 = new pil(cjl);
        } else {
            pil2 = null;
        }
        mhl.s = pil2;
        if (pil2 != null) {
            bitmap = pil2.d.d;
        } else {
            bitmap = null;
        }
        mhl.t = bitmap;
        this.q = mhl;
        super.w(q8h, photoEditorView, r86);
        dt6 dt6 = this.p;
        if (dt6 != null) {
            mhl mhl2 = this.q;
            if (mhl2 != null) {
                pil3 = mhl2.s;
            }
            dt6.B = pil3;
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return false;
    }

    /* compiled from: EditorSuperTextAdjustState.kt */
    /* loaded from: classes10.dex */
    public static final class c implements PhotoEditorView.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ at6 f2070a;

        public c(at6 at6) {
            this.f2070a = at6;
        }

        @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.b
        public final void onAnimationEnd(int i) {
            at6 at6 = this.f2070a;
            at6.getClass();
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new bt6(at6, null), 2, null);
            at6.c.P(at6.s);
        }

        @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.b
        public final void n() {
        }

        @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.b
        public final void onAnimationStart(int i) {
        }
    }

    /* compiled from: EditorSuperTextAdjustState.kt */
    /* loaded from: classes10.dex */
    public static final class a implements zd6.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ at6 f2069a;

        public a(at6 at6) {
            this.f2069a = at6;
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void a(int i) {
            if (i != 0) {
                at6 at6 = this.f2069a;
                at6.f.post(new d73(at6, 5));
            }
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void b(Uri uri, fue fue, fue fue2, Bitmap bitmap) {
            at6 at6 = this.f2069a;
            dt6 dt6 = at6.p;
            if (dt6 != null) {
                dt6.V();
            }
            at6.f.post(new zs6(at6, uri, fue, fue2, bitmap));
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void onPrepared() {
            kg8.e("EditorSuperTextAdjustState", "onPrepared: ", null);
            at6 at6 = this.f2069a;
            at6.f.post(new f53(at6, 6));
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void c(boolean z) {
        }
    }
}
