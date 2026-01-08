package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.y11;
import com.videoeditor.requestconverter.utils.UriUtils;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BurstCacheService.kt */
/* loaded from: classes8.dex */
public final class eh2 {
    public static final String c;

    /* renamed from: a  reason: collision with root package name */
    public final Context f3683a;
    public final String b;

    static {
        boolean z;
        String str;
        if (y11.f.c().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = "/external-cache-path/";
        } else {
            str = "/wallpaper/cache/";
        }
        c = str;
    }

    public eh2(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f3683a = context;
        Lazy lazy = y11.c.c;
        String str = (String) lazy.getValue();
        this.b = UriUtils.CONTENT_PREFIX + ((String) lazy.getValue()) + c;
    }
}
