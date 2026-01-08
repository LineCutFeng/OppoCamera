package com.coui.appcompat.chip;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.TextView;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.chip.COUIChipGroup;
import com.coui.appcompat.chip.COUIChipGroupEditText;
import com.coui.appcompat.edittext.COUIEditText;
import com.support.appcompat.R$style;

/* loaded from: classes5.dex */
public class COUIChipGroupEditText extends COUIEditText implements COUIChipGroup.IChipGroupAnimator {
    private static final int MIN_WIDTH = 10;
    private final COUIChipGroup.IChipGroupAnimator mChipGroupAnimator = new ChipGroupAnimatorImpl(this);
    private float mTextLength = 0.0f;

    public COUIChipGroupEditText(Context context) {
        super(context);
        init();
    }

    private void init() {
        setPadding(0, 0, 0, 0);
        setTextAppearance(getContext(), R$style.couiTextAppearanceBodyL);
        setMinimumHeight(0);
        setImeOptions(6);
        setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.oplus.aiunit.vision.dk2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return COUIChipGroupEditText.this.lambda$init$0(textView, i, keyEvent);
            }
        });
        setBackground(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean lambda$init$0(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6 && i != 0) {
            return false;
        }
        requestFocus();
        return true;
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
    public void bindController(COUIChipGroup cOUIChipGroup) {
        this.mChipGroupAnimator.bindController(cOUIChipGroup);
    }

    public void ensureMinWidth() {
        setMinWidth(10);
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
    public void forceFinishAllAnimation() {
        this.mChipGroupAnimator.forceFinishAllAnimation();
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
    public void getDrawingBounds(RectF rectF) {
        this.mChipGroupAnimator.getDrawingBounds(rectF);
    }

    public int getEdittextMinWidth() {
        return 10;
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
    public boolean isChipAnimationRunning() {
        return this.mChipGroupAnimator.isChipAnimationRunning();
    }

    @Override // com.coui.appcompat.edittext.COUIEditText, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Editable editableText = getEditableText();
        if (editableText != null) {
            this.mTextLength = getPaint().measureText(editableText.toString());
        }
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
    public void resetChipGroupAnimations() {
        this.mChipGroupAnimator.resetChipGroupAnimations();
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
    public void unbindController() {
        this.mChipGroupAnimator.unbindController();
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
    public void updateAttachState(boolean z, boolean z2) {
        this.mChipGroupAnimator.updateAttachState(z, z2);
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
    public void updateChipRealBounds(int i, int i2, int i3, int i4) {
        this.mChipGroupAnimator.updateChipRealBounds(i, i2, i3, i4);
    }

    public COUIChipGroupEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public COUIChipGroupEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    /* loaded from: classes5.dex */
    public static class ChipGroupAnimatorImpl implements COUIChipGroup.IChipGroupAnimator {
        private COUIChipGroup mController;
        private COUISpringAnimation mHorizontalAnimation;
        private final COUIChipGroupEditText mHost;
        private final RectF mDrawingBounds = new RectF();
        private final RectF mRealBounds = new RectF();

        public ChipGroupAnimatorImpl(COUIChipGroupEditText cOUIChipGroupEditText) {
            this.mHost = cOUIChipGroupEditText;
            initAnimation();
        }

        private void initAnimation() {
            AnonymousClass1 r0 = new FloatPropertyCompat<ChipGroupAnimatorImpl>("ChipGroupAnimatorImpl") { // from class: com.coui.appcompat.chip.COUIChipGroupEditText.ChipGroupAnimatorImpl.1
                public float getValue(ChipGroupAnimatorImpl chipGroupAnimatorImpl) {
                    return chipGroupAnimatorImpl.getX();
                }

                public void setValue(ChipGroupAnimatorImpl chipGroupAnimatorImpl, float f) {
                    chipGroupAnimatorImpl.setX(f);
                }
            };
            COUISpringForce cOUISpringForce = new COUISpringForce();
            cOUISpringForce.setResponse(0.3f);
            cOUISpringForce.setBounce(0.0f);
            COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(this, r0);
            this.mHorizontalAnimation = cOUISpringAnimation;
            cOUISpringAnimation.setSpring(cOUISpringForce);
        }

        private void updateRealBounds(int i, int i2, int i3, int i4) {
            RectF rectF = this.mRealBounds;
            float f = (float) i;
            if (rectF.left != f || rectF.top != ((float) i2) || rectF.right != ((float) i3) || rectF.bottom != ((float) i4)) {
                Editable editableText = this.mHost.getEditableText();
                if (editableText != null) {
                    this.mHost.getPaint().measureText(editableText.toString());
                }
                if (!this.mRealBounds.isEmpty() && 0.0f == this.mHost.mTextLength) {
                    RectF rectF2 = this.mRealBounds;
                    if (rectF2.top == ((float) i2)) {
                        if (!(rectF2.left == f || this.mDrawingBounds.left == f)) {
                            this.mHorizontalAnimation.animateToFinalPosition(f);
                            this.mHost.setX(this.mDrawingBounds.left);
                        }
                        this.mRealBounds.set(f, (float) i2, (float) i3, (float) i4);
                    }
                }
                this.mDrawingBounds.set(f, (float) i2, (float) i3, (float) i4);
                this.mHost.setX(this.mDrawingBounds.left);
                this.mRealBounds.set(f, (float) i2, (float) i3, (float) i4);
            }
        }

        @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
        public void bindController(COUIChipGroup cOUIChipGroup) {
            if (this.mController == null) {
                this.mController = cOUIChipGroup;
            }
        }

        @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
        public void forceFinishAllAnimation() {
            if (this.mHorizontalAnimation.canSkipToEnd()) {
                this.mHorizontalAnimation.skipToEnd();
            }
        }

        @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
        public void getDrawingBounds(RectF rectF) {
            rectF.set(this.mDrawingBounds);
        }

        public float getX() {
            return this.mDrawingBounds.left;
        }

        @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
        public boolean isChipAnimationRunning() {
            return this.mHorizontalAnimation.isRunning();
        }

        @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
        public void resetChipGroupAnimations() {
            this.mHorizontalAnimation.cancel();
            this.mHost.setTranslationX(0.0f);
        }

        public void setX(float f) {
            RectF rectF = this.mDrawingBounds;
            rectF.offsetTo(f, rectF.top);
            this.mHost.setX(this.mDrawingBounds.left);
        }

        @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
        public void unbindController() {
            this.mHorizontalAnimation.cancel();
            this.mHost.setTranslationX(0.0f);
            this.mRealBounds.setEmpty();
            this.mDrawingBounds.setEmpty();
            this.mController = null;
        }

        @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
        public void updateChipRealBounds(int i, int i2, int i3, int i4) {
            updateRealBounds(i, i2, i3, i4);
        }

        @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
        public void updateAttachState(boolean z, boolean z2) {
        }
    }
}
