package com.bumptech.glide;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.load.data.a;
import com.bumptech.glide.load.data.b;
import com.oplus.aiunit.vision.bdj;
import com.oplus.aiunit.vision.dyi;
import com.oplus.aiunit.vision.hxi;
import com.oplus.aiunit.vision.i3d;
import com.oplus.aiunit.vision.im5;
import com.oplus.aiunit.vision.ixi;
import com.oplus.aiunit.vision.jp7;
import com.oplus.aiunit.vision.kp7;
import com.oplus.aiunit.vision.lp7;
import com.oplus.aiunit.vision.nom;
import com.oplus.aiunit.vision.oxi;
import com.oplus.aiunit.vision.pcd;
import com.oplus.aiunit.vision.pxi;
import com.oplus.aiunit.vision.u77;
import com.oplus.aiunit.vision.w2d;
import com.oplus.aiunit.vision.x2d;
import com.oplus.aiunit.vision.xta;
import com.oplus.aiunit.vision.y2d;
import com.oplus.aiunit.vision.ysb;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes5.dex */
public final class Registry {

    /* renamed from: a  reason: collision with root package name */
    public final y2d f1248a;
    public final jp7.c j;
    public final i3d h = new i3d();
    public final ysb i = new ysb();
    public final u77 b = new u77();
    public final ixi c = new ixi();
    public final pxi d = new pxi();
    public final b e = new b();
    public final nom f = new nom();
    public final xta g = new xta();

    /* loaded from: classes5.dex */
    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(@NonNull String str) {
            super(str);
        }
    }

    /* loaded from: classes5.dex */
    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }

    /* loaded from: classes5.dex */
    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(@NonNull Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> NoModelLoaderAvailableException(@NonNull M m, @NonNull List<w2d<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m);
        }

        public NoModelLoaderAvailableException(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    /* loaded from: classes5.dex */
    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    /* loaded from: classes5.dex */
    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(@NonNull Class<?> cls) {
            super(bdj.b("Failed to find source encoder for data class: ", cls));
        }
    }

    public Registry() {
        jp7.c cVar = new jp7.c(new Pools.SynchronizedPool(20), new kp7(), new lp7());
        this.j = cVar;
        this.f1248a = new y2d(cVar);
        List<String> asList = Arrays.asList("Animation", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(asList.size());
        arrayList.add("legacy_prepend_all");
        for (String str : asList) {
            arrayList.add(str);
        }
        arrayList.add("legacy_append");
        ixi ixi = this.c;
        synchronized (ixi) {
            ArrayList arrayList2 = new ArrayList(ixi.f5670a);
            ixi.f5670a.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ixi.f5670a.add((String) it.next());
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                String str2 = (String) it2.next();
                if (!arrayList.contains(str2)) {
                    ixi.f5670a.add(str2);
                }
            }
        }
    }

    @NonNull
    public final void a(@NonNull hxi hxi, @NonNull Class cls, @NonNull Class cls2, @NonNull String str) {
        ixi ixi = this.c;
        synchronized (ixi) {
            ixi.a(str).add(new ixi.a<>(cls, cls2, hxi));
        }
    }

    @NonNull
    public final void b(@NonNull Class cls, @NonNull oxi oxi) {
        pxi pxi = this.d;
        synchronized (pxi) {
            pxi.f8735a.add(new pxi.a(cls, oxi));
        }
    }

    @NonNull
    public final void c(@NonNull Class cls, @NonNull Class cls2, @NonNull x2d x2d) {
        y2d y2d = this.f1248a;
        synchronized (y2d) {
            pcd pcd = y2d.f12375a;
            synchronized (pcd) {
                pcd.b bVar = new pcd.b(cls, cls2, x2d);
                ArrayList arrayList = pcd.f8431a;
                arrayList.add(arrayList.size(), bVar);
            }
            y2d.b.f12376a.clear();
        }
    }

    @NonNull
    public final ArrayList d() {
        ArrayList arrayList;
        xta xta = this.g;
        synchronized (xta) {
            arrayList = xta.f12260a;
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        throw new NoImageHeaderParserException();
    }

    @NonNull
    public final <Model> List<w2d<Model, ?>> e(@NonNull Model model) {
        List<w2d<Model, ?>> list;
        y2d y2d = this.f1248a;
        y2d.getClass();
        Class<?> cls = model.getClass();
        synchronized (y2d) {
            y2d.a.C0579a aVar = (y2d.a.C0579a) y2d.b.f12376a.get(cls);
            if (aVar == null) {
                list = null;
            } else {
                list = aVar.f12377a;
            }
            if (list == null) {
                list = Collections.unmodifiableList(y2d.f12375a.c(cls));
                if (((y2d.a.C0579a) y2d.b.f12376a.put(cls, new y2d.a.C0579a(list))) != null) {
                    throw new IllegalStateException("Already cached loaders for model: " + cls);
                }
            }
        }
        if (!list.isEmpty()) {
            int size = list.size();
            List<w2d<Model, ?>> emptyList = Collections.emptyList();
            boolean z = true;
            for (int i = 0; i < size; i++) {
                w2d<Model, ?> w2d = list.get(i);
                if (w2d.b(model)) {
                    if (z) {
                        emptyList = new ArrayList<>(size - i);
                        z = false;
                    }
                    emptyList.add(w2d);
                }
            }
            if (!emptyList.isEmpty()) {
                return emptyList;
            }
            throw new NoModelLoaderAvailableException(model, list);
        }
        throw new NoModelLoaderAvailableException(model);
    }

    @NonNull
    public final <X> a<X> f(@NonNull X x) {
        a<X> b;
        b bVar = this.e;
        synchronized (bVar) {
            im5.b(x);
            a.AbstractC0057a aVar = (a.AbstractC0057a) bVar.f1254a.get(x.getClass());
            if (aVar == null) {
                Iterator it = bVar.f1254a.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    a.AbstractC0057a aVar2 = (a.AbstractC0057a) it.next();
                    if (aVar2.a().isAssignableFrom(x.getClass())) {
                        aVar = aVar2;
                        break;
                    }
                }
            }
            if (aVar == null) {
                aVar = b.b;
            }
            b = aVar.b(x);
        }
        return b;
    }

    @NonNull
    public final void g(@NonNull a.AbstractC0057a aVar) {
        b bVar = this.e;
        synchronized (bVar) {
            bVar.f1254a.put(aVar.a(), aVar);
        }
    }

    @NonNull
    public final void h(@NonNull Class cls, @NonNull Class cls2, @NonNull dyi dyi) {
        nom nom = this.f;
        synchronized (nom) {
            nom.f7687a.add(new nom.a(cls, cls2, dyi));
        }
    }
}
