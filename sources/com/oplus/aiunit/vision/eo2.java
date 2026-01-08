package com.oplus.aiunit.vision;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FastCaptureDetector.kt */
/* loaded from: classes8.dex */
public final class eo2 extends Lambda implements Function0<String> {
    final /* synthetic */ Context $context;
    final /* synthetic */ long $fileTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eo2(long j, Context context) {
        super(0);
        this.$fileTime = j;
        this.$context = context;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Throwable, java.lang.String] */
    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        Uri parse = Uri.parse(fo2.b + this.$fileTime);
        if (!rr2.a()) {
            return this.$context.getContentResolver().getType(parse);
        }
        ContentProviderClient acquireUnstableContentProviderClient = this.$context.getContentResolver().acquireUnstableContentProviderClient(parse);
        th = 0;
        if (acquireUnstableContentProviderClient == null) {
            return th;
        }
        try {
            return acquireUnstableContentProviderClient.getType(parse);
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                AutoCloseableKt.closeFinally(acquireUnstableContentProviderClient, th);
            }
        }
    }
}
