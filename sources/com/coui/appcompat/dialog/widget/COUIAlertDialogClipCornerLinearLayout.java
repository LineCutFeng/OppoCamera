package com.coui.appcompat.dialog.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.oplus.aiunit.vision.ddo;
import com.oplus.graphics.OplusOutline;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import com.support.dialog.R$styleable;

/* loaded from: classes5.dex */
public class COUIAlertDialogClipCornerLinearLayout extends LinearLayoutCompat {
    private static final String TAG = "COUIAlertDialogClipCorner";
    private boolean mBlurBackgroundWindow;
    private boolean mIsSupportRoundCornerWhenBlur;
    private boolean mIsSupportSmoothRoundCorner;
    private int mRadius;

    public COUIAlertDialogClipCornerLinearLayout(@NonNull Context context) {
        super(context);
        this.mBlurBackgroundWindow = false;
        this.mIsSupportRoundCornerWhenBlur = false;
        this.mIsSupportSmoothRoundCorner = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mRadius > 0) {
            setClipToOutline(true);
            setOutlineProvider(new ViewOutlineProvider() { // from class: com.coui.appcompat.dialog.widget.COUIAlertDialogClipCornerLinearLayout.1
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    boolean z;
                    if (!COUIAlertDialogClipCornerLinearLayout.this.mBlurBackgroundWindow || COUIAlertDialogClipCornerLinearLayout.this.mIsSupportRoundCornerWhenBlur) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!COUIAlertDialogClipCornerLinearLayout.this.mIsSupportSmoothRoundCorner || z) {
                        outline.setRoundRect(0, 0, COUIAlertDialogClipCornerLinearLayout.this.getMeasuredWidth(), COUIAlertDialogClipCornerLinearLayout.this.getMeasuredHeight(), (float) COUIAlertDialogClipCornerLinearLayout.this.mRadius);
                    } else {
                        new OplusOutline(outline).setSmoothRoundRect(0, 0, COUIAlertDialogClipCornerLinearLayout.this.getMeasuredWidth(), COUIAlertDialogClipCornerLinearLayout.this.getMeasuredHeight(), (float) COUIAlertDialogClipCornerLinearLayout.this.mRadius, COUIContextUtil.getFloat(COUIAlertDialogClipCornerLinearLayout.this.getContext(), R$dimen.coui_round_corner_xl_weight));
                    }
                    StringBuilder a2 = ddo.a("getOutline: notUseRoundCornerWhenBlur", z, " mBlurBackgroundWindow=");
                    a2.append(COUIAlertDialogClipCornerLinearLayout.this.mBlurBackgroundWindow);
                    a2.append(" mIsSupportRoundCornerWhenBlur=");
                    a2.append(COUIAlertDialogClipCornerLinearLayout.this.mIsSupportRoundCornerWhenBlur);
                    a2.append(" mIsSupportSmoothRoundCorner=");
                    a2.append(COUIAlertDialogClipCornerLinearLayout.this.mIsSupportSmoothRoundCorner);
                    a2.append(" mRadius=");
                    a2.append(COUIAlertDialogClipCornerLinearLayout.this.mRadius);
                    COUILog.i(COUIAlertDialogClipCornerLinearLayout.TAG, a2.toString());
                }
            });
        }
    }

    public void setBlurBackgroundWindow(boolean z) {
        this.mBlurBackgroundWindow = z;
    }

    public void setIsSupportRoundCornerWhenBlur(boolean z) {
        this.mIsSupportRoundCornerWhenBlur = z;
    }

    public COUIAlertDialogClipCornerLinearLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mBlurBackgroundWindow = false;
        this.mIsSupportRoundCornerWhenBlur = false;
        this.mIsSupportSmoothRoundCorner = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIAlertDialogClipCornerLinearLayout);
        boolean isVersionSupport = RoundCornerUtil.isVersionSupport();
        this.mIsSupportSmoothRoundCorner = isVersionSupport;
        this.mRadius = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIAlertDialogClipCornerLinearLayout_clip_radius, COUIContextUtil.getAttrDimens(getContext(), isVersionSupport ? R$attr.couiRoundCornerXLRadius : R$attr.couiRoundCornerXL));
        obtainStyledAttributes.recycle();
    }

    public COUIAlertDialogClipCornerLinearLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mBlurBackgroundWindow = false;
        this.mIsSupportRoundCornerWhenBlur = false;
        this.mIsSupportSmoothRoundCorner = false;
    }
}
