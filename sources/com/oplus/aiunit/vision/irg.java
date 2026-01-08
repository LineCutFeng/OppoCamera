package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.support.dialog.R$style;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackSection.kt */
/* loaded from: classes9.dex */
public final class irg extends Lambda implements Function0<COUIAlertDialogBuilder> {
    final /* synthetic */ cla<PhotoFragment, PhotoViewModel> $sectionPage;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public irg(cla<PhotoFragment, PhotoViewModel> cla) {
        super(0);
        this.$sectionPage = cla;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }

    @Override // kotlin.jvm.functions.Function0
    public final COUIAlertDialogBuilder invoke() {
        return new COUIAlertDialogBuilder(this.$sectionPage.w1().requireContext(), R$style.COUIAlertDialog_BottomWarning).mo84setTitle(R$string.photopage_play_dialog_hint_format_not_supported).setMessage(R$string.photopage_play_dialog_hint_involving_copyright_issues).setPositiveButton(R$string.photopage_olive_know, (DialogInterface.OnClickListener) new hrg());
    }
}
