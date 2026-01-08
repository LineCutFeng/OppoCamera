package com.oplus.aiunit.vision;

import android.net.Uri;
import com.videoeditor.requestconverter.utils.UriUtils;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TrackCommonContract.kt */
/* loaded from: classes11.dex */
public final class ulm {

    /* renamed from: a  reason: collision with root package name */
    public static final Uri f10875a;

    static {
        String a2 = eq.a(h79.b().getPackageName(), ".Track.TrackCommonProvider");
        Uri parse = Uri.parse(UriUtils.CONTENT_PREFIX + a2);
        Intrinsics.checkExpressionValueIsNotNull(parse, "Uri.parse(\"content://$AUTHORITY\")");
        f10875a = parse;
    }
}
