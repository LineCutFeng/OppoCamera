package com.oplus.aiunit.vision;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.RectF;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.vrf;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.widget.EditorBottomActionBar;

/* compiled from: EditorAiRepairUIController.java */
/* loaded from: classes10.dex */
public final class fd6 extends pe6 {
    public er4 B;
    public w9e C;
    public a D;
    public RelativeLayout E;
    public RelativeLayout F;
    public RelativeLayout G;
    public ObjectAnimator H;
    public ObjectAnimator O;
    public ObjectAnimator P;
    public View Q;
    public AnimatorSet R;
    public Drawable S;
    public View T;
    public int U;
    public int V;
    public boolean A = true;
    public final RectF W = new RectF();

    /* compiled from: EditorAiRepairUIController.java */
    /* loaded from: classes10.dex */
    public interface a {
    }

    public fd6(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
    }

    public final void A0(int i, int i2, int i3) {
        er4 er4 = this.B;
        if ((er4 == null || !er4.f()) && this.A) {
            er4.a aVar = new er4.a(this.c);
            sik sik = new sik(this, 1);
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
            cOUIAlertDialogBuilder.setPositiveButton(i, (DialogInterface.OnClickListener) sik);
            cOUIAlertDialogBuilder.setNegativeButton(i2, (DialogInterface.OnClickListener) new yj8(this, 3));
            aVar.i(i3);
            aVar.e(false);
            er4 k = aVar.a();
            k.k();
            this.B = k;
        }
    }

    public final void B0() {
        RectF rectF = this.W;
        int i = ((int) (rectF.bottom - rectF.top)) + this.U;
        ObjectAnimator objectAnimator = this.H;
        int i2 = this.V;
        objectAnimator.setFloatValues((float) (i - i2), (float) (0 - i2));
        ObjectAnimator objectAnimator2 = this.O;
        int i3 = this.V;
        int i4 = -i;
        objectAnimator2.setFloatValues((float) (0 - i3), (float) (i4 - i3));
        this.P.setFloatValues(0.0f, (float) i4);
    }

