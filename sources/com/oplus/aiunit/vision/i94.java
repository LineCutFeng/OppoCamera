package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.h81;
import com.oplus.aiunit.vision.ks;
import com.oplus.gallery.cobox.systemdependencies.asset.b;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: CollageExportViewModel.kt */
@SourceDebugExtension({"SMAP\nCollageExportViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageExportViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/export/CollageExportViewModel$notifyExporting$3$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,712:1\n1#2:713\n*E\n"})
/* loaded from: classes8.dex */
public final class i94 extends Lambda implements Function1<b, Map<String, ? extends Object>> {
    final /* synthetic */ z84 this$0;

    /* compiled from: CollageExportViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyExporting][exporting] onMergeMetadata";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i94(z84 z84) {
        super(1);
        this.this$0 = z84;
    }

    public final Map<String, Object> invoke(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "assets");
        kg8.c("CollageExportViewModel", 3, a.INSTANCE);
        ArrayList arrayList = new ArrayList();
        int count = bVar.getCount();
        for (int i = 0; i < count; i++) {
            h81.a a2 = bVar.a(i);
            a2.getClass();
            arrayList.add(ks.a.a(a2));
        }
        z84 z84 = this.this$0;
        List<String> list = z84.g;
        z84.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!arrayList.isEmpty()) {
            List<String> list2 = z84.g;
            if (z84.b(arrayList, list2)) {
                for (String str : list2) {
                    Object a3 = ((qyc) CollectionsKt.first((List<? extends Object>) arrayList)).a(str);
                    if (a3 != null) {
                        linkedHashMap.put(str, a3);
                    }
                }
            }
        }
        if (!arrayList.isEmpty()) {
            List<String> list3 = z84.h;
            if (z84.b(arrayList, list3)) {
                for (String str2 : list3) {
                    Object a4 = ((qyc) CollectionsKt.first((List<? extends Object>) arrayList)).a(str2);
                    if (a4 != null) {
                        linkedHashMap.put(str2, a4);
                    }
                }
            }
        }
        qyc qyc = (qyc) CollectionsKt.firstOrNull((List<? extends Object>) arrayList);
        String str3 = null;
        if (qyc != null) {
            Object a5 = qyc.a(ExifInterface.TAG_USER_COMMENT);
            String str4 = a5 instanceof String ? (String) a5 : null;
            String a6 = str4 != null ? ae7.a(str4, pd7.f8442a) : null;
            if (a6 != null) {
                Iterator it = arrayList.iterator();
                long j = 1048576;
                while (true) {
                    if (it.hasNext()) {
                        qyc qyc2 = (qyc) it.next();
                        Object a7 = qyc2.a(ExifInterface.TAG_USER_COMMENT);
                        String str5 = a7 instanceof String ? (String) a7 : null;
                        String a8 = str5 != null ? ae7.a(str5, pd7.f8442a) : null;
                        if (a8 == null || !(StringsKt__StringsJVMKt.equals(a8, a6, true))) {
                            break;
                        }
                        Object a9 = qyc2.a(ExifInterface.TAG_USER_COMMENT);
                        long c = ae7.c(a9 instanceof String ? (String) a9 : null, pd7.f8442a);
                        if (c == -1) {
                            break;
                        }
                        j &= (c & 1048576) | -1048577;
                    } else if (j != 0) {
                        str3 = a6 + j;
                    }
                }
            }
        }
        if (str3 != null) {
            linkedHashMap.put(ExifInterface.TAG_USER_COMMENT, str3);
        }
        long currentTimeMillis = System.currentTimeMillis();
        Calendar instance = Calendar.getInstance();
        instance.setTimeZone(TimeZone.getDefault());
        instance.setTimeInMillis(currentTimeMillis);
        String b = com.oplus.gallery.foundation.exif.raw.b.b(instance);
        Intrinsics.checkNotNull(b);
        linkedHashMap.put(ExifInterface.TAG_DATETIME, b);
        linkedHashMap.put(ExifInterface.TAG_DATETIME_ORIGINAL, b);
        linkedHashMap.put(ExifInterface.TAG_DATETIME_DIGITIZED, b);
        String l = uam.l();
        Intrinsics.checkNotNullExpressionValue(l, "getLocalTimeZone(...)");
        linkedHashMap.put(ExifInterface.TAG_OFFSET_TIME_ORIGINAL, l);
        linkedHashMap.put(ExifInterface.TAG_SUBSEC_TIME_ORIGINAL, String.valueOf(currentTimeMillis % 1000));
        return linkedHashMap;
    }
}
