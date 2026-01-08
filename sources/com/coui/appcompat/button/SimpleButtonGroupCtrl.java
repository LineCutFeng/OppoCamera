package com.coui.appcompat.button;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.coui.appcompat.button.listener.OnSizeChangeListener;
import com.coui.appcompat.button.listener.OnTextChangeListener;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.state.IViewStateController;
import com.coui.appcompat.state.Processor;
import com.coui.appcompat.state.SizeProcessor;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.oplus.aiunit.vision.xpk;
import com.support.button.R$dimen;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes5.dex */
public class SimpleButtonGroupCtrl implements IViewStateController, OnTextChangeListener, OnSizeChangeListener, View.OnLayoutChangeListener {
    public static final int MAX_SIZE = 2;
    public static final int MULTI_LINE = 2;
    public static final int SINGLE_LINE = 1;
    private static final String TAG = "SimpleButtonGroupCtrl";
    private COUIButton mCustomButton;
    private SingleButtonWrap mCustomButtonWarp;
    private LinearLayout mCustomLayout;
    private COUIButton mTextChangeBtn;
    private List<SingleButtonWrap> mSingleButtonWrapList = new LinkedList();
    private int mLineCountIndex = -1;
    private int mCurLineCount = 1;
    private int mType = 1;

    private int getButtonLineCount(COUIButton cOUIButton) {
        Context context = cOUIButton.getContext();
        if (TextUtils.isEmpty(cOUIButton.getText())) {
            return 1;
        }
        if (!(cOUIButton.getParent() instanceof COUIButtonLayout)) {
            return cOUIButton.getLineCount();
        }
        if (cOUIButton.isDescType()) {
            return 1;
        }
        COUIButtonLayout cOUIButtonLayout = (COUIButtonLayout) cOUIButton.getParent();
        int measureMaxWidth = cOUIButton.getMeasureMaxWidth();
        float measureText = cOUIButton.getPaint().measureText(cOUIButton.getText().toString());
        if (!COUIResponsiveUtils.isSmallScreen(context, context.getResources().getDisplayMetrics().widthPixels)) {
            if (cOUIButtonLayout.getOrientation() == 0) {
                measureMaxWidth = context.getResources().getDimensionPixelSize(R$dimen.coui_medium_btn_width);
            } else {
                measureMaxWidth = context.getResources().getDimensionPixelSize(R$dimen.coui_larger_btn_width);
            }
        }
        if (measureText <= ((float) ((measureMaxWidth - cOUIButton.getPaddingStart()) - cOUIButton.getPaddingEnd())) || measureMaxWidth == 0) {
            return 1;
        }
        return 2;
    }

    private int getButtonMaxHeight(COUIButton cOUIButton, int i) {
        if (cOUIButton == null) {
            return 0;
        }
        if (cOUIButton.isDescType()) {
            return (int) COUIChangeTextUtil.getDpG2Size((float) cOUIButton.getContext().getResources().getDimensionPixelSize(com.support.appcompat.R$dimen.coui_btn_desc_height_min), cOUIButton.getContext().getResources().getConfiguration().fontScale);
        }
        int lineHeight = cOUIButton.getLineHeight() * i;
        return (cOUIButton.getPaddingBottom() + (cOUIButton.getPaddingTop() + lineHeight)) - ((int) (((float) cOUIButton.getLineHeight()) - (((float) cOUIButton.getLineHeight()) / cOUIButton.getLineSpacingMultiplier())));
    }

