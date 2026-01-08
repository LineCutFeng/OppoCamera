package com.oplus.aiunit.vision;

import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.progressbar.COUIHorizontalProgressBar;
import com.oplus.gallery.videoeditorpage.video.business.ringtone.EditorRingtoneUIController;
import com.support.dialog.R$id;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorRingtoneUIController.kt */
/* loaded from: classes11.dex */
public final class tp6 extends Lambda implements Function1<Float, Unit> {
    final /* synthetic */ EditorRingtoneUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tp6(EditorRingtoneUIController editorRingtoneUIController) {
        super(1);
        this.this$0 = editorRingtoneUIController;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Float f) {
        invoke(f);
        return Unit.INSTANCE;
    }

    public final void invoke(Float f) {
        i6i i6i = this.this$0.H;
        if (i6i != null) {
            int floatValue = (int) f.floatValue();
            if (i6i.f == null) {
                AlertDialog alertDialog = i6i.b;
                i6i.f = alertDialog != null ? (COUIHorizontalProgressBar) alertDialog.findViewById(R$id.progress) : null;
            }
            COUIHorizontalProgressBar cOUIHorizontalProgressBar = i6i.f;
            if (!(cOUIHorizontalProgressBar != null)) {
                kg8.e("ProgressDialog", "setProgress: progressBar uninit", null);
            } else if (cOUIHorizontalProgressBar != null) {
                cOUIHorizontalProgressBar.setProgress(floatValue);
            }
        }
    }
}
