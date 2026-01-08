package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cy8;
import com.oplus.aiunit.vision.qr5;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.opengl.transform.Pose;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.photoeditor.widget.EditorBottomActionBar;
import com.oplus.gallery.photoeditor.widget.layout.ControlledRelativeLayout;
import com.oplusos.vfxsdk.doodleengine.Paint;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.BallPenView;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.EraserView;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.GeometryView;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.LassoView;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.MarkView;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.PenView;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.PencilView;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;

/* compiled from: EditorDoodleUIController.java */
/* loaded from: classes10.dex */
public final class ig6 extends pe6 implements qr5.b, f9a, cy8.a {
    public static final float[] c0 = new float[9];
    public Toolkit A;
    public PaintView B;
    public int H;
    public int O;
    public Handler P;
    public cy8 Q;
    public eae R;
    public hg6 S;
    public Bitmap C = null;
    public Bitmap D = null;
    public float E = 1.0f;
    public float F = 0.0f;
    public float G = 0.0f;
    public boolean T = false;
    public boolean U = false;
    public boolean V = false;
    public boolean W = false;
    public boolean X = false;
    public int Y = 0;
    public int Z = 0;
    public boolean a0 = false;
    public boolean b0 = false;

    /* compiled from: EditorDoodleUIController.java */
    /* loaded from: classes10.dex */
    public interface a {
    }

    static {
        ArrayList arrayList = new ArrayList();
        Paint.Type type = Paint.Type.BALLPEN;
        Paint.Stroke stroke = Paint.Stroke.TYPE3;
        arrayList.add(new Paint(type, stroke.ordinal(), 0.93f, 0.25f, 0.25f, 1.0f));
        arrayList.add(new Paint(Paint.Type.PEN, stroke.ordinal(), 0.0f, 0.0f, 0.0f, 1.0f));
        Toolkit.a aVar = Toolkit.Companion;
        Context context = zt4.f13129a;
        aVar.getClass();
        Toolkit.a.e(context, arrayList, type);
    }

