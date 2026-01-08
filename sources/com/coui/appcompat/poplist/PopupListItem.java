package com.coui.appcompat.poplist;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.ColorInt;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* loaded from: classes5.dex */
public class PopupListItem {
    public static final int MENU_GROUP_ITEM_ACTIVATED_IN_MAIN = 1;
    public static final int MENU_GROUP_ITEM_ACTIVATED_IN_SUB = 2;
    public static final int MENU_GROUP_ITEM_INACTIVE = 0;
    public static final int MENU_HINT_TYPE_CUSTOM = 1;
    public static final int MENU_HINT_TYPE_NONE = -1;
    public static final int MENU_HINT_TYPE_RED_DOT = 0;
    public static final int MENU_ITEM_FORCE_TINT_ALL = 7;
    public static final int MENU_ITEM_FORCE_TINT_ICON = 1;
    public static final int MENU_ITEM_FORCE_TINT_NONE = 0;
    public static final int MENU_ITEM_FORCE_TINT_STATE_ICON = 4;
    public static final int MENU_ITEM_FORCE_TINT_TITLE = 2;
    public static final int MENU_ITEM_TYPE_ALERT = 1;
    public static final int MENU_ITEM_TYPE_CUSTOM = 2;
    public static final int MENU_ITEM_TYPE_DEFAULT = 0;
    public static final int MENU_ITEM_TYPE_HEADER = 3;
    private View mCustomHintView;
    private View mCustomItemView;
    private String mDescription;
    private String mDescriptionContentDescription;
    private int mForceTint;
    private int mGroupId;
    private int mGroupState;
    private int mHintType;
    private Drawable mIcon;
    private int mIconId;
    private int mId;
    private boolean mIsChecked;
    private boolean mIsEnable;
    private int mItemType;
    private int mRedDotAmount;
    private String mRedDotText;
    private Drawable mStateIcon;
    private int mStateIconId;
    private ArrayList<PopupListItem> mSubMenuItemList;
    private String mTitle;
    private ColorStateList mTitleColor;
    private String mTitleContentDescription;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes5.dex */
    public @interface PopupMenuGroupState {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes5.dex */
    public @interface PopupMenuItemHintType {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes5.dex */
    public @interface PopupMenuItemType {
    }

    public PopupListItem() {
        this.mId = -1;
        this.mGroupId = 0;
        this.mItemType = 0;
        this.mHintType = -1;
        this.mGroupState = 0;
        this.mForceTint = 7;
        this.mRedDotAmount = -1;
        this.mIconId = 0;
        this.mStateIconId = 0;
    }

    /* access modifiers changed from: private */
    public void apply(Builder builder) {
        this.mId = builder.mId;
        this.mIconId = builder.mIconId;
        this.mIcon = builder.mIcon;
        this.mIsEnable = builder.mIsEnable;
        this.mTitle = builder.mTitle;
        this.mTitleContentDescription = builder.mTitleContentDescription;
        this.mDescriptionContentDescription = builder.mDescriptionContentDescription;
        this.mDescription = builder.mDescription;
        this.mItemType = builder.mItemType;
        this.mIsChecked = builder.mIsChecked;
        this.mStateIconId = builder.mStateIconId;
        this.mStateIcon = builder.mStateIcon;
        this.mHintType = builder.mHintType;
        this.mRedDotText = builder.mRedDotText;
        this.mRedDotAmount = builder.mRedDotAmount;
        this.mForceTint = builder.mForceTint;
        ColorStateList colorStateList = builder.mTitleColor;
        this.mTitleColor = colorStateList;
        if (colorStateList != null) {
            this.mForceTint &= -3;
        }
        if (this.mHintType == 1) {
            this.mCustomHintView = builder.mCustomHintView;
            builder.mCustomHintView = null;
        }
        this.mGroupId = builder.mGroupId;
        if (builder.mSubMenuItemList != null) {
            this.mSubMenuItemList = builder.mSubMenuItemList;
            builder.mSubMenuItemList = null;
        }
        this.mCustomItemView = builder.mCustomItemView;
    }

    public View getCustomHintView() {
        return this.mCustomHintView;
    }