    private void handleExtraLongLogic(int i, List<SingleButtonWrap> list) {
        boolean z;
        int i2;
        SingleButtonWrap singleButtonWrap = list.get(i);
        if (singleButtonWrap != null) {
            COUIButton cOUIButton = (COUIButton) singleButtonWrap.getProcessView();
            if (cOUIButton == null) {
                throw new IllegalArgumentException("ButtonGroupStateController: button == null");
            } else if (cOUIButton.getParent() instanceof COUIButtonLayout) {
                Context context = cOUIButton.getContext();
                COUIButtonLayout cOUIButtonLayout = (COUIButtonLayout) cOUIButton.getParent();
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.coui_medium_btn_width);
                int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R$dimen.coui_vertical_btn_margin_top);
                int height = cOUIButton.getHeight();
                boolean isSmallScreen = COUIResponsiveUtils.isSmallScreen(context, context.getResources().getDisplayMetrics().widthPixels);
                context.getResources().getDimensionPixelSize(R$dimen.coui_medium_btn_height);
                if ((height * 2) + dimensionPixelSize2 > cOUIButtonLayout.getMaxHeight() || cOUIButtonLayout.getMaxHeight() == 0) {
                    z = false;
                } else {
                    z = true;
                }
                int i3 = -1;
                if (this.mCurLineCount != 2 || !z || cOUIButtonLayout.isLimitHeight()) {
                    cOUIButtonLayout.setOrientation(0);
                    if (isSmallScreen || cOUIButtonLayout.isForceSmallScreenWidth()) {
                        dimensionPixelSize = -1;
                    }
                    i2 = getButtonMaxHeight(cOUIButton, this.mCurLineCount);
                    i3 = dimensionPixelSize;
                } else {
                    cOUIButtonLayout.setOrientation(1);
                    if (!isSmallScreen) {
                        i3 = context.getResources().getDimensionPixelSize(R$dimen.coui_larger_btn_width);
                    }
                    i2 = -2;
                }
                SizeProcessor create = new SizeProcessor.Builder(this.mCurLineCount).setHeight(i2).setWidth(i3).create();
                for (int i4 = 0; i4 < list.size(); i4++) {
                    List<Processor> list2 = list.get(i4).getProcessorMap().get(this.mCurLineCount);
                    if (list2 != null) {
                        for (Processor processor : list2) {
                            if (processor instanceof SizeProcessor) {
                                create.process(list.get(i4).getProcessView());
                            } else {
                                processor.process(list.get(i4).getProcessView());
                            }
                        }
                    }
                }
                setHorizontalButtonMargin(list);
            }
        } else {
            throw new IllegalArgumentException("ButtonGroupStateController: buttonWrap == null");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onLayoutChange$0(COUIButton cOUIButton) {
        List<SingleButtonWrap> list = this.mSingleButtonWrapList;
        if (list != null && list.size() > 0) {
            int i = 1;
            if (this.mCurLineCount > 1) {
                i = 2;
            }
            onViewStateChanged(i);
            postProcessExtraLongLogic(cOUIButton, this.mLineCountIndex, this.mSingleButtonWrapList);
        }
    }

    private void postProcessExtraLongLogic(COUIButton cOUIButton, int i, List<SingleButtonWrap> list) {
        if (list != null && list.size() > 0) {
            handleExtraLongLogic(i, list);
        }
    }

    private void processSameSize() {
        COUIButton cOUIButton = this.mCustomButton;
        if (cOUIButton != null && this.mCustomLayout != null) {
            int dimensionPixelSize = cOUIButton.getContext().getResources().getDimensionPixelSize(R$dimen.coui_medium_btn_width);
            int i = 2;
            if (getButtonLineCount(this.mCustomButton) != 2) {
                i = 1;
            }
            int buttonMaxHeight = getButtonMaxHeight(this.mCustomButton, i);
            SingleButtonWrap singleButtonWrap = this.mCustomButtonWarp;
            if (singleButtonWrap != null) {
                singleButtonWrap.onViewStateChanged(i);
            }
            if (this.mCustomButton.getLayoutParams() instanceof LinearLayout.LayoutParams) {
                boolean isSmallScreen = COUIResponsiveUtils.isSmallScreen(this.mCustomButton.getContext(), this.mCustomButton.getContext().getResources().getDisplayMetrics().widthPixels);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mCustomButton.getLayoutParams();
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.mCustomLayout.getLayoutParams();
                if (isSmallScreen) {
                    layoutParams.weight = 1.0f;
                    layoutParams2.weight = 1.0f;
                    dimensionPixelSize = -1;
                } else {
                    layoutParams.weight = 0.0f;
                    layoutParams2.weight = 0.0f;
                }
                SizeProcessor create = new SizeProcessor.Builder(i).setHeight(buttonMaxHeight).setWidth(dimensionPixelSize).create();
                create.process(this.mCustomLayout);
                create.process(this.mCustomButton);
                this.mCustomButton.setLayoutParams(layoutParams);
                this.mCustomLayout.setLayoutParams(layoutParams2);
            }
        }
    }

    private void setHorizontalButtonMargin(List<SingleButtonWrap> list) {
        if (list.size() == 2) {
            int i = 1;
            COUIButton cOUIButton = (COUIButton) list.get(0).getProcessView();
            COUIButton cOUIButton2 = (COUIButton) list.get(1).getProcessView();
            Context context = cOUIButton.getContext();
            if (cOUIButton.getParent() instanceof COUIButtonLayout) {
                boolean isSmallScreen = COUIResponsiveUtils.isSmallScreen(context, context.getResources().getDisplayMetrics().widthPixels);
                COUIButtonLayout cOUIButtonLayout = (COUIButtonLayout) cOUIButton.getParent();
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) cOUIButton.getLayoutParams();
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) cOUIButton2.getLayoutParams();
                cOUIButtonLayout.removeAllViews();
                if (cOUIButtonLayout.getOrientation() == 0) {
                    if (!isSmallScreen && !cOUIButtonLayout.isForceSmallScreenWidth()) {
                        i = 0;
                    }
                    Resources resources = context.getResources();
                    int i2 = R$dimen.coui_horizontal_btn_padding;
                    layoutParams.setMarginEnd(resources.getDimensionPixelSize(i2));
                    layoutParams.setMarginStart(0);
                    layoutParams.topMargin = 0;
                    float f = (float) i;
                    layoutParams.weight = f;
                    cOUIButton.setLayoutParams(layoutParams);
                    layoutParams2.setMarginEnd(0);
                    layoutParams2.setMarginStart(context.getResources().getDimensionPixelSize(i2));
                    layoutParams2.topMargin = 0;
                    layoutParams2.weight = f;
                    cOUIButton2.setLayoutParams(layoutParams2);
                    cOUIButtonLayout.addView(cOUIButton);
                    cOUIButtonLayout.addView(cOUIButton2);
                    return;
                }
                layoutParams.setMarginEnd(0);
                layoutParams.setMarginStart(0);
                layoutParams.topMargin = context.getResources().getDimensionPixelSize(R$dimen.coui_vertical_btn_margin_top);
                float f2 = (float) 0;
                layoutParams.weight = f2;
                cOUIButton.setLayoutParams(layoutParams);
                layoutParams2.setMarginEnd(0);
                layoutParams2.setMarginStart(0);
                layoutParams2.topMargin = 0;
                layoutParams2.weight = f2;
                cOUIButton2.setLayoutParams(layoutParams2);
                cOUIButtonLayout.addView(cOUIButton2);
                cOUIButtonLayout.addView(cOUIButton);
            }
        }
    }

    public int getSingleButtonWrapListSize() {
        return this.mSingleButtonWrapList.size();
    }

    public int getType() {
        return this.mType;
    }

    public void onConfigurationChanged(@NonNull Configuration configuration) {
        for (SingleButtonWrap singleButtonWrap : this.mSingleButtonWrapList) {
            singleButtonWrap.onConfigurationChanged(configuration);
        }
        SingleButtonWrap singleButtonWrap2 = this.mCustomButtonWarp;
        if (singleButtonWrap2 != null) {
            singleButtonWrap2.onConfigurationChanged(configuration);
            processSameSize();
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if ((view instanceof COUIButton) && view == this.mTextChangeBtn) {
            this.mTextChangeBtn = null;
            COUIButton cOUIButton = (COUIButton) view;
            int buttonLineCount = getButtonLineCount(cOUIButton);
            int i9 = -1;
            int i10 = -1;
            for (int i11 = 0; i11 < this.mSingleButtonWrapList.size(); i11++) {
                COUIButton cOUIButton2 = (COUIButton) this.mSingleButtonWrapList.get(i11).getProcessView();
                int buttonLineCount2 = getButtonLineCount(cOUIButton2);
                if (cOUIButton2 == view) {
                    this.mLineCountIndex = i11;
                } else if (buttonLineCount2 > i9) {
                    i10 = i11;
                    i9 = buttonLineCount2;
                }
            }
            if (buttonLineCount > i9) {
                this.mCurLineCount = buttonLineCount;
            } else {
                this.mCurLineCount = i9;
                this.mLineCountIndex = i10;
            }
            cOUIButton.post(new xpk(0, this, cOUIButton));
        }
    }

    @Override // com.coui.appcompat.button.listener.OnSizeChangeListener
    public void onSizeChanged(View view, int i, int i2, int i3, int i4) {
        processSameSize();
    }

    @Override // com.coui.appcompat.button.listener.OnTextChangeListener
    public void onTextChanged(View view, CharSequence charSequence, int i, int i2, int i3) {
        this.mTextChangeBtn = (COUIButton) view;
        view.requestLayout();
    }

    @Override // com.coui.appcompat.state.IViewStateController
    public void onViewStateChanged(int i) {
        int i2 = this.mLineCountIndex;
        if (i2 < 0) {
            COUILog.e(TAG, "The mLineCountIndex cannot be less than zero");
            return;
        }
        SingleButtonWrap singleButtonWrap = this.mSingleButtonWrapList.get(i2);
        if (singleButtonWrap != null) {
            singleButtonWrap.onViewStateChanged(i);
        }
        SingleButtonWrap singleButtonWrap2 = this.mCustomButtonWarp;
        if (singleButtonWrap2 != null) {
            singleButtonWrap2.onViewStateChanged(i);
        }
    }

    public void registerButton(COUIButton cOUIButton) {
        registerButton(cOUIButton, 1);
    }

    public void registerButtonAndCustomView(COUIButton cOUIButton, LinearLayout linearLayout, int i) {
        this.mCustomButtonWarp = new SingleButtonWrap(cOUIButton, i);
        this.mCustomButton = cOUIButton;
        this.mCustomLayout = linearLayout;
        cOUIButton.setOnSizeChangeListener(this);
        cOUIButton.setText(cOUIButton.getText());
        processSameSize();
    }

    @Override // com.coui.appcompat.state.IViewStateController
    public void release() {
        for (SingleButtonWrap singleButtonWrap : this.mSingleButtonWrapList) {
            singleButtonWrap.getProcessView().removeOnLayoutChangeListener(this);
            singleButtonWrap.release();
        }
        this.mSingleButtonWrapList.clear();
        this.mTextChangeBtn = null;
        SingleButtonWrap singleButtonWrap2 = this.mCustomButtonWarp;
        if (singleButtonWrap2 != null) {
            singleButtonWrap2.release();
        }
    }

    public void setType(int i) {
        this.mType = i;
    }

    public void unregisterButton(COUIButton cOUIButton) {
        if (cOUIButton != null && this.mSingleButtonWrapList.size() != 0) {
            Iterator<SingleButtonWrap> it = this.mSingleButtonWrapList.iterator();
            while (it.hasNext()) {
                SingleButtonWrap next = it.next();
                if (next.getProcessView() == cOUIButton) {
                    next.release();
                    it.remove();
                }
            }
        }
    }

    public void registerButton(COUIButton cOUIButton, int i) {
        if (this.mSingleButtonWrapList.size() < 2) {
            setType(i);
            this.mSingleButtonWrapList.add(new SingleButtonWrap(cOUIButton, i));
            cOUIButton.setOnTextChangeListener(this);
            cOUIButton.addOnLayoutChangeListener(this);
            cOUIButton.setText(cOUIButton.getText());
        }
    }
}
