package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RenderArgs.kt */
@SourceDebugExtension({"SMAP\nRenderArgs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderArgs.kt\ncom/oplus/tbluniformeditor/common/opengl2/render/param/RenderArgs\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,160:1\n361#2,7:161\n215#3,2:168\n1855#4,2:170\n*S KotlinDebug\n*F\n+ 1 RenderArgs.kt\ncom/oplus/tbluniformeditor/common/opengl2/render/param/RenderArgs\n*L\n40#1:161,7\n83#1:168,2\n94#1:170,2\n*E\n"})
/* loaded from: classes12.dex */
public final class fri implements lka, nja {
    public static final vjd<fri> c = new vjd<>(b.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayMap f4256a = new ArrayMap();
    public final a b = a.INSTANCE;

    /* compiled from: RenderArgs.kt */
    /* loaded from: classes12.dex */
    public static final class a extends Lambda implements Function0<ArrayMap<teb, Object>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ArrayMap<teb, Object> invoke() {
            return new ArrayMap<>();
        }
    }

    /* compiled from: RenderArgs.kt */
    /* loaded from: classes12.dex */
    public static final class b extends Lambda implements Function0<fri> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final fri invoke() {
            return new fri();
        }
    }

    /* compiled from: RenderArgs.kt */
    /* loaded from: classes12.dex */
    public static final class c {
        public static fri a() {
            fri poll;
            vjd<fri> vjd = fri.c;
            synchronized (vjd) {
                poll = vjd.b.poll();
                if (poll == null) {
                    poll = vjd.f11298a.invoke();
                }
            }
            return poll;
        }
    }

    public final <T> T d(teb teb) {
        Intrinsics.checkNotNullParameter(teb, "keyName");
        T t = (T) e(teb.f10314a).get(teb);
        if (t == null) {
            return null;
        }
        return t;
    }

    public final Map<teb, Object> e(qkd qkd) {
        ArrayMap arrayMap = this.f4256a;
        Object obj = arrayMap.get(qkd);
        if (obj == null) {
            obj = this.b.invoke();
            arrayMap.put(qkd, obj);
        }
        return (Map) obj;
    }

    public final void f(qkd qkd) {
        Intrinsics.checkNotNullParameter(qkd, "path");
        Map map = (Map) this.f4256a.get(qkd);
        if (map != null) {
            map.clear();
        }
    }

    public final <T> T i(teb teb) {
        Intrinsics.checkNotNullParameter(teb, "keyName");
        return (T) e(teb.f10314a).get(teb);
    }

    public final <T> void j(teb teb, T t) {
        Intrinsics.checkNotNullParameter(teb, "keyName");
        e(teb.f10314a).put(teb, t);
    }

    @Override // com.oplus.aiunit.vision.nja
    public final void recycle() {
    }
}
