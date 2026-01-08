package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.preference.Preference;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.preference.PreferenceViewHolder;
import androidx.preference.R;
import com.coui.appcompat.cardlist.COUICardListHelper;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.edittext.COUIInputView;
import com.coui.appcompat.edittext.COUIScrolledEditText;
import com.support.input.R$attr;
import com.support.input.R$dimen;
import com.support.preference.R$id;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* loaded from: classes5.dex */
public class COUIInputPreference extends COUIPreference {
    private CharSequence mContent;
    private COUIEditText mEditText;
    private COUICardListItemInputView mInputView;
    private View mPreferenceView;
    private CharSequence mTitle;

    /* loaded from: classes5.dex */
    public static class COUICardListItemInputView extends COUIInputView {
        boolean mJustShowFocusLine;

        public COUICardListItemInputView(Context context) {
            this(context, null);
        }

        @Override // com.coui.appcompat.edittext.COUIInputView
        public int getEdittextPaddingBottom() {
            int dimension = (int) getResources().getDimension(R$dimen.coui_input_edit_text_no_title_padding_bottom_inPreference);
            if (!TextUtils.isEmpty(this.mTitle)) {
                return getResources().getDimensionPixelSize(R$dimen.coui_input_edit_error_text_has_title_padding_bottom);
            }
            return dimension;
        }

        @Override // com.coui.appcompat.edittext.COUIInputView
        public int getEdittextPaddingTop() {
            int dimension = (int) getResources().getDimension(R$dimen.coui_input_edit_text_no_title_padding_top_inPreference);
            if (!TextUtils.isEmpty(this.mTitle)) {
                return getResources().getDimensionPixelSize(R$dimen.coui_input_edit_text_has_title_padding_top);
            }
            return dimension;
        }

        @Override // com.coui.appcompat.edittext.COUIInputView
        public COUIEditText instanceCOUIEditText(Context context, AttributeSet attributeSet) {
            context.getTheme().applyStyle(R$style.COUIInputPreferenceTheme, true);
            COUIScrolledEditText cOUIScrolledEditText = new COUIScrolledEditText(context, attributeSet, R$attr.couiInputPreferenceEditTextStyle);
            cOUIScrolledEditText.setTextDirection(5);
            cOUIScrolledEditText.setShowDeleteIcon(false);
            cOUIScrolledEditText.setVerticalScrollBarEnabled(false);
            return cOUIScrolledEditText;
        }

        @Override // com.coui.appcompat.edittext.COUIInputView
        public boolean isIsCardSingleInput() {
            return true;
        }

        public void setJustShowFocusLine(boolean z) {
            if (this.mJustShowFocusLine != z) {
                this.mJustShowFocusLine = z;
                COUIEditText cOUIEditText = this.mEditText;
                if (cOUIEditText != null) {
                    cOUIEditText.setJustShowFocusLine(z);
                }
            }
        }

        public COUICardListItemInputView(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, 0);
        }

