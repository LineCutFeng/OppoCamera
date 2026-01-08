package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DownloadInfo.kt */
@SourceDebugExtension({"SMAP\nDownloadInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadInfo.kt\ncom/oplus/gallery/business_lib/cloud/DownloadInfo\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,64:1\n526#2:65\n511#2,6:66\n*S KotlinDebug\n*F\n+ 1 DownloadInfo.kt\ncom/oplus/gallery/business_lib/cloud/DownloadInfo\n*L\n45#1:65\n45#1:66,6\n*E\n"})
/* loaded from: classes8.dex */
public final class zs5 {

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, tck> f13117a;
    public final Set<String> b;
    public final Map<String, CloudKitError> c;
    public final List<tck> d;

    /* compiled from: DownloadInfo.kt */
    @SourceDebugExtension({"SMAP\nDownloadInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadInfo.kt\ncom/oplus/gallery/business_lib/cloud/DownloadInfo$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n1864#2,3:65\n*S KotlinDebug\n*F\n+ 1 DownloadInfo.kt\ncom/oplus/gallery/business_lib/cloud/DownloadInfo$Companion\n*L\n52#1:65,3\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a {
        public static zs5 a(List list) {
            boolean z;
            Intrinsics.checkNotNullParameter(list, "items");
            zs5 zs5 = new zs5(null);
            if (!list.isEmpty()) {
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    tck tck = (tck) obj;
                    String str = tck.b;
                    if (str == null || str.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        zs5.d.add(tck);
                    } else {
                        zs5.f13117a.put(tck.f10291a, tck);
                    }
                    i = i2;
                }
            }
            return zs5;
        }
    }

    static {
        new a();
    }

    public zs5() {
        this(null);
    }

    public final List<tck> a() {
        boolean z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, tck> entry : this.f13117a.entrySet()) {
            if (this.b.contains(entry.getKey()) || this.c.containsKey(entry.getKey())) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return CollectionsKt.toList(linkedHashMap.values());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zs5)) {
            return false;
        }
        zs5 zs5 = (zs5) obj;
        if (Intrinsics.areEqual(this.f13117a, zs5.f13117a) && Intrinsics.areEqual(this.b, zs5.b) && Intrinsics.areEqual(this.c, zs5.c) && Intrinsics.areEqual(this.d, zs5.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int hashCode2 = this.c.hashCode();
        return this.d.hashCode() + ((hashCode2 + ((hashCode + (this.f13117a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DownloadInfo(source=");
        sb.append(this.f13117a);
        sb.append(", success=");
        sb.append(this.b);
        sb.append(", error=");
        sb.append(this.c);
        sb.append(", localFiles=");
        return irl.a(sb, this.d, ')');
    }

    public zs5(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter(linkedHashMap, "source");
        Intrinsics.checkNotNullParameter(linkedHashSet, "success");
        Intrinsics.checkNotNullParameter(linkedHashMap2, "error");
        Intrinsics.checkNotNullParameter(arrayList, "localFiles");
        this.f13117a = linkedHashMap;
        this.b = linkedHashSet;
        this.c = linkedHashMap2;
        this.d = arrayList;
    }
}
