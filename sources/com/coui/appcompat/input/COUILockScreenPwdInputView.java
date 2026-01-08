package com.coui.appcompat.input;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.CheckBox;
import androidx.annotation.NonNull;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.edittext.COUIInputView;
import com.coui.appcompat.roundRect.COUIShapePath;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.graphics.OplusOutlineAdapter;
import com.oplus.graphics.OplusPathAdapter;
import com.support.input.R$attr;
import com.support.input.R$color;
import com.support.input.R$dimen;
import com.support.input.R$drawable;
import com.support.input.R$id;
import com.support.input.R$layout;

/* loaded from: classes5.dex */
public class COUILockScreenPwdInputView extends COUIInputView {
    public static final int DEFAULT_MAX_INPUT_COUNT = 16;
    public static final int DEFAULT_MIN_INPUT_COUNT = 6;
    private static final float HALF_HEIGHT = 2.0f;
    private static final float INNER_SHADOW_DX = 0.0f;
    private static final float INNER_SHADOW_DY_1 = -8.0f;
    private static final float INNER_SHADOW_DY_2 = 2.0f;
    private static final float INNER_SHADOW_RADIUS_1 = 32.0f;
    private static final float INNER_SHADOW_RADIUS_2 = 8.0f;
    private static final float INNER_SHADOW_STROKE_WIDTH_1 = 20.0f;
    private static final float INNER_SHADOW_STROKE_WIDTH_2 = 12.0f;
    private final int DEFAULT_SCREEN_WIDTH_DP;
    private final int INPUT_LOCK_SCREEN_PWD_EDIT_MARGIN;
    private final Path mBackgroundPath;
    private int mBorderLineColor;
    private Paint mBorderPaint;
    private float mButtonBorderWidth;
    private int mDefaultInputLockScreenPwdWidth;
    private Bitmap mInnerShadowBitmap;
    private InnerShadowHelper mInnerShadowHelper;
    private final RectF mInputViewRect;
    private View mLockScreenPwdCard;
    private int mLowerInnerShadowColor;
    private int mMinInputCount;
    private final Rect mOplusOutLineRect;
    private OplusOutlineAdapter mOplusOutline;
    private int mScenesMode;
    private SmoothRoundCornerHelper mSmoothRoundCornerHelper;
    private TextWatcher mTextWatcher;
    private int mUpperInnerShadowColor;

    /* loaded from: classes5.dex */
    public final class SmoothRoundCornerHelper {
        private OplusPathAdapter mPathAdapter;
        private final int mSmoothType;

        public SmoothRoundCornerHelper() {
            this.mPathAdapter = null;
            int smoothStyleType = RoundCornerUtil.getSmoothStyleType();
            this.mSmoothType = smoothStyleType;
            if (smoothStyleType == 1) {
                this.mPathAdapter = new OplusPathAdapter(COUILockScreenPwdInputView.this.mBackgroundPath, smoothStyleType);
            }
        }

        public OplusPathAdapter getPathAdapter() {
            return this.mPathAdapter;
        }

        public int getSmoothType() {
            return this.mSmoothType;
        }

        public void updatePath(RectF rectF, float f) {
            COUIShapePath.getRoundRectPath(COUILockScreenPwdInputView.this.mBackgroundPath, rectF, f);
        }
    }

    public COUILockScreenPwdInputView(Context context) {
        this(context, null);
    }

