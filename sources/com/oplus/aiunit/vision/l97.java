package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.k97;
import java.util.ArrayList;

/* compiled from: EnhanceTextEffectSheet.java */
/* loaded from: classes10.dex */
public final class l97 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ yvl f6667a;
    public final /* synthetic */ k97.b b;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public l97(k97.b bVar, yvl yvl) {
        this.b = bVar;
        this.f6667a = yvl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yvl yvl;
        yvl yvl2;
        int i;
        jh6 jh6 = (jh6) k97.this.e.h;
        ArrayList arrayList = jh6.C;
        if (arrayList == null || arrayList.size() <= (i = jh6.B)) {
            yvl = null;
        } else {
            yvl = (yvl) jh6.C.get(i);
        }
        if (yvl != null && (yvl2 = this.f6667a) != null && yvl.c == yvl2.c) {
            synchronized (k97.this) {
                k97 k97 = k97.this;
                if (!k97.u && !k97.j) {
                    k97.f0(this.f6667a);
                }
            }
        }
    }
}
