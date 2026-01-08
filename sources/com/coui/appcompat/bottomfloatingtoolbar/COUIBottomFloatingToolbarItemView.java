package com.coui.appcompat.bottomfloatingtoolbar;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.accessibilityutil.COUIAccessibilityUtil;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.coui.appcompat.state.COUIMaskRippleDrawable;
import com.support.bottomnavigation.R$attr;
import com.support.bottomnavigation.R$dimen;
import com.support.bottomnavigation.R$id;
import com.support.bottomnavigation.R$layout;
import com.support.reddot.R$string;

/* loaded from: classes5.dex */
public class COUIBottomFloatingToolbarItemView extends FrameLayout {
    private final COUIHintRedDot mCOUIHintRedDot;
    private final int mDefRedDotOffset;
    private int mGroupId;
    private final ImageView mIcon;
    private final COUIMaskRippleDrawable mMaskRippleDrawable;
    private final String mRedDotDescription;
    private final Rect mRedDotRect;
    private boolean mShowRedDot;
    private final TextView mTitle;

    public COUIBottomFloatingToolbarItemView(@NonNull Context context) {
        this(context, null);
    }

    private boolean hasIcon() {
        if (this.mIcon.getDrawable() != null) {
            return true;
        }
        return false;
    }

    private void layoutRedDot() {
        int i;
        COUIHintRedDot cOUIHintRedDot = this.mCOUIHintRedDot;
        if (this.mShowRedDot) {
            i = 0;
        } else {
            i = 8;
        }
        cOUIHintRedDot.setVisibility(i);
        if (this.mShowRedDot) {
            if (ViewCompat.getLayoutDirection(this) == 1) {
                this.mRedDotRect.set((-this.mCOUIHintRedDot.getMeasuredWidth()) / 2, (-this.mCOUIHintRedDot.getMeasuredHeight()) / 2, this.mCOUIHintRedDot.getMeasuredWidth() / 2, this.mCOUIHintRedDot.getMeasuredHeight() / 2);
                Rect rect = this.mRedDotRect;
                int i2 = this.mDefRedDotOffset;
                rect.offset(i2, i2);
            } else {
                this.mRedDotRect.set(getWidth() - (this.mCOUIHintRedDot.getMeasuredWidth() / 2), (-this.mCOUIHintRedDot.getMeasuredHeight()) / 2, (this.mCOUIHintRedDot.getMeasuredWidth() / 2) + getWidth(), this.mCOUIHintRedDot.getMeasuredHeight() / 2);
                Rect rect2 = this.mRedDotRect;
                int i3 = this.mDefRedDotOffset;
                rect2.offset(-i3, i3);
            }
            COUIHintRedDot cOUIHintRedDot2 = this.mCOUIHintRedDot;
            Rect rect3 = this.mRedDotRect;
            cOUIHintRedDot2.layout(rect3.left, rect3.top, rect3.right, rect3.bottom);
        }
    }

    private void measureTitleOrIcon() {
        if (hasIcon()) {
            this.mTitle.setVisibility(8);
            this.mIcon.setVisibility(0);
            this.mMaskRippleDrawable.setCircleRippleMask(getResources().getDimensionPixelSize(R$dimen.coui_floating_toolbar_mask_view_icon_radius));
            return;
        }
        this.mIcon.setVisibility(8);
        this.mTitle.setVisibility(0);
        this.mMaskRippleDrawable.setCustomRippleMask();
    }

    public void apply(COUIBottomFloatingToolbarItem cOUIBottomFloatingToolbarItem) {
        setId(cOUIBottomFloatingToolbarItem.getId());
        setIcon(cOUIBottomFloatingToolbarItem.getIcon());
        setTitle(cOUIBottomFloatingToolbarItem.getTitle());
        setGroupId(cOUIBottomFloatingToolbarItem.getGroupId());
        setContentDescription(cOUIBottomFloatingToolbarItem.getDescription());
        setShowRedDot(cOUIBottomFloatingToolbarItem.isShowRedDot());
        setEnabled(cOUIBottomFloatingToolbarItem.isEnabled());
    }

    public int getGroupId() {
        return this.mGroupId;
    }

    public Drawable getIcon() {
        return this.mIcon.getDrawable();
    }

    public boolean getShowRedDot() {
        return this.mShowRedDot;
    }

    public CharSequence getTitle() {
        return this.mTitle.getText();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (getContentDescription() == null || getContentDescription().length() == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append((Object) this.mTitle.getText());
            if (this.mShowRedDot) {
                str = "," + this.mRedDotDescription;
            } else {
                str = "";
            }
            sb.append(str);
            accessibilityNodeInfo.setContentDescription(sb.toString());
        }
        accessibilityNodeInfo.setClassName(COUIAccessibilityUtil.BUTTON_CLASS_NAME);
    }

    @Override // android.widget.FrameLayout, android.view.View, android.view.ViewGroup
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        layoutRedDot();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        measureTitleOrIcon();
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.mIcon.setEnabled(z);
        this.mTitle.setEnabled(z);
        if (!z) {
            setShowRedDot(false);
        }
    }

    public void setGroupId(int i) {
        this.mGroupId = i;
    }

    public void setIcon(Drawable drawable) {
        this.mIcon.setImageDrawable(drawable);
    }

    public void setShowRedDot(boolean z) {
        int i;
        this.mShowRedDot = z;
        COUIHintRedDot cOUIHintRedDot = this.mCOUIHintRedDot;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        cOUIHintRedDot.setVisibility(i);
    }

    public void setTitle(CharSequence charSequence) {
        this.mTitle.setText(charSequence);
    }

    public COUIBottomFloatingToolbarItemView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiFloatingToolbarStyle);
    }

    public COUIBottomFloatingToolbarItemView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public COUIBottomFloatingToolbarItemView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mDefRedDotOffset = getResources().getDimensionPixelSize(R$dimen.coui_floating_toolbar_red_dot_offset);
        this.mRedDotDescription = getResources().getString(R$string.red_dot_description);
        this.mShowRedDot = false;
        LayoutInflater.from(context).inflate(R$layout.coui_floating_toolbar_item, (ViewGroup) this, true);
        this.mIcon = (ImageView) findViewById(R$id.floating_tool_bar_item_icon_view);
        this.mTitle = (TextView) findViewById(R$id.floating_tool_bar_item_text_view);
        this.mCOUIHintRedDot = (COUIHintRedDot) findViewById(R$id.red_dot);
        this.mRedDotRect = new Rect();
        setClickable(true);
        setFocusable(true);
        COUIMaskRippleDrawable cOUIMaskRippleDrawable = new COUIMaskRippleDrawable(context);
        this.mMaskRippleDrawable = cOUIMaskRippleDrawable;
        cOUIMaskRippleDrawable.setCustomRippleMask();
        cOUIMaskRippleDrawable.setDrawableEnabled(true);
        setBackground(cOUIMaskRippleDrawable);
        setLayoutDirection(3);
        Resources resources = getResources();
        int i3 = R$dimen.coui_floating_toolbar_item_height;
        setMinimumWidth(resources.getDimensionPixelSize(i3));
        setMinimumHeight(getResources().getDimensionPixelSize(i3));
    }
}
