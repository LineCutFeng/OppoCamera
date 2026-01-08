package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.load.data.a;
import com.bumptech.glide.load.engine.GlideException;
import com.oplus.aiunit.vision.jp7;
import com.oplus.aiunit.vision.r85;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: LoadPath.java */
/* loaded from: classes5.dex */
public final class xsb<Data, ResourceType, Transcode> {

    /* renamed from: a  reason: collision with root package name */
    public final Pools.Pool<List<Throwable>> f12249a;
    public final List<? extends s85<Data, ResourceType, Transcode>> b;
    public final String c;

    public xsb(Class cls, Class cls2, Class cls3, List list, jp7.c cVar) {
        this.f12249a = cVar;
        if (!list.isEmpty()) {
            this.b = list;
            this.c = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
            return;
        }
        throw new IllegalArgumentException("Must not be empty.");
    }

    public final zwi a(int i, int i2, @NonNull uie uie, a aVar, r85.c cVar) {
        Pools.Pool<List<Throwable>> pool = this.f12249a;
        List<Throwable> acquire = pool.acquire();
        im5.b(acquire);
        List<Throwable> list = acquire;
        try {
            List<? extends s85<Data, ResourceType, Transcode>> list2 = this.b;
            int size = list2.size();
            zwi zwi = null;
            for (int i3 = 0; i3 < size; i3++) {
                try {
                    zwi = ((s85) list2.get(i3)).a(i, i2, uie, aVar, cVar);
                } catch (GlideException e) {
                    list.add(e);
                }
                if (zwi != null) {
                    break;
                }
            }
            if (zwi != null) {
                return zwi;
            }
            throw new GlideException(this.c, new ArrayList(list));
        } finally {
            pool.release(list);
        }
    }

    public final String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.b.toArray()) + '}';
    }
}
