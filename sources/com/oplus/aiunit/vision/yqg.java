package com.oplus.aiunit.vision;

import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackSection.kt */
/* loaded from: classes9.dex */
public final class yqg extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ PhotoPlaybackSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yqg(PhotoPlaybackSection photoPlaybackSection) {
        super(1);
        this.this$0 = photoPlaybackSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        boolean z;
        boolean z2 = false;
        if ((num != null && num.intValue() == 30001) || (num != null && num.intValue() == 30002)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            AlertDialog alertDialog = this.this$0.x;
            if (alertDialog != null) {
                if (alertDialog != null && (!alertDialog.isShowing())) {
                    z2 = true;
                }
                if (!z2) {
                    return;
                }
            }
            PhotoPlaybackSection photoPlaybackSection = this.this$0;
            Object value = photoPlaybackSection.y.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            photoPlaybackSection.x = ((COUIAlertDialogBuilder) value).show();
        }
    }
}
