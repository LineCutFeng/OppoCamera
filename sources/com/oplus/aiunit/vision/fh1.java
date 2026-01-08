package com.oplus.aiunit.vision;

import android.util.ArrayMap;
import com.oplus.aiunit.vision.d4a;
import com.oplus.gallery.foundation.util.collections.SpareMap;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbluniformeditor.plugins.watermark.data.Const;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AvEffectUsage.kt */
@SourceDebugExtension({"SMAP\nAvEffectUsage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvEffectUsage.kt\ncom/oplus/gallery/framework/editingability/track/usage/AvEffectUsage\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,294:1\n1#2:295\n13309#3,2:296\n13309#3,2:298\n125#4:300\n152#4,3:301\n215#4:304\n216#4:307\n1855#5,2:305\n*S KotlinDebug\n*F\n+ 1 AvEffectUsage.kt\ncom/oplus/gallery/framework/editingability/track/usage/AvEffectUsage\n*L\n105#1:296,2\n115#1:298,2\n188#1:300\n188#1:301,3\n226#1:304\n226#1:307\n228#1:305,2\n*E\n"})
/* loaded from: classes9.dex */
public final class fh1 implements d4a, p3a {

    /* renamed from: a  reason: collision with root package name */
    public final AvEffect f4131a;
    public final String c;
    public int k;
    public long b = System.currentTimeMillis();
    public final Object d = new Object();
    public final ConcurrentHashMap e = new ConcurrentHashMap();
    public final SpareMap<String, Object> f = new SpareMap<>();
    public final SpareMap<String, Object> g = new SpareMap<>();
    public boolean h = true;
    public final SpareMap<String, Object> i = new SpareMap<>();
    public final LinkedHashSet j = new LinkedHashSet();
    public String l = "";
    public String m = "";

    /* compiled from: AvEffectUsage.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<Map.Entry<String, Object>, CharSequence> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final CharSequence invoke(Map.Entry<String, Object> entry) {
            String str;
            Intrinsics.checkNotNullParameter(entry, TrackHelper.KEY_ENTRY);
            String str2 = entry.getKey().toString();
            if (!bi8.t() && (Intrinsics.areEqual(str2, Const.KEY_WATERMARK_PARAMS_INFO) || Intrinsics.areEqual(str2, Const.KEY_WATERMARK_CONTENT_INFO))) {
                return "";
            }
            Object value = entry.getValue();
            if (value instanceof Object[]) {
                str = Arrays.toString((Object[]) value);
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            } else {
                str = String.valueOf(value);
            }
            return k73.b("[ key = ", str2, ", value = ", str, " ]");
        }
    }

    public fh1(AvEffect avEffect) {
        Intrinsics.checkNotNullParameter(avEffect, "effect");
        this.f4131a = avEffect;
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        this.c = uuid;
    }

    @Override // com.oplus.aiunit.vision.d4a, com.oplus.aiunit.vision.p3a
    public final <T> T a(String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "key");
        synchronized (this.d) {
            obj = this.f.get(str);
            Object obj2 = null;
            if (obj == null) {
                obj = (T) null;
            }
            if (obj == null) {
                obj = this.g.get(str);
                if (obj == null) {
                    obj = (T) null;
                }
                if (obj == null) {
                    Object obj3 = this.i.get(str);
                    if (obj3 != null) {
                        obj2 = obj3;
                    }
                    obj = (T) obj2;
                }
            }
        }
        return (T) obj;
    }

    @Override // com.oplus.aiunit.vision.d4a
    public final int b() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.d4a
    public final AvEffect c() {
        return this.f4131a;
    }

    @Override // com.oplus.aiunit.vision.p3a
    public final ConcurrentHashMap d() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.d4a
    public final void e(String str, d4a.a aVar) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(aVar, "observer");
        ConcurrentHashMap concurrentHashMap = this.e;
        if (((Set) concurrentHashMap.get(str)) == null) {
            concurrentHashMap.put(str, new CopyOnWriteArraySet());
            Unit unit = Unit.INSTANCE;
        }
        Set set = (Set) concurrentHashMap.get(str);
        if (set != null) {
            set.add(aVar);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fh1.class != obj.getClass() || !Intrinsics.areEqual(this.c, ((fh1) obj).c)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.d4a
    public final void f(Function1<? super mp6, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "listener");
        this.j.remove(function1);
    }

    @Override // com.oplus.aiunit.vision.d4a
    public final void g(Function1<? super mp6, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "listener");
        this.j.add(function1);
    }

    @Override // com.oplus.aiunit.vision.d4a
    public final void h(String str, d4a.a aVar) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(aVar, "observer");
        Set set = (Set) this.e.get(str);
        if (set != null) {
            set.remove(aVar);
        }
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // com.oplus.aiunit.vision.q3a
    public final void i(ArrayMap<String, Object> arrayMap) {
        Intrinsics.checkNotNullParameter(arrayMap, "map");
        this.i.putAll(arrayMap);
    }

    public final void j() {
        Map map = MapsKt.toMap(this.g);
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(((String) entry.getKey()) + '=' + entry.getValue());
        }
        String str = CollectionsKt___CollectionsKt.joinToString$default(arrayList, BuildHeader.CONNECT_CHAR, null, null, 0, null, null, 62, null);
        if (!bi8.t() || !bi8.b0()) {
            str = String.valueOf(str.hashCode());
        }
        this.m = str;
    }

    public final String k() {
        return vdo.a(new StringBuilder(), this.l, "&Gainmap");
    }

    public final void l() {
        Boolean bool;
        boolean z;
        synchronized (this.d) {
            if (!this.g.isEmpty() || !this.i.isEmpty()) {
                if (!this.g.isEmpty()) {
                    j();
                    this.f.putAll(MapsKt.toMap(this.g));
                    this.g.clear();
                }
                Object obj = this.f.get("should_cached_for_user");
                if (obj instanceof Boolean) {
                    bool = (Boolean) obj;
                } else {
                    bool = null;
                }
                if (bool != null) {
                    z = bool.booleanValue();
                } else {
                    z = true;
                }
                this.h = z;
                if (!this.i.isEmpty()) {
                    this.f.putAll(MapsKt.toMap(this.i));
                    for (Map.Entry entry : this.e.entrySet()) {
                        String str = (String) entry.getKey();
                        Set<d4a.a> set = (Set) entry.getValue();
                        Object obj2 = this.i.get(str);
                        if (obj2 != null) {
                            for (d4a.a aVar : set) {
                                aVar.a(obj2, str);
                            }
                        }
                    }
                    this.i.clear();
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final String toString() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            StringBuilder sb = new StringBuilder("AvEffectUsage(effect=");
            sb.append(this.f4131a);
            sb.append(", effectCacheKey='");
            sb.append(this.l);
            sb.append("', arguments=");
            Set<Map.Entry<String, Object>> entrySet = this.f.entrySet();
            Intrinsics.checkNotNullExpressionValue(entrySet, "<get-entries>(...)");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(entrySet, null, "{ ", " }", 0, null, a.INSTANCE, 25, null));
            sb.append(')');
            obj = Result.m99constructorimpl(sb.toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.l("AvEffectUsage", 3, "[toString] runCatching onFailure " + r0.getMessage(), null);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = "";
        }
        return (String) obj;
    }
}
