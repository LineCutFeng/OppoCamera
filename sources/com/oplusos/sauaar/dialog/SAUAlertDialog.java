package com.oplusos.sauaar.dialog;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.view.ContextThemeWrapper;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.aiunit.vision.g8b;
import com.oplus.sauaar.R$string;
import com.oplus.sauaar.R$style;

/* loaded from: classes4.dex */
public class SAUAlertDialog extends g8b {

    /* renamed from: a  reason: collision with root package name */
    private AlertDialog f16246a;
    private COUIAlertDialogBuilder b;

    public SAUAlertDialog(Context context) {
        super(context);
    }

    private String a() {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(this.mNetworkPrompt)) {
            sb.append(this.mNetworkPrompt);
            sb.append("\n");
        }
        sb.append(this.mVersionName);
        sb.append("\n");
        sb.append(this.mSizeStr);
        sb.append("\n");
        sb.append(this.mDescription);
        return sb.toString();
    }

    @Override // com.oplus.aiunit.vision.g8b
    public void createDialog(int i) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(this.mContext, R$style.Theme_COUI_Main);
        COUIThemeOverlay.getInstance().applyThemeOverlays(contextThemeWrapper);
        if (i == 0) {
            this.b = new COUIAlertDialogBuilder(contextThemeWrapper);
        } else {
            this.b = new COUIAlertDialogBuilder(contextThemeWrapper, i);
        }
        AlertDialog create = this.b.mo84setTitle(R$string.sau_dialog_new_version).create();
        this.f16246a = create;
        this.mOriginAlertDialog = create;
    }

    @Override // com.oplus.aiunit.vision.g8b
    public void setButtons(String str, String str2) {
        AlertDialog alertDialog = this.f16246a;
        if (alertDialog != null) {
            alertDialog.setButton(-2, str, getButtonAction());
            this.f16246a.setButton(-1, str2, getButtonAction());
        }
    }

    @Override // com.oplus.aiunit.vision.g8b
    public void show() {
        COUIAlertDialogBuilder cOUIAlertDialogBuilder;
        if (this.f16246a != null && (cOUIAlertDialogBuilder = this.b) != null) {
            cOUIAlertDialogBuilder.setMessage((CharSequence) a());
            this.f16246a.setMessage(a());
            this.f16246a.show();
            TextView textView = (TextView) this.f16246a.findViewById(16908299);
            if (textView != null) {
                textView.setFallbackLineSpacing(false);
            }
            this.b.updateViewAfterShown();
        }
    }
}
