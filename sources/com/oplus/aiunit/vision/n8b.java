package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.appcompat.app.AppCompatDialog;
import com.oplus.sau.common.R$string;

/* loaded from: classes4.dex */
public abstract class n8b {
    private static final String TAG = "SauWaitProgressDialog";
    protected Context mContext;
    protected AppCompatDialog mDialog;

    public n8b(Context context) {
        this.mContext = context;
        createDialog(l8b.getDialogThemeStyle(), context.getResources().getString(R$string.sau_dialog_upgrade_running));
    }

    public abstract void createDialog(int i, String str);

    public void show() {
        AppCompatDialog appCompatDialog = this.mDialog;
        if (appCompatDialog != null) {
            appCompatDialog.show();
        }
    }
}
