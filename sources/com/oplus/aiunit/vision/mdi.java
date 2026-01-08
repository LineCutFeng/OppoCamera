package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.ebi;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: QuickLoadingHelper.kt */
@SourceDebugExtension({"SMAP\nQuickLoadingHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickLoadingHelper.kt\ncom/oplus/gallery/business_lib/helper/QuickLoadingHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,275:1\n1855#2,2:276\n1855#2,2:278\n1855#2,2:280\n1855#2,2:283\n1#3:282\n*S KotlinDebug\n*F\n+ 1 QuickLoadingHelper.kt\ncom/oplus/gallery/business_lib/helper/QuickLoadingHelper\n*L\n128#1:276,2\n158#1:278,2\n181#1:280,2\n208#1:283,2\n*E\n"})
/* loaded from: classes8.dex */
public final class mdi {

    /* compiled from: QuickLoadingHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kim.g(R$string.base_loading_photo_tip);
        }
    }

    /* compiled from: QuickLoadingHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ List<qlc> $mediaItemList;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.qlc> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<? extends qlc> list) {
            super(0);
            this.$mediaItemList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[checkIfQuickCShot] mediaItemList = ");
            List<qlc> list = this.$mediaItemList;
            sb.append(list != null ? Integer.valueOf(list.size()) : null);
            return sb.toString();
        }
    }

    public static void a(fue fue, ArrayList arrayList) {
        boolean z;
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(arrayList, "quickMediaItemList");
        String str = fue.b;
        Intrinsics.checkNotNullExpressionValue(str, "getSuffix(...)");
        int parseInt = Integer.parseInt(str);
        MediaObject g = j45.g(fue);
        Intrinsics.checkNotNull(g, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.item.MediaItem");
        if (m65.I(((qlc) g).n())) {
            List<qlc> f = f(parseInt);
            kg8.c("QuickLoadingHelper", 3, new ldi(f));
            if (f != null) {
                for (qlc qlc : f) {
                    if (kr7.g(qlc)) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
            if (z && f != null) {
                arrayList.addAll(f);
            }
        }
    }

    public static void b(Context context, Set set, Function0 function0) {
        qlc qlc;
        Intrinsics.checkNotNullParameter(set, "selectedItems");
        Intrinsics.checkNotNullParameter(function0, Constants.METHOD_CALLBACK);
        if (!d(set)) {
            kg8.b("QuickLoadingHelper", 3, "[checkIfQuick] is not quick");
            function0.invoke();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            MediaObject g = j45.g((fue) it.next());
            if (g instanceof qlc) {
                qlc = (qlc) g;
            } else {
                qlc = null;
            }
            if (kr7.g(qlc) && qlc != null) {
                arrayList.add(Integer.valueOf(qlc.F()));
            }
        }
        e(context, arrayList);
        fw4.b(y41.f12395a, a.INSTANCE);
    }

    public static boolean c(fue fue) {
        Intrinsics.checkNotNullParameter(fue, "path");
        String str = fue.b;
        Intrinsics.checkNotNullExpressionValue(str, "getSuffix(...)");
        int parseInt = Integer.parseInt(str);
        MediaObject g = j45.g(fue);
        Intrinsics.checkNotNull(g, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.item.MediaItem");
        if (m65.I(((qlc) g).n())) {
            List<qlc> f = f(parseInt);
            kg8.c("QuickLoadingHelper", 3, new b(f));
            if (f != null) {
                for (qlc qlc : f) {
                    if (kr7.g(qlc)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean d(Set set) {
        char c;
        qlc qlc;
        boolean z;
        Intrinsics.checkNotNullParameter(set, "selectedItems");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            MediaObject g = j45.g((fue) it.next());
            if (g instanceof qlc) {
                qlc = (qlc) g;
            } else {
                qlc = null;
            }
            if (!kr7.g(qlc)) {
                if (qlc == null || !vlc.l(qlc)) {
                    z = false;
                    continue;
                } else {
                    z = true;
                    continue;
                }
                if (z) {
                }
            }
            c = 1;
        }
        c = 0;
        if (c > 0) {
            return true;
        }
        return false;
    }

    public static void e(Context context, ArrayList arrayList) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new ndi(context, 1, arrayList, null), 2, null);
    }

    public static List f(int i) {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = qwb.h0();
        String str = "cshot_id = ( SELECT cshot_id FROM local_media WHERE _id = " + String.valueOf(i) + ")";
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        aVar.g = str;
        aVar.m = new wlc();
        return (List) qci.a(aVar);
    }

    public static List g(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "mediaIdList");
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = qwb.h0();
        StringBuilder a2 = wdo.a("media_id IN (");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            x63.a((Number) it.next(), a2, ",");
        }
        a2.deleteCharAt(a2.length() - 1);
        a2.append(")");
        String sb = a2.toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        aVar.g = sb;
        aVar.m = new wlc();
        return (List) qci.a(aVar);
    }
}