    private void addSmoothRoundRect(RectF rectF) {
        float height = rectF.height() / 2.0f;
        if (this.mSmoothRoundCornerHelper == null) {
            this.mSmoothRoundCornerHelper = new SmoothRoundCornerHelper();
        }
        int smoothType = this.mSmoothRoundCornerHelper.getSmoothType();
        if (smoothType == 0) {
            this.mBackgroundPath.reset();
            this.mSmoothRoundCornerHelper.updatePath(rectF, height);
        } else if (smoothType != 1) {
            this.mBackgroundPath.reset();
            this.mBackgroundPath.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CCW);
        } else {
            OplusPathAdapter pathAdapter = this.mSmoothRoundCornerHelper.getPathAdapter();
            this.mBackgroundPath.reset();
            pathAdapter.addSmoothRoundRect(rectF.left, rectF.top, rectF.right, rectF.bottom, height, height, Path.Direction.CCW);
        }
    }

    private void clipInputView() {
        setOutlineProvider(new ViewOutlineProvider() { // from class: com.coui.appcompat.input.COUILockScreenPwdInputView.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                if (RoundCornerUtil.getSmoothStyleType() != 1) {
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((float) view.getHeight()) / 2.0f);
                    return;
                }
                if (COUILockScreenPwdInputView.this.mOplusOutline == null) {
                    COUILockScreenPwdInputView.this.mOplusOutline = new OplusOutlineAdapter(outline, 1);
                }
                COUILockScreenPwdInputView.this.mOplusOutLineRect.set(0, 0, view.getWidth(), view.getHeight());
                float scaleY = view.getScaleY();
                COUILockScreenPwdInputView.this.mOplusOutline.setSmoothRoundRect(COUILockScreenPwdInputView.this.mOplusOutLineRect, (scaleY * ((float) view.getHeight())) / 2.0f);
            }
        });
        setClipToOutline(true);
    }

    private void drawInnerBorder(Canvas canvas) {
        int save = canvas.save();
        if (this.mBorderPaint == null) {
            Paint paint = new Paint();
            this.mBorderPaint = paint;
            paint.setColor(this.mBorderLineColor);
            this.mBorderPaint.setStyle(Paint.Style.STROKE);
            this.mBorderPaint.setStrokeWidth(this.mButtonBorderWidth * 2.0f);
        }
        canvas.drawPath(this.mBackgroundPath, this.mBorderPaint);
        canvas.restoreToCount(save);
    }

    private void drawInnerShadow(Canvas canvas) {
        int save = canvas.save();
        canvas.drawBitmap(this.mInnerShadowBitmap, 0.0f, 0.0f, (Paint) null);
        canvas.restoreToCount(save);
    }

    private void initAttr() {
        this.mDefaultInputLockScreenPwdWidth = getResources().getDimensionPixelOffset(R$dimen.coui_input_lock_screen_pwd_setting_width);
        this.mLockScreenPwdCard = findViewById(R$id.lock_screen_pwd_card);
        getEditText().setVerticalScrollBarEnabled(false);
        COUIChangeTextUtil.adaptFontSize(getEditText(), 3);
        Resources resources = getContext().getResources();
        this.mBorderLineColor = resources.getColor(R$color.coui_input_lock_screen_border_color);
        this.mButtonBorderWidth = resources.getDimension(R$dimen.coui_input_lock_screen_border_width);
        this.mUpperInnerShadowColor = resources.getColor(R$color.coui_input_lock_screen_upper_inner_shadow_color);
        this.mLowerInnerShadowColor = resources.getColor(R$color.coui_input_lock_screen_lower_inner_shadow_color);
    }

    private void initInnerShadowBitmap() {
        InnerShadowHelper innerShadowHelper = this.mInnerShadowHelper;
        if (innerShadowHelper == null) {
            this.mInnerShadowHelper = new InnerShadowHelper(getWidth(), getHeight());
        } else {
            innerShadowHelper.reset();
        }
        this.mInnerShadowHelper.addInnerShadowLayer(INNER_SHADOW_RADIUS_1, 0.0f, INNER_SHADOW_DY_1, this.mUpperInnerShadowColor, 0, 20.0f, this.mBackgroundPath);
        this.mInnerShadowHelper.addInnerShadowLayer(8.0f, 0.0f, 2.0f, this.mLowerInnerShadowColor, 0, 12.0f, this.mBackgroundPath);
        this.mInnerShadowBitmap = this.mInnerShadowHelper.createInnerShadowBitmap();
    }

    public void append(String str) {
        this.mEditText.append(str);
    }

    public void cropBeyondFont() {
        int i;
        String couiEditTexttNoEllipsisText = this.mEditText.getCouiEditTexttNoEllipsisText();
        if (this.mMaxCount > 0 && this.mEditText.getText() != null && couiEditTexttNoEllipsisText.length() > (i = this.mMaxCount)) {
            this.mEditText.setText(couiEditTexttNoEllipsisText.subSequence(0, i));
        }
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public int getEdittextPaddingBottom() {
        return getResources().getDimensionPixelSize(R$dimen.coui_input_lock_screen_pwd_title_padding_bottom);
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public int getEdittextPaddingEnd() {
        return this.mButtonLayout.getWidth();
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public int getEdittextPaddingTop() {
        return getResources().getDimensionPixelSize(R$dimen.coui_input_lock_screen_pwd_title_padding_top);
    }

    public int getInputCount() {
        String couiEditTexttNoEllipsisText = this.mEditText.getCouiEditTexttNoEllipsisText();
        if (this.mEditText.getText() == null || couiEditTexttNoEllipsisText.length() <= 0) {
            return 0;
        }
        return couiEditTexttNoEllipsisText.length();
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public int getLayoutResId() {
        return R$layout.coui_input_lock_screen_pwd_view;
    }

    public int getMinInputCount() {
        return this.mMinInputCount;
    }

    @Deprecated
    public View getmLockScreenPwdCard() {
        return this.mLockScreenPwdCard;
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public COUIEditText instanceCOUIEditText(Context context, AttributeSet attributeSet) {
        if (this.mScenesMode == 1) {
            return new COUIEditText(context, attributeSet, R$attr.COUICardLockScreenPwdInputStyleEditDesktop);
        }
        return new COUIEditText(context, attributeSet, R$attr.COUICardLockScreenPwdInputStyleEdit);
    }

    public void lazyInitInputView(AttributeSet attributeSet, int i) {
        this.mScenesMode = i;
        lazyInit(getContext(), attributeSet);
        initAttr();
        clipInputView();
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        if (this.mScenesMode == 1 && UIUtil.confirmLevelAnim(UIUtil.ANIM_LEVEL_SUPPORT_BLUR_MIN)) {
            drawInnerBorder(canvas);
            drawInnerShadow(canvas);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        RectF rectF = this.mInputViewRect;
        rectF.right = (float) i;
        rectF.bottom = (float) i2;
        addSmoothRoundRect(rectF);
        if (this.mScenesMode == 1 && UIUtil.confirmLevelAnim(UIUtil.ANIM_LEVEL_SUPPORT_BLUR_MIN)) {
            initInnerShadowBitmap();
        }
    }

    public void removeLastInputText() {
        String couiEditTexttNoEllipsisText = this.mEditText.getCouiEditTexttNoEllipsisText();
        if (this.mEditText.getText() != null && couiEditTexttNoEllipsisText.length() > 0) {
            this.mEditText.setText(couiEditTexttNoEllipsisText.subSequence(0, couiEditTexttNoEllipsisText.length() - 1));
        }
    }

    public void setCheckBoxImageResourceDesktop() {
        ((CheckBox) findViewById(R$id.checkbox_password)).setButtonDrawable(R$drawable.coui_edittext_password_icon_desktop);
    }

    @Deprecated
    public void setDefaultInputLockScreenPwdWidth(int i) {
        this.mDefaultInputLockScreenPwdWidth = i;
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public void setEnableInputCount(boolean z) {
        this.mEnableInputCount = z;
        cropBeyondFont();
        handleWithCount();
    }

    public void setInputType(int i) {
        if (this.mInputType != i) {
            this.mInputType = i;
            handleWithPassword();
        }
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public void setMaxCount(int i) {
        this.mMaxCount = i;
        cropBeyondFont();
        handleWithCount();
    }

    public void setMinInputCount(int i) {
        this.mMinInputCount = i;
    }

    public COUILockScreenPwdInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUILockScreenPwdInputView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.DEFAULT_SCREEN_WIDTH_DP = 360;
        this.INPUT_LOCK_SCREEN_PWD_EDIT_MARGIN = getResources().getDimensionPixelOffset(R$dimen.coui_input_lock_screen_pwd_edit_margin);
        this.mOplusOutLineRect = new Rect();
        this.mBackgroundPath = new Path();
        this.mInputViewRect = new RectF();
        this.mMinInputCount = 6;
        this.mScenesMode = 0;
        this.mSmoothRoundCornerHelper = null;
        this.mBorderLineColor = 0;
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public void handleWithCountTextView() {
    }

    @Deprecated
    public void updateCardWidth() {
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public void nowInit(Context context, AttributeSet attributeSet) {
    }
}
