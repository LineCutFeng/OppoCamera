package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class ct4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ dn9 f2978a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Uri c;

    public /* synthetic */ ct4(Uri uri, dn9 dn9, boolean z) {
        this.f2978a = dn9;
        this.b = z;
        this.c = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dn9 dn9 = this.f2978a;
        Intrinsics.checkNotNullParameter(dn9, "$observer");
        dn9.onChange(this.b, this.c);
    }
}
