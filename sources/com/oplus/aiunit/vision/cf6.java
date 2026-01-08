package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.n92;
import com.oplus.aiunit.vision.vrf;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.WatermarkMenuAdapter;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.WatermarkTypeAdapter;
import com.oplus.gallery.photoeditor.widget.layout.ControlledRelativeLayout;
import com.oplus.gallery.pictureeditorpage.app.border.caption.CaptionTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorBorderUIController.kt */
/* loaded from: classes10.dex */
public final class cf6 extends pe6 implements n92.a {
    public EditorLinearListView A;
    public WatermarkMenuAdapter B;
    public CaptionTextView D;
    public WatermarkTypeAdapter G;
    public ConstraintLayout H;
    public EditorLinearListView O;
    public final j42 C = new j42(this.c);
    public final int E = R$id.picture3d_editor_id_border_movie_caption;
    public final int F = R$id.picture3d_editor_id_watermark_model_name;

    /* compiled from: EditorBorderUIController.kt */
    /* loaded from: classes10.dex */
    public final class a implements BaseRecyclerAdapter.a<sl6> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, sl6 sl6) {
            CaptionTextView captionTextView;
            Intrinsics.checkNotNullParameter(view, "view");
            int id = view.getId();
            cf6 cf6 = cf6.this;
            if (id == cf6.F && (captionTextView = cf6.D) != null) {
                captionTextView.g = false;
                captionTextView.r();
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, sl6 sl6) {
            CaptionTextView captionTextView;
            Intrinsics.checkNotNullParameter(view, "view");
            int id = view.getId();
            cf6 cf6 = cf6.this;
            if (id == cf6.F && (captionTextView = cf6.D) != null) {
                captionTextView.g = true;
                captionTextView.r();
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, sl6 sl6) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(sl6, MapController.ITEM_LAYER_TAG);
        }
    }

    /* compiled from: EditorBorderUIController.kt */
    /* loaded from: classes10.dex */
    public final class b implements BaseRecyclerAdapter.a<sl6> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, sl6 sl6) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, sl6 sl6) {
            boolean z;
            Intrinsics.checkNotNullParameter(view, "view");
            int itemId = sl6.getItemId();
            cf6 cf6 = cf6.this;
            if (itemId == cf6.E) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                zd6 zd6 = cf6.p;
                Intrinsics.checkNotNull(zd6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.border.EditorBorderState");
                ((bf6) zd6).T();
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, sl6 sl6) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(sl6, MapController.ITEM_LAYER_TAG);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cf6(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        Intrinsics.checkNotNullParameter(q8h, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "rootView");
        Intrinsics.checkNotNullParameter(zd6, "state");
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        ConstraintLayout constraintLayout = this.H;
        if (constraintLayout != null) {
            constraintLayout.setBackgroundResource(17170445);
        }
        this.h.setBackgroundResource(17170445);
        i0(this.H, false);
        v0m.b(new uo4(this, 6));
        super.G();
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        return R$string.picture_editor_text_border_title;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int U(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        return 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0071 A[Catch: all -> 0x00ae, TRY_LEAVE, TryCatch #1 {all -> 0x00ae, blocks: (B:8:0x0048, B:11:0x004d, B:13:0x0053, B:17:0x005a, B:23:0x0066, B:25:0x006a, B:26:0x006d, B:28:0x0071), top: B:48:0x0048 }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00a1  */
    @Override // com.oplus.aiunit.vision.n92.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap a(android.graphics.Bitmap r9) {
        /*
            r8 = this;
            com.oplus.gallery.pictureeditorpage.app.border.caption.CaptionTextView r8 = r8.D
            r0 = 0
            if (r8 == 0) goto L_0x00b3
            if (r9 == 0) goto L_0x00b3
            boolean r1 = r9.isRecycled()
            if (r1 != 0) goto L_0x00b3
            android.graphics.RectF r1 = new android.graphics.RectF
            r1.<init>()
            int r2 = r9.getWidth()
            float r2 = (float) r2
            int r3 = r9.getHeight()
            float r3 = (float) r3
            r4 = 0
            r1.set(r4, r4, r2, r3)
            r2 = 0
            r8.t(r1, r2)
            float r3 = r1.width()
            int r3 = kotlin.math.MathKt.roundToInt(r3)
            float r1 = r1.height()
            int r1 = kotlin.math.MathKt.roundToInt(r1)
            android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r1 = android.graphics.Bitmap.createBitmap(r3, r1, r5)
            java.lang.String r3 = "createBitmap(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            android.graphics.Canvas r3 = new android.graphics.Canvas
            r3.<init>(r1)
            int r5 = r3.save()
            com.oplus.gallery.photoeditor.common.drawable.e r6 = r8.i     // Catch: all -> 0x00ae
            if (r6 != 0) goto L_0x004d
            goto L_0x0051
        L_0x004d:
            java.lang.String r7 = r8.t     // Catch: all -> 0x00ae
            r6.u = r7     // Catch: all -> 0x00ae
        L_0x0051:
            if (r6 == 0) goto L_0x0056
            java.lang.String r6 = r6.u     // Catch: all -> 0x00ae
            goto L_0x0057
        L_0x0056:
            r6 = r0
        L_0x0057:
            r7 = 1
            if (r6 == 0) goto L_0x0063
            int r6 = r6.length()     // Catch: all -> 0x00ae
            if (r6 != 0) goto L_0x0061
            goto L_0x0063
        L_0x0061:
            r6 = r2
            goto L_0x0064
        L_0x0063:
            r6 = r7
        L_0x0064:
            if (r6 != 0) goto L_0x006d
            com.oplus.aiunit.vision.q43 r6 = r8.p     // Catch: all -> 0x00ae
            if (r6 == 0) goto L_0x006d
            r6.d(r3, r2)     // Catch: all -> 0x00ae
        L_0x006d:
            boolean r2 = r8.g     // Catch: all -> 0x00ae
            if (r2 == 0) goto L_0x007b
            com.oplus.aiunit.vision.q43 r8 = r8.p     // Catch: all -> 0x00ae
            java.lang.String r2 = "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.border.caption.CaptionTextDrawable"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8, r2)     // Catch: all -> 0x00ae
            r8.R(r3)     // Catch: all -> 0x00ae
        L_0x007b:
            r3.restoreToCount(r5)
            boolean r8 = r9.isMutable()
            if (r8 != 0) goto L_0x008b
            android.graphics.Bitmap$Config r8 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r8 = r9.copy(r8, r7)
            goto L_0x008c
        L_0x008b:
            r8 = r9
        L_0x008c:
            android.graphics.Canvas r2 = new android.graphics.Canvas
            r2.<init>(r8)
            int r3 = r2.save()
            r2.drawBitmap(r1, r4, r4, r0)     // Catch: all -> 0x00a9
            r2.restoreToCount(r3)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)
            if (r0 != 0) goto L_0x00a4
            r9.recycle()
        L_0x00a4:
            r1.recycle()
            r0 = r8
            goto L_0x00b3
        L_0x00a9:
            r8 = move-exception
            r2.restoreToCount(r3)
            throw r8
        L_0x00ae:
            r8 = move-exception
            r3.restoreToCount(r5)
            throw r8
        L_0x00b3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cf6.a(android.graphics.Bitmap):android.graphics.Bitmap");
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void d0() {
        if (Thread.currentThread().getId() == this.c.getMainLooper().getThread().getId()) {
            CaptionTextView captionTextView = this.D;
            if (captionTextView != null) {
                captionTextView.invalidate();
                return;
            }
            return;
        }
        CaptionTextView captionTextView2 = this.D;
        if (captionTextView2 != null) {
            captionTextView2.postInvalidateOnAnimation();
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
        EditorLinearListView editorLinearListView;
        int i;
        EditorLinearListView editorLinearListView2 = null;
        kg8.e("EditorBorderUIController", "onViewCreated", null);
        ControlledRelativeLayout controlledRelativeLayout = this.h;
        int i2 = R$color.picture3d_editor_border_title_bar_bg_color;
        controlledRelativeLayout.setBackgroundResource(i2);
        View inflate = this.e.inflate(R$layout.picture3d_editor_border_toolbar, this.f, false);
        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
        this.H = constraintLayout;
        vrf.l.getClass();
        vrf.b.a(constraintLayout);
        x(this.H, false, true);
        ConstraintLayout constraintLayout2 = this.H;
        if (constraintLayout2 != null) {
            constraintLayout2.setBackgroundResource(i2);
        }
        ConstraintLayout constraintLayout3 = this.H;
        if (constraintLayout3 != null) {
            editorLinearListView = (EditorLinearListView) constraintLayout3.findViewById(R$id.border_caption_list);
        } else {
            editorLinearListView = null;
        }
        this.A = editorLinearListView;
        int i3 = R$array.picture3d_editor_array_border_caption_id_array;
        int i4 = R$array.picture3d_editor_array_border_caption_icon_array;
        int i5 = R$array.picture3d_editor_array_border_caption_text_array;
        Context context = this.c;
        ArrayList<sl6> o = kw6.o(context, i3, i4, i5);
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        WatermarkMenuAdapter watermarkMenuAdapter = new WatermarkMenuAdapter(context, o);
        this.B = watermarkMenuAdapter;
        watermarkMenuAdapter.f = new a();
        EditorLinearListView editorLinearListView3 = this.A;
        if (editorLinearListView3 != null) {
            editorLinearListView3.setAdapter(watermarkMenuAdapter);
        }
        EditorLinearListView editorLinearListView4 = this.A;
        if (editorLinearListView4 != null) {
            editorLinearListView4.setOverScrollEnable(false);
        }
        ConstraintLayout constraintLayout4 = this.H;
        if (constraintLayout4 != null) {
            editorLinearListView2 = (EditorLinearListView) constraintLayout4.findViewById(R$id.border_list);
        }
        this.O = editorLinearListView2;
        if (editorLinearListView2 != null) {
            editorLinearListView2.setHorizontalFlingFriction(4.0f);
        }
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        int[] b2 = ResourceUtils.b(R$array.picture3d_editor_array_border_id_array, context);
        int[] b3 = ResourceUtils.b(R$array.picture3d_editor_array_border_text_array, context);
        Intrinsics.checkNotNull(b2);
        List<Integer> list = ArraysKt.toList(b2);
        Intrinsics.checkNotNull(b3);
        ArrayList<sl6> r = kw6.r(list, ArraysKt.toList(b3));
        Iterator<sl6> it = r.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (true) {
            boolean hasNext = it.hasNext();
            i = this.E;
            if (!hasNext) {
                break;
            }
            sl6 next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (next.getViewId() == i && !bq4.e("feature_is_support_border_caption", false, 6)) {
                it.remove();
            }
        }
        WatermarkTypeAdapter watermarkTypeAdapter = new WatermarkTypeAdapter(context, r);
        this.G = watermarkTypeAdapter;
        EditorLinearListView editorLinearListView5 = this.O;
        if (editorLinearListView5 != null) {
            editorLinearListView5.setAdapter(watermarkTypeAdapter);
        }
        WatermarkTypeAdapter watermarkTypeAdapter2 = this.G;
        if (watermarkTypeAdapter2 != null) {
            watermarkTypeAdapter2.f = new b();
        }
        if (watermarkTypeAdapter2 != null) {
            watermarkTypeAdapter2.R(i);
        }
    }
}
