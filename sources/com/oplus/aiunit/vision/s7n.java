package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UriMediaResourceKey.kt */
/* loaded from: classes9.dex */
public final class s7n extends sxi {

    /* renamed from: a  reason: collision with root package name */
    public final cy1 f9791a;
    public final Uri b;
    public final String c;

    public s7n(cy1 cy1) {
        Intrinsics.checkNotNullParameter(cy1, "uriItem");
        this.f9791a = cy1;
        Uri uri = cy1.W;
        if (uri != null) {
            this.b = uri;
            String H = cy1.H();
            if (H != null) {
                this.c = H;
                boolean z = cy1.V;
                cy1.getClass();
                return;
            }
            throw new IllegalArgumentException("mime should not be null for UriItem.");
        }
        throw new IllegalArgumentException("Uri should not be null for UriItem.");
    }
}
