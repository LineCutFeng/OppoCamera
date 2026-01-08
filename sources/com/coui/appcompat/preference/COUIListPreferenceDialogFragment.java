package com.coui.appcompat.preference;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import androidx.preference.ListPreferenceDialogFragmentCompat;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.dialog.adapter.ChoiceListAdapter;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.uiutil.AnimLevel;
import com.coui.appcompat.uiutil.UIUtil;
import com.support.dialog.R$id;
import com.support.dialog.R$layout;
import com.support.dialog.R$style;
import com.support.preference.R$string;

/* loaded from: classes5.dex */
public class COUIListPreferenceDialogFragment extends ListPreferenceDialogFragmentCompat {
    private static final String SAVE_STATE_BLUR_ANIM_LAVEL = "ListPreferenceDialogFragment.SAVE_STATE_BLUR_ANIM_LAVEL";
    private static final String SAVE_STATE_BLUR_BACKGROUND = "ListPreferenceDialogFragment.SAVE_STATE_BLUR_BACKGROUND";
    private static final String SAVE_STATE_ENTRIES = "ListPreferenceDialogFragment.entries";
    private static final String SAVE_STATE_ENTRY_VALUES = "ListPreferenceDialogFragment.entryValues";
    private static final String SAVE_STATE_FOLLOWHAND = "ListPreferenceDialogFragment.SAVE_STATE_FOLLOWHAND";
    private static final String SAVE_STATE_INDEX = "COUIListPreferenceDialogFragment.index";
    private static final String SAVE_STATE_MESSAGE = "COUIListPreferenceDialogFragment.message";
    private static final String SAVE_STATE_SUMMARYS = "COUListPreferenceDialogFragment.summarys";
    private static final String SAVE_STATE_TITLE = "COUIListPreferenceDialogFragment.title";
    private static final String TAG = "COUIListDialogFragment";
    private COUIAlertDialogBuilder mBuilder;
    private CharSequence mDialogMessage;
    private CharSequence mDialogTitle;
    private CharSequence[] mEntries;
    private CharSequence[] mEntryValues;
    private COUIListPreference mPreference;
    private CharSequence[] mSummaries;
    private int mClickedDialogEntryIndex = -1;
    private boolean mIfFollowHand = true;
    private boolean mBlurBackground = false;
    private AnimLevel mBlurMinAnimLevel = UIUtil.ANIM_LEVEL_SUPPORT_BLUR_MIN;

    public static COUIListPreferenceDialogFragment newInstance(String str) {
        COUIListPreferenceDialogFragment cOUIListPreferenceDialogFragment = new COUIListPreferenceDialogFragment();
        Bundle bundle = new Bundle(1);
        bundle.putString("key", str);
        cOUIListPreferenceDialogFragment.setArguments(bundle);
        return cOUIListPreferenceDialogFragment;
    }

    private void saveSelectedIndex() {
        int i = this.mClickedDialogEntryIndex;
        if (i >= 0) {
            CharSequence[] charSequenceArr = this.mEntryValues;
            if (i < charSequenceArr.length) {
                String charSequence = charSequenceArr[i].toString();
                if (getPreference() != null) {
                    COUIListPreference cOUIListPreference = (COUIListPreference) getPreference();
                    if (cOUIListPreference.callChangeListener(charSequence)) {
                        cOUIListPreference.setValue(charSequence);
                    }
                }
            }
        }
    }

