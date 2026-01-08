package com.coui.appcompat.uiutil;

import android.content.Context;
import android.database.ContentObserver;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.oplus.aiunit.vision.jj2;
import com.oplus.graphics.OplusBlurParam;
import com.oplus.view.ViewRootManager;
import com.support.appcompat.R$bool;
import com.support.appcompat.R$color;
import com.support.appcompat.R$dimen;
import java.util.function.Consumer;

@Deprecated
/* loaded from: classes5.dex */
public class COUIBackgroundBlurBuilder {
    private static final int MAX_ALPHA = 255;
    private static final String SYSTEM_MATERIAL_BLUR_ENABLE = "system_material_blur_enable";
    private static final String TAG = "BackgroundBlurBuilder";
    private int mBlurRadius;
    private Context mContext;
    private float mCornerRadiusBottomLeft;
    private float mCornerRadiusBottomRight;
    private float mCornerRadiusTopLeft;
    private float mCornerRadiusTopRight;
    private Consumer<Boolean> mCrossWindowBlurEnabledListener;
    private boolean mIsDarkMode;
    private View mRootView;
    private float mSmoothWeight;
    private View mTargetView;
    private boolean mUseBackgroundBlur;
    private ViewRootManager mViewRootManager;
    private WindowManager mWindowManager;
    private final ContentObserver mBlurSettingObserver = new ContentObserver(new Handler(Looper.getMainLooper())) { // from class: com.coui.appcompat.uiutil.COUIBackgroundBlurBuilder.1
        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            boolean isMaterialBlurEnabled = COUIBackgroundBlurBuilder.this.isMaterialBlurEnabled();
            if (COUIBackgroundBlurBuilder.this.mSettingBlurState != isMaterialBlurEnabled) {
                COUIBackgroundBlurBuilder.this.mSettingBlurState = isMaterialBlurEnabled;
                COUIBackgroundBlurBuilder.this.setBlurEnable("BlurSettingObserver");
            }
        }
    };
    private float[] mBlendColorLight = null;
    private float[] mBlendColorDark = null;
    private float[] mMixColorLight = null;
    private float[] mMixColorDark = null;
    private boolean mSettingBlurState = false;
    private boolean mWindowBlurEnable = false;

    public COUIBackgroundBlurBuilder(Context context) {
        this.mContext = context;
        init();
    }

    private OplusBlurParam createBlurParams() {
        float[] fArr;
        float[] fArr2;
        OplusBlurParam oplusBlurParam = new OplusBlurParam();
        int i = 2;
        oplusBlurParam.setBlurType(2);
        boolean z = this.mIsDarkMode;
        if (!z) {
            i = 3;
        }
        if (z) {
            fArr2 = this.mBlendColorDark;
            fArr = this.mMixColorDark;
        } else {
            fArr2 = this.mBlendColorLight;
            fArr = this.mMixColorLight;
        }
        oplusBlurParam.setMaterialParams(i, fArr2, fArr);
        if (RoundCornerUtil.isSupportRoundCornerWhenBlur()) {
            oplusBlurParam.setSmoothCornerWeight(this.mSmoothWeight);
            COUILog.i(TAG, "Current version supports roundCorner when using blur");
        }
        return oplusBlurParam;
    }

    private void init() {
        boolean z;
        if (COUIContextUtil.isCOUIDarkTheme(this.mContext) || COUIDarkModeUtil.isNightMode(this.mContext)) {
            z = true;
        } else {
            z = false;
        }
        this.mIsDarkMode = z;
        this.mBlurRadius = this.mContext.getResources().getDimensionPixelSize(R$dimen.coui_list_dialog_background_blur_radius);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$applyBlurBackground$0(Boolean bool) {
        if (this.mWindowBlurEnable != bool.booleanValue()) {
            this.mWindowBlurEnable = bool.booleanValue();
            setBlurEnable("CrossWindowBlurEnabledListener");
        }
    }

    /* access modifiers changed from: private */
    public void setBlurEnable(String str) {
        int i;
        int color = COUIContextUtil.getColor(this.mContext, R$color.coui_list_dialog_background_color_above_blur);
        if (this.mIsDarkMode) {
            i = COUIContextUtil.getColor(this.mContext, R$color.coui_list_dialog_background_color_no_blur_night);
        } else {
            i = COUIContextUtil.getColor(this.mContext, R$color.coui_list_dialog_background_color_no_blur_light);
        }
        ViewRootManager viewRootManager = this.mViewRootManager;
        if (!this.mSettingBlurState || !this.mWindowBlurEnable) {
            color = i;
        }
        viewRootManager.setColor(color);
        this.mTargetView.invalidate();
        COUILog.i(TAG, "setBlurEnable mLastBlurState = " + this.mSettingBlurState + ",mWindowBlurEnable = " + this.mWindowBlurEnable + ",tag:" + str);
    }

    public void applyBlurBackground() {
        if (useBackgroundBlur()) {
            COUILog.i(TAG, "applyBlurBackground");
            this.mSettingBlurState = isMaterialBlurEnabled();
            this.mContext.getContentResolver().registerContentObserver(Settings.System.getUriFor(SYSTEM_MATERIAL_BLUR_ENABLE), false, this.mBlurSettingObserver);
            this.mWindowManager = (WindowManager) this.mContext.getSystemService("window");
            if (this.mTargetView != null) {
                if (this.mRootView != null) {
                    this.mViewRootManager = new ViewRootManager(this.mRootView);
                } else {
                    this.mViewRootManager = new ViewRootManager(this.mTargetView);
                }
                Drawable backgroundBlurDrawable = this.mViewRootManager.getBackgroundBlurDrawable();
                if (this.mCrossWindowBlurEnabledListener == null) {
                    this.mCrossWindowBlurEnabledListener = new jj2(this, 0);
                }
                this.mWindowManager.addCrossWindowBlurEnabledListener(this.mCrossWindowBlurEnabledListener);
                this.mViewRootManager.setBlurParams(createBlurParams());
                this.mViewRootManager.setBlurRadius(this.mBlurRadius);
                refreshCornerRadius();
                if (backgroundBlurDrawable != null) {
                    backgroundBlurDrawable.setAlpha((int) (this.mTargetView.getAlpha() * 255.0f));
                    this.mTargetView.setBackground(backgroundBlurDrawable);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Must setTargetView before applyBlurBackground");
        }
    }

    public boolean isMaterialBlurEnabled() {
        if (Settings.System.getInt(this.mContext.getContentResolver(), SYSTEM_MATERIAL_BLUR_ENABLE, 0) == 1) {
            return true;
        }
        return false;
    }

    public void refreshCornerRadius() {
        this.mViewRootManager.setCornerRadius(this.mCornerRadiusTopLeft, this.mCornerRadiusTopRight, this.mCornerRadiusBottomLeft, this.mCornerRadiusBottomRight);
    }

    public void release() {
        Consumer<Boolean> consumer;
        if (this.mUseBackgroundBlur && (consumer = this.mCrossWindowBlurEnabledListener) != null) {
            this.mWindowManager.removeCrossWindowBlurEnabledListener(consumer);
        }
        this.mContext.getContentResolver().unregisterContentObserver(this.mBlurSettingObserver);
        COUILog.i(TAG, "release");
    }

    public void setBlendColorDark(float[] fArr) {
        this.mBlendColorDark = fArr;
    }

    public void setBlendColorLight(float[] fArr) {
        this.mBlendColorLight = fArr;
    }

    public COUIBackgroundBlurBuilder setBlurRadius(int i) {
        this.mBlurRadius = i;
        return this;
    }

    public COUIBackgroundBlurBuilder setCornerRadius(float f) {
        this.mCornerRadiusTopLeft = f;
        this.mCornerRadiusTopRight = f;
        this.mCornerRadiusBottomLeft = f;
        this.mCornerRadiusBottomRight = f;
        return this;
    }

    public void setMixColorDark(float[] fArr) {
        this.mMixColorDark = fArr;
    }

    public void setMixColorLight(float[] fArr) {
        this.mMixColorLight = fArr;
    }

    public COUIBackgroundBlurBuilder setRootView(View view) {
        this.mRootView = view;
        return this;
    }

    public COUIBackgroundBlurBuilder setSmoothWeight(float f) {
        this.mSmoothWeight = f;
        return this;
    }

    public COUIBackgroundBlurBuilder setTargetView(View view) {
        this.mTargetView = view;
        return this;
    }

    public COUIBackgroundBlurBuilder setUseBackgroundBlur(boolean z, AnimLevel animLevel) {
        return setUseBackgroundBlur(z, animLevel, this.mContext.getResources().getBoolean(R$bool.coui_blur_enable));
    }

    public boolean useBackgroundBlur() {
        return this.mUseBackgroundBlur;
    }

    public COUIBackgroundBlurBuilder setUseBackgroundBlur(boolean z, AnimLevel animLevel, boolean z2) {
        if (!ShadowUtils.checkOPlusViewElevationSDK() || !UIUtil.confirmLevelAnim(animLevel) || !z2) {
            Log.e(TAG, "Machines below V do not support setting blurred backgrounds or current animLevel is too low or is in third party theme");
            this.mUseBackgroundBlur = false;
        } else {
            this.mUseBackgroundBlur = z;
        }
        return this;
    }

    public COUIBackgroundBlurBuilder setCornerRadius(float f, float f2, float f3, float f4) {
        this.mCornerRadiusTopLeft = f;
        this.mCornerRadiusTopRight = f2;
        this.mCornerRadiusBottomLeft = f3;
        this.mCornerRadiusBottomRight = f4;
        return this;
    }
}
