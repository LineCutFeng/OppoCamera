package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class zs6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ at6 f13118a;
    public final /* synthetic */ Uri b;
    public final /* synthetic */ fue c;
    public final /* synthetic */ fue d;
    public final /* synthetic */ Bitmap e;

    public /* synthetic */ zs6(at6 at6, Uri uri, fue fue, fue fue2, Bitmap bitmap) {
        this.f13118a = at6;
        this.b = uri;
        this.c = fue;
        this.d = fue2;
        this.e = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Uri uri;
        at6 at6 = this.f13118a;
        Intrinsics.checkNotNullParameter(at6, "this$0");
        r86 r86 = at6.b;
        if (!(r86 == null || (uri = this.b) == null)) {
            r86.D(uri, this.c, this.d, this.e);
        }
        at6.T();
        at6.b.F.h(at6);
    }
}
