package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.progressbar.COUICircularProgressBar;
import com.oplus.aiunit.vision.er4;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.photo_page.ui.section.PhotoCloudSyncSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoCloudSyncSection.kt */
/* loaded from: classes9.dex */
public final class fcf extends Lambda implements Function1<View, Unit> {
    final /* synthetic */ PhotoCloudSyncSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fcf(PhotoCloudSyncSection photoCloudSyncSection) {
        super(1);
        this.this$0 = photoCloudSyncSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(View view) {
        invoke(view);
        return Unit.INSTANCE;
    }

    public final void invoke(View view) {
        int i;
        Intrinsics.checkNotNullParameter(view, "$this$$receiver");
        if (!e8k.g()) {
            COUICircularProgressBar cOUICircularProgressBar = this.this$0.d;
            if (cOUICircularProgressBar != null && cOUICircularProgressBar.isError()) {
                PhotoCloudSyncSection photoCloudSyncSection = this.this$0;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                mrf value = photoCloudSyncSection.D().D().f.getValue();
                if (value != null) {
                    if (t0d.j(value.b())) {
                        i = R$string.base_can_not_download_original_photo;
                    } else {
                        i = R$string.base_can_not_download_original_video;
                    }
                    er4.a aVar = new er4.a(context);
                    int i2 = R$string.base_network_invalid_tips;
                    COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
                    cOUIAlertDialogBuilder.setMessage(i2);
                    cOUIAlertDialogBuilder.setNegativeButton(R$string.common_ok, (DialogInterface.OnClickListener) null);
                    aVar.f(true);
                    aVar.i(i);
                    aVar.a().k();
                    return;
                }
                return;
            }
        }
        kg8.K("PhotoCloudSyncSection", "networkTipsFunctionalContent.onClick() isFastDoubleClick", null);
    }
}
