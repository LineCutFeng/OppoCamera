package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MigrateMediaStore.kt */
/* loaded from: classes9.dex */
public final class q0d {
    public static final Uri a() {
        Uri parse = Uri.parse("content://com.oplus.gallery.database.provider.gallery/recycle_media");
        Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
        return parse;
    }
}
