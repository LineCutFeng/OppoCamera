package com.coui.appcompat.button;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.NonNull;
import com.coui.appcompat.button.listener.OnSizeChangeListener;
import com.coui.appcompat.button.listener.OnTextChangeListener;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.state.COUIViewStateController;
import com.coui.appcompat.state.PaddingProcessor;
import com.coui.appcompat.state.Processor;
import com.coui.appcompat.state.SizeProcessor;
import com.coui.appcompat.state.TextSizeProcessor;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.aiunit.vision.h31;
import com.oplus.aiunit.vision.krk;
import com.support.button.R$dimen;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class SingleButtonWrap extends COUIViewStateController implements OnTextChangeListener, OnSizeChangeListener {
    public static final int BUTTON_MAX_LINE;
    public static final int MULTI_LINE;
    public static final int SINGLE_LINE;
    private COUIButton mCOUIButton;
    private int mSmallPaddingStart;
    private int mType;
    private int mLargeButtonCurrentLines = 0;
    private Runnable setCOUIButtonRequestLayoutRunnable = new Runnable() { // from class: com.coui.appcompat.button.SingleButtonWrap.1
        @Override // java.lang.Runnable
        public void run() {
            if (SingleButtonWrap.this.mCOUIButton != null) {
                SingleButtonWrap.this.mCOUIButton.requestLayout();
            }
        }
    };

    @Target({ElementType.TYPE, ElementType.PARAMETER, ElementType.FIELD})
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes5.dex */
    public @interface Type {
        public static final int DescLarge;
        public static final int DescMedium;
        public static final int Large;
        public static final int Medium;
        public static final int PanelMedium;
        public static final int SingleCentralLarge;
        public static final int Small;
        public static final int TextLarge;
    }

    public SingleButtonWrap(@NonNull COUIButton cOUIButton, int i) {
        this.mType = 0;
        this.mSmallPaddingStart = 0;
        if (cOUIButton != null) {
            this.mCOUIButton = cOUIButton;
            cOUIButton.setDrawableRadius(-1);
            this.mCOUIButton.setIncludeFontPadding(false);
            this.mType = i;
            this.mCOUIButton.setOnSizeChangeListener(this);
            this.mCOUIButton.setOnTextChangeListener(this);
            this.mCOUIButton.setSingleLine(false);
            this.mCOUIButton.setMaxLines(2);
            this.mSmallPaddingStart = this.mCOUIButton.getContext().getResources().getDimensionPixelSize(R$dimen.coui_small_single_btn_padding_horizontal);
            initProcessor();
            setSmallButtonStateChange();
            LimitLargeButtonMaxWidth();
            return;
        }
        throw new IllegalArgumentException(getClass().getSimpleName().concat(": parameter is null!"));
    }

    private void LimitLargeButtonMaxWidth() {
        if (needLimitLargeButtonMaxWidth()) {
            this.mCOUIButton.setNeedLimitMaxWidth(true);
        } else {
            this.mCOUIButton.setNeedLimitMaxWidth(false);
        }
    }

    private static int dp2px(Context context, float f) {
        return Math.round(TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics()));
    }

    private static float getAdapterSize(Context context, int i, int i2) {
        return COUIChangeTextUtil.getSuitableFontSize((float) i, context.getResources().getConfiguration().fontScale, i2);
    }

    private int getButtonMaxHeight(COUIButton cOUIButton) {
        if (cOUIButton == null) {
            return 0;
        }
        int paddingTop = cOUIButton.getPaddingTop();
        return (cOUIButton.getPaddingBottom() + (paddingTop + (cOUIButton.getLineHeight() * 2))) - ((int) (((float) cOUIButton.getLineHeight()) - (((float) cOUIButton.getLineHeight()) / cOUIButton.getLineSpacingMultiplier())));
    }

    private List<Processor> getCentralLargeProcessor(Context context) {
        ArrayList arrayList = new ArrayList();
        int largeButtonWidth = getLargeButtonWidth(context);
        arrayList.add(new SizeProcessor.Builder(1).setHeight(-2).setWidth(largeButtonWidth).create());
        arrayList.add(new SizeProcessor.Builder(2).setHeight(-2).setWidth(largeButtonWidth).create());
        return arrayList;
    }

    private List<Processor> getDescMediumProcessor(Context context) {
        int i;
        ArrayList arrayList = new ArrayList();
        if (this.mType == 4) {
            i = context.getResources().getDimensionPixelSize(R$dimen.coui_medium_btn_width);
        } else {
            i = context.getResources().getDimensionPixelSize(R$dimen.coui_larger_btn_width);
        }
        if (COUIResponsiveUtils.isSmallScreen(context, context.getResources().getDisplayMetrics().widthPixels)) {
            if (this.mType == 7) {
                i = getLargeButtonWidth(context);
            } else {
                i = -1;
            }
        }
        arrayList.add(new SizeProcessor.Builder(1).setHeight(-2).setWidth(i).create());
        PaddingProcessor.Builder builder = new PaddingProcessor.Builder(1);
        Resources resources = context.getResources();
        int i2 = com.support.appcompat.R$dimen.coui_btn_desc_padding_vertical;
        PaddingProcessor.Builder paddingTop = builder.setPaddingBottom(resources.getDimensionPixelSize(i2)).setPaddingTop(context.getResources().getDimensionPixelSize(i2));
        Resources resources2 = context.getResources();
        int i3 = R$dimen.coui_btn_padding_horizontal;
        arrayList.add(paddingTop.setPaddingStart(resources2.getDimensionPixelSize(i3)).setPaddingEnd(context.getResources().getDimensionPixelSize(i3)).create());
        TextSizeProcessor.Builder builder2 = new TextSizeProcessor.Builder(1);
        Resources resources3 = context.getResources();
        int i4 = R$dimen.coui_btn_group_text_size;
        arrayList.add(builder2.setTextSize(getAdapterSize(context, resources3.getDimensionPixelSize(i4), 4)).setSizeType(2.0f).create());
        arrayList.add(new SizeProcessor.Builder(2).setHeight(-2).setWidth(i).create());
        arrayList.add(new PaddingProcessor.Builder(2).setPaddingBottom(context.getResources().getDimensionPixelSize(i2)).setPaddingTop(context.getResources().getDimensionPixelSize(i2)).setPaddingStart(context.getResources().getDimensionPixelSize(i3)).setPaddingEnd(context.getResources().getDimensionPixelSize(i3)).create());
        arrayList.add(new TextSizeProcessor.Builder(2).setTextSize(getAdapterSize(context, context.getResources().getDimensionPixelSize(i4), 4)).setSizeType(2.0f).create());
        return arrayList;
    }

    private int getLargeButtonWidth(Context context) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.coui_larger_btn_width);
        if (!COUIResponsiveUtils.isSmallScreen(context, context.getResources().getDisplayMetrics().widthPixels) || this.mCOUIButton == null) {
            return dimensionPixelSize;
        }
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(com.support.appcompat.R$dimen.coui_single_larger_btn_width);
        if (UIUtil.getScreenWidthMetrics(context) >= context.getResources().getDimensionPixelSize(R$dimen.coui_single_larger_window_screen)) {
            return dimensionPixelSize2;
        }
        return -1;
    }

    private List<Processor> getLargeProcessor(Context context) {
        ArrayList arrayList = new ArrayList();
        int largeButtonWidth = getLargeButtonWidth(context);
        arrayList.add(new SizeProcessor.Builder(1).setHeight(-2).setWidth(largeButtonWidth).create());
        arrayList.add(new SizeProcessor.Builder(2).setHeight(-2).setWidth(largeButtonWidth).create());
        PaddingProcessor.Builder paddingTop = new PaddingProcessor.Builder(1).setPaddingBottom(dp2px(context, 12.0f)).setPaddingTop(dp2px(context, 12.0f));
        Resources resources = context.getResources();
        int i = R$dimen.coui_btn_padding_horizontal;
        arrayList.add(paddingTop.setPaddingStart(resources.getDimensionPixelSize(i)).setPaddingEnd(context.getResources().getDimensionPixelSize(i)).create());
        arrayList.add(new PaddingProcessor.Builder(2).setPaddingBottom(dp2px(context, 6.0f)).setPaddingTop(dp2px(context, 6.0f)).setPaddingStart(context.getResources().getDimensionPixelSize(i)).setPaddingEnd(context.getResources().getDimensionPixelSize(i)).create());
        TextSizeProcessor.Builder builder = new TextSizeProcessor.Builder(1);
        Resources resources2 = context.getResources();
        int i2 = R$dimen.coui_btn_group_text_size;
        arrayList.add(builder.setTextSize(getAdapterSize(context, resources2.getDimensionPixelSize(i2), 4)).setSizeType(2.0f).create());
        arrayList.add(new TextSizeProcessor.Builder(2).setTextSize(getAdapterSize(context, context.getResources().getDimensionPixelSize(i2), 4)).setSizeType(2.0f).create());
        return arrayList;
    }

    private List<Processor> getMediumProcessor(Context context) {
        ArrayList arrayList = new ArrayList();
        SizeProcessor.Builder height = new SizeProcessor.Builder(1).setHeight(-2);
        Resources resources = context.getResources();
        int i = R$dimen.coui_medium_btn_width;
        arrayList.add(height.setWidth(resources.getDimensionPixelSize(i)).create());
        PaddingProcessor.Builder paddingTop = new PaddingProcessor.Builder(1).setPaddingBottom(dp2px(context, 12.0f)).setPaddingTop(dp2px(context, 12.0f));
        Resources resources2 = context.getResources();
        int i2 = R$dimen.coui_btn_padding_horizontal;
        arrayList.add(paddingTop.setPaddingStart(resources2.getDimensionPixelSize(i2)).setPaddingEnd(context.getResources().getDimensionPixelSize(i2)).create());
        TextSizeProcessor.Builder builder = new TextSizeProcessor.Builder(1);
        Resources resources3 = context.getResources();
        int i3 = R$dimen.coui_btn_group_text_size;
        arrayList.add(builder.setTextSize(getAdapterSize(context, resources3.getDimensionPixelSize(i3), 4)).setSizeType(2.0f).create());
        arrayList.add(new SizeProcessor.Builder(2).setHeight(-2).setWidth(context.getResources().getDimensionPixelSize(i)).create());
        arrayList.add(new PaddingProcessor.Builder(2).setPaddingBottom(dp2px(context, 6.0f)).setPaddingTop(dp2px(context, 6.0f)).setPaddingStart(context.getResources().getDimensionPixelSize(i2)).setPaddingEnd(context.getResources().getDimensionPixelSize(i2)).create());
        arrayList.add(new TextSizeProcessor.Builder(2).setTextSize(getAdapterSize(context, context.getResources().getDimensionPixelSize(i3), 4)).setSizeType(2.0f).create());
        return arrayList;
    }

    private List<Processor> getPanelMediumProcessor(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SizeProcessor.Builder(1).setHeight(context.getResources().getDimensionPixelSize(R$dimen.coui_medium_btn_height)).setWidth(0).setWeight(1.0f).create());
        PaddingProcessor.Builder paddingTop = new PaddingProcessor.Builder(1).setPaddingBottom(dp2px(context, 11.0f)).setPaddingTop(dp2px(context, 11.0f));
        Resources resources = context.getResources();
        int i = R$dimen.coui_btn_padding_horizontal;
        arrayList.add(paddingTop.setPaddingStart(resources.getDimensionPixelSize(i)).setPaddingEnd(context.getResources().getDimensionPixelSize(i)).create());
        arrayList.add(new TextSizeProcessor.Builder(1).setTextSize(16.0f).setSizeType(1.0f).create());
        arrayList.add(new SizeProcessor.Builder(2).setHeight(-2).setWidth(0).setWeight(1.0f).create());
        arrayList.add(new PaddingProcessor.Builder(2).setPaddingBottom(dp2px(context, 6.0f)).setPaddingTop(dp2px(context, 6.0f)).setPaddingStart(context.getResources().getDimensionPixelSize(i)).setPaddingEnd(context.getResources().getDimensionPixelSize(i)).create());
        arrayList.add(new TextSizeProcessor.Builder(2).setTextSize(16.0f).setSizeType(1.0f).create());
        return arrayList;
    }

    private List<Processor> getSmallProcessor(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SizeProcessor.Builder(1).setHeight(-2).setWidth(-2).create());
        PaddingProcessor.Builder builder = new PaddingProcessor.Builder(1);
        Resources resources = context.getResources();
        int i = R$dimen.coui_small_btn_padding_victical;
        PaddingProcessor.Builder paddingTop = builder.setPaddingBottom(resources.getDimensionPixelSize(i)).setPaddingTop(context.getResources().getDimensionPixelSize(i));
        Resources resources2 = context.getResources();
        int i2 = R$dimen.coui_small_single_btn_padding_horizontal;
        arrayList.add(paddingTop.setPaddingStart(resources2.getDimensionPixelSize(i2)).setPaddingEnd(context.getResources().getDimensionPixelSize(i2)).create());
        TextSizeProcessor.Builder builder2 = new TextSizeProcessor.Builder(1);
        Resources resources3 = context.getResources();
        int i3 = R$dimen.coui_btn_group_small_single_text_size;
        arrayList.add(builder2.setTextSize(getAdapterSize(context, resources3.getDimensionPixelSize(i3), 2)).setSizeType(2.0f).create());
        arrayList.add(new SizeProcessor.Builder(2).setHeight(-2).setWidth(-2).create());
        PaddingProcessor.Builder paddingTop2 = new PaddingProcessor.Builder(2).setPaddingBottom(context.getResources().getDimensionPixelSize(i)).setPaddingTop(context.getResources().getDimensionPixelSize(i));
        Resources resources4 = context.getResources();
        int i4 = R$dimen.coui_small_btn_padding_horizontal;
        arrayList.add(paddingTop2.setPaddingStart(resources4.getDimensionPixelSize(i4)).setPaddingEnd(context.getResources().getDimensionPixelSize(i4)).create());
        arrayList.add(new TextSizeProcessor.Builder(2).setTextSize(getAdapterSize(context, context.getResources().getDimensionPixelSize(i3), 2)).setSizeType(2.0f).create());
        return arrayList;
    }

    private void initProcessor() {
        COUIButton cOUIButton = this.mCOUIButton;
        if (cOUIButton != null) {
            int i = this.mType;
            if (i == 0 || i == 5) {
                addViewStateProcessor(getLargeProcessor(cOUIButton.getContext()));
            } else if (i == 6) {
                addViewStateProcessor(getCentralLargeProcessor(cOUIButton.getContext()));
            } else if (i == 1) {
                addViewStateProcessor(getMediumProcessor(cOUIButton.getContext()));
            } else if (i == 2) {
                addViewStateProcessor(getSmallProcessor(cOUIButton.getContext()));
            } else if (i == 4 || i == 7) {
                addViewStateProcessor(getDescMediumProcessor(cOUIButton.getContext()));
                onViewStateChanged(1);
            } else {
                addViewStateProcessor(getPanelMediumProcessor(cOUIButton.getContext()));
            }
            COUIButton cOUIButton2 = this.mCOUIButton;
            cOUIButton2.setText(cOUIButton2.getText());
        }
    }

    public /* synthetic */ void lambda$onConfigurationChanged$0() {
        super.release();
        initProcessor();
    }

    public /* synthetic */ void lambda$setSmallButtonLines$1() {
        boolean z;
        COUIButton cOUIButton = this.mCOUIButton;
        if (cOUIButton != null) {
            if (getButtonMaxHeight(cOUIButton) <= this.mCOUIButton.getMeasureMaxHeight() || this.mCOUIButton.getMeasureMaxHeight() == 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z || !this.mCOUIButton.isLimitHeight()) {
                this.mCOUIButton.setSingleLine(false);
                this.mCOUIButton.setMaxLines(2);
            } else {
                this.mCOUIButton.setSingleLine(false);
                this.mCOUIButton.setMaxLines(1);
            }
            this.mCOUIButton.requestLayout();
        }
    }

    private boolean needLimitLargeButtonMaxWidth() {
        int i;
        COUIButton cOUIButton = this.mCOUIButton;
        if (cOUIButton == null || (i = this.mType) == 2 || i == 4 || !COUIResponsiveUtils.isSmallScreen(cOUIButton.getContext(), this.mCOUIButton.getContext().getResources().getDisplayMetrics().widthPixels)) {
            return false;
        }
        return true;
    }

    private void reInProcessor() {
        if (needLimitLargeButtonMaxWidth()) {
            if (this.mCOUIButton.getMeasuredWidth() >= this.mCOUIButton.getContext().getResources().getDimensionPixelSize(com.support.appcompat.R$dimen.coui_single_larger_btn_width)) {
                super.release();
                initProcessor();
                this.mCOUIButton.removeCallbacks(this.setCOUIButtonRequestLayoutRunnable);
                this.mCOUIButton.post(this.setCOUIButtonRequestLayoutRunnable);
            } else if (this.mCOUIButton.getLineCount() != this.mLargeButtonCurrentLines) {
                onViewStateChanged(this.mCOUIButton.getLineCount());
                this.mLargeButtonCurrentLines = this.mCOUIButton.getLineCount();
            }
        }
    }

    private void setLargeButtonLines(COUIButton cOUIButton, float f) {
        int dimensionPixelSize = cOUIButton.getContext().getResources().getDimensionPixelSize(R$dimen.coui_larger_btn_width);
        if (COUIResponsiveUtils.isSmallScreen(cOUIButton.getContext(), cOUIButton.getContext().getResources().getDisplayMetrics().widthPixels)) {
            dimensionPixelSize = Math.min(Math.max(dimensionPixelSize, cOUIButton.getMeasuredWidth()), cOUIButton.getContext().getResources().getDimensionPixelSize(com.support.appcompat.R$dimen.coui_single_larger_btn_width));
        }
        if (f > ((float) (dimensionPixelSize - (cOUIButton.getContext().getResources().getDimensionPixelSize(R$dimen.coui_btn_padding_horizontal) * 2)))) {
            onViewStateChanged(2);
            this.mLargeButtonCurrentLines = 2;
            return;
        }
        onViewStateChanged(1);
        this.mLargeButtonCurrentLines = 1;
    }

    private void setMediumButtonLines(COUIButton cOUIButton, float f) {
        if (f > ((float) (cOUIButton.getContext().getResources().getDimensionPixelSize(R$dimen.coui_medium_btn_width) - (cOUIButton.getContext().getResources().getDimensionPixelSize(R$dimen.coui_btn_padding_horizontal) * 2)))) {
            onViewStateChanged(2);
        } else {
            onViewStateChanged(1);
        }
    }

    private void setSmallButtonLines() {
        if (this.mType == 2) {
            this.mCOUIButton.post(new krk(this, 0));
        }
    }

    private void setSmallButtonStateChange() {
        String str;
        if (this.mType == 2) {
            if (this.mCOUIButton.getText() == null) {
                str = "";
            } else {
                str = this.mCOUIButton.getText().toString();
            }
            if (this.mCOUIButton.getPaint().measureText(str) > ((float) (this.mCOUIButton.getMeasuredWidth() - (this.mSmallPaddingStart * 2)))) {
                onViewStateChanged(2);
                COUIButton cOUIButton = this.mCOUIButton;
                cOUIButton.setDrawableRadius(dp2px(cOUIButton.getContext(), 14.0f));
            } else {
                onViewStateChanged(1);
                this.mCOUIButton.setDrawableRadius(-1);
            }
            this.mCOUIButton.requestLayout();
        }
    }

    @Override // com.coui.appcompat.state.COUIViewStateController
    public View getProcessView() {
        return this.mCOUIButton;
    }

    @Override // com.coui.appcompat.state.COUIViewStateController, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mCOUIButton.post(new h31(this, 1));
        LimitLargeButtonMaxWidth();
    }

    @Override // com.coui.appcompat.button.listener.OnSizeChangeListener
    public void onSizeChanged(View view, int i, int i2, int i3, int i4) {
        if (view == null) {
            return;
        }
        if (i != i3 || i2 != i4) {
            setSmallButtonStateChange();
            setTextButtonPressBackGround(this.mCOUIButton);
            reInProcessor();
        }
    }

    @Override // com.coui.appcompat.button.listener.OnTextChangeListener
    public void onTextChanged(View view, CharSequence charSequence, int i, int i2, int i3) {
        if (view != null && (view instanceof COUIButton)) {
            COUIButton cOUIButton = (COUIButton) view;
            float measureText = cOUIButton.getPaint().measureText(cOUIButton.getText().toString());
            int i4 = this.mType;
            if (i4 == 0 || i4 == 5 || i4 == 6) {
                setLargeButtonLines(cOUIButton, measureText);
            } else if (i4 == 1) {
                setMediumButtonLines(cOUIButton, measureText);
            } else if (i4 == 2) {
                setSmallButtonLines();
            }
        }
    }

    @Override // com.coui.appcompat.state.COUIViewStateController, com.coui.appcompat.state.IViewStateController
    public void release() {
        super.release();
        COUIButton cOUIButton = this.mCOUIButton;
        if (cOUIButton != null) {
            cOUIButton.setOnTextChangeListener(null);
            this.mCOUIButton.setOnSizeChangeListener(null);
            this.mCOUIButton.removeCallbacks(this.setCOUIButtonRequestLayoutRunnable);
            this.mCOUIButton = null;
        }
    }

    public void setTextButtonPressBackGround(COUIButton cOUIButton) {
        if (this.mType == 5) {
            cOUIButton.setAnimType(0);
        }
    }
}
