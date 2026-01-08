package com.coui.appcompat.input;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.edittext.COUIInputView;
import com.coui.appcompat.input.LightEffectHelper;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.aiunit.vision.ok2;
import com.oplus.aiunit.vision.pk2;
import com.oplus.aiunit.vision.qk2;
import com.oplus.graphics.OplusOutlineAdapter;
import com.support.appcompat.R$attr;
import com.support.input.R$color;
import com.support.input.R$dimen;
import com.support.input.R$drawable;
import com.support.input.R$id;
import com.support.input.R$layout;
import com.support.input.R$styleable;

/* loaded from: classes5.dex */
public class COUILockScreenPwdInputLayout extends ConstraintLayout {
    public static final int DESKTOP = 1;
    private static final float GRADIENT_COLOR_STOP_END = 1.0f;
    private static final float GRADIENT_COLOR_STOP_START = 0.0f;
    private static final float GRADIENT_INNER_STOP_1 = 0.7f;
    private static final float GRADIENT_OUTER_STOP_1 = 0.3f;
    private static final float GRADIENT_OUTER_STOP_2 = 0.6f;
    private static final float GRADIENT_OUTER_STOP_3 = 0.8f;
    private static final float HALF_HEIGHT = 2.0f;
    private static final float INNER_SHADOW_DX = 0.0f;
    private static final float INNER_SHADOW_DY_1 = -8.0f;
    private static final float INNER_SHADOW_DY_2 = 2.0f;
    private static final float INNER_SHADOW_RADIUS_1 = 32.0f;
    private static final float INNER_SHADOW_RADIUS_2 = 8.0f;
    private static final float INNER_SHADOW_STROKE_WIDTH_1 = 20.0f;
    private static final float INNER_SHADOW_STROKE_WIDTH_2 = 12.0f;
    public static final int INPUT_VIEW_TRANSPARENT_BG_COLOR = R$color.coui_input_lock_screen_pwd_view_bg_color_desktop;
    public static final int SETTING = 0;
    public static final int SETTING1 = 2;
    private boolean mAllowNext;
    private int mBorderLineColor;
    private Paint mBorderPaint;
    private float mButtonBorderWidth;
    private COUIPressFeedbackHelper mButtonScaleHelper;
    private final Paint mClipPaint;
    private RadialGradient mGradient;
    private RadialGradient mGradient2;
    private int mInnerGradientColor1;
    private int mInnerGradientColor2;
    private Bitmap mInnerShadowBitmap;
    private InnerShadowHelper mInnerShadowHelper;
    private Matrix mInnerShadowMatrix;
    private COUILockScreenPwdInputView mInputView;
    private final Path mInputViewPath;
    private float mLightEffectAlpha;
    private LightEffectHelper mLightEffectHelper;
    private final Path mLightEffectPath;
    private float mLightShaderRadius;
    private int mLowerInnerShadowColor;
    private ImageView mNextIcon;
    private NextIconCheckListener mNextIconCheckListener;
    private final Path mNextIconPath;
    private float mNextIconRadius;
    private COUIInputView.OnEditTextChangeListener mOnEditTextChangeListener;
    private final Rect mOplusOutLineRect;
    private OplusOutlineAdapter mOplusOutline;
    private int mOuterGradientColor1;
    private int mOuterGradientColor2;
    private int mOuterGradientColor3;
    private boolean mRefreshLightEffectPath;
    private int mScenesMode;
    private int mUpperInnerShadowColor;

    /* loaded from: classes5.dex */
    public interface NextIconCheckListener {
        void checkedPwd(String str);
    }

    public COUILockScreenPwdInputLayout(Context context) {
        this(context, null);
    }

    private void changeNextTransparentImageResource(boolean z) {
        if (this.mAllowNext != z) {
            this.mAllowNext = z;
            if (z && this.mScenesMode == 1) {
                setAllowNextDesktopBackground();
            } else if (!z && this.mScenesMode == 1) {
                setNormalNextDesktopBackground();
            } else if (z) {
                setAllowNextSettingBackground();
            } else {
                setNormalNextSettingBackground();
            }
        }
    }