    public View getCustomItemView() {
        return this.mCustomItemView;
    }

    public String getDescription() {
        return this.mDescription;
    }

    public String getDescriptionContentDescription() {
        return this.mDescriptionContentDescription;
    }

    public int getForceTint() {
        return this.mForceTint;
    }

    public int getGroupId() {
        return this.mGroupId;
    }

    public int getGroupState() {
        return this.mGroupState;
    }

    public int getHintType() {
        return this.mHintType;
    }

    public Drawable getIcon() {
        return this.mIcon;
    }

    public int getIconId() {
        return this.mIconId;
    }

    public int getId() {
        return this.mId;
    }

    @Deprecated
    public int getItemColorSpecial() {
        return -1;
    }

    public int getItemType() {
        return this.mItemType;
    }

    @Deprecated
    public Drawable getOperateIcon() {
        return this.mStateIcon;
    }

    public int getRedDotAmount() {
        return this.mRedDotAmount;
    }

    public String getRedDotText() {
        return this.mRedDotText;
    }

    public Drawable getStateIcon() {
        return this.mStateIcon;
    }

    public int getStateIconId() {
        return this.mStateIconId;
    }

    @Deprecated
    public ArrayList<PopupListItem> getSubArray() {
        return this.mSubMenuItemList;
    }

    public ArrayList<PopupListItem> getSubMenuItemList() {
        return this.mSubMenuItemList;
    }

    public String getTitle() {
        return this.mTitle;
    }

    @Deprecated
    public int getTitleColorInt() {
        return -1;
    }

    public ColorStateList getTitleColorList() {
        return this.mTitleColor;
    }

    public String getTitleContentDescription() {
        return this.mTitleContentDescription;
    }

    @Deprecated
    public boolean hasSubArray() {
        return hasSubMenu();
    }

    public boolean hasSubMenu() {
        ArrayList<PopupListItem> arrayList = this.mSubMenuItemList;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        return true;
    }

    @Deprecated
    public boolean isCheckable() {
        return true;
    }

    public boolean isChecked() {
        return this.mIsChecked;
    }

    public boolean isEnable() {
        return this.mIsEnable;
    }

    public void setChecked(boolean z) {
        this.mIsChecked = z;
    }

    public void setCustomHintView(View view) {
        this.mCustomHintView = view;
    }

    public void setCustomItemView(View view) {
        this.mCustomItemView = view;
    }

    public void setDescription(String str) {
        this.mDescription = str;
    }

    public void setDescriptionContentDescription(String str) {
        this.mTitleContentDescription = str;
    }

    public void setEnable(boolean z) {
        this.mIsEnable = z;
    }

    public void setForceTint(int i) {
        this.mForceTint = i;
    }

    public void setGroupId(int i) {
        this.mGroupId = i;
    }

    public void setGroupState(int i) {
        this.mGroupState = i;
    }

    public void setHintType(int i) {
        this.mHintType = i;
    }

    public void setIcon(Drawable drawable) {
        this.mIcon = drawable;
    }

    public void setIconId(int i) {
        this.mIconId = i;
    }

    public void setId(int i) {
        this.mId = i;
    }

    public void setItemType(int i) {
        this.mItemType = i;
    }

    @Deprecated
    public void setOperateIcon(Drawable drawable) {
        this.mStateIcon = drawable;
    }

    public void setRedDotAmount(int i) {
        this.mRedDotAmount = i;
    }

    public void setRedDotText(String str) {
        this.mRedDotText = str;
    }

    public void setStateIcon(Drawable drawable) {
        this.mStateIcon = drawable;
    }

    public void setStateIconId(int i) {
        this.mStateIconId = i;
    }

    @Deprecated
    public void setSubArray(ArrayList<PopupListItem> arrayList) {
        this.mSubMenuItemList = arrayList;
    }

    public void setSubMenuItemList(ArrayList<PopupListItem> arrayList) {
        this.mSubMenuItemList = arrayList;
    }

    public void setTitle(String str) {
        this.mTitle = str;
    }

    public void setTitleColorList(ColorStateList colorStateList) {
        this.mTitleColor = colorStateList;
    }

