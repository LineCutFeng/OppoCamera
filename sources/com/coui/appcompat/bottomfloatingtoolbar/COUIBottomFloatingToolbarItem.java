package com.coui.appcompat.bottomfloatingtoolbar;

import android.graphics.drawable.Drawable;
import android.view.View;

/* loaded from: classes5.dex */
public class COUIBottomFloatingToolbarItem {
    private Drawable mIcon;
    private CharSequence mTitle;
    private View mView;
    private int mId = -1;
    private int mGroupId = 0;
    private CharSequence mDescription = "";
    private boolean mShowRedDot = false;
    private boolean mEnabled = false;

    /* loaded from: classes5.dex */
    public static class Builder {
        private CharSequence mDescription;
        private Drawable mIcon;
        private CharSequence mTitle;
        private View mView;
        private int mId = -1;
        private int mGroupId = 0;
        private boolean mShowRedDot = false;
        private boolean mEnabled = true;

        public COUIBottomFloatingToolbarItem build() {
            COUIBottomFloatingToolbarItem cOUIBottomFloatingToolbarItem = new COUIBottomFloatingToolbarItem();
            cOUIBottomFloatingToolbarItem.apply(this);
            return cOUIBottomFloatingToolbarItem;
        }

        public Builder reset() {
            this.mId = -1;
            this.mGroupId = 0;
            this.mIcon = null;
            this.mTitle = "";
            this.mDescription = "";
            this.mShowRedDot = false;
            this.mEnabled = true;
            this.mView = null;
            return this;
        }

        public Builder setCustomView(View view) {
            this.mView = view;
            return this;
        }

        public Builder setDescription(CharSequence charSequence) {
            this.mDescription = charSequence;
            return this;
        }

        public Builder setEnabled(boolean z) {
            this.mEnabled = z;
            return this;
        }

        public Builder setGroupId(int i) {
            this.mGroupId = i;
            return this;
        }

        public Builder setIcon(Drawable drawable) {
            this.mIcon = drawable;
            return this;
        }

        public Builder setId(int i) {
            this.mId = i;
            return this;
        }

        public Builder setShowRedDot(boolean z) {
            this.mShowRedDot = z;
            return this;
        }

        public Builder setTitle(String str) {
            this.mTitle = str;
            return this;
        }
    }

    /* access modifiers changed from: private */
    public void apply(Builder builder) {
        this.mId = builder.mId;
        this.mGroupId = builder.mGroupId;
        this.mIcon = builder.mIcon;
        this.mTitle = builder.mTitle;
        this.mDescription = builder.mDescription;
        this.mShowRedDot = builder.mShowRedDot;
        this.mEnabled = builder.mEnabled;
        View view = builder.mView;
        this.mView = view;
        if (view != null) {
            view.setId(builder.mId);
        }
    }

    public CharSequence getDescription() {
        return this.mDescription;
    }

    public int getGroupId() {
        return this.mGroupId;
    }

    public Drawable getIcon() {
        return this.mIcon;
    }

    public int getId() {
        return this.mId;
    }

    public CharSequence getTitle() {
        return this.mTitle;
    }

    public View getView() {
        View view = this.mView;
        if (view != null) {
            view.setId(this.mId);
        }
        return this.mView;
    }

    public boolean isEnabled() {
        return this.mEnabled;
    }

    public boolean isShowRedDot() {
        return this.mShowRedDot;
    }

    public void setDescription(CharSequence charSequence) {
        this.mDescription = charSequence;
    }

    public void setEnabled(boolean z) {
        this.mEnabled = z;
    }

    public void setGroupId(int i) {
        this.mGroupId = i;
    }

    public void setIcon(Drawable drawable) {
        this.mIcon = drawable;
    }

    public void setId(int i) {
        this.mId = i;
    }

    public void setShowRedDot(boolean z) {
        this.mShowRedDot = z;
    }

    public void setTitle(CharSequence charSequence) {
        this.mTitle = charSequence;
    }

    public void setView(View view) {
        this.mView = view;
    }

    public String toString() {
        return "COUIBottomFloatingToolbarItem{mDescription=" + ((Object) this.mDescription) + ", mId=" + this.mId + ", mGroupId=" + this.mGroupId + ", mIcon=" + this.mIcon + ", mTitle='" + ((Object) this.mTitle) + "', mShowRedDot=" + this.mShowRedDot + ", mEnabled=" + this.mEnabled + ", mView=" + this.mView + '}';
    }
}
