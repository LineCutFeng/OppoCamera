package com.oplus.gallery.pictureeditorpage.app.text;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cy8;
import com.oplus.aiunit.vision.eg6;
import com.oplus.aiunit.vision.go6;
import com.oplus.aiunit.vision.j42;
import com.oplus.aiunit.vision.k9e;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.lbe;
import com.oplus.aiunit.vision.m58;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.pe6;
import com.oplus.aiunit.vision.q8h;
import com.oplus.aiunit.vision.qr5;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.v0m;
import com.oplus.aiunit.vision.vf6;
import com.oplus.aiunit.vision.vp1;
import com.oplus.aiunit.vision.zd6;
import com.oplus.aiunit.vision.zt1;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorColorAnimViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.ImageMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.base.processor.entry.ColorSizeEntry$BoldStateEntry;
import com.oplus.gallery.photoeditor.base.processor.entry.ColorSizeEntry$ColorEntry;
import com.oplus.gallery.photoeditor.common.drawable.OperationStep;
import com.oplus.gallery.photoeditor.common.drawable.e;
import com.oplus.gallery.photoeditor.widget.EditorBottomActionBar;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Stack;
import kotlin.collections.CollectionsKt;

/* compiled from: EditorDoodleTextUIController.java */
/* loaded from: classes10.dex */
public final class a extends pe6 implements lbe, qr5.b {
    public DoodleTextView A;
    public HashMap E;
    public HashMap F;
    public HashMap G;
    public j42 O;
    public ImageMenuAdapter P;
    public EditorLinearListView Q;
    public EditorLinearListView R;
    public ColorSizeEntry$ColorEntry B = ColorSizeEntry$ColorEntry.RED;
    public ColorSizeEntry$BoldStateEntry C = ColorSizeEntry$BoldStateEntry.NORMAL;
    public ColorSizeEntry$ColorEntry D = ColorSizeEntry$ColorEntry.TRANSPARENT;
    public C0990a H = null;
    public int S = 0;
    public boolean T = false;
    public final eg6 U = new eg6(this);

