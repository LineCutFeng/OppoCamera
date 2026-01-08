package com.oplus.aiunit.vision;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.oplus.sau.common.R$string;

/* loaded from: classes4.dex */
public abstract class g8b {
    public static final int TYPE_ALREADY_DOWNLOAD = 2;
    public static final int TYPE_BUTTON_DOWNLOAD_EXIT = 9;
    public static final int TYPE_BUTTON_DOWNLOAD_LATER = 8;
    public static final int TYPE_BUTTON_INSTALL_EXIT = 7;
    public static final int TYPE_BUTTON_INSTALL_LATER = 6;
    public static final int TYPE_MOBILE_PROMPT = 1;
    public static final int TYPE_NO_PROMPT = 0;

    /* renamed from: a  reason: collision with root package name */
    private static final String f4464a = "SAUAlertDialog";
    protected Context mContext;
    public a mOnButtonClickListener;
    protected Dialog mOriginAlertDialog;
    protected String mNetworkPrompt = "";
    protected String mSizeStr = "";
    protected String mVersionName = "";
    protected String mDescription = "";

    /* loaded from: classes4.dex */
    public interface a {
        void onClick(int i);
    }

    /* loaded from: classes4.dex */
    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            g8b.this.mOnButtonClickListener.onClick(i);
        }
    }

    public g8b(Context context) {
        this.mContext = context;
        a();
    }

    private void a() {
        createDialog(l8b.getDialogThemeStyle());
    }

    public abstract void createDialog(int i);

    public void dismiss() {
        Dialog dialog = this.mOriginAlertDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public DialogInterface.OnClickListener getButtonAction() {
        return new b();
    }

    public Dialog getDialog() {
        return this.mOriginAlertDialog;
    }

    public void setButtonType(int i) {
        if (this.mOriginAlertDialog != null) {
            switch (i) {
                case 6:
                    setButtons(this.mContext.getString(R$string.sau_dialog_install_later), this.mContext.getString(R$string.sau_dialog_install_now));
                    this.mOriginAlertDialog.setCancelable(true);
                    return;
                case 7:
                    setButtons(this.mContext.getString(R$string.sau_dialog_upgrade_exit), this.mContext.getString(R$string.sau_dialog_install_now));
                    this.mOriginAlertDialog.setCancelable(false);
                    return;
                case 8:
                    setButtons(this.mContext.getString(R$string.sau_dialog_upgrade_later), this.mContext.getString(R$string.sau_dialog_download_install));
                    this.mOriginAlertDialog.setCancelable(true);
                    return;
                case 9:
                    setButtons(this.mContext.getString(R$string.sau_dialog_upgrade_exit), this.mContext.getString(R$string.sau_dialog_download_install));
                    this.mOriginAlertDialog.setCancelable(false);
                    return;
                default:
                    return;
            }
        }
    }

    public abstract void setButtons(String str, String str2);

    public void setNetworkPrompt(int i) {
        if (i == 1) {
            this.mNetworkPrompt = this.mContext.getString(R$string.sau_dialog_mobile_propmt);
        } else if (i == 2) {
            this.mNetworkPrompt = this.mContext.getString(R$string.sau_dialog_downloaded_prompt);
        }
    }

    public void setOnButtonClickListener(a aVar) {
        this.mOnButtonClickListener = aVar;
    }

    public void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialog = this.mOriginAlertDialog;
        if (dialog != null) {
            dialog.setOnCancelListener(onCancelListener);
        }
    }

    public void setSizeStr(String str) {
        this.mSizeStr = this.mContext.getString(R$string.sau_dialog_size) + str;
    }

    public void setUpdateDescription(String str) {
        this.mDescription = this.mContext.getString(R$string.sau_dialog_description_head) + '\n' + str;
    }

    public void setVersionName(String str) {
        this.mVersionName = this.mContext.getString(R$string.sau_dialog_vername) + str;
    }

    public void show() {
        Dialog dialog = this.mOriginAlertDialog;
        if (dialog != null) {
            dialog.show();
        }
    }
}