        public COUICardListItemInputView(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            this.mJustShowFocusLine = false;
        }
    }

    public COUIInputPreference(Context context) {
        this(context, null);
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public boolean drawDivider() {
        if (this.mEditText.isErrorState()) {
            return false;
        }
        return super.drawDivider();
    }

    public CharSequence getContent() {
        COUIEditText cOUIEditText = this.mEditText;
        if (cOUIEditText != null) {
            return cOUIEditText.getCouiEditTexttNoEllipsisText();
        }
        return this.mContent;
    }

    public COUIEditText getEditText() {
        return this.mEditText;
    }

    public CharSequence getHint() {
        return this.mInputView.getHint();
    }

    public COUIInputView getInputView() {
        return this.mInputView;
    }

    public View getPreferenceView() {
        return this.mPreferenceView;
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        View view = preferenceViewHolder.itemView;
        this.mPreferenceView = view;
        if (view instanceof COUICardListSelectedItemLayout) {
            ((COUICardListSelectedItemLayout) view).consumeDispatchingEventForState(true);
        }
        ViewGroup viewGroup = (ViewGroup) this.mPreferenceView.findViewById(R$id.edittext_container);
        if (viewGroup != null) {
            if (!this.mInputView.equals((COUICardListItemInputView) viewGroup.findViewById(16908297))) {
                this.mInputView.getEditText().refresh();
                ViewParent parent = this.mInputView.getParent();
                if (parent != null) {
                    ((ViewGroup) parent).removeView(this.mInputView);
                }
                viewGroup.removeAllViews();
                viewGroup.addView(this.mInputView, -1, -2);
                int positionInGroup = COUICardListHelper.getPositionInGroup(this);
                if (positionInGroup == 3 || positionInGroup == 4) {
                    this.mInputView.getEditText().setBoxBackgroundMode(3);
                }
            }
        }
        this.mInputView.setEnabled(isEnabled());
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
        setContent(savedState.mText);
    }

    @Override // androidx.preference.Preference
    public Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        if (isPersistent()) {
            return onSaveInstanceState;
        }
        SavedState savedState = new SavedState(onSaveInstanceState);
        CharSequence charSequence = this.mContent;
        if (charSequence != null) {
            savedState.mText = charSequence.toString();
        }
        return savedState;
    }

    @Override // androidx.preference.Preference
    public void onSetInitialValue(boolean z, Object obj) {
        String str;
        if (!TextUtils.isEmpty(this.mContent)) {
            if (z) {
                str = getPersistedString(this.mContent.toString());
            } else {
                str = (String) obj;
            }
            setContent(str);
        }
    }

    public void setContent(CharSequence charSequence) {
        COUIEditText cOUIEditText = this.mEditText;
        if (cOUIEditText != null) {
            cOUIEditText.setCouiEditTexttNoEllipsisText((String) charSequence);
            this.mContent = charSequence;
            return;
        }
        if (!TextUtils.equals(this.mContent, charSequence)) {
            notifyChanged();
        }
        boolean shouldDisableDependents = shouldDisableDependents();
        this.mContent = charSequence;
        if (charSequence != null) {
            persistString(charSequence.toString());
        }
        boolean shouldDisableDependents2 = shouldDisableDependents();
        if (shouldDisableDependents2 != shouldDisableDependents) {
            notifyDependencyChange(shouldDisableDependents2);
        }
    }

    public void setHint(CharSequence charSequence) {
        CharSequence hint = getHint();
        if ((charSequence == null && hint != null) || (charSequence != null && !charSequence.equals(hint))) {
            this.mInputView.setHint(charSequence);
            notifyChanged();
        }
    }

    @Override // androidx.preference.Preference
    public boolean shouldDisableDependents() {
        if (TextUtils.isEmpty(this.mContent) || super.shouldDisableDependents()) {
            return true;
        }
        return false;
    }

    /* loaded from: classes5.dex */
    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.coui.appcompat.preference.COUIInputPreference.SavedState.1
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        String mText;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.mText = parcel.readString();
        }

        @Override // android.os.Parcelable, android.view.AbsSavedState
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.mText);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public COUIInputPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.support.preference.R$attr.couiInputPreferenceStyle);
    }

    public COUIInputPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.Preference_COUI_COUIInputPreference);
    }

    public COUIInputPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIInputPreference, i, i2);
        this.mContent = obtainStyledAttributes.getText(R$styleable.COUIInputPreference_couiContent);
        boolean z = obtainStyledAttributes.getBoolean(R$styleable.COUIInputPreference_couiJustShowFocusLine, true);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R.styleable.Preference, i, i2);
        this.mTitle = obtainStyledAttributes2.getText(R.styleable.Preference_android_title);
        obtainStyledAttributes2.recycle();
        COUICardListItemInputView cOUICardListItemInputView = new COUICardListItemInputView(context, attributeSet);
        this.mInputView = cOUICardListItemInputView;
        cOUICardListItemInputView.setId(16908297);
        this.mInputView.setTitle(this.mTitle);
        this.mEditText = this.mInputView.getEditText();
        this.mInputView.setJustShowFocusLine(z);
    }
}
