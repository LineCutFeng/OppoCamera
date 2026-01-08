package com.oplus.gallery.business_lib.ui.dialog;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.panel.COUIPanelContentLayout;
import com.oplus.aiunit.vision.i4b;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.ss7;
import com.oplus.aiunit.vision.ts7;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.ui.dialog.BaseGuideDialog;
import com.oplus.gallery.business_lib.ui.dialog.OldHiddenOfflineDialog;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OldHiddenOfflineDialog.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/business_lib/ui/dialog/OldHiddenOfflineDialog;", "Lcom/oplus/gallery/business_lib/ui/dialog/BaseGuideDialog;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nOldHiddenOfflineDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OldHiddenOfflineDialog.kt\ncom/oplus/gallery/business_lib/ui/dialog/OldHiddenOfflineDialog\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,107:1\n315#2:108\n329#2,4:109\n316#2:113\n329#2,4:114\n*S KotlinDebug\n*F\n+ 1 OldHiddenOfflineDialog.kt\ncom/oplus/gallery/business_lib/ui/dialog/OldHiddenOfflineDialog\n*L\n97#1:108\n97#1:109,4\n97#1:113\n102#1:114,4\n*E\n"})
/* loaded from: classes8.dex */
public final class OldHiddenOfflineDialog extends BaseGuideDialog {
    public static final /* synthetic */ int e = 0;
    public final View.OnClickListener b;
    public final View.OnClickListener c;
    public final BaseGuideDialog.a d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public OldHiddenOfflineDialog(BaseActivity baseActivity, ss7 ss7, ts7 ts7, i4b i4b) {
        super(baseActivity, 0);
        ImageView imageView;
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        this.b = ss7;
        this.c = ts7;
        this.d = i4b;
        if (h(e())) {
            setContentView(R$layout.base_old_hidden_collection_discontinued_land);
        } else {
            setContentView(R$layout.base_old_hidden_collection_discontinued);
        }
        i(e());
        setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.oplus.aiunit.vision.zvd
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                BaseGuideDialog.a aVar;
                int i2 = OldHiddenOfflineDialog.e;
                OldHiddenOfflineDialog oldHiddenOfflineDialog = OldHiddenOfflineDialog.this;
                Intrinsics.checkNotNullParameter(oldHiddenOfflineDialog, "this$0");
                if (i == 4 && keyEvent.getAction() == 1 && (aVar = oldHiddenOfflineDialog.d) != null) {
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
            View inflate = LayoutInflater.from(getContext()).inflate(R$layout.base_old_hidden_collection_discontinued_land, (ViewGroup) null, false);
            View contentView = getContentView();
            if (contentView instanceof ViewGroup) {
                viewGroup = (ViewGroup) contentView;
            }
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                viewGroup.addView(inflate, new ViewGroup.LayoutParams(-2, -2));
            }
        } else {
            View inflate2 = LayoutInflater.from(getContext()).inflate(R$layout.base_old_hidden_collection_discontinued, (ViewGroup) null, false);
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
        COUIButton cOUIButton = (COUIButton) findViewById(R$id.collection_coui_button);
        if (cOUIButton != null) {
            cOUIButton.setOnClickListener(this.b);
        }
        TextView textView = (TextView) findViewById(R$id.txt_exit);
        if (textView != null) {
            textView.setOnClickListener(this.c);
        }
        int dimension = (int) getContext().getResources().getDimension(R$dimen.base_dialog_old_hidden_collection_image_size);
        int dimension2 = (int) getContext().getResources().getDimension(R$dimen.base_dialog_oldhidden_text_margin_bottom);
        if (ps7.p() && !f(bVar)) {
            dimension = (int) getContext().getResources().getDimension(R$dimen.base_dialog_old_hidden_collection_image_size_pad);
            dimension2 = (int) getContext().getResources().getDimension(R$dimen.base_dialog_oldhidden_text_margin_bottom_pad);
        }
        if (!h(bVar)) {
            ImageView imageView = (ImageView) findViewById(R$id.iv);
            if (imageView != null) {
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = dimension;
                    layoutParams.width = dimension;
                    imageView.setLayoutParams(layoutParams);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            SuitableSizeTextView suitableSizeTextView = (SuitableSizeTextView) findViewById(R$id.tv_msg);
            if (suitableSizeTextView != null) {
                ViewGroup.LayoutParams layoutParams2 = suitableSizeTextView.getLayoutParams();
                if (layoutParams2 != null) {
                    LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
                    layoutParams3.bottomMargin = dimension2;
                    suitableSizeTextView.setLayoutParams(layoutParams3);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
        }
    }
}
