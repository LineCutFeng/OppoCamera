package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import androidx.annotation.ArrayRes;
import androidx.annotation.NonNull;
import androidx.core.content.res.TypedArrayUtils;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.poplist.COUIClickSelectMenu;
import com.coui.appcompat.poplist.PopupListItem;
import com.coui.appcompat.poplist.PreciseClickHelper;
import com.coui.appcompat.uiutil.AnimLevel;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.aiunit.vision.be8;
import com.support.preference.R$attr;
import com.support.preference.R$styleable;
import java.util.ArrayList;

/* loaded from: classes5.dex */
public class COUIMenuPreference extends COUIPreference {
    private static final String TAG = "COUIMenuPreference";
    private AnimLevel mBlurMinAnimLevel;
    private COUIClickSelectMenu mCouiClickSelectMenu;
    private boolean mEnableAddExtraWdith;
    private CharSequence[] mEntries;
    private CharSequence[] mEntryValues;
    private int[] mGroupIds;
    private boolean mHelperEnabled;
    private final AdapterView.OnItemClickListener mItemClickListener;
    private PreciseClickHelper.OnPreciseClickListener mListener;
    private int mMaxShowItemCount;
    private int mPopInputMethod;
    private ArrayList<PopupListItem> mPopupListItems;
    private ColorStateList mSelectItemColor;
    private String mSummary;
    private boolean mUseBackgroundBlur;
    private String mValue;
    private boolean mValueSet;

    public COUIMenuPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    private int getValueIndex() {
        return findIndexOfValue(this.mValue);
    }

    public int findIndexOfValue(String str) {
        CharSequence[] charSequenceArr;
        if (str == null || (charSequenceArr = this.mEntryValues) == null) {
            return 0;
        }
        for (int length = charSequenceArr.length - 1; length >= 0; length--) {
            if (!TextUtils.isEmpty(this.mEntryValues[length]) && this.mEntryValues[length].equals(str)) {
                return length;
            }
        }
        return 0;
    }

    public CharSequence[] getEntries() {
        return this.mEntries;
    }

    public CharSequence[] getEntryValues() {
        return this.mEntryValues;
    }

    @Override // androidx.preference.Preference
    public CharSequence getSummary() {
        if (getSummaryProvider() != null) {
            return getSummaryProvider().provideSummary(this);
        }
        String value = getValue();
        CharSequence summary = super.getSummary();
        String str = this.mSummary;
        if (str == null) {
            return summary;
        }
        Object[] objArr = new Object[1];
        if (value == null) {
            value = "";
        }
        objArr[0] = value;
        String format = String.format(str, objArr);
        if (TextUtils.equals(format, summary)) {
            return summary;
        }
        Log.w(TAG, "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
        return format;
    }

    public String getValue() {
        return this.mValue;
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public void onBindViewHolder(final PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        if (this.mCouiClickSelectMenu == null) {
            this.mCouiClickSelectMenu = new COUIClickSelectMenu(getContext(), preferenceViewHolder.itemView);
        }
        this.mCouiClickSelectMenu.getPopup().setUseBackgroundBlur(this.mUseBackgroundBlur, this.mBlurMinAnimLevel);
        this.mCouiClickSelectMenu.getPopup().setInputMethodMode(this.mPopInputMethod);
        ColorStateList colorStateList = this.mSelectItemColor;
        if (colorStateList != null) {
            this.mCouiClickSelectMenu.registerForClickSelectItems(preferenceViewHolder.itemView, this.mPopupListItems, colorStateList.getDefaultColor());
        } else {
            this.mCouiClickSelectMenu.registerForClickSelectItems(preferenceViewHolder.itemView, this.mPopupListItems);
        }
        this.mCouiClickSelectMenu.setEnableAddExtraWidth(this.mEnableAddExtraWdith);
        this.mCouiClickSelectMenu.setHelperEnabled(this.mHelperEnabled);
        PreciseClickHelper.OnPreciseClickListener onPreciseClickListener = this.mListener;
        if (onPreciseClickListener != null) {
            this.mCouiClickSelectMenu.setOnPreciseClickListener(onPreciseClickListener);
        }
        this.mCouiClickSelectMenu.setOnItemClickListener(this.mItemClickListener);
        this.mCouiClickSelectMenu.setMaxShowItemCount(this.mMaxShowItemCount);
        preferenceViewHolder.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.coui.appcompat.preference.COUIMenuPreference.2
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                preferenceViewHolder.itemView.removeOnAttachStateChangeListener(this);
                if (COUIMenuPreference.this.mCouiClickSelectMenu != null && COUIMenuPreference.this.mCouiClickSelectMenu.getPopup().isShowing()) {
                    COUIMenuPreference.this.mCouiClickSelectMenu.getPopup().dismiss();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
            }
        });
    }

