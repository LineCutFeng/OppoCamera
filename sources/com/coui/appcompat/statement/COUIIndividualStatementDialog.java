package com.coui.appcompat.statement;

import android.content.Context;
import android.content.res.Configuration;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.panel.COUIPanelMultiWindowUtils;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.coui.appcompat.textviewcompatutil.COUITextViewCompatUtil;
import com.oplus.aiunit.vision.amk;
import com.oplus.aiunit.vision.bmk;
import com.oplus.aiunit.vision.mk2;
import com.oplus.aiunit.vision.vnk;
import com.oplus.aiunit.vision.zlk;
import com.support.appcompat.R$attr;
import com.support.panel.R$style;
import com.support.statement.R$dimen;
import com.support.statement.R$id;
import com.support.statement.R$layout;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: COUIIndividualStatementDialog.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 A2\u00020\u0001:\u0002ABB-\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\"\u00100\u001a\u0002012\u001a\u00102\u001a\u0016\u0012\u0004\u0012\u000204\u0018\u000103j\n\u0012\u0004\u0012\u000204\u0018\u0001`5J\u0018\u00106\u001a\u0012\u0012\u0004\u0012\u00020403j\b\u0012\u0004\u0012\u000204`5H\u0002J\b\u00107\u001a\u000201H\u0002J\u0010\u00108\u001a\u00020\u001a2\u0006\u00109\u001a\u00020:H\u0002J\b\u0010;\u001a\u000201H\u0016J\b\u0010<\u001a\u000201H\u0002J\u000e\u0010\u0013\u001a\u0002012\u0006\u0010=\u001a\u00020\u0005J\u000e\u0010\u0018\u001a\u0002012\u0006\u0010=\u001a\u00020\u0005J\u000e\u0010+\u001a\u0002012\u0006\u0010=\u001a\u00020\u0005J\u000e\u0010.\u001a\u0002012\u0006\u0010=\u001a\u00020\u0005J\u0010\u0010>\u001a\u0002012\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010?\u001a\u0002012\u0006\u00109\u001a\u00020:H\u0016J\u0010\u0010@\u001a\u0002012\u0006\u00109\u001a\u00020:H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R(\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R(\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u000e\u0010\u0019\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020%X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020%X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R(\u0010)\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0012\"\u0004\b+\u0010\u0014R(\u0010,\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0012\"\u0004\b.\u0010\u0014R\u000e\u0010/\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/coui/appcompat/statement/COUIIndividualStatementDialog;", "Lcom/coui/appcompat/panel/COUIBottomSheetDialog;", "context", "Landroid/content/Context;", "theme", "", "frequency", "", "dampingRatio", "(Landroid/content/Context;IFF)V", "appStatement", "Landroid/widget/TextView;", "bottomButton", "Lcom/coui/appcompat/button/COUIButton;", "value", "", "bottomButtonText", "getBottomButtonText", "()Ljava/lang/CharSequence;", "setBottomButtonText", "(Ljava/lang/CharSequence;)V", "exitButton", "exitButtonText", "getExitButtonText", "setExitButtonText", "isInSmallLand", "", "isInSmallPortrait", "mScrollViewComponent", "Lcom/coui/appcompat/statement/COUIComponentMaxHeightScrollView;", "onButtonClickListener", "Lcom/coui/appcompat/statement/COUIIndividualStatementDialog$OnButtonClickListener;", "getOnButtonClickListener", "()Lcom/coui/appcompat/statement/COUIIndividualStatementDialog$OnButtonClickListener;", "setOnButtonClickListener", "(Lcom/coui/appcompat/statement/COUIIndividualStatementDialog$OnButtonClickListener;)V", "scrollViewLayout", "Landroid/widget/LinearLayout;", "smallLandButtonLayout", "smallLandConfirmButton", "smallLandExitButton", "statement", "getStatement", "setStatement", "titleText", "getTitleText", "setTitleText", "titleView", "addPrivacyList", "", "privacyList", "Ljava/util/ArrayList;", "Lcom/coui/appcompat/statement/PrivacyItem;", "Lkotlin/collections/ArrayList;", "getCheckedFunctionList", "initView", "isSmallScreen", "configuration", "Landroid/content/res/Configuration;", "onAttachedToWindow", "resetBottomButton", "id", "updateBottomButton", "updateLayoutWhileConfigChange", "updateUI", "Companion", "OnButtonClickListener", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCOUIIndividualStatementDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COUIIndividualStatementDialog.kt\ncom/coui/appcompat/statement/COUIIndividualStatementDialog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,384:1\n1864#2,3:385\n*S KotlinDebug\n*F\n+ 1 COUIIndividualStatementDialog.kt\ncom/coui/appcompat/statement/COUIIndividualStatementDialog\n*L\n298#1:385,3\n*E\n"})
/* loaded from: classes5.dex */
public class COUIIndividualStatementDialog extends COUIBottomSheetDialog {
    public static final Companion Companion = new Companion(null);
    public static final int MEDIUM_LARGE_SCREEN_SW_THRESHOLD;
    public static final float ORIGIN_STATEMENT_TEXT_SIZE;
    public static final float STATEMENT_TEXT_SIZE_WITH_CHECKBOX;
    private TextView appStatement;
    private COUIButton bottomButton;
    private CharSequence bottomButtonText;
    private TextView exitButton;
    private CharSequence exitButtonText;
    private boolean isInSmallLand;
    private boolean isInSmallPortrait;
    private COUIComponentMaxHeightScrollView mScrollViewComponent;
    private OnButtonClickListener onButtonClickListener;
    private LinearLayout scrollViewLayout;
    private LinearLayout smallLandButtonLayout;
    private COUIButton smallLandConfirmButton;
    private COUIButton smallLandExitButton;
    private CharSequence statement;
    private CharSequence titleText;
    private TextView titleView;

