package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.nz1;
import com.oplus.aiunit.vision.x2b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SeniorSelectScanner.kt */
@SourceDebugExtension({"SMAP\nSeniorSelectScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SeniorSelectScanner.kt\ncom/oplus/gallery/framework/abilities/scan/seniorselect/SeniorSelectScanner\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Timing.kt\nkotlin/system/TimingKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,295:1\n1194#2,2:296\n1222#2,4:298\n1549#2:302\n1620#2,3:303\n766#2:311\n857#2,2:312\n766#2:315\n857#2,2:316\n1549#2:318\n1620#2,3:319\n1549#2:323\n1620#2,3:324\n766#2:327\n857#2,2:328\n819#2:336\n847#2,2:337\n1549#2:339\n1620#2,3:340\n766#2:343\n857#2,2:344\n1549#2:346\n1620#2,3:347\n766#2:350\n857#2,2:351\n17#3,5:306\n22#3:314\n17#3,6:330\n1#4:322\n*S KotlinDebug\n*F\n+ 1 SeniorSelectScanner.kt\ncom/oplus/gallery/framework/abilities/scan/seniorselect/SeniorSelectScanner\n*L\n138#1:296,2\n138#1:298,4\n142#1:302\n142#1:303,3\n145#1:311\n145#1:312,2\n153#1:315\n153#1:316,2\n154#1:318\n154#1:319,3\n183#1:323\n183#1:324,3\n185#1:327\n185#1:328,2\n214#1:336\n214#1:337,2\n215#1:339\n215#1:340,3\n245#1:343\n245#1:344,2\n257#1:346\n257#1:347,3\n259#1:350\n259#1:351,2\n143#1:306,5\n143#1:314\n209#1:330,6\n*E\n"})
/* loaded from: classes9.dex */
public final class byj extends vm8 {

    /* renamed from: a  reason: collision with root package name */
    public final rmc f2590a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public byj(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context2, "mContext");
        this.f2590a = new rmc(context2);
    }

    public static void a(List list) {
        Object obj;
        Object obj2;
        List<ywj> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (ywj ywj : list2) {
            arrayList.add(ywj.f12752a);
        }
        uwj.f11008a.getClass();
        ArrayList e = uwj.e(arrayList);
        qxj qxj = qxj.f9206a;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (e.contains((String) next)) {
                arrayList2.add(next);
            }
        }
        qxj.getClass();
        Intrinsics.checkNotNullParameter(arrayList2, "dataList");
        if (!arrayList2.isEmpty()) {
            String G = m65.G(arrayList2.size(), "_data");
            String[] C = m65.C(arrayList2);
            try {
                Result.Companion companion = Result.Companion;
                ld5.a aVar = new ld5.a();
                aVar.f6623a = 0;
                aVar.b = 24;
                aVar.f = G;
                aVar.g = C;
                obj2 = Result.m99constructorimpl(new ld5(aVar).a());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj2);
            if (r1 != null) {
                kg8.o("SeniorSelectDBOperation", "deleteSeniorMediaItem.", r1);
            }
        }
        qxj.f9206a.getClass();
        Intrinsics.checkNotNullParameter(list, "insertList");
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (ywj ywj2 : list2) {
            x2b.a aVar2 = new x2b.a();
            aVar2.f6623a = 0;
            aVar2.b = 24;
            aVar2.e.put("no-notify", "1");
            aVar2.f = new ap7(ywj2, 1);
            arrayList3.add(new x2b(aVar2));
        }
        if (!arrayList3.isEmpty()) {
            try {
                Result.Companion companion3 = Result.Companion;
                nz1.a aVar3 = new nz1.a();
                aVar3.f6623a = 0;
                aVar3.b(arrayList3);
                new nz1(aVar3).a();
                u7n.b(null, 24, 0);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.o("SeniorSelectDBOperation", "insertSeniorMediaItem.", r0);
            }
        }
        kg8.i("SeniorSelectDBOperation", new oxj(arrayList3, list, currentTimeMillis), 2);
    }

    public final void b(v3d v3d, boolean z) {
        int reasonType = getReasonType(false, this.mScanCountNotInCharging, 5000);
        long endNativeHeapSize = getEndNativeHeapSize(v3d);
        HashMap hashMap = new HashMap();
        hashMap.put("is_monitor", String.valueOf(z));
        String str = this.f2590a.f;
        if (str == null) {
            str = "";
        }
        vej generateScanTrackItem = generateScanTrackItem("SeniorSelectScanner".concat(str), endNativeHeapSize, reasonType, hashMap);
        kg8.b("GalleryScan.SeniorSelectScanner", 3, "track, recordItem = " + generateScanTrackItem);
        Intrinsics.checkNotNull(generateScanTrackItem);
        sej.b(generateScanTrackItem);
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final int getScanType() {
        return 8;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final String getSceneName() {
        return "SeniorSelectScanner";
    }

    @Override // com.oplus.aiunit.vision.vm8, com.oplus.aiunit.vision.rda
    public final void onMonitorRecord(v3d v3d, boolean z) {
        Intrinsics.checkNotNullParameter(v3d, NotificationCompat.CATEGORY_EVENT);
        super.onMonitorRecord(v3d, z);
        markConditionsOnStartScan();
        kg8.b("GalleryScan.SeniorSelectScanner", 3, "onMonitorRecord, event = " + v3d + ", reachThreshold = " + z);
        b(v3d, true);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:324:0x066e */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r8v8. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r2v18. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r0v35. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r10v7. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r7v22. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r9v24. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r2v30. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r6v13. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Type inference failed for: r0v33, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v8, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v49, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v60 */
    /* JADX WARN: Type inference failed for: r0v61, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v26, types: [T] */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x02dd  */
    /* JADX WARNING: Removed duplicated region for block: B:238:0x07be  */
    /* JADX WARNING: Removed duplicated region for block: B:242:0x07c5  */
    /* JADX WARNING: Removed duplicated region for block: B:300:0x02e0 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:317:0x05af A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:319:0x05ab A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:338:0x07c8 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x01f1  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0205  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0225  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0238  */
    /* JADX WARNING: Unknown variable types count: 3 */
    @Override // com.oplus.aiunit.vision.vm8
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onScan(int r48, com.oplus.aiunit.vision.aej r49) {
        /*
        // Method dump skipped, instructions count: 2318
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.byj.onScan(int, com.oplus.aiunit.vision.aej):void");
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final boolean runTaskIsNeedCharging() {
        return false;
    }
}