    @Override // androidx.preference.Preference
    public Object onGetDefaultValue(TypedArray typedArray, int i) {
        return typedArray.getString(i);
    }

    @Override // androidx.preference.Preference
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(SavedState.class)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (!this.mValueSet) {
            setValue(savedState.mValue);
        }
    }

    @Override // androidx.preference.Preference
    public Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        if (isPersistent()) {
            return onSaveInstanceState;
        }
        SavedState savedState = new SavedState(onSaveInstanceState);
        savedState.mValue = getValue();
        return savedState;
    }

    @Override // androidx.preference.Preference
    public void onSetInitialValue(Object obj) {
        setValue(getPersistedString((String) obj));
    }

    public void setBlurMinAnimLevel(AnimLevel animLevel) {
        this.mBlurMinAnimLevel = animLevel;
        COUIClickSelectMenu cOUIClickSelectMenu = this.mCouiClickSelectMenu;
        if (cOUIClickSelectMenu != null) {
            cOUIClickSelectMenu.getPopup().setUseBackgroundBlur(this.mUseBackgroundBlur, this.mBlurMinAnimLevel);
        }
    }

    public void setEnableAddExtraWidth(boolean z) {
        this.mEnableAddExtraWdith = z;
    }

    @Override // androidx.preference.Preference
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setMenuShowEnabled(z);
    }

    public void setEntries(CharSequence[] charSequenceArr) {
        this.mEntries = charSequenceArr;
        this.mValueSet = false;
        if (charSequenceArr != null && charSequenceArr.length > 0) {
            this.mPopupListItems.clear();
            PopupListItem.Builder builder = new PopupListItem.Builder();
            for (int i = 0; i < charSequenceArr.length; i++) {
                PopupListItem.Builder title = builder.reset().setTitle((String) charSequenceArr[i]);
                int[] iArr = this.mGroupIds;
                title.setGroupId(iArr != null ? iArr[i] : -1);
                this.mPopupListItems.add(builder.build());
            }
        }
    }

    public void setEntryValues(CharSequence[] charSequenceArr) {
        this.mEntryValues = charSequenceArr;
        this.mValueSet = false;
        if (this.mEntries == null && charSequenceArr != null && charSequenceArr.length > 0) {
            this.mPopupListItems.clear();
            PopupListItem.Builder builder = new PopupListItem.Builder();
            for (int i = 0; i < charSequenceArr.length; i++) {
                PopupListItem.Builder title = builder.reset().setTitle((String) charSequenceArr[i]);
                int[] iArr = this.mGroupIds;
                title.setGroupId(iArr != null ? iArr[i] : -1);
                this.mPopupListItems.add(builder.build());
            }
        }
    }

    public void setMaxShowItemCount(int i) {
        if (this.mMaxShowItemCount != i) {
            this.mMaxShowItemCount = i;
            notifyChanged();
        }
    }

    public void setMenuItemSelectColor(ColorStateList colorStateList) {
        this.mSelectItemColor = colorStateList;
    }

    public void setMenuShow(boolean z) {
        COUIClickSelectMenu cOUIClickSelectMenu = this.mCouiClickSelectMenu;
        if (cOUIClickSelectMenu != null) {
            cOUIClickSelectMenu.setPopupState(z);
        }
    }

    public void setMenuShowEnabled(boolean z) {
        this.mHelperEnabled = z;
        COUIClickSelectMenu cOUIClickSelectMenu = this.mCouiClickSelectMenu;
        if (cOUIClickSelectMenu != null) {
            cOUIClickSelectMenu.setHelperEnabled(z);
        }
    }

    @Override // com.coui.appcompat.preference.COUIPreference
    public void setOnPreciseClickListener(PreciseClickHelper.OnPreciseClickListener onPreciseClickListener) {
        this.mListener = onPreciseClickListener;
    }

    public void setPopInputMethod(int i) {
        this.mPopInputMethod = i;
        COUIClickSelectMenu cOUIClickSelectMenu = this.mCouiClickSelectMenu;
        if (cOUIClickSelectMenu != null) {
            cOUIClickSelectMenu.getPopup().setInputMethodMode(this.mPopInputMethod);
        }
    }

    public void setPopupList(ArrayList<PopupListItem> arrayList) {
        this.mPopupListItems.clear();
        this.mPopupListItems.addAll(arrayList);
    }

    public void setReusePopup(boolean z) {
        COUIClickSelectMenu cOUIClickSelectMenu = this.mCouiClickSelectMenu;
        if (cOUIClickSelectMenu != null) {
            cOUIClickSelectMenu.getPopup().reuseMenuWhenOffsetChanged(z);
        }
    }

    @Override // androidx.preference.Preference
    public void setSummary(CharSequence charSequence) {
        super.setSummary(charSequence);
        if (charSequence == null && this.mSummary != null) {
            this.mSummary = null;
        } else if (charSequence != null && !charSequence.equals(this.mSummary)) {
            this.mSummary = charSequence.toString();
        }
    }

    public void setUseBackgroundBlur(boolean z) {
        this.mUseBackgroundBlur = z;
        COUIClickSelectMenu cOUIClickSelectMenu = this.mCouiClickSelectMenu;
        if (cOUIClickSelectMenu != null) {
            cOUIClickSelectMenu.getPopup().setUseBackgroundBlur(this.mUseBackgroundBlur, this.mBlurMinAnimLevel);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.CharSequence[]] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setValue(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = r7.mValue
            boolean r0 = android.text.TextUtils.equals(r0, r8)
            r1 = 1
            r0 = r0 ^ r1
            if (r0 != 0) goto L_0x000e
            boolean r0 = r7.mValueSet
            if (r0 != 0) goto L_0x0058
        L_0x000e:
            r7.mValue = r8
            r7.mValueSet = r1
            java.util.ArrayList<com.coui.appcompat.poplist.PopupListItem> r0 = r7.mPopupListItems
            int r0 = r0.size()
            if (r0 <= 0) goto L_0x0052
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto L_0x0052
            r0 = 0
            r2 = r0
        L_0x0022:
            java.util.ArrayList<com.coui.appcompat.poplist.PopupListItem> r3 = r7.mPopupListItems
            int r3 = r3.size()
            if (r2 >= r3) goto L_0x0052
            java.util.ArrayList<com.coui.appcompat.poplist.PopupListItem> r3 = r7.mPopupListItems
            java.lang.Object r3 = r3.get(r2)
            com.coui.appcompat.poplist.PopupListItem r3 = (com.coui.appcompat.poplist.PopupListItem) r3
            java.lang.String r4 = r3.getTitle()
            java.lang.CharSequence[] r5 = r7.mEntries
            if (r5 == 0) goto L_0x0041
            int r6 = r7.findIndexOfValue(r8)
            r5 = r5[r6]
            goto L_0x0042
        L_0x0041:
            r5 = r8
        L_0x0042:
            boolean r4 = android.text.TextUtils.equals(r4, r5)
            if (r4 == 0) goto L_0x004c
            r3.setChecked(r1)
            goto L_0x004f
        L_0x004c:
            r3.setChecked(r0)
        L_0x004f:
            int r2 = r2 + 1
            goto L_0x0022
        L_0x0052:
            r7.persistString(r8)
            r7.notifyChanged()
        L_0x0058:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.preference.COUIMenuPreference.setValue(java.lang.String):void");
    }

    public void setValueIndex(int i) {
        CharSequence[] charSequenceArr = this.mEntryValues;
        if (charSequenceArr != null) {
            setValue(charSequenceArr[i].toString());
        }
    }

    /* loaded from: classes5.dex */
    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.coui.appcompat.preference.COUIMenuPreference.SavedState.1
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        String mValue;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.mValue = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.mValue);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public COUIMenuPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        this.mItemClickListener = new AdapterView.OnItemClickListener() { // from class: com.coui.appcompat.preference.COUIMenuPreference.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i3, long j) {
                if (COUIMenuPreference.this.mEntryValues != null && i3 < COUIMenuPreference.this.mEntryValues.length && i3 >= 0) {
                    COUIMenuPreference cOUIMenuPreference = COUIMenuPreference.this;
                    if (cOUIMenuPreference.callChangeListener(cOUIMenuPreference.mEntryValues[i3].toString())) {
                        COUIMenuPreference cOUIMenuPreference2 = COUIMenuPreference.this;
                        cOUIMenuPreference2.setValue(cOUIMenuPreference2.mEntryValues[i3].toString());
                    }
                } else if (COUIMenuPreference.this.mEntryValues == null) {
                    COUILog.e(COUIMenuPreference.TAG, "OnItemClick, mEntryValues is null");
                } else {
                    StringBuilder a2 = be8.a("OnItemClick, position is error:", i3, ",length:");
                    a2.append(COUIMenuPreference.this.mEntryValues.length);
                    COUILog.e(COUIMenuPreference.TAG, a2.toString());
                }
                COUIMenuPreference.this.mCouiClickSelectMenu.dismiss();
            }
        };
        this.mPopupListItems = new ArrayList<>();
        this.mHelperEnabled = true;
        this.mEnableAddExtraWdith = true;
        this.mMaxShowItemCount = -1;
        this.mUseBackgroundBlur = false;
        this.mBlurMinAnimLevel = UIUtil.ANIM_LEVEL_SUPPORT_BLUR_MIN;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIMenuPreference, i, 0);
        int i3 = R$styleable.COUIMenuPreference_android_entryValues;
        this.mEntryValues = TypedArrayUtils.getTextArray(obtainStyledAttributes, i3, i3);
        int i4 = R$styleable.COUIMenuPreference_android_entries;
        this.mEntries = TypedArrayUtils.getTextArray(obtainStyledAttributes, i4, i4);
        this.mMaxShowItemCount = obtainStyledAttributes.getInteger(R$styleable.COUIMenuPreference_maxShowItemCount, -1);
        this.mPopInputMethod = obtainStyledAttributes.getInt(R$styleable.COUIMenuPreference_popInputMethod, 0);
        int resourceId = obtainStyledAttributes.getResourceId(R$styleable.COUIMenuPreference_groupIds, 0);
        if (resourceId != 0) {
            this.mGroupIds = context.getResources().getIntArray(resourceId);
        }
        this.mValue = obtainStyledAttributes.getString(R$styleable.COUIMenuPreference_android_value);
        obtainStyledAttributes.recycle();
        setEntryValues(this.mEntryValues);
        setEntries(this.mEntries);
        setValue(this.mValue);
    }

    public void setEntries(@ArrayRes int i) {
        setEntries(getContext().getResources().getTextArray(i));
    }

    public void setEntryValues(@ArrayRes int i) {
        setEntryValues(getContext().getResources().getTextArray(i));
    }

    public COUIMenuPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiMenuPreferenceStyle);
    }

    public COUIMenuPreference(Context context) {
        this(context, null);
    }
}