    public void setTitleContentDescription(String str) {
        this.mTitleContentDescription = str;
    }

    @Deprecated
    public PopupListItem(String str, boolean z) {
        this((Drawable) null, str, z);
    }

    @Deprecated
    public PopupListItem(int i, String str, boolean z) {
        this.mId = -1;
        this.mGroupId = 0;
        this.mItemType = 0;
        this.mHintType = -1;
        this.mGroupState = 0;
        this.mForceTint = 7;
        this.mRedDotAmount = -1;
        this.mStateIconId = 0;
        this.mIconId = i;
        this.mTitle = str;
        this.mIsEnable = z;
    }

    /* loaded from: classes5.dex */
    public static class Builder {
        private String mDescription;
        private String mDescriptionContentDescription;
        private String mRedDotText;
        private String mTitle;
        private String mTitleContentDescription;
        private int mId = -1;
        private int mIconId = 0;
        private int mGroupId = 0;
        private int mStateIconId = 0;
        private int mRedDotAmount = -1;
        private int mForceTint = 7;
        private int mItemType = 0;
        private int mHintType = -1;
        private boolean mIsEnable = true;
        private boolean mIsChecked = false;
        private Drawable mIcon = null;
        private Drawable mStateIcon = null;
        private ColorStateList mTitleColor = null;
        private ArrayList<PopupListItem> mSubMenuItemList = null;
        private View mCustomHintView = null;
        private View mCustomItemView = null;

        public PopupListItem build() {
            PopupListItem popupListItem = new PopupListItem();
            popupListItem.apply(this);
            return popupListItem;
        }

        public Builder reset() {
            this.mId = -1;
            this.mIconId = 0;
            this.mIcon = null;
            this.mIsEnable = true;
            this.mTitle = null;
            this.mDescription = null;
            this.mItemType = 0;
            this.mTitleColor = null;
            this.mIsChecked = false;
            this.mStateIconId = 0;
            this.mStateIcon = null;
            this.mHintType = -1;
            this.mRedDotText = null;
            this.mRedDotAmount = -1;
            this.mForceTint = 7;
            this.mCustomHintView = null;
            this.mGroupId = 0;
            this.mSubMenuItemList = null;
            this.mCustomItemView = null;
            return this;
        }

        public Builder setCustomHintView(View view) {
            this.mCustomHintView = view;
            return this;
        }

        public Builder setCustomItemView(View view) {
            this.mCustomItemView = view;
            return this;
        }

        public Builder setDescription(String str) {
            this.mDescription = str;
            return this;
        }

        public Builder setDescriptionContentDescription(String str) {
            this.mDescriptionContentDescription = str;
            return this;
        }

        public Builder setForceTint(int i) {
            this.mForceTint = i;
            return this;
        }

        public Builder setGroupId(int i) {
            this.mGroupId = i;
            return this;
        }

        public Builder setHintType(int i) {
            this.mHintType = i;
            return this;
        }

        public Builder setIcon(Drawable drawable) {
            this.mIcon = drawable;
            return this;
        }

        public Builder setIconId(int i) {
            this.mIconId = i;
            return this;
        }

        public Builder setId(int i) {
            this.mId = i;
            return this;
        }

        public Builder setIsChecked(boolean z) {
            this.mIsChecked = z;
            return this;
        }

        public Builder setIsEnable(boolean z) {
            this.mIsEnable = z;
            return this;
        }

        public Builder setItemType(int i) {
            this.mItemType = i;
            return this;
        }

        @Deprecated
        public Builder setOperateIcon(Drawable drawable) {
            this.mStateIcon = drawable;
            return this;
        }

        public Builder setRedDotAmount(int i) {
            this.mRedDotAmount = i;
            return this;
        }

        public Builder setRedDotText(String str) {
            this.mRedDotText = str;
            return this;
        }

        public Builder setStateIcon(Drawable drawable) {
            this.mStateIcon = drawable;
            return this;
        }

        public Builder setStateIconId(int i) {
            this.mStateIconId = i;
            return this;
        }

        @Deprecated
        public Builder setSubArray(ArrayList<PopupListItem> arrayList) {
            this.mSubMenuItemList = arrayList;
            return this;
        }

