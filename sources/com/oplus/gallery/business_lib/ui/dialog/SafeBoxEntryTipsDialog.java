package com.oplus.gallery.business_lib.ui.dialog;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.StyleRes;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.panel.COUIPanelContentLayout;
import com.oplus.aiunit.vision.g36;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.xrd;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.ui.dialog.BaseGuideDialog;
import com.oplus.gallery.business_lib.ui.dialog.SafeBoxEntryTipsDialog;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SafeBoxEntryTipsDialog.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/business_lib/ui/dialog/SafeBoxEntryTipsDialog;", "Lcom/oplus/gallery/business_lib/ui/dialog/BaseGuideDialog;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SafeBoxEntryTipsDialog extends BaseGuideDialog {
    public static final /* synthetic */ int d = 0;
    public final View.OnClickListener b;
    public final BaseGuideDialog.a c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SafeBoxEntryTipsDialog(BaseActivity baseActivity, @StyleRes int i, g36 g36, xrd xrd) {
        super(baseActivity, i);
        ImageView imageView;
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        this.b = g36;
        this.c = xrd;
        if (h(e())) {
            setContentView(R$layout.base_land_dialog_safe_box_entry_tips);
        } else {
            setContentView(R$layout.base_dialog_safe_box_entry_tips);
        }
        i(e());
        setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.oplus.aiunit.vision.p9j
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
                BaseGuideDialog.a aVar;
                int i3 = SafeBoxEntryTipsDialog.d;
                SafeBoxEntryTipsDialog safeBoxEntryTipsDialog = SafeBoxEntryTipsDialog.this;
                Intrinsics.checkNotNullParameter(safeBoxEntryTipsDialog, "this$0");
                if (i2 == 4 && keyEvent.getAction() == 1 && (aVar = safeBoxEntryTipsDialog.c) != null) {
                    aVar.c();
                }
                return true;
            }
        });
        COUIPanelContentLayout dragableLinearLayout = getDragableLinearLayout();
        if (dragableLinearLayout != null) {
            imageView = dragableLinearLayout.getDragView();
        } else {
            imageView = null;
        }
        if (imageView != null) {
            imageView.setVisibility(4);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.dialog.BaseGuideDialog
    public final void g() {
        ViewGroup viewGroup = null;
        if (h(e())) {
            View inflate = LayoutInflater.from(getContext()).inflate(R$layout.base_land_dialog_safe_box_entry_tips, (ViewGroup) null, false);
            View contentView = getContentView();
            if (contentView instanceof ViewGroup) {
                viewGroup = (ViewGroup) contentView;
            }
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                viewGroup.addView(inflate, new ViewGroup.LayoutParams(-2, -2));
            }
        } else {
            View inflate2 = LayoutInflater.from(getContext()).inflate(R$layout.base_dialog_safe_box_entry_tips, (ViewGroup) null, false);
            View contentView2 = getContentView();
            if (contentView2 instanceof ViewGroup) {
                viewGroup = (ViewGroup) contentView2;
            }
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                viewGroup.addView(inflate2, new ViewGroup.LayoutParams(-1, -2));
            }
        }
        i(e());
        refresh();
    }

    public final void i(AppUiResponder.b bVar) {
        int i;
        COUIButton cOUIButton = (COUIButton) findViewById(R$id.coui_button);
        if (cOUIButton != null) {
            cOUIButton.setOnClickListener(this.b);
        }
        if (ps7.p() && f(bVar) && !this.f13688a.isInMultiWindowMode()) {
            i = R$drawable.base_safe_box_menu_entry_tips_pad_land;
        } else if (ps7.p()) {
            i = R$drawable.base_safe_box_menu_entry_tips_pad;
        } else {
            i = R$drawable.base_safe_box_menu_entry_tips;
        }
        ImageView imageView = (ImageView) findViewById(R$id.iv_icon);
        if (imageView != null) {
            imageView.setImageResource(i);
        }
    }
}