    public ig6(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        this.b = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.toolbar_layout), Integer.valueOf(R$id.doodle_toolkit)});
    }

    public final void A0() {
        Pose pose;
        if (this.D.getColorSpace() == ColorSpace.get(ColorSpace.Named.DISPLAY_P3)) {
            this.B.onCreate(this.Y, this.Z, true);
            kg8.e("EditorDoodleUIController", "[initPaintView] this image support p3 color space", null);
        } else {
            this.B.onCreate(this.Y, this.Z, false);
            kg8.e("EditorDoodleUIController", "[initPaintView] this image support rgba color space", null);
        }
        this.B.enableVibration();
        cy8 cy8 = this.Q;
        synchronized (cy8) {
            pose = cy8.j;
        }
        Matrix affine = pose.affine();
        float[] fArr = c0;
        affine.getValues(fArr);
        this.E = fArr[0];
        this.F = fArr[2];
        this.G = fArr[5];
        this.B.initCanvas(fArr);
        this.b0 = true;
        this.B.onStart();
        this.B.setUnlimitedScale(true);
        this.B.addListener(this.S);
        this.B.setZoomListener(this.S);
        x(this.B, true, false);
    }

    public final boolean B0() {
        if (this.D != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void D(boolean z) {
        z0("dealOnPostLayout", null);
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        if (B0()) {
            this.B.removeListener(this.S);
            this.B.removeZoomListener();
            i0(this.B, false);
            this.B.onDestroy();
            this.D.recycle();
            this.D = null;
        }
        Bitmap bitmap = this.C;
        if (bitmap != null) {
            bitmap.recycle();
            this.C = null;
        }
        this.P.removeCallbacksAndMessages(null);
        PhotoEditorView photoEditorView = this.p.c;
        photoEditorView.Y = false;
        photoEditorView.t();
        this.f.findViewById(R$id.right_masking).setVisibility(8);
        ControlledRelativeLayout controlledRelativeLayout = this.g;
        controlledRelativeLayout.setPadding(controlledRelativeLayout.getPaddingLeft(), this.H, this.g.getPaddingRight(), this.O);
        this.g.setOnTouchListener(null);
        if (this.f8460a) {
            j0(this.k);
            j0(this.j);
            return;
        }
        super.G();
    }

    @Override // com.oplus.aiunit.vision.f9a
    public final void K() {
        View findViewById = this.f.findViewById(R$id.right_masking);
        findViewById.setVisibility(0);
        findViewById.bringToFront();
        this.H = this.g.getPaddingTop();
        this.O = this.g.getPaddingBottom();
        this.g.post(new h31(this, 8));
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        return R$string.picture3d_editor_text_doodle_label;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int T() {
        return R$dimen.picture3d_editor_doodle_toolbar_width_landscape;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int U(@NonNull AppUiResponder.b bVar) {
        if (kw6.t(bVar)) {
            return R$layout.picture3d_editor_doodle_toolbar_landscape;
        }
        return R$layout.picture3d_editor_doodle_toolbar;
    }

    @Override // com.oplus.aiunit.vision.qr5.b
    public final Bitmap a(Bitmap bitmap) {
        Bitmap bitmap2;
        if (bitmap == null || bitmap.isRecycled()) {
            return bitmap;
        }
        if (!bitmap.isMutable()) {
            bitmap2 = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        } else {
            bitmap2 = bitmap;
        }
        if (this.C == null) {
            kg8.n("EditorDoodleUIController", "generateBitmap is null.please check. ");
            return bitmap;
        }
        Canvas canvas = new Canvas(bitmap2);
        canvas.save();
        canvas.drawBitmap(this.C, 0.0f, 0.0f, (android.graphics.Paint) null);
        canvas.restore();
        if (bitmap2 != bitmap) {
            bitmap.recycle();
        }
        return bitmap2;
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.aiunit.vision.h9a
    public final void b0(@NonNull BaseActivity baseActivity, int i, @NonNull pd6 pd6) {
        super.b0(baseActivity, i, pd6);
        if (!this.V) {
            this.V = true;
            return;
        }
        if (!pd6.b) {
            this.A.popupWindowDismiss();
            this.A.setToolkitOrientation(kw6.i(pd6.f8441a));
            this.W = true;
        }
        if (this.a0) {
            this.P.post(new g31(this, 7));
        }
    }

    @Override // com.oplus.aiunit.vision.cy8.a
    public final void c(int i) {
        this.X = true;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void d0() {
        if (this.U && this.X && !this.W) {
            z0("updatePaintViewWhenScaleBack", null);
        }
        if (this.W) {
            z0("updatePaintViewWhenConfigChanged", new pf5(this));
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
        Bitmap bitmap;
        Context context = this.c;
        this.P = new Handler(context.getMainLooper());
        zd6 zd6 = this.p;
        cy8 cy8 = zd6.b.O;
        this.Q = cy8;
        cy8.d(this);
        this.S = new hg6(this);
        yyl yyl = zd6.c.q;
        boolean z = true;
        if (yyl != null) {
            this.Y = yyl.f();
            this.Z = yyl.d();
            ljk ljk = zd6.g;
            if (ljk == null) {
                bitmap = null;
            } else {
                bitmap = ljk.w(true);
            }
            this.D = bitmap;
        }
        this.B = new PaintView(context);
        Toolkit toolkit = (Toolkit) this.g.findViewById(R$id.doodle_toolkit);
        this.A = toolkit;
        toolkit.setPaintView(this.B);
        Context context2 = this.A.getContext();
        this.A.addPenView(new BallPenView(context2, null), false);
        this.A.addPenView(new PencilView(context2, null), false);
        this.A.addPenView(new MarkView(context2, null), false);
        this.A.addPenView(new PenView(context2, null), false);
        this.A.addPenView(new EraserView(context2, null), false);
        this.A.addPenView(new LassoView(context2, null), false);
        this.A.addPenView(new GeometryView(context2, null), true);
        if (this.D != null) {
            A0();
        }
        r86 r86 = ((dg6) zd6).b;
        if (r86 == null) {
            kg8.o("EditorDoodleUIController", "updateBottomActionBar #:photoPage is null. ", null);
            return;
        }
        String a2 = r86.Q.a();
        if (!TextUtils.isEmpty(a2)) {
            this.k.h(a2);
            EditorBottomActionBar editorBottomActionBar = this.k;
            js6 js6 = r86.Q;
            if (!js6.e || !js6.c) {
                z = false;
            }
            editorBottomActionBar.setSaveTextEnable(z);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void f0(boolean z) {
        if (!this.f8460a) {
            super.f0(z);
        }
        if (B0()) {
            this.B.onPause();
            this.a0 = false;
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void h0() {
        this.B.redo();
    }

    @Override // com.oplus.aiunit.vision.cy8.a
    public final void m(int i) {
        this.X = false;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void m0(boolean z) {
        super.m0(z);
        if (B0()) {
            this.B.onResume();
            this.a0 = false;
        }
    }

    @Override // com.oplus.aiunit.vision.qr5.b
    public final boolean q() {
        return this.B.getUndoStatus();
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void t0() {
        if (B0()) {
            this.B.onStart();
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void v0() {
        if (B0()) {
            this.B.onStop();
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void w0() {
        this.B.undo();
    }

    public final void z0(String str, pf5 pf5) {
        ViewGroup viewGroup = this.f;
        if (viewGroup != null) {
            viewGroup.postDelayed(new geo(1, this, str, pf5), 20);
        }
    }

    @Override // com.oplus.aiunit.vision.cy8.a
    public final void onAnimationStart(int i) {
    }
}