    /* access modifiers changed from: private */
    public void clipNextIconView() {
        ImageView imageView = this.mNextIcon;
        if (imageView != null) {
            imageView.setOutlineProvider(new ViewOutlineProvider() { // from class: com.coui.appcompat.input.COUILockScreenPwdInputLayout.1
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    if (RoundCornerUtil.getSmoothStyleType() != 1) {
                        outline.setRoundRect(0, 0, (int) (view.getScaleX() * ((float) view.getWidth())), (int) (view.getScaleY() * ((float) view.getHeight())), (view.getScaleY() * ((float) view.getHeight())) / 2.0f);
                    } else {
                        if (COUILockScreenPwdInputLayout.this.mOplusOutline == null) {
                            COUILockScreenPwdInputLayout.this.mOplusOutline = new OplusOutlineAdapter(outline, 1);
                        }
                        COUILockScreenPwdInputLayout.this.mOplusOutLineRect.set(0, 0, (int) (view.getScaleX() * ((float) view.getWidth())), (int) (view.getScaleY() * ((float) view.getHeight())));
                        float scaleY = view.getScaleY();
                        COUILockScreenPwdInputLayout.this.mOplusOutline.setSmoothRoundRect(COUILockScreenPwdInputLayout.this.mOplusOutLineRect, (scaleY * ((float) view.getHeight())) / 2.0f);
                    }
                    outline.setRoundRect(0, 0, (int) (view.getScaleX() * ((float) view.getWidth())), (int) (view.getScaleY() * ((float) view.getHeight())), (view.getScaleY() * ((float) view.getHeight())) / 2.0f);
                }
            });
            this.mNextIcon.setClipToOutline(true);
        }
    }

    private void drawInnerBorder(Canvas canvas, Path path) {
        int save = canvas.save();
        canvas.clipPath(path);
        if (this.mBorderPaint == null) {
            Paint paint = new Paint(1);
            this.mBorderPaint = paint;
            paint.setColor(this.mBorderLineColor);
            this.mBorderPaint.setStyle(Paint.Style.STROKE);
            this.mBorderPaint.setStrokeWidth(this.mButtonBorderWidth * 2.0f);
        }
        canvas.drawPath(path, this.mBorderPaint);
        canvas.restoreToCount(save);
    }

    private void drawInnerShadow(Canvas canvas) {
        float right = ((float) (this.mNextIcon.getRight() + this.mNextIcon.getLeft())) / 2.0f;
        float bottom = ((float) (this.mNextIcon.getBottom() + this.mNextIcon.getTop())) / 2.0f;
        float scaleY = (this.mNextIcon.getScaleY() * ((float) this.mNextIcon.getMeasuredHeight())) / 2.0f;
        int save = canvas.save();
        Matrix matrix = this.mInnerShadowMatrix;
        if (matrix == null) {
            this.mInnerShadowMatrix = new Matrix();
        } else {
            matrix.reset();
        }
        this.mInnerShadowMatrix.postScale(this.mNextIcon.getScaleY(), this.mNextIcon.getScaleY());
        this.mInnerShadowMatrix.postTranslate(right - scaleY, bottom - scaleY);
        canvas.drawBitmap(this.mInnerShadowBitmap, this.mInnerShadowMatrix, null);
        canvas.clipPath(this.mNextIconPath);
        canvas.restoreToCount(save);
    }

    private void drawLightEffect(Canvas canvas) {
        if (this.mLightEffectAlpha > 0.0f) {
            refreshLightEffectPaths();
            canvas.save();
            this.mLightEffectHelper.drawLightEffect(canvas, this.mNextIcon.getScaleX(), this.mLightEffectPath, this.mClipPaint, ((float) (this.mNextIcon.getRight() + this.mNextIcon.getLeft())) / 2.0f, ((float) (this.mNextIcon.getBottom() + this.mNextIcon.getTop())) / 2.0f);
            canvas.restore();
        }
    }

    private void ensureButtonScaleAnimator() {
        if (this.mButtonScaleHelper == null) {
            COUIPressFeedbackHelper cOUIPressFeedbackHelper = new COUIPressFeedbackHelper(this.mNextIcon);
            this.mButtonScaleHelper = cOUIPressFeedbackHelper;
            cOUIPressFeedbackHelper.setCallback(new COUIPressFeedbackHelper.COUIPressFeedbackHelperCallback() { // from class: com.coui.appcompat.input.COUILockScreenPwdInputLayout.3
                @Override // com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper.COUIPressFeedbackHelperCallback
                public void onScaleUpdate(float f) {
                    if (COUILockScreenPwdInputLayout.this.mScenesMode == 1 && COUILockScreenPwdInputLayout.this.mNextIcon.getVisibility() == 0 && UIUtil.confirmLevelAnim(UIUtil.ANIM_LEVEL_SUPPORT_BLUR_MIN)) {
                        COUILockScreenPwdInputLayout.this.clipNextIconView();
                    }
                    COUILockScreenPwdInputLayout.this.invalidate();
                }
            });
        }
    }

    private void ensureLightEffectAnimator() {
        if (this.mLightEffectHelper == null) {
            LightEffectHelper lightEffectHelper = new LightEffectHelper(this);
            this.mLightEffectHelper = lightEffectHelper;
            lightEffectHelper.setCallback(new LightEffectHelper.LightEffectHelperCallback() { // from class: com.coui.appcompat.input.COUILockScreenPwdInputLayout.2
                @Override // com.coui.appcompat.input.LightEffectHelper.LightEffectHelperCallback
                public void onInnerLightUpdate(float f) {
                    COUILockScreenPwdInputLayout.this.mLightEffectAlpha = f;
                }
            });
        }
    }

    private void executeLightEffectAnimator(boolean z) {
        ensureLightEffectAnimator();
        ensureButtonScaleAnimator();
        this.mLightEffectHelper.executeLightEffectAnimator(z);
        this.mButtonScaleHelper.executeFeedbackAnimator(z);
    }

    private void initAttr(Context context, AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUILockScreenPwdInputLayout, i, 0);
        boolean z = obtainStyledAttributes.getBoolean(R$styleable.COUILockScreenPwdInputLayout_couiEnableInputCount, false);
        int i2 = obtainStyledAttributes.getInt(R$styleable.COUILockScreenPwdInputLayout_couiInputMaxCount, 0);
        int i3 = obtainStyledAttributes.getInt(R$styleable.COUILockScreenPwdInputLayout_couiInputType, 2);
        this.mScenesMode = obtainStyledAttributes.getInt(R$styleable.COUILockScreenPwdInputLayout_couiIsScenesMode, 0);
        int i4 = obtainStyledAttributes.getInt(R$styleable.COUILockScreenPwdInputLayout_couiInputMinCount, 6);
        obtainStyledAttributes.recycle();
        COUILockScreenPwdInputView cOUILockScreenPwdInputView = (COUILockScreenPwdInputView) findViewById(R$id.coui_lock_screen_pwd_input_view);
        this.mInputView = cOUILockScreenPwdInputView;
        cOUILockScreenPwdInputView.lazyInitInputView(attributeSet, this.mScenesMode);
        this.mInputView.setInputType(i3);
        this.mInputView.setEnableInputCount(z);
        this.mNextIcon = (ImageView) findViewById(R$id.iv_intput_next);
        Resources resources = context.getResources();
        this.mBorderLineColor = resources.getColor(R$color.coui_input_lock_screen_border_color);
        this.mButtonBorderWidth = resources.getDimension(R$dimen.coui_input_lock_screen_border_width);
        this.mLightShaderRadius = (float) resources.getDimensionPixelOffset(R$dimen.coui_input_lock_screen_light_shader_radius);
        this.mUpperInnerShadowColor = resources.getColor(R$color.coui_input_lock_screen_upper_inner_shadow_color);
        this.mLowerInnerShadowColor = resources.getColor(R$color.coui_input_lock_screen_lower_inner_shadow_color);
        this.mOuterGradientColor1 = resources.getColor(R$color.coui_input_lock_screen_outer_gradient_color_1);
        this.mOuterGradientColor2 = resources.getColor(R$color.coui_input_lock_screen_outer_gradient_color_2);
        this.mOuterGradientColor3 = resources.getColor(R$color.coui_input_lock_screen_outer_gradient_color_3);
        this.mInnerGradientColor1 = resources.getColor(R$color.coui_input_lock_screen_inner_gradient_color_1);
        this.mInnerGradientColor2 = resources.getColor(R$color.coui_input_lock_screen_inner_gradient_color_2);
        initInputCountSetting(i2, i4);
        initListener();
        initScenesModeUI(context);
        COUIDarkModeUtil.setForceDarkAllow(this, false);
    }

    private void initInnerShadowBitmap() {
        this.mNextIconPath.reset();
        float measuredHeight = ((float) this.mNextIcon.getMeasuredHeight()) / 2.0f;
        this.mNextIconPath.addCircle(measuredHeight, measuredHeight, measuredHeight, Path.Direction.CCW);
        InnerShadowHelper innerShadowHelper = this.mInnerShadowHelper;
        if (innerShadowHelper == null) {
            this.mInnerShadowHelper = new InnerShadowHelper(this.mNextIcon.getMeasuredWidth(), this.mNextIcon.getMeasuredHeight());
        } else {
            innerShadowHelper.reset();
        }
        this.mInnerShadowHelper.addInnerShadowLayer(INNER_SHADOW_RADIUS_1, 0.0f, INNER_SHADOW_DY_1, this.mUpperInnerShadowColor, 0, 20.0f, this.mNextIconPath);
        this.mInnerShadowHelper.addInnerShadowLayer(8.0f, 0.0f, 2.0f, this.mLowerInnerShadowColor, 0, 12.0f, this.mNextIconPath);
        this.mInnerShadowBitmap = this.mInnerShadowHelper.createInnerShadowBitmap();
    }

    private void initInputCountSetting(int i, int i2) {
        if (i <= 0 || i2 <= 0 || i <= i2) {
            this.mInputView.setMaxCount(16);
            this.mInputView.setMinInputCount(6);
            return;
        }
        this.mInputView.setMaxCount(i);
        this.mInputView.setMinInputCount(i2);
    }

    private void initListener() {
        this.mNextIcon.setOnClickListener(new ok2(this, 0));
        if (this.mScenesMode == 1 && UIUtil.confirmLevelAnim(UIUtil.ANIM_LEVEL_SUPPORT_BLUR_MIN)) {
            this.mNextIcon.setOnTouchListener(new pk2(this, 0));
        }
        this.mInputView.setOnEditTextChangeListener(new qk2(this, 0));
    }

    private void initNextIconPath() {
        this.mNextIconPath.reset();
        int left = this.mNextIcon.getLeft();
        int top = this.mNextIcon.getTop();
        this.mNextIconPath.addCircle(((float) (this.mNextIcon.getRight() + left)) / 2.0f, ((float) (this.mNextIcon.getBottom() + top)) / 2.0f, (this.mNextIcon.getScaleY() * ((float) this.mNextIcon.getHeight())) / 2.0f, Path.Direction.CCW);
    }

    private void initRadialGradient(float f, float f2) {
        this.mGradient = new RadialGradient(f, f2, this.mLightShaderRadius, new int[]{0, this.mOuterGradientColor1, this.mOuterGradientColor2, this.mOuterGradientColor3, 0}, new float[]{0.0f, 0.3f, 0.6f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
        this.mGradient2 = new RadialGradient(f, f2, this.mNextIconRadius, new int[]{0, this.mInnerGradientColor1, this.mInnerGradientColor2}, new float[]{0.0f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
    }

    private void initScenesModeUI(Context context) {
        if (this.mScenesMode == 1) {
            clipNextIconView();
            if (!UIUtil.confirmLevelAnim(UIUtil.ANIM_LEVEL_SUPPORT_BLUR_MIN)) {
                ImageView imageView = this.mNextIcon;
                Context context2 = getContext();
                int i = R$color.coui_input_lock_screen_pwd_view_bg_color_desktop;
                imageView.setBackgroundColor(COUIContextUtil.getColor(context2, i));
                this.mInputView.setBackgroundColor(COUIContextUtil.getColor(context, i));
            } else {
                this.mNextIcon.setBackgroundColor(0);
                this.mInputView.setBackgroundColor(0);
            }
            this.mInputView.setCheckBoxImageResourceDesktop();
            COUIEditText editText = this.mInputView.getEditText();
            Resources resources = getResources();
            int i2 = com.support.appcompat.R$color.coui_color_label_on_color;
            editText.setTextColor(resources.getColor(i2, context.getTheme()));
            this.mInputView.getEditText().setEditTextColor(getResources().getColor(i2, context.getTheme()));
            setNormalNextDesktopBackground();
        } else {
            this.mInputView.setBackgroundColor(COUIContextUtil.getAttrColor(context, R$attr.couiColorCard));
        }
        if (!this.mInputView.isEnableInputCount() || this.mInputView.getInputCount() >= this.mInputView.getMinInputCount()) {
            changeNextTransparentImageResource(true);
        } else {
            changeNextTransparentImageResource(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$0(View view) {
        NextIconCheckListener nextIconCheckListener;
        if ((!this.mInputView.isEnableInputCount() || this.mInputView.getMinInputCount() <= this.mInputView.getInputCount()) && (nextIconCheckListener = this.mNextIconCheckListener) != null) {
            nextIconCheckListener.checkedPwd(this.mInputView.getEditText().getCouiEditTexttNoEllipsisText());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean lambda$initListener$1(View view, MotionEvent motionEvent) {
        if (this.mInputView.isEnableInputCount() && this.mInputView.getMinInputCount() > this.mInputView.getInputCount()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            executeLightEffectAnimator(true);
        } else if (action == 1) {
            executeLightEffectAnimator(false);
            view.performClick();
        } else if (action == 3) {
            executeLightEffectAnimator(false);
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$2(Editable editable) {
        if (this.mInputView.isEnableInputCount()) {
            if (this.mInputView.getMinInputCount() <= editable.length()) {
                changeNextTransparentImageResource(true);
            } else {
                changeNextTransparentImageResource(false);
            }
            if (editable.length() > this.mInputView.getMaxCount()) {
                this.mInputView.getEditText().setText(editable.subSequence(0, this.mInputView.getMaxCount()));
            }
        }
        COUIInputView.OnEditTextChangeListener onEditTextChangeListener = this.mOnEditTextChangeListener;
        if (onEditTextChangeListener != null) {
            onEditTextChangeListener.afterTextChange(editable);
        }
    }

    private void refreshLightEffectPaths() {
        if (this.mRefreshLightEffectPath) {
            float right = ((float) (this.mNextIcon.getRight() + this.mNextIcon.getLeft())) / 2.0f;
            float bottom = ((float) (this.mNextIcon.getBottom() + this.mNextIcon.getTop())) / 2.0f;
            initRadialGradient(right, bottom);
            this.mLightEffectHelper.updateLightShaderConfig(this.mNextIconRadius, this.mLightShaderRadius, this.mGradient2, this.mGradient);
            this.mInputViewPath.reset();
            this.mInputViewPath.addRoundRect((float) this.mInputView.getLeft(), (float) this.mInputView.getTop(), (float) this.mInputView.getRight(), (float) this.mInputView.getBottom(), ((float) this.mInputView.getHeight()) / 2.0f, ((float) this.mInputView.getHeight()) / 2.0f, Path.Direction.CCW);
            this.mLightEffectPath.reset();
            this.mLightEffectPath.addCircle(right, bottom, this.mLightShaderRadius, Path.Direction.CCW);
            this.mLightEffectPath.op(this.mInputViewPath, Path.Op.INTERSECT);
            this.mRefreshLightEffectPath = false;
        }
    }

    private void setAllowNextDesktopBackground() {
        this.mNextIcon.setImageResource(R$drawable.coui_input_lock_screen_pwd_next_desktop_src_allow);
    }

    private void setAllowNextSettingBackground() {
        this.mNextIcon.setImageResource(R$drawable.coui_input_lock_screen_pwd_next_src_allow);
        this.mNextIcon.setBackgroundResource(R$drawable.coui_input_lock_screen_pwd_next_bg);
    }

    private void setNormalNextDesktopBackground() {
        this.mNextIcon.setImageResource(R$drawable.coui_input_lock_screen_pwd_next_desktop_src);
    }

    private void setNormalNextSettingBackground() {
        this.mNextIcon.setBackgroundResource(R$drawable.coui_input_lock_screen_pwd_next_bg);
        this.mNextIcon.setImageResource(R$drawable.coui_input_lock_screen_pwd_next_src);
    }

    public void append(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.mInputView.append(str);
        }
    }

    public void clearInputText() {
        this.mInputView.getEditText().setCouiEditTexttNoEllipsisText("");
    }

    public void closeError() {
        if (this.mInputView.getEditText().isErrorState()) {
            this.mInputView.showError("");
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(@NonNull Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.mScenesMode == 1 && this.mNextIcon.getVisibility() == 0 && UIUtil.confirmLevelAnim(UIUtil.ANIM_LEVEL_SUPPORT_BLUR_MIN)) {
            initNextIconPath();
            drawInnerShadow(canvas);
            drawInnerBorder(canvas, this.mNextIconPath);
            drawLightEffect(canvas);
        }
    }

    public COUILockScreenPwdInputView getInputView() {
        return this.mInputView;
    }

    public int getLayoutResId() {
        return R$layout.coui_input_lock_screen_pwd_layout;
    }

    public ImageView getNextIconView() {
        return this.mNextIcon;
    }

    public boolean isErrorState() {
        return this.mInputView.getEditText().isErrorState();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.mScenesMode == 1 && this.mNextIcon.getVisibility() == 0 && UIUtil.confirmLevelAnim(UIUtil.ANIM_LEVEL_SUPPORT_BLUR_MIN)) {
            this.mLightShaderRadius = (((float) i) - (((float) this.mInputView.getMeasuredWidth()) / 2.0f)) - (((float) this.mNextIcon.getMeasuredWidth()) / 2.0f);
            this.mNextIconRadius = ((float) this.mNextIcon.getMeasuredWidth()) / 2.0f;
            this.mRefreshLightEffectPath = true;
            initInnerShadowBitmap();
        }
    }

    public void popupKeyboard() {
        this.mInputView.getEditText().setFocusable(true);
        this.mInputView.getEditText().setFocusableInTouchMode(true);
        this.mInputView.getEditText().requestFocus();
    }

    public void removeLastInputText() {
        this.mInputView.removeLastInputText();
    }

    public void setCOUIEditTextChangeListener(COUIInputView.OnEditTextChangeListener onEditTextChangeListener) {
        this.mOnEditTextChangeListener = onEditTextChangeListener;
    }

    public boolean setCOUIInputMaxCount(int i) {
        if (i <= 0 || i < this.mInputView.getMinInputCount()) {
            return false;
        }
        this.mInputView.setMaxCount(i);
        return true;
    }

    public boolean setCOUIInputMinCount(int i) {
        if (i <= 0 || i > this.mInputView.getMaxCount()) {
            return false;
        }
        this.mInputView.setMinInputCount(i);
        if (!this.mInputView.isEnableInputCount() || this.mInputView.getMinInputCount() <= this.mInputView.getInputCount()) {
            changeNextTransparentImageResource(true);
        } else {
            changeNextTransparentImageResource(false);
        }
        return true;
    }

    public void setCOUIInputType(int i) {
        this.mInputView.setInputType(i);
    }

    public void setNextIcOnClickListener(NextIconCheckListener nextIconCheckListener) {
        this.mNextIconCheckListener = nextIconCheckListener;
    }

    public void showError() {
        this.mInputView.showError("error");
    }

    public void withCOUILengthLimit(boolean z) {
        this.mInputView.setEnableInputCount(z);
        if (!this.mInputView.isEnableInputCount() || this.mInputView.getInputCount() >= this.mInputView.getMinInputCount()) {
            changeNextTransparentImageResource(true);
        } else {
            changeNextTransparentImageResource(false);
        }
    }

    public COUILockScreenPwdInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUILockScreenPwdInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mLightEffectPath = new Path();
        this.mInputViewPath = new Path();
        this.mNextIconPath = new Path();
        this.mOplusOutLineRect = new Rect();
        this.mClipPaint = new Paint(1);
        this.mScenesMode = 0;
        this.mAllowNext = false;
        this.mRefreshLightEffectPath = true;
        this.mBorderLineColor = 0;
        this.mLightEffectAlpha = 0.0f;
        LayoutInflater.from(getContext()).inflate(getLayoutResId(), (ViewGroup) this, true);
        initAttr(context, attributeSet, i);
    }
}
