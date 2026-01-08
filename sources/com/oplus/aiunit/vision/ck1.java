package com.oplus.aiunit.vision;

import android.net.Uri;
import com.videoeditor.requestconverter.utils.UriUtils;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BalanceEventContract.kt */
/* loaded from: classes11.dex */
public final class ck1 {

    /* renamed from: a  reason: collision with root package name */
    public static final Uri f2825a;

    static {
        String a2 = eq.a(h79.b().getPackageName(), ".Track.BalanceEventProvider");
        Uri parse = Uri.parse(UriUtils.CONTENT_PREFIX + a2);
        Intrinsics.checkExpressionValueIsNotNull(parse, "Uri.parse(\"content://$AUTHORITY\")");
        f2825a = parse;
    }
}