    public final void C0(int i) {
        View view;
        Drawable drawable;
        if (i == 1) {
            z0();
            if (!(this.E == null || (view = this.Q) == null)) {
                view.setVisibility(0);
                this.E.setVisibility(0);
                this.i.bringToFront();
            }
            EditorBottomActionBar editorBottomActionBar = this.k;
            if (editorBottomActionBar != null) {
                editorBottomActionBar.setDoneTextEnable(false);
            }
            a aVar = this.D;
            if (aVar != null) {
                ((h90) aVar).x = false;
            }
        } else if (i == 2) {
            B0();
            E0(this.Q);
            E0(this.G);
            RelativeLayout relativeLayout = this.E;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(4);
            }
            if (this.R != null && this.G != null && (drawable = this.S) != null) {
                if (drawable instanceof AnimatedImageDrawable) {
                    ((AnimatedImageDrawable) drawable).start();
                }
                this.R.start();
                this.G.setVisibility(0);
            }
        } else if (i == 4) {
            RelativeLayout relativeLayout2 = this.F;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(4);
                EditorBottomActionBar editorBottomActionBar2 = this.k;
                if (editorBottomActionBar2 != null) {
                    editorBottomActionBar2.setDoneTextEnable(true);
                }
                a aVar2 = this.D;
                if (aVar2 != null) {
                    ((h90) aVar2).x = true;
                }
            }
        } else if (i == 8) {
            z0();
            kg8.e("EditorAiRepairUIController", "updateAnimation. mRefreshBgView  getVisibility = " + this.Q.getVisibility(), null);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void D(boolean z) {
        F0();
    }

    public final boolean D0() {
        cy8 cy8 = this.p.b.O;
        if (cy8 == null) {
            kg8.n("EditorAiRepairUIController", "updateImageRectF. animator is null");
            return false;
        }
        RectF q = cy8.q();
        if (q == null) {
            kg8.n("EditorAiRepairUIController", "updateImageRectF. imageRectF is null");
            return false;
        } else if (q.height() <= 0.0f || q.width() <= 0.0f) {
            kg8.n("EditorAiRepairUIController", "updateImageRectF. imageRectF is illegal");
            return false;
        } else {
            RectF rectF = this.W;
            boolean z = !rectF.equals(q);
            rectF.set(q);
            return z;
        }
    }

    public final void E0(View view) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        RectF rectF = this.W;
        int i = this.U;
        layoutParams.width = ((int) (rectF.right - rectF.left)) + i;
        layoutParams.height = ((int) (rectF.bottom - rectF.top)) + i;
        if (ResourceUtils.e(view.getContext())) {
            layoutParams.setMargins(0, (int) rectF.top, (int) rectF.left, 0);
        } else {
            layoutParams.setMargins((int) rectF.left, (int) rectF.top, 0, 0);
        }
        view.setLayoutParams(layoutParams);
    }

    public final void F0() {
        if (D0()) {
            B0();
            E0(this.Q);
            E0(this.G);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        this.A = false;
        i0(this.T, false);
        super.G();
        RelativeLayout relativeLayout = this.E;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(4);
        }
        z0();
        this.i.removeView(this.E);
        i0(this.F, true);
        this.E = null;
        this.F = null;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int O(AppUiResponder.b bVar) {
        if (kw6.t(bVar)) {
            return R$dimen.picture3d_ai_repair_compare_button_margin_bottom_landscape;
        }
        return R$dimen.picture3d_ai_repair_compare_button_margin_bottom;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        return R$string.picture3d_editor_text_repair;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int U(@NonNull AppUiResponder.b bVar) {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
        D0();
        int i = R$layout.picture3d_editor_ai_repair_menu_layout;
        LayoutInflater layoutInflater = this.e;
        ViewGroup viewGroup = this.f;
        View inflate = layoutInflater.inflate(i, viewGroup, false);
        this.T = inflate;
        vrf.l.getClass();
        vrf.b.a(inflate);
        x(this.T, false, true);
        Context context = this.c;
        this.U = context.getResources().getDimensionPixelOffset(R$dimen.picture3d_ai_repair_loading_bg_offset);
        RelativeLayout relativeLayout = (RelativeLayout) layoutInflater.inflate(R$layout.picture3d_ai_repair_refresh, viewGroup, false);
        this.F = relativeLayout;
        this.Q = relativeLayout.findViewById(R$id.ai_repair_bg);
        RelativeLayout relativeLayout2 = (RelativeLayout) this.F.findViewById(R$id.ai_repair_refresh_layout);
        this.G = relativeLayout2;
        E0(relativeLayout2);
        this.S = ((ImageView) this.G.findViewById(R$id.ai_repair_refresh_gif)).getDrawable();
        this.Q.setVisibility(4);
        this.G.setVisibility(4);
        x(this.F, false, false);
        RectF rectF = this.W;
        int i2 = ((int) (rectF.bottom - rectF.top)) + this.U;
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R$dimen.picture3d_ai_repair_loading_offset);
        this.V = dimensionPixelOffset;
        this.H = ObjectAnimator.ofFloat(this.G, "translationY", (float) (i2 - dimensionPixelOffset), (float) (0 - dimensionPixelOffset));
        RelativeLayout relativeLayout3 = this.G;
        int i3 = this.V;
        int i4 = -i2;
        this.O = ObjectAnimator.ofFloat(relativeLayout3, "translationY", (float) (0 - i3), (float) (i4 - i3));
        this.P = ObjectAnimator.ofFloat(this.Q, "translationY", 0.0f, (float) i4);
        pge pge = new pge(0.465d, 0.015d, 0.795d, 0.66d);
        pge pge2 = new pge(0.205d, 0.34d, 0.495d, 1.0d);
        this.H.setDuration(700L);
        this.O.setDuration(700L);
        this.P.setDuration(700L);
        this.H.setInterpolator(pge);
        this.O.setInterpolator(pge2);
        this.P.setInterpolator(pge);
        this.P.addListener(new dd6(this));
        AnimatorSet animatorSet = new AnimatorSet();
        this.R = animatorSet;
        animatorSet.play(this.H).with(this.P).before(this.O);
        this.O.addListener(new ed6(this));
        layoutInflater.inflate(R$layout.picture3d_ai_repair_loading, (ViewGroup) this.i, true);
        RelativeLayout relativeLayout4 = (RelativeLayout) viewGroup.findViewById(R$id.loading_layout);
        this.E = relativeLayout4;
        Drawable drawable = ((ImageView) relativeLayout4.findViewById(R$id.loading_gif)).getDrawable();
        if (drawable instanceof AnimationDrawable) {
            ((AnimationDrawable) drawable).start();
        }
        this.E.setVisibility(4);
        this.i.bringToFront();
        EditorBottomActionBar editorBottomActionBar = this.k;
        if (editorBottomActionBar != null) {
            editorBottomActionBar.setDoneTextEnable(false);
        }
        r86 r86 = ((cd6) this.p).b;
        if (r86 != null) {
            String a2 = r86.Q.a();
            if (!TextUtils.isEmpty(a2)) {
                this.k.h(a2);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void i(View view, int i, Object obj) {
        w9e w9e = this.C;
        if (w9e != null) {
            w9e.d(i, view);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void m0(boolean z) {
        super.m0(z);
        B0();
        E0(this.Q);
        E0(this.G);
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void q0(int i) {
        RelativeLayout relativeLayout = this.E;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(4);
        }
        if (i == 4) {
            A0(R$string.picture3d_photo_editor_repair_dialog_network_cancel_retry, R$string.picture3d_photo_editor_repair_dialog_cancel, R$string.picture3d_photo_editor_repair_dialog_network_cancel_title);
        } else if (i == 8) {
            A0(R$string.picture3d_photo_editor_repair_dialog_mobile_network_continue, R$string.picture3d_photo_editor_repair_dialog_cancel, R$string.picture3d_enhance_text_doc_certificate_error_tip);
        } else if (i != 16) {
            A0(R$string.picture3d_photo_editor_repair_dialog_network_cancel_retry, R$string.picture3d_photo_editor_repair_dialog_cancel, R$string.picture3d_service_busy);
        } else {
            A0(R$string.picture3d_photo_editor_repair_dialog_network_cancel_retry, R$string.picture3d_photo_editor_repair_dialog_cancel, R$string.picture3d_photo_editor_repair_dialog_poor_network_title);
        }
    }

    public final void z0() {
        AnimatorSet animatorSet = this.R;
        if (animatorSet != null && this.G != null && this.S != null) {
            animatorSet.cancel();
            this.G.setVisibility(4);
            this.Q.setVisibility(4);
            Drawable drawable = this.S;
            if (drawable instanceof AnimatedImageDrawable) {
                ((AnimatedImageDrawable) drawable).stop();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void J(View view, int i, Object obj) {
    }
}
