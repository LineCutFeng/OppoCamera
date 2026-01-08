package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HeyDlnaCast.kt */
/* loaded from: classes9.dex */
public final class by9 extends Lambda implements Function1<tt7, Uri> {
    final /* synthetic */ ay9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public by9(ay9 ay9) {
        super(1);
        this.this$0 = ay9;
    }

    public final Uri invoke(tt7 tt7) {
        Intrinsics.checkNotNullParameter(tt7, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        GalleryFileProvider.a aVar = GalleryFileProvider.Companion;
        Context context = this.this$0.f10426a;
        aVar.getClass();
        Uri b = GalleryFileProvider.a.b(context, tt7);
        this.this$0.e(b, "com.android.dlna.service", "com.oplus.cast");
        return b;
    }
}
