package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.oplus.aiunit.vision.h87;
import com.oplus.aiunit.vision.w2d;
import com.oplus.aiunit.vision.x35;
import com.oplus.aiunit.vision.y35;
import java.io.File;
import java.util.List;

/* compiled from: DataCacheGenerator.java */
/* loaded from: classes5.dex */
public final class l35 implements y35, x35.a<Object> {

    /* renamed from: a  reason: collision with root package name */
    public final List<heb> f6597a;
    public final q85<?> b;
    public final y35.a c;
    public int d = -1;
    public heb e;
    public List<w2d<File, ?>> f;
    public int g;
    public volatile w2d.a<?> h;
    public File i;

    public l35(List<heb> list, q85<?> q85, y35.a aVar) {
        this.f6597a = list;
        this.b = q85;
        this.c = aVar;
    }

    /* JADX DEBUG: Type inference failed for r4v7. Raw type applied. Possible types: java.lang.Class<?>, java.lang.Class<Data> */
    @Override // com.oplus.aiunit.vision.y35
    public final boolean b() {
        boolean z;
        boolean z2;
        boolean z3;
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
            if (i2 >= this.f6597a.size()) {
                return false;
            }
            heb heb = this.f6597a.get(this.d);
            q85<?> q852 = this.b;
            File c = ((h87.c) q852.h).a().c(new m35(heb, q852.n));
            this.i = c;
            if (c != null) {
                this.e = heb;
                this.f = this.b.c.a().e(c);
                this.g = 0;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.x35.a
    public final void c(Object obj) {
        this.c.d(this.e, obj, this.h.c, DataSource.DATA_DISK_CACHE, this.e);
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
        this.c.a(this.e, exc, this.h.c, DataSource.DATA_DISK_CACHE);
    }
}