        public Builder setSubMenuItemList(ArrayList<PopupListItem> arrayList) {
            this.mSubMenuItemList = arrayList;
            return this;
        }

        public Builder setTitle(String str) {
            this.mTitle = str;
            return this;
        }

        public Builder setTitleColorList(ColorStateList colorStateList) {
            this.mTitleColor = colorStateList;
            return this;
        }

        public Builder setTitleContentDescription(String str) {
            this.mTitleContentDescription = str;
            return this;
        }

        @Deprecated
        public Builder setHasSubArray(boolean z) {
            return this;
        }

        @Deprecated
        public Builder setIsCheckable(boolean z) {
            return this;
        }

        @Deprecated
        public Builder setIsClickSubArray(boolean z) {
            return this;
        }

        @Deprecated
        public Builder setItemColorSpecial(@ColorInt int i) {
            return this;
        }

        @Deprecated
        public Builder setTitleColorInt(@ColorInt int i) {
            return this;
        }
    }

    @Deprecated
    public void setCheckable(boolean z) {
    }

    @Deprecated
    public void setHasSubArray(boolean z) {
    }

    @Deprecated
    public void setItemColorSpecial(int i) {
    }

    @Deprecated
    public void setTitleColorInt(int i) {
    }

    @Deprecated
    public PopupListItem(String str, boolean z, int i) {
        this((Drawable) null, str, z);
        this.mGroupId = i;
    }

    @Deprecated
    public PopupListItem(Drawable drawable, String str, boolean z) {
        this(drawable, str, z, -1);
    }

    @Deprecated
    public PopupListItem(Drawable drawable, String str, boolean z, int i) {
        this(drawable, str, false, false, i, z);
    }

    @Deprecated
    public PopupListItem(Drawable drawable, String str, boolean z, boolean z2) {
        this(drawable, str, z, false, z2);
    }

    @Deprecated
    public PopupListItem(Drawable drawable, String str, boolean z, boolean z2, boolean z3) {
        this(drawable, str, z, z2, -1, z3);
    }

    @Deprecated
    public PopupListItem(Drawable drawable, String str, boolean z, boolean z2, int i, boolean z3) {
        this(drawable, str, z, z2, i, z3, null);
    }

    @Deprecated
    public PopupListItem(Drawable drawable, String str, boolean z, boolean z2, int i, boolean z3, ArrayList<PopupListItem> arrayList) {
        this(drawable, str, z, z2, i, z3, arrayList, null);
    }

    @Deprecated
    public PopupListItem(Drawable drawable, String str, boolean z, boolean z2, int i, boolean z3, ArrayList<PopupListItem> arrayList, String str2) {
        this(drawable, str, z, z2, i, z3, arrayList, str2, null);
    }

    @Deprecated
    public PopupListItem(Drawable drawable, String str, boolean z, boolean z2, int i, boolean z3, ArrayList<PopupListItem> arrayList, String str2, Drawable drawable2) {
        this(drawable, str, z, z2, i, z3, arrayList, str2, drawable2, -1);
    }

    @Deprecated
    public PopupListItem(Drawable drawable, String str, boolean z, boolean z2, int i, boolean z3, ArrayList<PopupListItem> arrayList, String str2, Drawable drawable2, int i2) {
        this(drawable, str, z, z2, i, z3, arrayList, str2, drawable2, i2, -1);
    }

    @Deprecated
    public PopupListItem(Drawable drawable, String str, boolean z, boolean z2, int i, boolean z3, ArrayList<PopupListItem> arrayList, String str2, Drawable drawable2, int i2, int i3) {
        this.mId = -1;
        this.mItemType = 0;
        this.mHintType = -1;
        this.mGroupState = 0;
        this.mForceTint = 7;
        this.mIconId = 0;
        this.mStateIconId = 0;
        this.mIcon = drawable;
        this.mTitle = str;
        this.mIsChecked = z2;
        this.mIsEnable = z3;
        this.mRedDotAmount = i;
        this.mSubMenuItemList = arrayList;
        this.mRedDotText = str2;
        this.mStateIcon = drawable2;
        this.mGroupId = i3;
    }
}
