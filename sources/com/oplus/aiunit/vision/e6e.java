package com.oplus.aiunit.vision;

import com.oplus.aiunit.aikit.base.utils.BitmapUtil;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveVM.kt */
@SourceDebugExtension({"SMAP\nOliveVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveVMKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2607:1\n1#2:2608\n*E\n"})
/* loaded from: classes10.dex */
public final class e6e {
    public static final t6e a(w3e w3e) {
        boolean z;
        long j;
        long j2;
        boolean z2 = false;
        t6e t6e = new t6e(0, 0, false, false, 0, 0, false, 0.0f, 0, 0, 0, 0, 0, BitmapUtil.kMaxChannelValue);
        long j3 = w3e.b;
        long j4 = w3e.e;
        Long valueOf = Long.valueOf(w3e.j);
        if (valueOf.longValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        Long l = null;
        if (!z) {
            valueOf = null;
        }
        if (valueOf != null) {
            valueOf.longValue();
            j = TimeUnit.MILLISECONDS.toMicros(w3e.j);
        } else {
            j = w3e.j;
        }
        Long valueOf2 = Long.valueOf(w3e.k);
        if (valueOf2.longValue() > 0) {
            z2 = true;
        }
        if (z2) {
            l = valueOf2;
        }
        if (l != null) {
            l.longValue();
            j2 = TimeUnit.MILLISECONDS.toMicros(w3e.k);
        } else {
            j2 = w3e.k;
        }
        return t6e.o(t6e, j3, j4, w3e.m, w3e.n, w3e.l, w3e.s, w3e.t, j, j2, false, null, 0.0f, 0, 0, 0, 0, 0, 130560);
    }
}
