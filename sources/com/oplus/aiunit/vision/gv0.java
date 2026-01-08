package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.gallery.olive_decoder_android.source.a;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public interface gv0 extends wod {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f4761a = 0;

    @JvmStatic
    static gbo d(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new gbo(context, new xod(new a(context, uri)));
    }

    void i();
}
