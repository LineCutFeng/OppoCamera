package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.preference.CheckBoxPreference;
import androidx.preference.PreferenceViewHolder;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.coui.appcompat.cardlist.COUICardListHelper;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.oplus.aiunit.vision.vj2;
import com.support.appcompat.R$string;
import com.support.preference.R$attr;
import com.support.preference.R$dimen;
import com.support.preference.R$id;
import com.support.preference.R$style;
import com.support.preference.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COUICheckBoxPreference.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005B\u001b\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB#\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bB+\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0002\u0010\rJ\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\nH\u0016J\n\u0010\u001c\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u001d\u001a\u00020\nH\u0016J\u0012\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u000e\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u000fJ\u000e\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\nR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/coui/appcompat/preference/COUICheckBoxPreference;", "Landroidx/preference/CheckBoxPreference;", "Landroidx/recyclerview/widget/COUIRecyclerView$ICOUIDividerDecorationInterface;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "mAssignment", "", "mAssignmentColor", "mCheckBox", "Lcom/coui/appcompat/checkbox/COUICheckBox;", "mContext", "mDividerDefaultHorizontalPadding", "mItemView", "Landroid/view/View;", "mTitleView", "Landroid/widget/TextView;", "drawDivider", "", "getDividerEndInset", "getDividerStartAlignView", "getDividerStartInset", "onBindViewHolder", "", "holder", "Landroidx/preference/PreferenceViewHolder;", "setAssignment", "assignment", "setAssignmentColor", "assignmentColor", "coui-support-preference_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class COUICheckBoxPreference extends CheckBoxPreference implements COUIRecyclerView.ICOUIDividerDecorationInterface {
    private CharSequence mAssignment;
    private int mAssignmentColor;
    private COUICheckBox mCheckBox;
    private Context mContext;
    private int mDividerDefaultHorizontalPadding;
    private View mItemView;
    private TextView mTitleView;

    public COUICheckBoxPreference(Context context) {
        this(context, null);
    }

    /* access modifiers changed from: private */
    public static final boolean onBindViewHolder$lambda$0(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return false;
        }
        view.performHapticFeedback(302);
        return false;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public boolean drawDivider() {
        if (!(this.mItemView instanceof COUICardListSelectedItemLayout)) {
            return false;
        }
        int positionInGroup = COUICardListHelper.getPositionInGroup(this);
        if (positionInGroup == 1 || positionInGroup == 2) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public int getDividerEndInset() {
        return this.mDividerDefaultHorizontalPadding;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public View getDividerStartAlignView() {
        return this.mTitleView;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public int getDividerStartInset() {
        return this.mDividerDefaultHorizontalPadding;
    }

    @Override // androidx.preference.CheckBoxPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        View view;
        View view2;
        TextView textView;
        View view3;
        COUICheckBox cOUICheckBox;
        View view4;
        View view5;
        int i;
        super.onBindViewHolder(preferenceViewHolder);
        View view6 = null;
        if (preferenceViewHolder != null) {
            view = preferenceViewHolder.itemView;
        } else {
            view = null;
        }
        this.mItemView = view;
        if (view != null) {
            view.setAccessibilityDelegate(new View.AccessibilityDelegate(this) { // from class: com.coui.appcompat.preference.COUICheckBoxPreference$onBindViewHolder$1
                final /* synthetic */ COUICheckBoxPreference this$0;

                {
                    this.this$0 = r1;
                }

                @Override // android.view.View.AccessibilityDelegate
                public void onInitializeAccessibilityNodeInfo(View view7, AccessibilityNodeInfo accessibilityNodeInfo) {
                    Intrinsics.checkNotNullParameter(view7, "host");
                    Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "info");
                    super.onInitializeAccessibilityNodeInfo(view7, accessibilityNodeInfo);
                    String string = this.this$0.getContext().getResources().getString(R$string.coui_accessibility_switch);
                    Intrinsics.checkNotNullExpressionValue(string, "context.resources.getStr…oui_accessibility_switch)");
                    String string2 = this.this$0.getContext().getResources().getString(R$string.coui_accessibility_select_all);
                    Intrinsics.checkNotNullExpressionValue(string2, "context.resources.getStr…accessibility_select_all)");
                    COUICheckBox access$getMCheckBox$p = COUICheckBoxPreference.access$getMCheckBox$p(this.this$0);
                    boolean z = false;
                    if (access$getMCheckBox$p != null && access$getMCheckBox$p.getState() == 1) {
                        z = true;
                    }
                    if (z) {
                        string = string2;
                    }
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, string));
                }
            });
        }
        if (preferenceViewHolder != null) {
            view2 = preferenceViewHolder.findViewById(16908310);
        } else {
            view2 = null;
        }
        if (view2 instanceof TextView) {
            textView = (TextView) view2;
        } else {
            textView = null;
        }
        this.mTitleView = textView;
        if (preferenceViewHolder != null) {
            view3 = preferenceViewHolder.findViewById(16908289);
        } else {
            view3 = null;
        }
        if (view3 instanceof COUICheckBox) {
            cOUICheckBox = (COUICheckBox) view3;
        } else {
            cOUICheckBox = null;
        }
        this.mCheckBox = cOUICheckBox;
        if (cOUICheckBox != null) {
            if (this.mChecked) {
                i = 2;
            } else {
                i = 0;
            }
            cOUICheckBox.setState(i);
        }
        if (!(preferenceViewHolder == null || (view5 = preferenceViewHolder.itemView) == null)) {
            view5.setOnTouchListener(new vj2());
        }
        if (preferenceViewHolder != null) {
            view4 = preferenceViewHolder.findViewById(16908294);
        } else {
            view4 = null;
        }
        if (preferenceViewHolder != null) {
            view6 = preferenceViewHolder.findViewById(R$id.img_layout);
        }
        if (view6 != null) {
            if (view4 != null) {
                view6.setVisibility(view4.getVisibility());
            } else {
                view6.setVisibility(8);
            }
        }
        COUIPreferenceUtils.bindAssignmentView(preferenceViewHolder, this.mAssignment, this.mAssignmentColor);
        Intrinsics.checkNotNull(preferenceViewHolder);
        COUICardListHelper.setItemCardBackground(preferenceViewHolder.itemView, COUICardListHelper.getPositionInGroup(this));
    }

    public final void setAssignment(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "assignment");
        if (!TextUtils.equals(this.mAssignment, charSequence)) {
            this.mAssignment = charSequence;
            notifyChanged();
        }
    }

    public final void setAssignmentColor(int i) {
        if (this.mAssignmentColor != i) {
            this.mAssignmentColor = i;
            notifyChanged();
        }
    }

    public COUICheckBoxPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiCheckBoxPreferenceStyle);
    }

    public COUICheckBoxPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.Preference_COUI_COUICheckBoxPreference);
    }

    public COUICheckBoxPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mContext = context;
        this.mDividerDefaultHorizontalPadding = getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_divider_default_horizontal_padding);
        Intrinsics.checkNotNull(context);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, i, i2);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "context!!.obtainStyledAt…tr, defStyleRes\n        )");
        this.mAssignmentColor = obtainStyledAttributes.getInt(R$styleable.COUIPreference_couiAssignmentColor, 0);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUICheckBoxPreference, i, i2);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes2, "context.obtainStyledAttr…    defStyleRes\n        )");
        this.mAssignment = obtainStyledAttributes2.getText(R$styleable.COUICheckBoxPreference_couiCheckBoxAssignment);
        obtainStyledAttributes2.recycle();
    }
}
