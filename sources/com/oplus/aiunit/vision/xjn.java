package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoTransformInfo.kt */
/* loaded from: classes9.dex */
public final class xjn extends xx1 {
    public final Uri b;
    public final long c;
    public final long d;
    public final long e;
    public final ok7 f;

    public /* synthetic */ xjn(String str, Uri uri, long j, long j2, long j3) {
        this(str, uri, j, j2, j3, null);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xjn(String str, Uri uri, long j, long j2, long j3, ok7 ok7) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "filePath");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.b = uri;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = ok7;
    }
}
