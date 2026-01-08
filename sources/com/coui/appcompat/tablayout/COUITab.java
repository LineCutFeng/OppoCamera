package com.coui.appcompat.tablayout;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.content.res.ResourcesCompat;
import com.coui.appcompat.reddot.COUIHintRedDot;

/* loaded from: classes5.dex */
public class COUITab {
    public static final int INVALID_POSITION = -1;
    private CharSequence mContentDesc;
    private View mCustomView;
    private Drawable mIcon;
    COUITabLayout mParent;
    private Object mTag;
    private CharSequence mText;
    COUITabView mView;
    private int mPosition = -1;
    private boolean mIsBold = true;

    @Nullable
    public CharSequence getContentDescription() {
        return this.mContentDesc;
    }

    @Nullable
    public View getCustomView() {
        return this.mCustomView;
    }

    @Nullable
    public Drawable getIcon() {
        return this.mIcon;
    }

    @Deprecated
    public int getPointMode() {
        COUITabView cOUITabView = this.mView;
        if (cOUITabView == null || cOUITabView.getHintRedDot() == null) {
            return 0;
        }
        return this.mView.getHintRedDot().getPointMode();
    }

    @Deprecated
    public int getPointNumber() {
        COUITabView cOUITabView = this.mView;
        if (cOUITabView == null || cOUITabView.getHintRedDot() == null) {
            return 0;
        }
        return this.mView.getHintRedDot().getPointNumber();
    }

    public int getPosition() {
        return this.mPosition;
    }

    @Nullable
    public COUIHintRedDot getRedPoint() {
        COUITabView cOUITabView = this.mView;
        if (cOUITabView != null) {
            return cOUITabView.getHintRedDot();
        }
        return null;
    }

    public boolean getSelectedByClick() {
        COUITabView cOUITabView = this.mView;
        if (cOUITabView != null) {
            return cOUITabView.getSelectedByClick();
        }
        return false;
    }

    @Nullable
    public Object getTag() {
        return this.mTag;
    }

    @Nullable
    public CharSequence getText() {
        return this.mText;
    }

    public COUITabView getView() {
        return this.mView;
    }

    public boolean isBold() {
        return this.mIsBold;
    }

    public boolean isSelected() {
        COUITabLayout cOUITabLayout = this.mParent;
        if (cOUITabLayout == null) {
            throw new IllegalArgumentException("Tab not attached to a COUITabLayout");
        } else if (cOUITabLayout.getSelectedTabPosition() == this.mPosition) {
            return true;
        } else {
            return false;
        }
    }

    public void reset() {
        this.mParent = null;
        this.mView = null;
        this.mTag = null;
        this.mIcon = null;
        this.mText = null;
        this.mContentDesc = null;
        this.mPosition = -1;
        this.mCustomView = null;
    }

    public void select() {
        COUITabLayout cOUITabLayout = this.mParent;
        if (cOUITabLayout != null) {
            cOUITabLayout.selectTab(this);
            return;
        }
        throw new IllegalArgumentException("Tab not attached to a COUITabLayout");
    }

    public void setBold(boolean z) {
        this.mIsBold = z;
    }

    @NonNull
    public COUITab setContentDescription(@StringRes int i) {
        COUITabLayout cOUITabLayout = this.mParent;
        if (cOUITabLayout != null) {
            return setContentDescription(cOUITabLayout.getResources().getText(i));
        }
        throw new IllegalArgumentException("Tab not attached to a COUITabLayout");
    }

    @NonNull
    public COUITab setCustomView(@Nullable View view) {
        this.mCustomView = view;
        return this;
    }

    @NonNull
    public COUITab setIcon(@Nullable Drawable drawable) {
        this.mIcon = drawable;
        updateView();
        return this;
    }

    @Deprecated
    public COUITab setPointMode(int i) {
        COUITabView cOUITabView = this.mView;
        if (!(cOUITabView == null || cOUITabView.getHintRedDot() == null || i == this.mView.getHintRedDot().getPointMode())) {
            this.mView.getHintRedDot().setPointMode(i);
        }
        return this;
    }

    @Deprecated
    public COUITab setPointNumber(int i) {
        COUITabView cOUITabView = this.mView;
        if (!(cOUITabView == null || cOUITabView.getHintRedDot() == null || i == this.mView.getHintRedDot().getPointNumber())) {
            this.mView.getHintRedDot().setPointNumber(i);
        }
        return this;
    }

    public void setPosition(int i) {
        this.mPosition = i;
    }

    @NonNull
    public COUITab setTag(@Nullable Object obj) {
        this.mTag = obj;
        return this;
    }

    @NonNull
    public COUITab setText(@Nullable CharSequence charSequence) {
        this.mText = charSequence;
        updateView();
        return this;
    }

    public COUITab updateTabView() {
        updateView();
        return this;
    }

    public void updateView() {
        COUITabView cOUITabView = this.mView;
        if (cOUITabView != null) {
            cOUITabView.update();
        }
    }

    @NonNull
    public COUITab setCustomView(@LayoutRes int i) {
        COUITabLayout cOUITabLayout = this.mParent;
        if (cOUITabLayout != null) {
            this.mCustomView = LayoutInflater.from(cOUITabLayout.getContext()).inflate(i, (ViewGroup) this.mParent, false);
            return this;
        }
        throw new IllegalArgumentException("Tab not attached to a COUITabLayout");
    }

    @NonNull
    public COUITab setIcon(@DrawableRes int i) {
        COUITabLayout cOUITabLayout = this.mParent;
        if (cOUITabLayout != null) {
            return setIcon(ResourcesCompat.getDrawable(cOUITabLayout.getResources(), i, null));
        }
        throw new IllegalArgumentException("Tab not attached to a TabLayout");
    }

    @NonNull
    public COUITab setText(@StringRes int i) {
        COUITabLayout cOUITabLayout = this.mParent;
        if (cOUITabLayout != null) {
            return setText(cOUITabLayout.getResources().getText(i));
        }
        throw new IllegalArgumentException("Tab not attached to a TabLayout");
    }

    @NonNull
    public COUITab setContentDescription(@Nullable CharSequence charSequence) {
        this.mContentDesc = charSequence;
        updateView();
        return this;
    }
}
