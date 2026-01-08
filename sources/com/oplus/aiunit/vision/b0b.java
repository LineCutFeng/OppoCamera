package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ImportOperation.kt */
@SourceDebugExtension({"SMAP\nImportOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImportOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/ImportOperation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,99:1\n1864#2,3:100\n*S KotlinDebug\n*F\n+ 1 ImportOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/ImportOperation\n*L\n63#1:100,3\n*E\n"})
/* loaded from: classes8.dex */
public final class b0b extends gxc<Unit> {
    public final ArrayList<fue> i = new ArrayList<>();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b0b(HashMap hashMap, Function2 function2) {
        super(false, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map<String, String> c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return gxc.d(this.i);
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "import";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        ArrayList arrayList;
        boolean z;
        Object obj = this.b.get("path_list");
        if (obj instanceof ArrayList) {
            arrayList = (ArrayList) obj;
        } else {
            arrayList = null;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            gxc.m(this, "result_error_no_data", null, iu.a("ImportOperation", "onCheckAndPrepare, tempList = null", null, "failed_param_no_context", null), false, 10);
            return false;
        }
        this.i.addAll(arrayList);
        return true;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x005d, code lost:
        r11 = kotlinx.coroutines.Dispatchers.INSTANCE;
        r0 = kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(r8, com.oplus.aiunit.vision.tfj.i(r11), null, new com.oplus.aiunit.vision.yza(r13, null), 2, null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x006f, code lost:
        r0 = com.oplus.aiunit.vision.tfj.i(r11);
        r1 = new com.oplus.aiunit.vision.a0b(r13, r9, null);
     */
    @Override // com.oplus.aiunit.vision.gxc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.Unit j() {
        /*
        // Method dump skipped, instructions count: 283
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.b0b.j():java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