    /* compiled from: EditorDoodleTextUIController.java */
    /* renamed from: com.oplus.gallery.pictureeditorpage.app.text.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public class C0990a extends EditorMenuAdapter<sl6> {
        public C0990a(Context context, ArrayList arrayList) {
            super(context, arrayList);
        }

        @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
        public final BaseRecycleViewHolder C(int i, View view) {
            EditorColorAnimViewHolder editorColorAnimViewHolder = new EditorColorAnimViewHolder(view, new vf6(), new go6());
            V(editorColorAnimViewHolder);
            editorColorAnimViewHolder.v(true);
            editorColorAnimViewHolder.i(editorColorAnimViewHolder);
            int i2 = R$color.base_editor_menu_item_mask;
            Context context = this.d;
            editorColorAnimViewHolder.w(context.getColor(i2));
            editorColorAnimViewHolder.B(context.getColor(i2));
            editorColorAnimViewHolder.h(context.getColor(R$color.base_white));
            return editorColorAnimViewHolder;
        }

        @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
        /* renamed from: R */
        public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
            int i2;
            int i3;
            super.z(baseRecycleViewHolder, i, sl6);
            if (sl6.isSelected()) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            zt1.b(baseRecycleViewHolder, i2);
            Resources resources = a.this.q;
            if (sl6.isSelected()) {
                i3 = R$color.base_black;
            } else {
                i3 = R$color.base_white;
            }
            ((EditorMenuItemView) baseRecycleViewHolder.findViewById(R$id.base_editorMenuItem_item_icon)).getIconDrawable().setTint(resources.getColor(i3, null));
        }
    }

    public a(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        this.b = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(com.oplus.gallery.photoeditor.R$id.toolbar_layout), Integer.valueOf(com.oplus.gallery.photoeditor.R$id.doodle_text_horizontal_list), Integer.valueOf(com.oplus.gallery.photoeditor.R$id.color_list)});
    }

    public final void A0(ColorSizeEntry$ColorEntry colorSizeEntry$ColorEntry, int i) {
        colorSizeEntry$ColorEntry.setColor(this.c.getColor(i));
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void D(boolean z) {
        boolean z2;
        if (this.T || this.u) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            Choreographer.getInstance().postFrameCallback(this.U);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        Choreographer.getInstance().removeFrameCallback(this.U);
        this.O.d();
        DoodleTextView doodleTextView = this.A;
        if (doodleTextView != null) {
            doodleTextView.setAnimationEndListener(null);
            v0m.b(new k9e(1, this, doodleTextView));
        }
        super.G();
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void H(View view, int i, Object obj) {
        if (view.getId() == com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_doodle_brush_stroke) {
            if (this.C == ColorSizeEntry$BoldStateEntry.BOLD) {
                ColorSizeEntry$BoldStateEntry colorSizeEntry$BoldStateEntry = ColorSizeEntry$BoldStateEntry.NORMAL;
                this.C = colorSizeEntry$BoldStateEntry;
                this.A.setBoldTextState(colorSizeEntry$BoldStateEntry);
            }
        } else if (view.getId() == com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_doodle_brush_background_fill && this.B != null) {
            ColorSizeEntry$ColorEntry colorSizeEntry$ColorEntry = ColorSizeEntry$ColorEntry.TRANSPARENT;
            this.D = colorSizeEntry$ColorEntry;
            switch (this.P.F()) {
                case 0:
                    colorSizeEntry$ColorEntry = ColorSizeEntry$ColorEntry.RED;
                    break;
                case 1:
                    colorSizeEntry$ColorEntry = ColorSizeEntry$ColorEntry.ORANGE;
                    break;
                case 2:
                    colorSizeEntry$ColorEntry = ColorSizeEntry$ColorEntry.YELLOW;
                    break;
                case 3:
                    colorSizeEntry$ColorEntry = ColorSizeEntry$ColorEntry.GREEN;
                    break;
                case 4:
                    colorSizeEntry$ColorEntry = ColorSizeEntry$ColorEntry.DARK_GREEN;
                    break;
                case 5:
                    colorSizeEntry$ColorEntry = ColorSizeEntry$ColorEntry.BLUE;
                    break;
                case 6:
                    colorSizeEntry$ColorEntry = ColorSizeEntry$ColorEntry.DARK_BLUE;
                    break;
                case 7:
                    colorSizeEntry$ColorEntry = ColorSizeEntry$ColorEntry.PURPLE;
                    break;
                case 8:
                    colorSizeEntry$ColorEntry = ColorSizeEntry$ColorEntry.ULTRAMARINE_PURPLE;
                    break;
                case 9:
                    colorSizeEntry$ColorEntry = ColorSizeEntry$ColorEntry.PURPLE_GRAY;
                    break;
                case 10:
                    colorSizeEntry$ColorEntry = ColorSizeEntry$ColorEntry.BLACK;
                    break;
                case 11:
                    colorSizeEntry$ColorEntry = ColorSizeEntry$ColorEntry.GRAY;
                    break;
                case 12:
                    colorSizeEntry$ColorEntry = ColorSizeEntry$ColorEntry.WHITE;
                    break;
                case 13:
                    break;
                default:
                    colorSizeEntry$ColorEntry = ColorSizeEntry$ColorEntry.RED;
                    break;
            }
            this.B = colorSizeEntry$ColorEntry;
            this.A.setColorEntry(colorSizeEntry$ColorEntry);
            this.P.L(this.B.getLevel());
        }
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void J(View view, int i, Object obj) {
        ColorSizeEntry$ColorEntry colorSizeEntry$ColorEntry;
        int id = view.getId();
        if (id == com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_doodle_brush_stroke) {
            if (this.C == ColorSizeEntry$BoldStateEntry.NORMAL) {
                ColorSizeEntry$BoldStateEntry colorSizeEntry$BoldStateEntry = ColorSizeEntry$BoldStateEntry.BOLD;
                this.C = colorSizeEntry$BoldStateEntry;
                this.A.setBoldTextState(colorSizeEntry$BoldStateEntry);
            }
        } else if (id == com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_doodle_brush_background_fill && (colorSizeEntry$ColorEntry = this.B) != null) {
            this.D = colorSizeEntry$ColorEntry;
            this.A.v((ColorSizeEntry$ColorEntry) this.G.get(colorSizeEntry$ColorEntry), this.D);
            kg8.e("EditorDoodleTextUIController", "onItemSelected: Setting background color, current background color is " + this.D.getColor(), null);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        return R$string.picture3d_editor_text_doodle_text;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int R() {
        return R$dimen.picture3d_doodle_text_container_bar_height;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int T() {
        return R$dimen.picture3d_editor_doodle_text_toolbar_width_landscape;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int U(@NonNull AppUiResponder.b bVar) {
        if (kw6.t(bVar)) {
            return R$layout.picture3d_editor_doodle_text_toolbar_landscape;
        }
        return R$layout.picture3d_editor_doodle_text_toolbar;
    }

    @Override // com.oplus.aiunit.vision.qr5.b
    public final Bitmap a(Bitmap bitmap) {
        Bitmap bitmap2;
        DoodleTextView doodleTextView = this.A;
        if (doodleTextView == null) {
            return null;
        }
        doodleTextView.getClass();
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        int width = doodleTextView.getWidth();
        RectF rectF = doodleTextView.b;
        Bitmap createBitmap = Bitmap.createBitmap(width, (int) rectF.bottom, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.save();
        int i = 0;
        while (true) {
            Stack<com.oplus.gallery.photoeditor.common.drawable.a> stack = doodleTextView.u;
            if (i >= stack.size()) {
                break;
            }
            stack.get(i).d(canvas, false);
            i++;
        }
        canvas.restore();
        if (!bitmap.isMutable()) {
            bitmap2 = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        } else {
            bitmap2 = bitmap;
        }
        Canvas canvas2 = new Canvas(bitmap2);
        canvas2.save();
        cy8 cy8 = doodleTextView.c;
        float f = 1.0f;
        if (cy8 != null) {
            f = 1.0f / cy8.x();
        }
        canvas2.scale(f, f);
        canvas2.translate(-rectF.left, -rectF.top);
        canvas2.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
        canvas2.restore();
        if (bitmap2 != bitmap) {
            bitmap.recycle();
        }
        if (createBitmap != null) {
            createBitmap.recycle();
        }
        return bitmap2;
    }

    @Override // com.oplus.aiunit.vision.lbe
    public final void b(boolean z, boolean z2) {
        EditorBottomActionBar editorBottomActionBar = this.k;
        if (editorBottomActionBar != null) {
            editorBottomActionBar.d(z, z2);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.aiunit.vision.h9a
    public final void b0(@NonNull BaseActivity baseActivity, int i, @NonNull pd6 pd6) {
        super.b0(baseActivity, i, pd6);
        EditorLinearListView editorLinearListView = this.Q;
        if (editorLinearListView != null) {
            editorLinearListView.scrollToPosition(this.S);
            this.Q.setOrientation(kw6.i(pd6.f8441a));
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void d0() {
        if (this.A == null) {
            return;
        }
        if (Thread.currentThread().getId() == this.c.getMainLooper().getThread().getId()) {
            this.A.invalidate();
        } else {
            this.A.postInvalidateOnAnimation();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:68:0x011a  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0132 A[SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.pe6
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e0() {
        /*
        // Method dump skipped, instructions count: 600
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.text.a.e0():void");
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void f0(boolean z) {
        DoodleTextView doodleTextView = this.A;
        if (doodleTextView != null) {
            doodleTextView.t();
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void h0() {
        DoodleTextView doodleTextView = this.A;
        if (doodleTextView != null) {
            doodleTextView.v.e();
            doodleTextView.t();
        }
    }

    @Override // com.oplus.aiunit.vision.qr5.b
    public final boolean q() {
        DoodleTextView doodleTextView = this.A;
        if (doodleTextView != null) {
            return doodleTextView.isDirty();
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void w0() {
        DoodleTextView doodleTextView = this.A;
        if (doodleTextView != null) {
            doodleTextView.v.f();
            doodleTextView.t();
        }
    }

    public final void z0() {
        boolean z;
        if (this.T || this.u) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            DoodleTextView doodleTextView = this.A;
            if (doodleTextView == null) {
                kg8.K("EditorDoodleTextUIController", "createViewIfNeed doodleTextView is null", null);
            } else if (doodleTextView.n) {
                doodleTextView.setAnimationEndListener(new m58(this));
            } else {
                doodleTextView.setAnimationEndListener(null);
                StringBuilder sb = new StringBuilder("createAndSelectTextView: ");
                RectF rectF = doodleTextView.b;
                sb.append(rectF);
                kg8.e("DoodleTextView", sb.toString(), null);
                float f = rectF.left;
                float a2 = vp1.a(rectF.right, f, 2.0f, f);
                float f2 = rectF.top;
                float a3 = vp1.a(rectF.bottom, f2, 2.0f, f2);
                doodleTextView.w = OperationStep.OperateType.CREATE;
                com.oplus.gallery.photoeditor.common.drawable.a u = doodleTextView.u();
                float f3 = a2 - (((float) u.G) / 2.0f);
                float f4 = a3 - (((float) u.H) / 2.0f);
                kg8.e("DoodleTextView", "createAndSelectTextView: startPointX: " + f3 + ", startPointY: " + f4, null);
                PointF pointF = doodleTextView.t;
                pointF.set(f3, f4);
                PointF pointF2 = doodleTextView.s;
                pointF2.set(pointF);
                e eVar = (e) u.r();
                doodleTextView.z = eVar;
                if (eVar != null) {
                    eVar.C(pointF);
                    doodleTextView.z.H(doodleTextView.w, pointF, pointF2, true);
                    doodleTextView.z.b.x(true);
                    doodleTextView.r();
                }
                if (DoodleTextView.C) {
                    kg8.e("DoodleTextView", "onDown, created text drawable", null);
                }
                this.T = true;
            }
        }
    }
}
