package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.photoeditor.editingvvm.operating.RecordType;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OperatingRecord.kt */
@SourceDebugExtension({"SMAP\nOperatingRecord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OperatingRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/OperatingRecord\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,534:1\n215#2,2:535\n526#3:537\n511#3,2:538\n513#3,4:543\n1747#4,3:540\n1#5:547\n*S KotlinDebug\n*F\n+ 1 OperatingRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/OperatingRecord\n*L\n185#1:535,2\n206#1:537\n206#1:538,2\n206#1:543,4\n207#1:540,3\n*E\n"})
/* loaded from: classes10.dex */
public class yde {
    @SerializedName("effectName")
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private final String f12514a;
    @SerializedName("arguments")
    @Expose
    private final ArrayMap<String, Object> b;
    @SerializedName("version")
    @Expose
    private final float c;
    public final boolean d;
    public final boolean e;
    public final RecordType f;
    public final ArrayList g;
    public final boolean h;

    /* compiled from: OperatingRecord.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[splitAndFilter] don't filter because algoArguments is null";
        }
    }

    /* compiled from: OperatingRecord.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[splitAndFilter] don't filter because algoArguments is empty";
        }
    }

    public /* synthetic */ yde(String str, ArrayMap arrayMap, float f, int i) {
        this(str, (ArrayMap<String, Object>) arrayMap, (i & 4) != 0 ? 0.0f : f, false);
    }

    public static void c(String str, Map map) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(map, "arguments");
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = map.get(str);
        if (obj instanceof ArrayList) {
            arrayList = (ArrayList) obj;
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            map.put(str, f3b.c(arrayList));
        }
    }

    public Map<String, Object> a(List<AvEffect.n> list) {
        boolean z;
        if (list == null) {
            kg8.c("OperatingRecord", 3, a.INSTANCE);
            return this.b;
        } else if (list.isEmpty()) {
            kg8.c("OperatingRecord", 3, b.INSTANCE);
            return this.b;
        } else {
            ArrayMap<String, Object> arrayMap = this.b;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : arrayMap.entrySet()) {
                List<AvEffect.n> list2 = list;
                boolean z2 = false;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator<T> it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (Intrinsics.areEqual(entry.getKey(), ((AvEffect.n) it.next()).b) || Intrinsics.areEqual(entry.getKey(), "meicam_licence_file_path") || Intrinsics.areEqual(entry.getKey(), Constants.GLOBAL_KEY_EXECUTE_COMMAND)) {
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
                    }
                }
                if (z2) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return linkedHashMap;
        }
    }

    public boolean b(ckl ckl) {
        Intrinsics.checkNotNullParameter(ckl, "info");
        return true;
    }

    public final ArrayMap<String, Object> d() {
        return this.b;
    }

    public final String e() {
        return this.f12514a;
    }

    public boolean f() {
        return this.h;
    }

    public RecordType g() {
        return this.f;
    }

    public final float h() {
        return this.c;
    }

    public boolean i() {
        return this.e;
    }

    public boolean j() {
        return false;
    }

    public boolean k(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "record");
        return Intrinsics.areEqual(this.f12514a, yde.f12514a);
    }

    public void l(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "operatingRecord");
        this.b.putAll((Map<? extends String, ? extends Object>) yde.b);
    }

    public List<yde> m() {
        return CollectionsKt.plus((Collection<? extends yde>) this.g, this);
    }

    public void n() {
        for (Map.Entry<String, Object> entry : this.b.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Double) {
                this.b.put(key, Float.valueOf(((Number) value).floatValue()));
            }
        }
    }

    public yde(String str, ArrayMap<String, Object> arrayMap, float f, boolean z) {
        Intrinsics.checkNotNullParameter(str, "effectName");
        Intrinsics.checkNotNullParameter(arrayMap, "arguments");
        this.f12514a = str;
        this.b = arrayMap;
        this.c = f;
        this.d = z;
        this.e = true;
        this.f = RecordType.IMAGE;
        this.g = new ArrayList();
        this.h = true;
    }
}
