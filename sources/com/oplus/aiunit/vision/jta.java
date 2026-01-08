package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.fastcapture.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageFormatUtils.kt */
/* loaded from: classes8.dex */
public final class jta extends Lambda implements Function0<Boolean> {
    final /* synthetic */ MediaObject $item;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jta(MediaObject mediaObject) {
        super(0);
        this.$item = mediaObject;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z;
        String str = ((uvb) this.$item).j;
        Intrinsics.checkNotNullExpressionValue(str, "getFilePath(...)");
        uvb uvb = (uvb) this.$item;
        a aVar = new a(str, uvb.V, uvb.k, uvb.x, uvb.y, uvb.h);
        aVar.a();
        if (aVar.e()) {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            if (aVar.c(context)) {
                z = true;
                return Boolean.valueOf(z);
            }
        }
        z = false;
        return Boolean.valueOf(z);
    }
}
