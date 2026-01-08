package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.gvc;
import java.util.Comparator;

/* compiled from: MemoriesProviderHelper.java */
/* loaded from: classes8.dex */
public final class hvc implements Comparator<gvc.b> {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // java.util.Comparator
    public final int compare(gvc.b bVar, gvc.b bVar2) {
        return Float.compare(bVar2.c, bVar.c);
    }
}
