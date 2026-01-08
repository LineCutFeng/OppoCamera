package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaExtractorDelegate.kt */
/* loaded from: classes8.dex */
public final class vkc extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $except;
    final /* synthetic */ Uri $uri;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vkc(Uri uri, Throwable th) {
        super(0);
        this.$uri = uri;
        this.$except = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        Uri uri = this.$uri;
        this.$except.printStackTrace();
        Unit unit = Unit.INSTANCE;
        return "[setDataSource] failed for " + uri + ", please check the except:" + unit;
    }
}
