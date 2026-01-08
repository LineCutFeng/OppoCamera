package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: UriAlbum.kt */
@SourceDebugExtension({"SMAP\nUriAlbum.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UriAlbum.kt\ncom/oplus/gallery/business_lib/model/data/uri/UriAlbum\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,260:1\n1855#2,2:261\n1855#2,2:265\n1855#2,2:267\n766#2:269\n857#2,2:270\n37#3,2:263\n*S KotlinDebug\n*F\n+ 1 UriAlbum.kt\ncom/oplus/gallery/business_lib/model/data/uri/UriAlbum\n*L\n93#1:261,2\n149#1:265,2\n187#1:267,2\n200#1:269\n200#1:270,2\n116#1:263,2\n*E\n"})
/* loaded from: classes8.dex */
public final class y6n extends shc {
    public a y = new a(CollectionsKt.emptyList(), CollectionsKt.emptyList());

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y6n(Context context, fue fue) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fue, "path");
        fue.j(this);
        this.b = fue;
        Z(new Uri[]{jt8.b});
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final kda B() {
        return this.y;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final Uri[] F(int i, int i2) {
        ArrayList arrayList = new ArrayList();
        int n0 = n0(false);
        if (n0 > 0) {
            int intValue = ((Number) tgc.f(Integer.valueOf(i), 0, Integer.valueOf(n0 - 1))).intValue();
            int intValue2 = ((Number) tgc.f(Integer.valueOf(i + i2), 0, Integer.valueOf(n0))).intValue();
            if (intValue2 - intValue <= 0) {
                gf2.a(bl2.a("[getNeedSyncUris] error index, start = ", i, ", count = ", i2, ", allCount = "), n0, "UriAlbum", null);
            } else {
                arrayList.addAll(this.y.b.subList(intValue, intValue2));
            }
        }
        return (Uri[]) arrayList.toArray(new Uri[0]);
    }

    public final boolean G0() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.y.b.iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (H0((Uri) next) != null) {
                z = false;
            }
            if (z) {
                arrayList.add(next);
            }
        }
        boolean z2 = !arrayList.isEmpty();
        if (z2) {
            kg8.K("UriAlbum", "checkAndRemoveInvalidUris, have invalid uri, remove them", null);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Uri uri = (Uri) it2.next();
                this.y.b.remove(uri);
                this.y.c.remove(uri);
            }
        }
        return z2;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:53:0x00f6 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v11, resolved type: int */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x010f  */
    @androidx.annotation.VisibleForTesting(otherwise = 2)
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.qlc H0(android.net.Uri r11) {
        /*
        // Method dump skipped, instructions count: 280
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.y6n.H0(android.net.Uri):com.oplus.aiunit.vision.qlc");
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<fue> I(int i, int i2) {
        ArrayList arrayList = new ArrayList();
        int n0 = n0(false);
        if (n0 > 0) {
            int intValue = ((Number) tgc.f(Integer.valueOf(i), 0, Integer.valueOf(n0 - 1))).intValue();
            int intValue2 = ((Number) tgc.f(Integer.valueOf(i + i2), 0, Integer.valueOf(n0))).intValue();
            if (intValue2 - intValue <= 0) {
                gf2.a(bl2.a("[getPaths] error index, start = ", i, ", count = ", i2, ", allCount = "), n0, "UriAlbum", null);
            } else {
                for (Uri uri : this.y.b.subList(intValue, intValue2)) {
                    fue c = j45.c(uri, null);
                    if (c != null) {
                        arrayList.add(c);
                    } else {
                        kg8.o("UriAlbum", "[getPaths] uri is invalid", null);
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<qlc> M(int i, int i2) {
        int n0 = n0(false);
        if (n0 <= 0) {
            return CollectionsKt.emptyList();
        }
        int intValue = ((Number) tgc.f(Integer.valueOf(i), 0, Integer.valueOf(n0 - 1))).intValue();
        int intValue2 = ((Number) tgc.f(Integer.valueOf(i + i2), 0, Integer.valueOf(n0))).intValue();
        if (intValue2 - intValue <= 0) {
            StringBuilder a2 = bl2.a("[getSubMediaItem] error index, start = ", i, ", count = ", i2, ", allCount = ");
            a2.append(n0);
            kg8.o("UriAlbum", a2.toString(), null);
            return CollectionsKt.emptyList();
        }
        List<Uri> subList = this.y.b.subList(intValue, intValue2);
        ArrayList arrayList = new ArrayList();
        for (Uri uri : subList) {
            qlc H0 = H0(uri);
            if (H0 != null) {
                arrayList.add(H0);
            } else {
                kg8.o("UriAlbum", "[getSubMediaItem] uri is invalid", null);
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "UriAlbum";
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final synchronized long a0() {
        if (G0() || S()) {
            this.f13572a = MediaObject.k();
        }
        return this.f13572a;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final void d0(kda kda) {
        a aVar;
        if (kda instanceof a) {
            aVar = (a) kda;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            this.y = aVar;
        }
    }

    @Override // com.oplus.aiunit.vision.shc
    public final int n0(boolean z) {
        return this.y.b.size();
    }

    /* compiled from: UriAlbum.kt */
    @SourceDebugExtension({"SMAP\nUriAlbum.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UriAlbum.kt\ncom/oplus/gallery/business_lib/model/data/uri/UriAlbum$UriInputEntry\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,260:1\n1864#2,3:261\n215#3,2:264\n*S KotlinDebug\n*F\n+ 1 UriAlbum.kt\ncom/oplus/gallery/business_lib/model/data/uri/UriAlbum$UriInputEntry\n*L\n227#1:261,3\n249#1:264,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a implements kda {

        /* renamed from: a  reason: collision with root package name */
        public final List<String> f12434a;
        public final List<Uri> b;
        public final HashMap<Uri, String> c = new HashMap<>();

        public a(List<? extends Uri> list, List<String> list2) {
            Intrinsics.checkNotNullParameter(list, "uris");
            Intrinsics.checkNotNullParameter(list2, "mimeTypes");
            this.f12434a = list2;
            this.b = CollectionsKt.toMutableList((Collection) list);
            if (list.size() == list2.size()) {
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    this.c.put((Uri) obj, this.f12434a.get(i));
                    i = i2;
                }
                return;
            }
            kg8.K("UriAlbum", "UriInputEntry.init, uris.size not equal mimeTypes.size", null);
        }

        @Override // com.oplus.aiunit.vision.kda
        public final int d() {
            return 3;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String e() {
            return "";
        }

        @Override // com.oplus.aiunit.vision.kda
        public final kda f(kda kda) {
            List<String> list = this.f12434a;
            List<Uri> list2 = this.b;
            a aVar = new a(list2, list);
            List<Uri> list3 = aVar.b;
            list3.clear();
            list3.addAll(list2);
            HashMap<Uri, String> hashMap = aVar.c;
            hashMap.clear();
            for (Map.Entry<Uri, String> entry : this.c.entrySet()) {
                hashMap.put(entry.getKey(), entry.getValue());
            }
            return aVar;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String getOrder() {
            return "";
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String[] getProjection() {
            return new String[0];
        }

        @Override // com.oplus.aiunit.vision.kda
        public final void b(String str) {
        }
    }
}
