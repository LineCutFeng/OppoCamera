package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import watermelon.b;
import watermelon.cherry;

/* compiled from: DefaultFilePermissionGranter.kt */
/* loaded from: classes4.dex */
public final class bdo {

    /* renamed from: a  reason: collision with root package name */
    public final b f2325a = b.a.a("DefaultFilePermissionGranter");

    public final void a(Context context, String str, String str2) {
        b bVar = this.f2325a;
        try {
            if (str2.length() != 0) {
                String concat = "grantThumbnailFile, uri:".concat(str2);
                bVar.getClass();
                bVar.a(concat, cherry.carambola.f16403carambola);
                context.grantUriPermission(str, Uri.parse(str2), 1);
            }
        } catch (SecurityException e) {
            bVar.getClass();
            bVar.a("grantThumbnailFile, exception " + e, cherry.carambola.f16403carambola);
        }
    }
}
