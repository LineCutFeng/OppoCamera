package com.oplusos.sauaar.dialog;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.n8b;
import com.oplus.aiunit.vision.z3l;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.sauaar.R$style;
import com.oplusos.sauaar.util.CommonUtils;
import com.support.appcompat.R$id;

/* loaded from: classes4.dex */
public class SauWaitProgressDialog extends n8b {
    private static final String d = "SauWaitProgressDialog";

    /* renamed from: a  reason: collision with root package name */
    private AlertDialog f16247a;
    private COUIAlertDialogBuilder b;
    private String c;

    public SauWaitProgressDialog(Context context) {
        super(context);
    }

    @Override // com.oplus.aiunit.vision.n8b
    public void createDialog(int i, String str) {
        this.c = str;
        if (i == 0) {
            this.b = new COUIAlertDialogBuilder(this.mContext, R$style.COUIAlertDialog_Rotating);
        } else {
            this.b = new COUIAlertDialogBuilder(this.mContext, i, R$style.COUIAlertDialog_Rotating);
        }
        if (!CommonUtils.a(this.mContext)) {
            this.b.mo85setTitle((CharSequence) str);
        }
        AlertDialog create = this.b.setIconAttribute(16843605).setCancelable(false).create();
        this.f16247a = create;
        this.mDialog = create;
    }

    @Override // com.oplus.aiunit.vision.n8b
    public void show() {
        TextView textView;
        AlertDialog alertDialog = this.f16247a;
        if (alertDialog != null && this.b != null) {
            alertDialog.show();
            this.b.updateViewAfterShown();
            if (CommonUtils.a(this.mContext)) {
                try {
                    textView = (TextView) this.f16247a.findViewById(R$id.progress_tips);
                } catch (NoSuchFieldError e) {
                    z3l.c(d, "R.id.progress_tips not found, error: " + e.getMessage());
                    textView = null;
                }
                if (textView == null) {
                    z3l.c(d, "progress_tips view is null");
                } else {
                    textView.setText(this.c);
                }
            }
            final EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) this.f16247a.findViewById(com.oplus.sauaar.R$id.progress);
            if (effectiveAnimationView != null) {
                effectiveAnimationView.playAnimation();
                effectiveAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: com.oplusos.sauaar.dialog.SauWaitProgressDialog.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        effectiveAnimationView.playAnimation();
                    }
                });
            }
        }
    }
}
