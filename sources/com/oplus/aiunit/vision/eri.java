package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.seb;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RenderArgs.kt */
@SourceDebugExtension({"SMAP\nRenderArgs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderArgs.kt\ncom/oplus/gallery/foundation/opengl2/render/param/RenderArgs\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,187:1\n372#2,7:188\n215#3,2:195\n1855#4,2:197\n*S KotlinDebug\n*F\n+ 1 RenderArgs.kt\ncom/oplus/gallery/foundation/opengl2/render/param/RenderArgs\n*L\n42#1:188,7\n110#1:195,2\n121#1:197,2\n*E\n"})
/* loaded from: classes9.dex */
public final class eri implements mka, oja {
    public static final wjd<eri> c = new wjd<>(a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayMap f3818a = new ArrayMap();
    public final c b = c.INSTANCE;

    /* compiled from: RenderArgs.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<eri> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final eri invoke() {
            return new eri();
        }
    }

    /* compiled from: RenderArgs.kt */
    /* loaded from: classes9.dex */
    public static final class b {
        public static eri a() {
            eri poll;
            wjd<eri> wjd = eri.c;
            synchronized (wjd) {
                poll = wjd.c.poll();
                if (poll == null) {
                    poll = wjd.b.invoke();
                }
            }
            return poll;
        }
    }

    /* compiled from: RenderArgs.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<ArrayMap<seb, Object>> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ArrayMap<seb, Object> invoke() {
            return new ArrayMap<>();
        }
    }

    @Override // com.oplus.aiunit.vision.mka
    public final void a() {
        boolean z;
        this.f3818a.clear();
        wjd<eri> wjd = c;
        synchronized (wjd) {
            Intrinsics.checkNotNullParameter(this, "value");
            LinkedList<eri> linkedList = wjd.c;
            boolean z2 = false;
            if (!(linkedList instanceof Collection) || !linkedList.isEmpty()) {
                Iterator<T> it = linkedList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((oja) it.next()) == this) {
                            z = true;
                            continue;
                        } else {
                            z = false;
                            continue;
                        }
                        if (z) {
                            z2 = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (!z2) {
                if (wjd.c.size() < wjd.f11721a) {
                    wjd.c.offer(this);
                }
            }
        }
    }

    public final <T> T b(seb seb) {
        Intrinsics.checkNotNullParameter(seb, "keyName");
        T t = (T) e(seb.f9873a).get(seb);
        if (t == null) {
            return null;
        }
        return t;
    }

    public final <T> T d(seb... sebArr) {
        Intrinsics.checkNotNullParameter(sebArr, "keyNames");
        for (seb seb : sebArr) {
            T t = (T) b(seb);
            if (t != null) {
                return t;
            }
        }
        return null;
    }

    public final Map<seb, Object> e(pkd pkd) {
        Intrinsics.checkNotNullParameter(pkd, "path");
        ArrayMap arrayMap = this.f3818a;
        Object obj = arrayMap.get(pkd);
        if (obj == null) {
            obj = this.b.invoke();
            arrayMap.put(pkd, obj);
        }
        return (Map) obj;
    }

    public final void f(seb seb) {
        Intrinsics.checkNotNullParameter(seb, "keyName");
        e(seb.f9873a).remove(seb);
    }

    public final void i(pkd pkd) {
        Intrinsics.checkNotNullParameter(pkd, "path");
        Map map = (Map) this.f3818a.get(pkd);
        if (map != null) {
            map.clear();
        }
    }

    public final <T> T m(seb seb) {
        Intrinsics.checkNotNullParameter(seb, "keyName");
        return (T) e(seb.f9873a).get(seb);
    }

    public final <T> void n(seb seb, T t) {
        Intrinsics.checkNotNullParameter(seb, "keyName");
        e(seb.f9873a).put(seb, t);
    }

    public final void o(Map<seb, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "values");
        for (Map.Entry<seb, ? extends Object> entry : map.entrySet()) {
            n(entry.getKey(), entry.getValue());
        }
    }

    public final void q(pkd pkd, pkd pkd2, String str) {
        Intrinsics.checkNotNullParameter(pkd, TypedValues.TransitionType.S_FROM);
        Intrinsics.checkNotNullParameter(pkd2, TypedValues.TransitionType.S_TO);
        Intrinsics.checkNotNullParameter(str, "key");
        seb.a aVar = seb.d;
        n(aVar.a(pkd2, str), b(aVar.a(pkd, str)));
    }

    @Override // com.oplus.aiunit.vision.oja
    public final void recycle() {
    }
}
