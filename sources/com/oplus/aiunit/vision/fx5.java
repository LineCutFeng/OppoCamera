package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DropPresenter.kt */
/* loaded from: classes8.dex */
public final class fx5 extends Lambda implements Function0<String> {
    final /* synthetic */ String $destPath;
    final /* synthetic */ boolean $isSuccess;
    final /* synthetic */ Uri $uri;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fx5(boolean z, String str, Uri uri) {
        super(0);
        this.$isSuccess = z;
        this.$destPath = str;
        this.$uri = uri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "copyFileFromTmp rename result=" + this.$isSuccess + ",destPath=" + hma.l(this.$destPath) + ",uri=" + this.$uri + '}';
    }
}
