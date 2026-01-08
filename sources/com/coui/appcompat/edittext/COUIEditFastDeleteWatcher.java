package com.coui.appcompat.edittext;

import android.os.SystemClock;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.util.Log;
import android.widget.EditText;

/* loaded from: classes5.dex */
public class COUIEditFastDeleteWatcher implements TextWatcher {
    private static final int MIN_DELETE_TIME = 100;
    private static final String TAG = "COUIEditFastDeleteWatcher";
    private Editable mBeforeText;
    private EditText mEdittext;
    private boolean mEnable = true;
    private long mFirstDeleteTime;
    private boolean mIsDeleting;
    private long mLastDeleteTime;

    public COUIEditFastDeleteWatcher(COUIEditText cOUIEditText) {
        this.mEdittext = cOUIEditText;
        cOUIEditText.addTextChangedListener(this);
    }

    private void log(String str) {
        Log.d(TAG, str);
    }

    private void resetAllState() {
        this.mFirstDeleteTime = SystemClock.elapsedRealtime();
        this.mIsDeleting = true;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (this.mEnable) {
            if (editable.length() >= this.mBeforeText.length()) {
                this.mIsDeleting = false;
                return;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.mLastDeleteTime;
            if (elapsedRealtime - j > 1000 && j > 0) {
                this.mIsDeleting = false;
                this.mLastDeleteTime = 0;
            }
            if (!this.mIsDeleting) {
                this.mIsDeleting = true;
                this.mFirstDeleteTime = SystemClock.elapsedRealtime();
            }
            if (elapsedRealtime - this.mFirstDeleteTime < 4000) {
                this.mLastDeleteTime = SystemClock.elapsedRealtime();
            } else if (elapsedRealtime - this.mLastDeleteTime < 100) {
                int length = this.mBeforeText.length();
                this.mEnable = false;
                editable.append(this.mBeforeText.subSequence(length - (length - editable.length()), length));
                this.mEnable = true;
            } else {
                int length2 = editable.length();
                int i = 4;
                if (4 > length2) {
                    i = length2;
                }
                this.mEnable = false;
                editable.delete(length2 - i, length2);
                this.mLastDeleteTime = SystemClock.elapsedRealtime();
                this.mEnable = true;
                log("afterTextChanged done");
            }
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (this.mEnable) {
            this.mBeforeText = new SpannableStringBuilder(charSequence.toString());
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
