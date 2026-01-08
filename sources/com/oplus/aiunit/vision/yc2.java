package com.oplus.aiunit.vision;

import android.content.Context;
import java.io.File;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BreakpadMaster.kt */
/* loaded from: classes7.dex */
public final class yc2 extends Lambda implements Function1<String, Boolean> {
    final /* synthetic */ String $scene;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yc2(String str) {
        super(1);
        this.$scene = str;
    }

    public final Boolean invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        StringBuilder sb = new StringBuilder();
        zc2 zc2 = zc2.f12928a;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        zc2.getClass();
        sb.append(zc2.a(context));
        sb.append(File.separator);
        return Boolean.valueOf(new File(vdo.a(sb, this.$scene, ".cb")).exists());
    }
}