    @Override // androidx.preference.ListPreferenceDialogFragmentCompat, androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null || getPreference() != null) {
            COUIListPreference cOUIListPreference = (COUIListPreference) getPreference();
            this.mPreference = cOUIListPreference;
            if (cOUIListPreference.getEntries() == null || this.mPreference.getEntryValues() == null) {
                throw new IllegalStateException("ListPreference requires an entries array and an entryValues array.");
            }
            this.mDialogTitle = this.mPreference.getDialogTitle();
            this.mDialogMessage = this.mPreference.getDialogMessage();
            this.mSummaries = this.mPreference.getSummaries();
            COUIListPreference cOUIListPreference2 = this.mPreference;
            this.mClickedDialogEntryIndex = cOUIListPreference2.findIndexOfValue(cOUIListPreference2.getValue());
            this.mEntries = this.mPreference.getEntries();
            this.mEntryValues = this.mPreference.getEntryValues();
            this.mIfFollowHand = this.mPreference.isIfFollowHand();
            this.mBlurBackground = this.mPreference.isBlurBackground();
            this.mBlurMinAnimLevel = this.mPreference.getBlurMinAnimLevel();
            return;
        }
        this.mClickedDialogEntryIndex = bundle.getInt(SAVE_STATE_INDEX, -1);
        this.mDialogTitle = bundle.getString(SAVE_STATE_TITLE);
        this.mDialogMessage = bundle.getString(SAVE_STATE_MESSAGE);
        this.mEntries = bundle.getCharSequenceArray(SAVE_STATE_ENTRIES);
        this.mEntryValues = bundle.getCharSequenceArray(SAVE_STATE_ENTRY_VALUES);
        this.mSummaries = bundle.getCharSequenceArray(SAVE_STATE_SUMMARYS);
        this.mIfFollowHand = bundle.getBoolean(SAVE_STATE_FOLLOWHAND);
        this.mBlurBackground = bundle.getBoolean(SAVE_STATE_BLUR_BACKGROUND);
        this.mBlurMinAnimLevel = AnimLevel.valueOf(bundle.getInt(SAVE_STATE_BLUR_ANIM_LAVEL, UIUtil.ANIM_LEVEL_SUPPORT_BLUR_MIN.getIntValue()));
        COUILog.e(TAG, "OnCreate, mPreference == null");
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        boolean[] zArr;
        int i;
        CharSequence[] charSequenceArr = this.mEntries;
        View view = null;
        if (charSequenceArr == null || (i = this.mClickedDialogEntryIndex) < 0 || i >= charSequenceArr.length) {
            zArr = null;
        } else {
            boolean[] zArr2 = new boolean[charSequenceArr.length];
            zArr2[i] = true;
            zArr = zArr2;
        }
        COUIAlertDialogBuilder adapter = new COUIAlertDialogBuilder(requireContext(), R$style.COUIAlertDialog_BottomAssignment).mo85setTitle(this.mDialogTitle).setMessage(this.mDialogMessage).setNegativeButton(R$string.dialog_cancel, (DialogInterface.OnClickListener) null).setBlurBackgroundDrawable(this.mBlurBackground, this.mBlurMinAnimLevel).setAdapter((ListAdapter) new ChoiceListAdapter(getContext(), R$layout.coui_select_dialog_singlechoice, this.mEntries, this.mSummaries, zArr, false) { // from class: com.coui.appcompat.preference.COUIListPreferenceDialogFragment.1
            @Override // com.coui.appcompat.dialog.adapter.ChoiceListAdapter, android.widget.Adapter
            public View getView(int i2, View view2, ViewGroup viewGroup) {
                View view3 = super.getView(i2, view2, viewGroup);
                View findViewById = view3.findViewById(R$id.item_divider);
                int count = getCount();
                if (findViewById != null) {
                    if (count == 1 || i2 == count - 1) {
                        findViewById.setVisibility(8);
                    } else {
                        findViewById.setVisibility(0);
                    }
                }
                return view3;
            }
        }, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener() { // from class: com.coui.appcompat.preference.COUIListPreferenceDialogFragment.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                COUIListPreferenceDialogFragment.this.mClickedDialogEntryIndex = i2;
                COUIListPreferenceDialogFragment.this.onClick(dialogInterface, -1);
                dialogInterface.dismiss();
            }
        });
        this.mBuilder = adapter;
        if (!this.mIfFollowHand) {
            return adapter.create();
        }
        Point point = new Point();
        COUIListPreference cOUIListPreference = this.mPreference;
        if (cOUIListPreference != null) {
            view = cOUIListPreference.getPreferenceView();
            point = this.mPreference.getLastTouchPoint();
        }
        if (view == null) {
            return this.mBuilder.create();
        }
        return this.mBuilder.create(view, point);
    }

    @Override // androidx.preference.ListPreferenceDialogFragmentCompat, androidx.preference.PreferenceDialogFragmentCompat
    public void onDialogClosed(boolean z) {
        if (z && this.mEntries != null) {
            saveSelectedIndex();
        }
    }

    @Override // androidx.preference.ListPreferenceDialogFragmentCompat, androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt(SAVE_STATE_INDEX, this.mClickedDialogEntryIndex);
        CharSequence charSequence = this.mDialogTitle;
        if (charSequence != null) {
            bundle.putString(SAVE_STATE_TITLE, String.valueOf(charSequence));
        }
        CharSequence charSequence2 = this.mDialogMessage;
        if (charSequence2 != null) {
            bundle.putString(SAVE_STATE_MESSAGE, String.valueOf(charSequence2));
        }
        bundle.putCharSequenceArray(SAVE_STATE_SUMMARYS, this.mSummaries);
        bundle.putBoolean(SAVE_STATE_FOLLOWHAND, this.mIfFollowHand);
        bundle.putBoolean(SAVE_STATE_BLUR_BACKGROUND, this.mBlurBackground);
        bundle.putInt(SAVE_STATE_BLUR_ANIM_LAVEL, this.mBlurMinAnimLevel.getIntValue());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (getPreference() == null) {
            dismiss();
            return;
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = this.mBuilder;
        if (cOUIAlertDialogBuilder != null) {
            cOUIAlertDialogBuilder.updateViewAfterShown();
        }
    }
}
