package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class wi6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r86 f11704a;
    public final /* synthetic */ Uri b;
    public final /* synthetic */ fue c;
    public final /* synthetic */ fue d;
    public final /* synthetic */ Bitmap e;
    public final /* synthetic */ ni6 f;

    public /* synthetic */ wi6(r86 r86, Uri uri, fue fue, fue fue2, Bitmap bitmap, ni6 ni6) {
        this.f11704a = r86;
        this.b = uri;
        this.c = fue;
        this.d = fue2;
        this.e = bitmap;
        this.f = ni6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r86 r86 = this.f11704a;
        Intrinsics.checkNotNullParameter(r86, "$editablePage");
        Uri uri = this.b;
        Intrinsics.checkNotNullParameter(uri, "$uri");
        ni6 ni6 = this.f;
        Intrinsics.checkNotNullParameter(ni6, "this$0");
        r86.A(uri, this.c, this.d, this.e);
        ni6.d0(true, true);
        ni6.U();
    }
}
