package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.oplus.aiunit.vision.vrf;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.photoeditor.base.processor.entry.ColorSizeEntry$ColorEntry;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.WatermarkMenuAdapter;
import com.oplus.gallery.pictureeditorpage.app.border.caption.CaptionTextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorBorderState.kt */
@SourceDebugExtension({"SMAP\nEditorBorderState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorBorderState.kt\ncom/oplus/gallery/pictureeditorpage/app/border/EditorBorderState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,144:1\n1#2:145\n*E\n"})
/* loaded from: classes10.dex */
public final class bf6 extends zd6 {
    public i92 p;
    public cf6 q;
    public j92 r;
    public a s;

    /* compiled from: EditorBorderState.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void f(Bitmap bitmap);

        void h();
    }

    public bf6(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super("Border", q8h, viewGroup, photoEditorView);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final RectF D(RectF rectF) {
        CaptionTextView captionTextView;
        vrf.b bVar = vrf.l;
        Context context = this.e;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        bVar.getClass();
        if (vrf.b.c(context)) {
            rectF.bottom -= (float) context.getResources().getDimensionPixelOffset(R$dimen.picture3d_editor_border_bottom_offset_landscape);
        }
        cf6 cf6 = this.q;
        if (!(cf6 == null || (captionTextView = cf6.D) == null)) {
            kg8.e("CaptionTextView", "[refreshSize] needRefreshSize = true", null);
            captionTextView.i = null;
            captionTextView.postDelayed(new d41(captionTextView, 10), 300);
        }
        Intrinsics.checkNotNullExpressionValue(rectF, "onDisplayRectUpdated(...)");
        return rectF;
    }

    /* JADX INFO: finally extract failed */
    public final void T() {
        cf6 cf6;
        CaptionTextView captionTextView;
        j92 j92;
        Bitmap bitmap = null;
        if (this.r == null) {
            i92 i92 = this.p;
            if (i92 != null) {
                Context context = this.e;
                Intrinsics.checkNotNullExpressionValue(context, "mContext");
                j92 = new j92(context, i92);
            } else {
                j92 = null;
            }
            this.r = j92;
        }
        j92 j922 = this.r;
        if (j922 != null) {
            i92 i922 = j922.f5808a;
            float f = (float) i922.g;
            float f2 = (float) i922.f;
            float f3 = i922.d;
            Bitmap j = w52.j((int) f, (int) ((((float) 2) * f3) + f2), Bitmap.Config.ARGB_8888);
            Bitmap bitmap2 = i922.b;
            ColorSpace colorSpace = bitmap2.getColorSpace();
            if (colorSpace != null) {
                w52.I(j, colorSpace, "create new bitmap");
            }
            Canvas canvas = new Canvas(j);
            int save = canvas.save();
            try {
                float f4 = f2 + f3;
                RectF rectF = new RectF(0.0f, f3, f, f4);
                RectF rectF2 = new RectF(0.0f, 0.0f, f, f3);
                RectF rectF3 = new RectF(0.0f, f4, f, (float) j.getHeight());
                canvas.drawBitmap(bitmap2, (Rect) null, rectF, (Paint) null);
                Paint paint = new Paint();
                paint.setColor(ViewCompat.MEASURED_STATE_MASK);
                canvas.drawRect(rectF2, paint);
                canvas.drawRect(rectF3, paint);
                canvas.restoreToCount(save);
                Intrinsics.checkNotNull(j);
                bitmap = j;
            } catch (Throwable th) {
                canvas.restoreToCount(save);
                throw th;
            }
        }
        if (bitmap != null) {
            a aVar = this.s;
            if (aVar != null) {
                aVar.f(bitmap);
            }
            i92 i923 = this.p;
            if (i923 != null && (cf6 = this.q) != null) {
                Intrinsics.checkNotNullParameter(i923, "captionConfig");
                ColorSizeEntry$ColorEntry.WHITE.setColor(-1);
                ColorSizeEntry$ColorEntry.TRANSPARENT.setColor(0);
                Drawable a2 = cf6.C.a();
                Intrinsics.checkNotNullExpressionValue(a2, "getDelIconDrawable(...)");
                CaptionTextView captionTextView2 = new CaptionTextView(cf6.c, i923);
                cf6.D = captionTextView2;
                captionTextView2.setOpIconSize((float) a2.getIntrinsicWidth());
                CaptionTextView captionTextView3 = cf6.D;
                if (captionTextView3 != null) {
                    captionTextView3.setForceDarkAllowed(false);
                }
                CaptionTextView captionTextView4 = cf6.D;
                if (captionTextView4 != null) {
                    captionTextView4.setIcons(a2);
                }
                WatermarkMenuAdapter watermarkMenuAdapter = cf6.B;
                if (watermarkMenuAdapter != null) {
                    watermarkMenuAdapter.S(0, true);
                }
                cf6.x(cf6.D, true, false);
                ConstraintLayout constraintLayout = cf6.H;
                if (constraintLayout != null) {
                    constraintLayout.bringToFront();
                }
                cy8 cy8 = cf6.p.b.O;
                if (!(cy8 == null || (captionTextView = cf6.D) == null)) {
                    captionTextView.setGestureAnimator(cy8);
                }
                CaptionTextView captionTextView5 = cf6.D;
                if (captionTextView5 != null) {
                    CaptionTextView.u(captionTextView5, 1);
                }
                CaptionTextView captionTextView6 = cf6.D;
                if (captionTextView6 != null) {
                    captionTextView6.setGLInvalidateRequest(new gt7(cf6));
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x000d, code lost:
        if (r6.getShowDeviceName() == true) goto L_0x0011;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void U(int r7) {
        /*
            r6 = this;
            com.oplus.aiunit.vision.cf6 r6 = r6.q
            if (r6 == 0) goto L_0x002d
            com.oplus.gallery.pictureeditorpage.app.border.caption.CaptionTextView r6 = r6.D
            if (r6 == 0) goto L_0x0010
            boolean r6 = r6.getShowDeviceName()
            r0 = 1
            if (r6 != r0) goto L_0x0010
            goto L_0x0011
        L_0x0010:
            r0 = 0
        L_0x0011:
            com.oplus.aiunit.vision.p92 r6 = new com.oplus.aiunit.vision.p92
            r6.<init>(r7, r0)
            java.lang.String r7 = "entry"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r7)
            com.oplus.aiunit.vision.vnm r0 = com.oplus.aiunit.vision.vnm.f11351a
            kotlinx.coroutines.CoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getIO()
            r2 = 0
            com.oplus.aiunit.vision.q92 r3 = new com.oplus.aiunit.vision.q92
            r7 = 0
            r3.<init>(r6, r7)
            r4 = 2
            r5 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
        L_0x002d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bf6.U(int):void");
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void n(View view) {
        U(0);
        super.n(view);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void o() {
        a aVar = this.s;
        if (aVar != null) {
            aVar.h();
        }
        U(1);
        super.o();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void p() {
        super.p();
        this.b.E.p = true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        n92 n92 = new n92();
        cf6 cf6 = this.q;
        if (cf6 != null) {
            Intrinsics.checkNotNullParameter(cf6, "listener");
            n92.r = cf6;
        }
        return n92;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        q8h q8h = this.d;
        Intrinsics.checkNotNullExpressionValue(q8h, "mPictureContext");
        ViewGroup viewGroup = this.f;
        Intrinsics.checkNotNullExpressionValue(viewGroup, "mRootView");
        cf6 cf6 = new cf6(q8h, viewGroup, this);
        this.q = cf6;
        return cf6;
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
