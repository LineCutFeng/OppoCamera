package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoSourceInfo.kt */
/* loaded from: classes9.dex */
public final class ein extends xx1 {
    public final Context b;
    public final Uri c;
    public final long d;
    public final long e;
    public final fin f;
    public final String g;
    public final boolean h;
    public final Boolean i;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ein(String str, Context context, Uri uri, long j, long j2, fin fin, String str2, boolean z, int i) {
        super(str);
        str2 = (i & 64) != 0 ? null : str2;
        Intrinsics.checkNotNullParameter(str, "filepath");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(fin, "specification");
        this.b = context;
        this.c = uri;
        this.d = j;
        this.e = j2;
        this.f = fin;
        this.g = str2;
        this.h = z;
        this.i = null;
    }
}
