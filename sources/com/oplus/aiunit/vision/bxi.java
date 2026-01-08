package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.oplus.aiunit.vision.h87;
import com.oplus.aiunit.vision.w2d;
import com.oplus.aiunit.vision.x35;
import com.oplus.aiunit.vision.y35;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ResourceCacheGenerator.java */
/* loaded from: classes5.dex */
public final class bxi implements y35, x35.a<Object> {

    /* renamed from: a  reason: collision with root package name */
    public final y35.a f2579a;
    public final q85<?> b;
    public int c;
    public int d = -1;
    public heb e;
    public List<w2d<File, ?>> f;
    public int g;
    public volatile w2d.a<?> h;
    public File i;
    public cxi j;

    public bxi(q85<?> q85, y35.a aVar) {
        this.b = q85;
        this.f2579a = aVar;
    }

    /* JADX DEBUG: Type inference failed for r3v21. Raw type applied. Possible types: java.lang.Class<?>, java.lang.Class<Data> */
    @Override // com.oplus.aiunit.vision.y35
    public final boolean b() {
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList a2 = this.b.a();
        if (a2.isEmpty()) {
            return false;
        }
        List<Class<?>> d = this.b.d();
        if (!d.isEmpty()) {
            while (true) {
                List<w2d<File, ?>> list = this.f;
                if (list != null) {
                    if (this.g < list.size()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        this.h = null;
                        boolean z4 = false;
                        while (!z4) {
                            if (this.g < this.f.size()) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                                break;
                            }
                            List<w2d<File, ?>> list2 = this.f;
                            int i = this.g;
                            this.g = i + 1;
                            File file = this.i;
                            q85<?> q85 = this.b;
                            this.h = list2.get(i).a(file, q85.e, q85.f, q85.i);
                            if (this.h != null) {
                                if (this.b.c(this.h.c.a()) != null) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    this.h.c.e(this.b.o, this);
                                    z4 = true;
                                }
                            }
                        }
                        return z4;
                    }
                }
                int i2 = this.d + 1;
                this.d = i2;
                if (i2 >= d.size()) {
                    int i3 = this.c + 1;
                    this.c = i3;
                    if (i3 >= a2.size()) {
                        return false;
                    }
                    this.d = 0;
                }
                heb heb = (heb) a2.get(this.c);
                Class<?> cls = d.get(this.d);
                mum<Z> f = this.b.f(cls);
                q85<?> q852 = this.b;
                this.j = new cxi(q852.c.f1250a, heb, q852.n, q852.e, q852.f, f, cls, q852.i);
                File c = ((h87.c) q852.h).a().c(this.j);
                this.i = c;
                if (c != null) {
                    this.e = heb;
                    this.f = this.b.c.a().e(c);
                    this.g = 0;
                }
            }
        } else if (File.class.equals(this.b.k)) {
            return false;
        } else {
            throw new IllegalStateException("Failed to find any load path from " + this.b.d.getClass() + " to " + this.b.k);
        }
    }

    @Override // com.oplus.aiunit.vision.x35.a
    public final void c(Object obj) {
        this.f2579a.d(this.e, obj, this.h.c, DataSource.RESOURCE_DISK_CACHE, this.j);
    }

    @Override // com.oplus.aiunit.vision.y35
    public final void cancel() {
        w2d.a<?> aVar = this.h;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    @Override // com.oplus.aiunit.vision.x35.a
    public final void d(@NonNull Exception exc) {
        this.f2579a.a(this.j, exc, this.h.c, DataSource.RESOURCE_DISK_CACHE);
    }
}
