package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.oplus.aiunit.vision.ng5;
import com.oplus.aiunit.vision.r86;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.photoeditor.editingvvm.beauty.data.InputFuncType;
import com.oplus.gallery.photoeditor.editingvvm.detect.FaceState;
import com.oplus.gallery.photoeditor.gl.widget.a;
import com.oplus.gallery.photoeditor.screennail.PreviewScreenNail;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: EditorAiIDPhotoState.kt */
@SourceDebugExtension({"SMAP\nEditorAiIDPhotoState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorAiIDPhotoState.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/EditorAiIDPhotoState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,322:1\n1#2:323\n*E\n"})
/* loaded from: classes10.dex */
public final class rc6 extends ym6 {
    public boolean A;
    public boolean B;
    public final jc6 C = new jc6(this);
    public c50 u;
    public g50 v;
    public p40 w;
    public yz1 x;
    public dn6 y;
    public x40 z;

    public rc6(q8h q8h, RelativeLayout relativeLayout, PhotoEditorView photoEditorView) {
        super("AiIdPhoto", q8h, relativeLayout, photoEditorView);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void L(boolean z, boolean z2, boolean z3, bs6 bs6) {
        m50 m50;
        vy4 vy4;
        StringBuilder sb = new StringBuilder("[pause]:hasAnimal = true mHasModified->");
        sb.append(this.B);
        sb.append(",mIsExiting->");
        Rect rect = null;
        k3c.a(sb, this.A, "EditorAiIDPhotoState", null);
        q8h q8h = this.d;
        if (z3) {
            a e1 = q8h.e1();
            if (e1 != null) {
                e1.g();
            }
            try {
                uc6 Y = Y();
                if (Y != null) {
                    Y.F0();
                }
                ljk ljk = this.g;
                if (ljk != null) {
                    ljk.I();
                }
                a e12 = q8h.e1();
                if (e12 != null) {
                    e12.e();
                }
            } finally {
            }
        } else if (!this.B || !this.A) {
            K(false);
            ((hs6) bs6.f2494a).e((zd6) bs6.b);
        } else {
            a e13 = q8h.e1();
            if (e13 != null) {
                e13.g();
            }
            try {
                ljk ljk2 = this.g;
                if (ljk2 instanceof m50) {
                    m50 = (m50) ljk2;
                } else {
                    m50 = null;
                }
                if (m50 != null) {
                    vy4 = m50.l0();
                } else {
                    vy4 = null;
                }
                PhotoEditorView photoEditorView = this.c;
                if (photoEditorView != null) {
                    r86 r86 = this.b;
                    if (r86 != null) {
                        rect = r86.z();
                    }
                    photoEditorView.O(rect);
                }
                X().a(new lc6(bs6, this), vy4);
                uc6 Y2 = Y();
                if (Y2 != null) {
                    Y2.F0();
                }
                ljk ljk3 = this.g;
                if (ljk3 != null) {
                    ljk3.I();
                }
                a e14 = q8h.e1();
                if (e14 != null) {
                    e14.e();
                }
            } finally {
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ym6
    public final zm6 T() {
        PreviewScreenNail previewScreenNail;
        PhotoEditorView photoEditorView = this.c;
        if (!(photoEditorView == null || (previewScreenNail = photoEditorView.p) == null)) {
            photoEditorView.B = previewScreenNail.getVisibleRect();
        }
        return new uc6(this.d, this.f, this);
    }

    @Override // com.oplus.aiunit.vision.ym6
    public final void U() {
        this.A = true;
        ljk ljk = this.g;
        boolean z = false;
        if (ljk != null && ljk.z()) {
            z = true;
        }
        this.B = z;
        uc6 Y = Y();
        if (Y != null) {
            boolean z2 = this.B;
            al2.b(ddo.a("[onExit]hasModified->", z2, ",mIsExiting->"), Y.D, "EditorAiIdPhotoUIController", 3);
            Y.D = true;
            Y.E = z2;
        }
        ljk ljk2 = this.g;
        if (ljk2 != null) {
            ljk2.D();
        }
        this.b.F.h(this);
    }

    @Override // com.oplus.aiunit.vision.ym6
    public final void V(int i) {
        FaceState faceState;
        if (e8k.g()) {
            kg8.c("EditorAiIDPhotoState", 3, mc6.INSTANCE);
            return;
        }
        c50 c50 = null;
        if (this.u == null) {
            kg8.K("EditorAiIDPhotoState", "switchState, aiIdPhotoManager is not initialized", null);
            return;
        }
        int i2 = R$id.picture3d_editor_id_aiidphoto_tab_size;
        jc6 jc6 = this.C;
        PhotoEditorView photoEditorView = this.c;
        ViewGroup viewGroup = this.f;
        q8h q8h = this.d;
        if (i == i2) {
            fc6 fc6 = new fc6(q8h, viewGroup, photoEditorView);
            c50 c502 = this.u;
            if (c502 != null) {
                c50 = c502;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("aiIDPhotoManager");
            }
            Intrinsics.checkNotNullParameter(c50, "<set-?>");
            fc6.p = c50;
            g50 X = X();
            Intrinsics.checkNotNullParameter(X, "<set-?>");
            fc6.q = X;
            fc6.r = this.w;
            fc6.s = jc6;
            l(fc6);
        } else if (i == R$id.picture3d_editor_id_aiidphoto_tab_beauty) {
            if (bq4.e("feature_is_support_ipu_beauty", false, 4)) {
                p40 p40 = this.w;
                if (p40 != null) {
                    if (p40.j) {
                        faceState = FaceState.FACE;
                    } else {
                        faceState = FaceState.NO_FACE;
                    }
                    new k02(new ng5.a(faceState, null), InputFuncType.AI_PHOTO, q40.INSTANCE).a(q8h.v0(), new nc6(this), new oc6(this));
                }
            } else {
                yz1 yz1 = this.x;
                if (yz1 != null) {
                    yz1.a(q8h.v0(), new pc6(this), new qc6(this));
                }
            }
        } else if (i == R$id.picture3d_editor_id_aiidphoto_tab_bg) {
            wb6 wb6 = new wb6(q8h, viewGroup, photoEditorView);
            c50 c503 = this.u;
            if (c503 != null) {
                c50 = c503;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("aiIDPhotoManager");
            }
            Intrinsics.checkNotNullParameter(c50, "<set-?>");
            wb6.p = c50;
            g50 X2 = X();
            Intrinsics.checkNotNullParameter(X2, "<set-?>");
            wb6.q = X2;
            wb6.r = this.w;
            wb6.s = jc6;
            l(wb6);
        } else {
            sum.a("can not response this! view id = ", i, "EditorAiIDPhotoState", null);
        }
        pe6 pe6 = this.h;
        if (pe6 instanceof uc6) {
            Intrinsics.checkNotNull(pe6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.aiidphoto.EditorAiIDPhotoUIController");
            ((uc6) pe6).C0();
        }
    }

    public final void W() {
        kg8.b("EditorAiIDPhotoState", 3, "changeToBeautyState");
        zb6 zb6 = new zb6(this.d, this.f, this.c);
        c50 c50 = this.u;
        if (c50 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aiIDPhotoManager");
            c50 = null;
        }
        Intrinsics.checkNotNullParameter(c50, "<set-?>");
        zb6.p = c50;
        g50 X = X();
        Intrinsics.checkNotNullParameter(X, "<set-?>");
        zb6.q = X;
        zb6.r = this.w;
        zb6.s = this.C;
        l(zb6);
    }

    public final g50 X() {
        g50 g50 = this.v;
        if (g50 != null) {
            return g50;
        }
        Intrinsics.throwUninitializedPropertyAccessException("aiIDPhotoPreviewManager");
        return null;
    }

    public final uc6 Y() {
        pe6 pe6 = this.h;
        if (pe6 instanceof uc6) {
            return (uc6) pe6;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.ym6, com.oplus.aiunit.vision.w9e
    public final void d(int i, View view) {
        super.d(i, view);
        this.c.U(false);
    }

    @Override // com.oplus.aiunit.vision.ym6, com.oplus.aiunit.vision.zd6
    public final void n(View view) {
        m50 m50;
        boolean z;
        pe6 pe6 = this.h;
        if (pe6 instanceof uc6) {
            Intrinsics.checkNotNull(pe6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.aiidphoto.EditorAiIDPhotoUIController");
            ((uc6) pe6).C0();
        }
        super.n(view);
        ljk ljk = this.g;
        if (ljk instanceof m50) {
            m50 = (m50) ljk;
        } else {
            m50 = null;
        }
        if (m50 != null) {
            if (m50.t == 4) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                kge<Integer> kge = c9h.f2690a;
                String valueOf = String.valueOf(System.currentTimeMillis() - m50.D);
                boolean o0 = m50.o0();
                Intrinsics.checkNotNullParameter(valueOf, "loadingTotalTime");
                Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new v8h(o0, valueOf, null), 3, null);
            } else if (m50.y) {
                c9h.f(TrackHelper.KEY_CANCEL, false, null, null, 14);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ym6, com.oplus.aiunit.vision.zd6
    public final void o() {
        pe6 pe6 = this.h;
        if (pe6 instanceof uc6) {
            Intrinsics.checkNotNull(pe6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.aiidphoto.EditorAiIDPhotoUIController");
            ((uc6) pe6).C0();
        }
        super.o();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        return new m50();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void s(int i, int i2, int i3, int i4, boolean z) {
        boolean z2;
        RectF rectF;
        PhotoEditorView photoEditorView = this.c;
        if (photoEditorView != null && z) {
            photoEditorView.u(0, 0, i3 - i, i4 - i2);
            boolean z3 = this.b.E.p;
            uc6 Y = Y();
            if (Y != null) {
                z2 = Y.c0.get();
            } else {
                z2 = true;
            }
            if (!z3 || !z2) {
                r86.b bVar = this.b.E;
                bVar.getClass();
                rectF = new RectF(bVar.o);
            } else {
                PreviewScreenNail previewScreenNail = photoEditorView.p;
                if (previewScreenNail != null) {
                    photoEditorView.B = previewScreenNail.getVisibleRect();
                }
                rectF = photoEditorView.B;
            }
            kg8.i("EditorAiIDPhotoState", new kc6(rectF, z3, z2), 2);
            photoEditorView.W(rectF, z3, 2);
        }
    }

    @Override // com.oplus.aiunit.vision.ym6, com.oplus.aiunit.vision.zd6
    public final void t() {
        super.t();
        g50 X = X();
        x40 x40 = null;
        X.f4420a = null;
        v40 v40 = X.b;
        if (v40 != null) {
            v40.a(v40.c);
            v40.a(v40.g);
            v40.a(v40.d);
            v40.w = null;
            PhotoEditorView photoEditorView = v40.f11092a;
            photoEditorView.Z(false);
            photoEditorView.X = false;
            yyl yyl = v40.v;
            if (yyl != null) {
                yyl.i();
            }
        }
        X.b = null;
        X.c = null;
        x40 x402 = this.z;
        if (x402 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aiIDPhotoFloatWindowManager");
        } else {
            x40 = x402;
        }
        x40.b.P(x40.f);
        gao a2 = x40.a();
        if (a2 != null) {
            a2.f(x40.g);
        }
        yz1 yz1 = this.x;
        if (yz1 != null) {
            yz1.destroy();
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void v(boolean z) {
        ljk ljk = this.g;
        if (ljk != null) {
            ljk.r(z);
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void w(q8h q8h, PhotoEditorView photoEditorView, r86 r86) {
        BaseActivity r0;
        g50 g50 = new g50();
        Intrinsics.checkNotNullParameter(g50, "<set-?>");
        this.v = g50;
        Context context = this.e;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        PhotoEditorView photoEditorView2 = this.c;
        Intrinsics.checkNotNullExpressionValue(photoEditorView2, "mPhotoEditorView");
        this.z = new x40(context, photoEditorView2, X());
        if (!(q8h == null || (r0 = q8h.r0()) == null)) {
            this.y = new dn6(r0);
        }
        super.w(q8h, photoEditorView, r86);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean x() {
        boolean z;
        kg8.e("EditorAiIDPhotoState", "[exit]mIsLoadingFinish->" + this.B + ",isSwitchWindow->false", null);
        if (!this.B) {
            return false;
        }
        r86 r86 = this.b;
        if (r86 == null || !r86.v()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return true;
    }
}
