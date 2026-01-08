package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RealDnsChain.kt */
/* loaded from: classes6.dex */
public final class vfi {

    /* renamed from: a  reason: collision with root package name */
    public int f11239a;
    public final List<e7a> b;
    public final np5 c;
    public final int d;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.e7a> */
    /* JADX WARN: Multi-variable type inference failed */
    public vfi(List<? extends e7a> list, np5 np5, int i) {
        Intrinsics.checkNotNullParameter(list, "interceptors");
        Intrinsics.checkNotNullParameter(np5, "domainUnit");
        this.b = list;
        this.c = np5;
        this.d = i;
    }

    public final op5 a(np5 np5) {
        Intrinsics.checkNotNullParameter(np5, "source");
        List<e7a> list = this.b;
        int size = list.size();
        int i = this.d;
        if (i < size) {
            boolean z = true;
            this.f11239a++;
            vfi vfi = new vfi(list, np5, i + 1);
            e7a e7a = list.get(i);
            op5 b = e7a.b(vfi);
            if (i + 2 >= list.size() || vfi.f11239a == 1) {
                if (b.e != 100 || b.b == null) {
                    z = false;
                }
                if (!z || !b.a().isEmpty()) {
                    return b;
                }
                throw new IllegalStateException("interceptor " + e7a + " returned a destination with no ip list");
            }
            throw new IllegalStateException("network interceptor " + e7a + " must call proceed() exactly once");
        }
        throw new ArrayIndexOutOfBoundsException("index must smaller than interceptors size");
    }
}
