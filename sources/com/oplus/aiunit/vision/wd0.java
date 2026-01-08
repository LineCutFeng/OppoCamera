package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumCompletion.kt */
@SourceDebugExtension({"SMAP\nAlbumCompletion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumCompletion.kt\ncom/oplus/gallery/framework/abilities/search/completion/AlbumCompletion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,120:1\n1549#2:121\n1620#2,3:122\n1549#2:125\n1620#2,3:126\n1864#2,3:129\n1855#2,2:132\n*S KotlinDebug\n*F\n+ 1 AlbumCompletion.kt\ncom/oplus/gallery/framework/abilities/search/completion/AlbumCompletion\n*L\n48#1:121\n48#1:122,3\n49#1:125\n49#1:126,3\n58#1:129,3\n92#1:132,2\n*E\n"})
/* loaded from: classes9.dex */
public final class wd0 extends eo1 {
    public final qfb c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wd0(Context context, qfb qfb) {
        super(context, qfb);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qfb, "keywordCacheManager");
        this.c = qfb;
    }

    @Override // com.oplus.aiunit.vision.eo1, com.oplus.aiunit.vision.f7a
    public final List a(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        return c(str);
    }

    @Override // com.oplus.aiunit.vision.f7a
    public final int b() {
        return 6;
    }

    @Override // com.oplus.aiunit.vision.f7a
    public final ArrayList c(String str) {
        int i;
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        List<of0> e = e(str);
        StringBuilder a2 = yxh.a("[queryComplete] query:", str, ", completeAlbums:");
        List<of0> list = e;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (of0 of0 : list) {
            arrayList.add(of0.c);
        }
        a2.append(arrayList);
        kg8.e("Search.AlbumCompletion", a2.toString(), null);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (of0 of02 : list) {
            String str2 = of02.c;
            int i2 = of02.f8018a;
            if (i2 == 2) {
                i = 32;
            } else if (i2 == 8) {
                i = 128;
            } else if (i2 == 4) {
                i = 64;
            } else if (i2 != 5) {
                i = 16;
            } else {
                i = 80;
            }
            ArrayList arrayList3 = of02.f;
            StringBuilder sb = new StringBuilder();
            int i3 = 0;
            for (Object obj : arrayList3) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                int intValue = ((Number) obj).intValue();
                if (i3 == arrayList3.size() - 1) {
                    sb.append(intValue);
                } else {
                    sb.append(intValue);
                    sb.append(",");
                }
                i3 = i4;
            }
            String sb2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
            arrayList2.add(new y9i(str2, i, sb2, str));
        }
        return arrayList2;
    }

    public final List<of0> e(String str) {
        boolean z;
        boolean z2;
        String str2;
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        qi8.d("Album.complete");
        long currentTimeMillis = System.currentTimeMillis();
        List<of0> list = this.b.k;
        List<of0> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.c.b(true);
            list = this.b.k;
        }
        if (list == null) {
            kg8.e("Search.AlbumCompletion", "[complete] query:" + str + ", albumEntrySet is null", null);
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        wij d = d(str);
        for (of0 of0 : list) {
            String str3 = of0.c;
            if (str3 == null || str3.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                String str4 = of0.c;
                if (str4 != null) {
                    str2 = str4.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(str2, "toLowerCase(...)");
                } else {
                    str2 = null;
                }
                if (str2 != null && d.b(str2, str)) {
                    arrayList.add(of0);
                }
            }
        }
        StringBuilder sb = new StringBuilder("[complete] costTime:");
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        kg8.e("Search.AlbumCompletion", sb.toString(), null);
        qi8.g();
        return arrayList;
    }
}
