package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import com.google.android.material.timepicker.TimeModel;
import com.oplus.aiunit.vision.fr4;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.gallery.photoeditor.R$string;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: OliveCoverProXDRInterceptors.kt */
/* loaded from: classes10.dex */
public final class hxd extends twd {
    public final Context b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hxd(Context context, Function1<? super NotificationAction, Unit> function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "updateUI");
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        return StorageLimitHelper.f(OplusEnvironment.StorageType.PHONE_STORAGE, 50331648);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        int i = R$string.photoeditorpage_text_common_disk_space_not_enough;
        Resources resources = this.b.getResources();
        int i2 = R$string.photoeditorpage_olive_cover_hdr_install_dialog_desc_disk_space_not_enough;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        return new xf6(null, null, resources.getString(i2, dob.a(new Object[]{48}, 1, Locale.getDefault(), TimeModel.NUMBER_FORMAT, "format(...)")), Integer.valueOf(i), null, false, Integer.valueOf(com.oplus.gallery.basebiz.R$string.base_copy_clean_up), Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_cancel), null, null, aVar, 7783);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void f(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        wcl.d(activity);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void g(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        aVar.b(aVar.getParam());
    }
}
