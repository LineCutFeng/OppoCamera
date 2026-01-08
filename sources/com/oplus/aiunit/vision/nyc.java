package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.CharsKt;

/* compiled from: MetaInfoCache.kt */
/* loaded from: classes7.dex */
public final class nyc {

    /* renamed from: a  reason: collision with root package name */
    public final int f7837a;
    public int b;
    public final Map<Integer, Float> c;
    public final Map<Integer, Integer> d;
    public String e;
    public String f;
    public final List<Integer> g;

    /* compiled from: MetaInfoCache.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function1<Map.Entry<Integer, Float>, CharSequence> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final CharSequence invoke(Map.Entry<Integer, Float> entry) {
            Intrinsics.checkNotNullParameter(entry, "it");
            Integer key = entry.getKey();
            Float value = entry.getValue();
            return key + "=" + value;
        }
    }

    /* compiled from: MetaInfoCache.kt */
    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function1<Map.Entry<Integer, Integer>, CharSequence> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        public final CharSequence invoke(Map.Entry<Integer, Integer> entry) {
            Intrinsics.checkNotNullParameter(entry, "it");
            Integer key = entry.getKey();
            Integer value = entry.getValue();
            return key + "=" + value;
        }
    }

    public nyc() {
        throw null;
    }

    public nyc(int i) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter(linkedHashMap, "scoreMap");
        Intrinsics.checkNotNullParameter(linkedHashMap2, "rankMap");
        Intrinsics.checkNotNullParameter(arrayList, "sceneIds");
        this.f7837a = i;
        this.b = 0;
        this.c = linkedHashMap;
        this.d = linkedHashMap2;
        this.e = null;
        this.f = null;
        this.g = arrayList;
    }

    public final void a(float f, int i, int i2) {
        this.b |= i;
        this.c.put(Integer.valueOf(i), Float.valueOf(f));
        this.d.put(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public final float b(float f, int i) {
        Float f2 = this.c.get(Integer.valueOf(i));
        if (f2 != null) {
            return f2.floatValue();
        }
        return f;
    }

    public final boolean c(int i) {
        if ((this.b & i) != 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        nyc nyc;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof nyc) && this.f7837a == (nyc = (nyc) obj).f7837a && this.b == nyc.b && Intrinsics.areEqual(this.c, nyc.c) && Intrinsics.areEqual(this.d, nyc.d) && Intrinsics.areEqual(this.e, nyc.e) && Intrinsics.areEqual(this.f, nyc.f) && Intrinsics.areEqual(this.g, nyc.g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = (this.d.hashCode() + ((this.c.hashCode() + l65.a(this.b, Integer.hashCode(this.f7837a) * 31, 31)) * 31)) * 31;
        String str = this.e;
        int i2 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = (hashCode + i) * 31;
        String str2 = this.f;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return this.g.hashCode() + ((i3 + i2) * 31);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if ((this.b & 1) != 0) {
            arrayList.add("SQLITE");
        }
        if ((this.b & 16) != 0) {
            arrayList.add("MULTIMODAL_ORIGIN");
        }
        if ((this.b & 32) != 0) {
            arrayList.add("MULTIMODAL_TFIDF");
        }
        if ((this.b & 256) != 0) {
            arrayList.add("CAPTION_EMBEDDING");
        }
        if ((this.b & 512) != 0) {
            arrayList.add("CAPTION_EMBEDDING_LOCATION_TIME");
        }
        if ((this.b & 4096) != 0) {
            arrayList.add("OCR_EMBEDDING");
        }
        StringBuilder sb = new StringBuilder();
        sb.append("MetaInfoCacheEntry {");
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append("  galleryId: " + this.f7837a);
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        String num = Integer.toString(this.b, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(num, "toString(...)");
        String upperCase = num.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        sb.append(k73.b("  recallMask: 0x", upperCase, " (", CollectionsKt___CollectionsKt.joinToString$default(arrayList, ", ", null, null, 0, null, null, 62, null), ")"));
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        String str = CollectionsKt___CollectionsKt.joinToString$default(this.c.entrySet(), null, null, null, 0, null, a.INSTANCE, 31, null);
        sb.append("  scoreMap: { " + str + " }");
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        String str2 = CollectionsKt___CollectionsKt.joinToString$default(this.d.entrySet(), null, null, null, 0, null, b.INSTANCE, 31, null);
        sb.append("  rankMap: { " + str2 + " }");
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append("}");
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }
}
