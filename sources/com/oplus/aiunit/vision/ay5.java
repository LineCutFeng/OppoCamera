package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DropProgressDialogController.kt */
/* loaded from: classes8.dex */
public final class ay5 {

    /* renamed from: a  reason: collision with root package name */
    public final Fragment f2141a;
    public final String b;
    public final Function0<Unit> c;
    public long d;
    public h6i f;
    public int g;
    public final Handler e = new Handler(Looper.getMainLooper());
    public final cz2 h = new cz2(this, 3);
    public final fnj i = new fnj(this, 2);

    public ay5(Fragment fragment, String str, to1 to1) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f2141a = fragment;
        this.b = str;
        this.c = to1;
    }
}
