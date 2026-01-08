package com.coui.appcompat.floatingactionbutton;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.annotation.Nullable;
import com.coui.appcompat.animation.COUILinearInterpolator;
import com.oplus.animation.OplusViewSeamless;
import com.support.appcompat.R$dimen;

/* access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class COUIFloatingButtonSeamlessImpl {
    private static final float CLOSE_STIFFNESS = 250.0f;
    private static final float CLSOE_DAMPING = 0.85f;
    private static final int DEFAULT_FLOATING_BUTTON_SEAMLESS_SHADOW_ANIMATION_DURATION = 200;
    private static final Interpolator FLOATING_BUTTON_SEAMLESS_SHADOW_ANIMATION_INTERPOLATOR = new COUILinearInterpolator();
    private static final float OPEN_DAMPING = 1.1f;
    private static final float OPEN_STIFFNESS = 400.0f;
    private Bundle mSeamlessViewBundle;

    @Nullable
    public Bundle getSeamlessViewBundle() {
        return this.mSeamlessViewBundle;
    }

    public void setSeamlessBundle(final View view) {
        if (COUIFloatingButton.supportSeamlessAnimation()) {
            if (this.mSeamlessViewBundle == null) {
                this.mSeamlessViewBundle = new Bundle();
            }
            this.mSeamlessViewBundle.putBoolean("view_seamless_open", true);
            this.mSeamlessViewBundle.putFloat("view_seamless_radius", ((float) view.getWidth()) / 2.0f);
            this.mSeamlessViewBundle.putFloatArray("view_seamless_param", new float[]{OPEN_STIFFNESS, OPEN_DAMPING, CLOSE_STIFFNESS, CLSOE_DAMPING});
            if (!OplusViewSeamless.setSeamlessView(view, view.getContext(), this.mSeamlessViewBundle, new OplusViewSeamless.AnimationCallback() { // from class: com.coui.appcompat.floatingactionbutton.COUIFloatingButtonSeamlessImpl.1
                public void animationProgress(float f) {
                    if (f == 0.0f || f == 1.0f) {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "elevation", 0.0f, (float) view.getContext().getResources().getDimensionPixelSize(R$dimen.coui_float_btn_shadow_elevation));
                        ofFloat.setDuration(200L);
                        ofFloat.setInterpolator(COUIFloatingButtonSeamlessImpl.FLOATING_BUTTON_SEAMLESS_SHADOW_ANIMATION_INTERPOLATOR);
                        ofFloat.start();
                    }
                }
            })) {
                this.mSeamlessViewBundle = null;
            }
        }
    }
}
