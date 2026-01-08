package com.oplus.aiunit.vision;

import android.content.Context;
import android.icu.text.DateFormat;
import com.oplus.aiunit.vision.uam;
import com.oplus.gallery.photo_page.viewmodel.details.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoInfoLoader.kt */
/* loaded from: classes7.dex */
public final class evf extends Lambda implements Function0<DateFormat> {
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public evf(a aVar) {
        super(0);
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final DateFormat invoke() {
        Context context = this.this$0.f14598a;
        uam.k kVar = uam.f10726a;
        return DateFormat.getInstanceForSkeleton(android.text.format.DateFormat.is24HourFormat(context) ? "Hm" : "hm");
    }
}
