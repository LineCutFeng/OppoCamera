package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.y11;
import com.videoeditor.requestconverter.utils.UriUtils;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SafeBoxConstant.kt */
/* loaded from: classes9.dex */
public final class i9j {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public static final Uri f5405a;

    static {
        Uri parse = Uri.parse(UriUtils.CONTENT_PREFIX + ((String) y11.c.e.getValue()) + "/file");
        Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
        f5405a = parse;
    }
}
