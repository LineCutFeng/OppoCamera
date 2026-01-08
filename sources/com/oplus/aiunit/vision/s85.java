package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.data.a;
import com.bumptech.glide.load.engine.GlideException;
import com.oplus.aiunit.vision.jp7;
import com.oplus.aiunit.vision.r85;
import com.oplus.aiunit.vision.w2d;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: DecodePath.java */
/* loaded from: classes5.dex */
public final class s85<DataType, ResourceType, Transcode> {

    /* renamed from: a  reason: collision with root package name */
    public final Class<DataType> f9794a;
    public final List<? extends hxi<DataType, ResourceType>> b;
    public final dyi<ResourceType, Transcode> c;
    public final Pools.Pool<List<Throwable>> d;
    public final String e;

    public s85(Class cls, Class cls2, Class cls3, List list, dyi dyi, jp7.c cVar) {
        this.f9794a = cls;
        this.b = list;
        this.c = dyi;
        this.d = cVar;
        this.e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: com.oplus.aiunit.vision.dyi<ResourceType, Transcode> */
    /* JADX WARN: Multi-variable type inference failed */
    public final zwi a(int i, int i2, @NonNull uie uie, a aVar, r85.c cVar) {
        mum mum;
        zwi zwi;
        boolean z;
        EncodeStrategy encodeStrategy;
        boolean z2;
        heb heb;
        Pools.Pool<List<Throwable>> pool = this.d;
        List<Throwable> acquire = pool.acquire();
        im5.b(acquire);
        List<Throwable> list = acquire;
        try {
            zwi<ResourceType> b = b(aVar, i, i2, uie, list);
            pool.release(list);
            r85 r85 = r85.this;
            r85.getClass();
            Class<?> cls = b.get().getClass();
            DataSource dataSource = DataSource.RESOURCE_DISK_CACHE;
            DataSource dataSource2 = cVar.f9324a;
            q85<R> q85 = r85.f9322a;
            oxi oxi = null;
            if (dataSource2 != dataSource) {
                mum f = q85.f(cls);
                mum = f;
                zwi = f.a(r85.h, b, r85.l, r85.m);
            } else {
                zwi = b;
                mum = null;
            }
            if (!b.equals(zwi)) {
                b.recycle();
            }
            if (q85.c.a().d.a(zwi.a()) != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Registry a2 = q85.c.a();
                a2.getClass();
                oxi a3 = a2.d.a(zwi.a());
                if (a3 != null) {
                    encodeStrategy = a3.a(r85.o);
                    oxi = a3;
                } else {
                    throw new Registry.NoResultEncoderAvailableException(zwi.a());
                }
            } else {
                encodeStrategy = EncodeStrategy.NONE;
            }
            heb heb2 = r85.x;
            ArrayList b2 = q85.b();
            int size = b2.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    z2 = false;
                    break;
                } else if (((w2d.a) b2.get(i3)).f11534a.equals(heb2)) {
                    z2 = true;
                    break;
                } else {
                    i3++;
                }
            }
            if (r85.n.d(!z2, dataSource2, encodeStrategy)) {
                if (oxi != null) {
                    int i4 = r85.a.c[encodeStrategy.ordinal()];
                    if (i4 == 1) {
                        heb = new m35(r85.x, r85.i);
                    } else if (i4 == 2) {
                        heb = new cxi(q85.c.f1250a, r85.x, r85.i, r85.l, r85.m, mum, cls, r85.o);
                    } else {
                        throw new IllegalArgumentException("Unknown strategy: " + encodeStrategy);
                    }
                    kzb<Z> kzb = (kzb) kzb.e.acquire();
                    im5.b(kzb);
                    kzb.d = false;
                    kzb.c = true;
                    kzb.b = zwi;
                    r85.d<?> dVar = r85.f;
                    dVar.f9325a = heb;
                    dVar.b = oxi;
                    dVar.c = kzb;
                    zwi = kzb;
                } else {
                    throw new Registry.NoResultEncoderAvailableException(zwi.get().getClass());
                }
            }
            return this.c.a(zwi, uie);
        } catch (Throwable th) {
            pool.release(list);
            throw th;
        }
    }

    @NonNull
    public final zwi<ResourceType> b(a<DataType> aVar, int i, int i2, @NonNull uie uie, List<Throwable> list) {
        List<? extends hxi<DataType, ResourceType>> list2 = this.b;
        int size = list2.size();
        zwi<ResourceType> zwi = null;
        for (int i3 = 0; i3 < size; i3++) {
            hxi hxi = (hxi) list2.get(i3);
            try {
                if (hxi.b(aVar.c(), uie)) {
                    zwi = hxi.a(aVar.c(), i, i2, uie);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + hxi, e);
                }
                list.add(e);
            }
            if (zwi != null) {
                break;
            }
        }
        if (zwi != null) {
            return zwi;
        }
        throw new GlideException(this.e, new ArrayList(list));
    }

    public final String toString() {
        return "DecodePath{ dataClass=" + this.f9794a + ", decoders=" + this.b + ", transcoder=" + this.c + '}';
    }
}