    /* compiled from: COUIIndividualStatementDialog.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/coui/appcompat/statement/COUIIndividualStatementDialog$Companion;", "", "()V", "MEDIUM_LARGE_SCREEN_SW_THRESHOLD", "", "ORIGIN_STATEMENT_TEXT_SIZE", "", "STATEMENT_TEXT_SIZE_WITH_CHECKBOX", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: COUIIndividualStatementDialog.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\t"}, d2 = {"Lcom/coui/appcompat/statement/COUIIndividualStatementDialog$OnButtonClickListener;", "", "onBottomButtonClick", "", "checkedFunctionList", "Ljava/util/ArrayList;", "Lcom/coui/appcompat/statement/PrivacyItem;", "Lkotlin/collections/ArrayList;", "onExitButtonClick", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public interface OnButtonClickListener {
        void onBottomButtonClick(ArrayList<PrivacyItem> arrayList);

        void onExitButtonClick();
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIIndividualStatementDialog(Context context) {
        this(context, 0, 0.0f, 0.0f, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void addPrivacyList$lambda$16$lambda$15$lambda$14(COUIIndividualStatementDialog cOUIIndividualStatementDialog, COUICheckBox cOUICheckBox, int i) {
        Intrinsics.checkNotNullParameter(cOUIIndividualStatementDialog, "this$0");
        cOUIIndividualStatementDialog.resetBottomButton();
    }

    private final ArrayList<PrivacyItem> getCheckedFunctionList() {
        ArrayList<PrivacyItem> arrayList = new ArrayList<>();
        LinearLayout linearLayout = this.scrollViewLayout;
        if (linearLayout.getChildCount() > 1) {
            int childCount = linearLayout.getChildCount();
            for (int i = 1; i < childCount; i++) {
                View childAt = linearLayout.getChildAt(i);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.coui.appcompat.statement.COUICheckBoxItemView");
                COUICheckBoxItemView cOUICheckBoxItemView = (COUICheckBoxItemView) childAt;
                if (cOUICheckBoxItemView.isChecked()) {
                    arrayList.add(cOUICheckBoxItemView.getPrivacyItem());
                }
            }
        }
        return arrayList;
    }

    private final void initView() {
        int i;
        TextView textView = this.appStatement;
        COUIDarkModeUtil.setForceDarkAllow(textView, false);
        textView.setTextColor(COUIContextUtil.getAttrColor(textView.getContext(), R$attr.couiColorSecondNeutral));
        COUIChangeTextUtil.adaptFontSize(textView, 2);
        textView.setMovementMethod(COUILinkMovementMethod.INSTANCE);
        TextView textView2 = this.exitButton;
        COUIChangeTextUtil.adaptFontSize(textView2, 4);
        textView2.setOnClickListener(new zlk(this, 1));
        COUITextViewCompatUtil.setPressRippleDrawable(textView2);
        COUIButton cOUIButton = this.bottomButton;
        ViewGroup.LayoutParams layoutParams = cOUIButton.getLayoutParams();
        if (this.isInSmallPortrait) {
            i = cOUIButton.getContext().getResources().getDimensionPixelOffset(R$dimen.coui_component_statement_button_width);
        } else {
            i = cOUIButton.getContext().getResources().getDimensionPixelOffset(R$dimen.coui_component_statement_large_button_width);
        }
        layoutParams.width = i;
        cOUIButton.setLayoutParams(layoutParams);
        cOUIButton.setOnClickListener(new amk(this, 1));
        this.smallLandConfirmButton.setOnClickListener(new bmk(this, 1));
        this.smallLandExitButton.setOnClickListener(new mk2(this, 0));
        updateBottomButton(this.isInSmallLand);
    }

    public static final void initView$lambda$3$lambda$2(COUIIndividualStatementDialog cOUIIndividualStatementDialog, View view) {
        Intrinsics.checkNotNullParameter(cOUIIndividualStatementDialog, "this$0");
        OnButtonClickListener onButtonClickListener = cOUIIndividualStatementDialog.onButtonClickListener;
        if (onButtonClickListener != null) {
            onButtonClickListener.onExitButtonClick();
        }
    }

    public static final void initView$lambda$6$lambda$5(COUIIndividualStatementDialog cOUIIndividualStatementDialog, View view) {
        Intrinsics.checkNotNullParameter(cOUIIndividualStatementDialog, "this$0");
        OnButtonClickListener onButtonClickListener = cOUIIndividualStatementDialog.onButtonClickListener;
        if (onButtonClickListener != null) {
            onButtonClickListener.onBottomButtonClick(cOUIIndividualStatementDialog.getCheckedFunctionList());
        }
    }

    public static final void initView$lambda$7(COUIIndividualStatementDialog cOUIIndividualStatementDialog, View view) {
        Intrinsics.checkNotNullParameter(cOUIIndividualStatementDialog, "this$0");
        OnButtonClickListener onButtonClickListener = cOUIIndividualStatementDialog.onButtonClickListener;
        if (onButtonClickListener != null) {
            onButtonClickListener.onBottomButtonClick(cOUIIndividualStatementDialog.getCheckedFunctionList());
        }
    }

    public static final void initView$lambda$8(COUIIndividualStatementDialog cOUIIndividualStatementDialog, View view) {
        Intrinsics.checkNotNullParameter(cOUIIndividualStatementDialog, "this$0");
        OnButtonClickListener onButtonClickListener = cOUIIndividualStatementDialog.onButtonClickListener;
        if (onButtonClickListener != null) {
            onButtonClickListener.onExitButtonClick();
        }
    }

    private final boolean isSmallScreen(Configuration configuration) {
        if (configuration.smallestScreenWidthDp < 480) {
            return true;
        }
        return false;
    }

    private final void resetBottomButton() {
        LinearLayout linearLayout = this.scrollViewLayout;
        boolean z = false;
        if (linearLayout.getChildCount() > 1) {
            int childCount = linearLayout.getChildCount();
            for (int i = 1; i < childCount; i++) {
                View childAt = linearLayout.getChildAt(i);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.coui.appcompat.statement.COUICheckBoxItemView");
                if (((COUICheckBoxItemView) childAt).isChecked()) {
                    z = true;
                }
            }
        }
        this.bottomButton.setEnabled(z);
        this.smallLandConfirmButton.setEnabled(z);
    }

    private final void updateBottomButton(boolean z) {
        int i;
        int i2;
        TextView textView = this.exitButton;
        int i3 = 8;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
        COUIButton cOUIButton = this.bottomButton;
        if (z) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        cOUIButton.setVisibility(i2);
        LinearLayout linearLayout = this.smallLandButtonLayout;
        if (z) {
            i3 = 0;
        }
        linearLayout.setVisibility(i3);
    }

    private final void updateUI(Configuration configuration) {
        boolean z;
        int i;
        boolean z2 = true;
        if (!isSmallScreen(configuration) || COUIPanelMultiWindowUtils.isPortrait(configuration)) {
            z = false;
        } else {
            z = true;
        }
        if (this.isInSmallLand != z) {
            this.isInSmallLand = z;
            updateBottomButton(z);
        }
        if (!isSmallScreen(configuration) || !COUIPanelMultiWindowUtils.isPortrait(configuration)) {
            z2 = false;
        }
        if (this.isInSmallPortrait != z2) {
            this.isInSmallPortrait = z2;
            COUIButton cOUIButton = this.bottomButton;
            ViewGroup.LayoutParams layoutParams = cOUIButton.getLayoutParams();
            if (this.isInSmallPortrait) {
                i = cOUIButton.getContext().getResources().getDimensionPixelOffset(R$dimen.coui_component_statement_button_width);
            } else {
                i = cOUIButton.getContext().getResources().getDimensionPixelOffset(R$dimen.coui_component_statement_large_button_width);
            }
            layoutParams.width = i;
            cOUIButton.setLayoutParams(layoutParams);
        }
    }

    public final void addPrivacyList(ArrayList<PrivacyItem> arrayList) {
        boolean z;
        int i;
        boolean z2;
        float f;
        int i2;
        boolean z3 = true;
        if (arrayList != null) {
            int i3 = 0;
            for (Object obj : arrayList) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                COUICheckBoxItemView cOUICheckBoxItemView = new COUICheckBoxItemView(context, (PrivacyItem) obj);
                cOUICheckBoxItemView.setOnStateChangeListener(new vnk(this));
                this.scrollViewLayout.addView(cOUICheckBoxItemView, -1, -2);
                this.bottomButton.setEnabled(false);
                this.smallLandConfirmButton.setEnabled(false);
                if (i3 == arrayList.size() - 1) {
                    cOUICheckBoxItemView.findViewById(R$id.checkbox_line).setVisibility(8);
                }
                i3 = i4;
            }
        }
        COUIComponentMaxHeightScrollView cOUIComponentMaxHeightScrollView = this.mScrollViewComponent;
        if (arrayList == null || arrayList.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = cOUIComponentMaxHeightScrollView.getResources().getDimensionPixelOffset(R$dimen.coui_component_individual_padding_top);
        } else {
            i = cOUIComponentMaxHeightScrollView.getResources().getDimensionPixelOffset(R$dimen.coui_component_individual_padding_top_with_checkbox);
        }
        cOUIComponentMaxHeightScrollView.setPadding(cOUIComponentMaxHeightScrollView.getPaddingLeft(), i, cOUIComponentMaxHeightScrollView.getPaddingRight(), cOUIComponentMaxHeightScrollView.getPaddingBottom());
        TextView textView = this.appStatement;
        if (arrayList == null || arrayList.isEmpty()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            f = 14.0f;
        } else {
            f = 12.0f;
        }
        textView.setTextSize(f);
        if (arrayList != null && !arrayList.isEmpty()) {
            z3 = false;
        }
        if (z3) {
            i2 = textView.getResources().getDimensionPixelOffset(R$dimen.coui_component_individual_padding_bottom);
        } else {
            i2 = textView.getResources().getDimensionPixelOffset(R$dimen.coui_component_individual_padding_bottom_with_checkbox);
        }
        textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i2);
    }

    public final CharSequence getBottomButtonText() {
        return this.bottomButtonText;
    }

    public final CharSequence getExitButtonText() {
        return this.exitButtonText;
    }

    public final OnButtonClickListener getOnButtonClickListener() {
        return this.onButtonClickListener;
    }

    public final CharSequence getStatement() {
        return this.statement;
    }

    public final CharSequence getTitleText() {
        return this.titleText;
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog, com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Configuration configuration = getContext().getResources().getConfiguration();
        Intrinsics.checkNotNullExpressionValue(configuration, "context.resources.configuration");
        updateUI(configuration);
    }

    public final void setBottomButtonText(CharSequence charSequence) {
        this.bottomButtonText = charSequence;
        this.bottomButton.setText(charSequence);
        this.smallLandConfirmButton.setText(charSequence);
    }

    public final void setExitButtonText(CharSequence charSequence) {
        this.exitButtonText = charSequence;
        this.exitButton.setText(charSequence);
        this.smallLandExitButton.setText(charSequence);
    }

    public final void setOnButtonClickListener(OnButtonClickListener onButtonClickListener) {
        this.onButtonClickListener = onButtonClickListener;
    }

    public final void setStatement(CharSequence charSequence) {
        this.statement = charSequence;
        this.appStatement.setText(charSequence);
    }

    public final void setTitleText(CharSequence charSequence) {
        this.titleText = charSequence;
        this.titleView.setText(charSequence);
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog
    public void updateLayoutWhileConfigChange(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        super.updateLayoutWhileConfigChange(configuration);
        updateUI(configuration);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIIndividualStatementDialog(Context context, int i) {
        this(context, i, 0.0f, 0.0f, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIIndividualStatementDialog(Context context, int i, float f) {
        this(context, i, f, 0.0f, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setStatement(int i) {
        setStatement(getContext().getString(i));
    }

    public final void setTitleText(int i) {
        setTitleText(getContext().getString(i));
    }

    public /* synthetic */ COUIIndividualStatementDialog(Context context, int i, float f, float f2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? R$style.DefaultBottomSheetDialog : i, (i2 & 4) != 0 ? Float.MIN_VALUE : f, (i2 & 8) != 0 ? Float.MIN_VALUE : f2);
    }

    public final void setBottomButtonText(int i) {
        setBottomButtonText(getContext().getString(i));
    }

    public final void setExitButtonText(int i) {
        setExitButtonText(getContext().getString(i));
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIIndividualStatementDialog(Context context, int i, float f, float f2) {
        super(context, i, f, f2);
        Intrinsics.checkNotNullParameter(context, "context");
        View inflate = LayoutInflater.from(context).inflate(R$layout.coui_component_full_page_function_privacy, (ViewGroup) null);
        View findViewById = inflate.findViewById(R$id.txt_statement);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.txt_statement)");
        this.appStatement = (TextView) findViewById;
        View findViewById2 = inflate.findViewById(R$id.btn_confirm);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(R.id.btn_confirm)");
        this.bottomButton = (COUIButton) findViewById2;
        View findViewById3 = inflate.findViewById(R$id.scroll_text);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(R.id.scroll_text)");
        this.mScrollViewComponent = (COUIComponentMaxHeightScrollView) findViewById3;
        View findViewById4 = inflate.findViewById(R$id.layout_scroll_text);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(R.id.layout_scroll_text)");
        this.scrollViewLayout = (LinearLayout) findViewById4;
        View findViewById5 = inflate.findViewById(R$id.txt_exit);
        Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(R.id.txt_exit)");
        this.exitButton = (TextView) findViewById5;
        View findViewById6 = inflate.findViewById(R$id.txt_title);
        Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(R.id.txt_title)");
        this.titleView = (TextView) findViewById6;
        View findViewById7 = inflate.findViewById(R$id.small_land_button_layout);
        Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(R.id.small_land_button_layout)");
        this.smallLandButtonLayout = (LinearLayout) findViewById7;
        View findViewById8 = inflate.findViewById(R$id.small_land_btn_confirm);
        Intrinsics.checkNotNullExpressionValue(findViewById8, "findViewById(R.id.small_land_btn_confirm)");
        this.smallLandConfirmButton = (COUIButton) findViewById8;
        View findViewById9 = inflate.findViewById(R$id.small_land_btn_exit);
        Intrinsics.checkNotNullExpressionValue(findViewById9, "findViewById(R.id.small_land_btn_exit)");
        this.smallLandExitButton = (COUIButton) findViewById9;
        setContentView(inflate);
        super.setCanceledOnTouchOutside(false);
        Configuration configuration = context.getResources().getConfiguration();
        Intrinsics.checkNotNullExpressionValue(configuration, "context.resources.configuration");
        boolean z = true;
        this.isInSmallLand = isSmallScreen(configuration) && !COUIPanelMultiWindowUtils.isPortrait(context);
        Configuration configuration2 = context.getResources().getConfiguration();
        Intrinsics.checkNotNullExpressionValue(configuration2, "context.resources.configuration");
        this.isInSmallPortrait = (!isSmallScreen(configuration2) || !COUIPanelMultiWindowUtils.isPortrait(context)) ? false : z;
        getBehavior().setDraggable(false);
        ViewParent parent = getDragableLinearLayout().getDragView().getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setVisibility(8);
        initView();
    }
}
