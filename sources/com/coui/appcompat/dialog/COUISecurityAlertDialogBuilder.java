package com.coui.appcompat.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.clickablespan.COUIClickableSpan;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.support.dialog.R$dimen;
import com.support.dialog.R$id;
import com.support.dialog.R$string;
import com.support.dialog.R$style;

/* loaded from: classes5.dex */
public class COUISecurityAlertDialogBuilder extends COUIAlertDialogBuilder {
    private static final int DELAY = 70;
    private static final String TAG = "COUISecurityAlertDialogBuilder";
    private String mCheckBoxString;
    private Context mContext;
    private AlertDialog mDialog;
    private boolean mIsChecked;
    private boolean mIsShowStatementText;
    private int mLinkId;
    private OnLinkTextClickListener mOnLinkTextClickListener;
    private OnSelectedListener mOnSelectedListener;
    private int mStatementId;
    private boolean mHasCheckBox = true;
    private DialogInterface.OnKeyListener mOnKeyListener = new DialogInterface.OnKeyListener() { // from class: com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder.1
        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            boolean z;
            if (i == 4 && keyEvent.getAction() == 0) {
                if (COUISecurityAlertDialogBuilder.this.mDialog == null || !COUISecurityAlertDialogBuilder.this.mDialog.isShowing()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z && COUISecurityAlertDialogBuilder.this.mOnSelectedListener != null) {
                    COUISecurityAlertDialogBuilder.this.mOnSelectedListener.onSelected(-2, COUISecurityAlertDialogBuilder.this.mIsChecked);
                }
            }
            return false;
        }
    };

    /* loaded from: classes5.dex */
    public interface OnLinkTextClickListener {
        void onLinkTextClick();
    }

    /* loaded from: classes5.dex */
    public interface OnSelectedListener {
        void onSelected(int i, boolean z);
    }

    public COUISecurityAlertDialogBuilder(@NonNull Context context) {
        super(context, R$style.COUIAlertDialog_Security_Bottom);
        this.mContext = context;
        init();
    }

    private DialogInterface.OnClickListener getDefaultButtonClickListener() {
        return new DialogInterface.OnClickListener() { // from class: com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder.5
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (COUISecurityAlertDialogBuilder.this.mOnSelectedListener != null) {
                    COUISecurityAlertDialogBuilder.this.mOnSelectedListener.onSelected(i, COUISecurityAlertDialogBuilder.this.mIsChecked);
                }
            }
        };
    }

    private SpannableStringBuilder getStatementStringBuilder(String str, int i, int i2) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        COUIClickableSpan cOUIClickableSpan = new COUIClickableSpan(this.mContext);
        cOUIClickableSpan.setStatusBarClickListener(new COUIClickableSpan.SpannableStrClickListener() { // from class: com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder.2
            @Override // com.coui.appcompat.clickablespan.COUIClickableSpan.SpannableStrClickListener
            public void onClick() {
                if (COUISecurityAlertDialogBuilder.this.mOnLinkTextClickListener != null) {
                    COUISecurityAlertDialogBuilder.this.mOnLinkTextClickListener.onLinkTextClick();
                }
            }
        });
        spannableStringBuilder.setSpan(cOUIClickableSpan, i, i2 + i, 33);
        return spannableStringBuilder;
    }

    private View.OnTouchListener getStatementTextTouchListener(final int i, final int i2) {
        return new View.OnTouchListener() { // from class: com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                boolean z;
                if (!(view instanceof TextView)) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                int offsetForPosition = ((TextView) view).getOffsetForPosition(motionEvent.getX(), motionEvent.getY());
                int i3 = i;
                if (offsetForPosition <= i3 || offsetForPosition >= i3 + i2) {
                    z = true;
                } else {
                    z = false;
                }
                if (actionMasked != 0) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        view.setPressed(false);
                        view.postInvalidateDelayed(70);
                    }
                } else if (z) {
                    return true;
                } else {
                    view.setPressed(true);
                    view.invalidate();
                }
                return false;
            }
        };
    }

    private void init() {
        this.mCheckBoxString = this.mContext.getString(R$string.coui_security_alertdialog_checkbox_msg);
    }

    private void initCheckBox() {
        AlertDialog alertDialog = this.mDialog;
        if (alertDialog != null) {
            View findViewById = alertDialog.findViewById(R$id.coui_security_alert_dialog_checkbox);
            if (findViewById instanceof COUICheckBox) {
                if (!this.mHasCheckBox) {
                    findViewById.setVisibility(8);
                    return;
                }
                findViewById.setVisibility(0);
                COUICheckBox cOUICheckBox = (COUICheckBox) findViewById;
                cOUICheckBox.setChecked(this.mIsChecked);
                cOUICheckBox.setText(this.mCheckBoxString);
                cOUICheckBox.setTextSize(0, COUIChangeTextUtil.getSuitableFontSize((float) this.mContext.getResources().getDimensionPixelSize(R$dimen.coui_security_alert_dialog_checkbox_text_size), this.mContext.getResources().getConfiguration().fontScale, 5));
                cOUICheckBox.setOnStateChangeListener(new COUICheckBox.OnStateChangeListener() { // from class: com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder.4
                    @Override // com.coui.appcompat.checkbox.COUICheckBox.OnStateChangeListener
                    public void onStateChanged(COUICheckBox cOUICheckBox2, int i) {
                        boolean z;
                        COUISecurityAlertDialogBuilder cOUISecurityAlertDialogBuilder = COUISecurityAlertDialogBuilder.this;
                        if (i == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cOUISecurityAlertDialogBuilder.mIsChecked = z;
                        if (COUISecurityAlertDialogBuilder.this.mOnSelectedListener != null) {
                            COUISecurityAlertDialogBuilder.this.mOnSelectedListener.onSelected(0, COUISecurityAlertDialogBuilder.this.mIsChecked);
                        }
                    }
                });
            }
        }
    }

    private void initMessageText() {
        AlertDialog alertDialog = this.mDialog;
        if (alertDialog != null) {
            View findViewById = alertDialog.findViewById(16908299);
            if (findViewById instanceof TextView) {
                ((TextView) findViewById).setTextSize(0, (float) ((int) COUIChangeTextUtil.getSuitableFontSize((float) this.mContext.getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_builder_message_text_size), this.mContext.getResources().getConfiguration().fontScale, 5)));
            }
        }
    }

    private void initStatementText() {
        TextView textView;
        String str;
        String str2;
        AlertDialog alertDialog = this.mDialog;
        if (alertDialog != null && (textView = (TextView) alertDialog.findViewById(R$id.coui_security_alertdialog_statement)) != null) {
            if (!this.mIsShowStatementText) {
                textView.setVisibility(8);
                return;
            }
            int i = this.mLinkId;
            if (i <= 0) {
                str = this.mContext.getString(R$string.coui_security_alertdailog_privacy);
            } else {
                str = this.mContext.getString(i);
            }
            int i2 = this.mStatementId;
            if (i2 <= 0) {
                str2 = this.mContext.getString(R$string.coui_security_alertdailog_statement, str);
            } else {
                str2 = this.mContext.getString(i2, str);
            }
            int indexOf = str2.indexOf(str);
            int length = str.length();
            textView.setVisibility(0);
            textView.setHighlightColor(0);
            textView.setText(getStatementStringBuilder(str2, indexOf, length));
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setOnTouchListener(getStatementTextTouchListener(indexOf, length));
        }
    }

    private void initView() {
        initMessageText();
        initStatementText();
        initCheckBox();
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    @NonNull
    public AlertDialog create() {
        super.setOnKeyListener(this.mOnKeyListener);
        AlertDialog create = super.create();
        this.mDialog = create;
        return create;
    }

    public COUISecurityAlertDialogBuilder setCheckBoxString(String str) {
        this.mCheckBoxString = str;
        return this;
    }

    public COUISecurityAlertDialogBuilder setChecked(boolean z) {
        this.mIsChecked = z;
        return this;
    }

    public COUISecurityAlertDialogBuilder setHasCheckBox(boolean z) {
        this.mHasCheckBox = z;
        return this;
    }

    public COUISecurityAlertDialogBuilder setNegativeString(String str) {
        super.setNegativeButton((CharSequence) str, getDefaultButtonClickListener());
        return this;
    }

    public COUISecurityAlertDialogBuilder setOnLinkTextClickListener(OnLinkTextClickListener onLinkTextClickListener) {
        this.mOnLinkTextClickListener = onLinkTextClickListener;
        return this;
    }

    public COUISecurityAlertDialogBuilder setOnSelectedListener(OnSelectedListener onSelectedListener) {
        this.mOnSelectedListener = onSelectedListener;
        return this;
    }

    public COUISecurityAlertDialogBuilder setPositiveString(String str) {
        super.setPositiveButton((CharSequence) str, getDefaultButtonClickListener());
        return this;
    }

    public COUISecurityAlertDialogBuilder setShowStatementText(boolean z) {
        this.mIsShowStatementText = z;
        return this;
    }

    public COUISecurityAlertDialogBuilder setStatementLinkString(int i, int i2) {
        if (i <= 0) {
            this.mStatementId = -1;
        } else {
            String string = this.mContext.getString(i);
            if (TextUtils.isEmpty(string) || (!string.contains("%1$s") && !string.contains("%s"))) {
                this.mStatementId = -1;
            } else {
                this.mStatementId = i;
            }
        }
        this.mLinkId = i2;
        return this;
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    public AlertDialog show() {
        this.mDialog = super.show();
        initView();
        return this.mDialog;
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder
    public void updateViewAfterShown() {
        super.updateViewAfterShown();
        initView();
    }

    public COUISecurityAlertDialogBuilder setCheckBoxString(int i) {
        this.mCheckBoxString = this.mContext.getString(i);
        return this;
    }

    public COUISecurityAlertDialogBuilder setNegativeString(int i) {
        super.setNegativeButton(i, getDefaultButtonClickListener());
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public COUISecurityAlertDialogBuilder setOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
        this.mOnKeyListener = onKeyListener;
        super.setOnKeyListener(onKeyListener);
        return this;
    }

    public COUISecurityAlertDialogBuilder setPositiveString(int i) {
        super.setPositiveButton(i, getDefaultButtonClickListener());
        return this;
    }

    public COUISecurityAlertDialogBuilder(@NonNull Context context, int i) {
        super(context, i, R$style.COUIAlertDialog_Security_Bottom);
        this.mContext = context;
        init();
    }

    public COUISecurityAlertDialogBuilder(@NonNull Context context, int i, int i2) {
        super(context, i, i2);
        this.mContext = context;
        init();
    }
}
