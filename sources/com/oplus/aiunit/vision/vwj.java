package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ld5;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SeniorMediaDBOperation.kt */
@SourceDebugExtension({"SMAP\nSeniorMediaDBOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SeniorMediaDBOperation.kt\ncom/oplus/gallery/business_lib/seniorpicked/SeniorMediaDBOperation$deleteSeniorMediaByFilePathList$1$1\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,372:1\n37#2,2:373\n*S KotlinDebug\n*F\n+ 1 SeniorMediaDBOperation.kt\ncom/oplus/gallery/business_lib/seniorpicked/SeniorMediaDBOperation$deleteSeniorMediaByFilePathList$1$1\n*L\n105#1:373,2\n*E\n"})
/* loaded from: classes8.dex */
public final class vwj extends Lambda implements Function1<List<? extends String>, List<? extends String>> {
    public static final vwj INSTANCE = new vwj();

    public vwj() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ List<? extends String> invoke(List<? extends String> list) {
        return invoke((List<String>) list);
    }

    public final List<String> invoke(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "batchFilePaths");
        ld5.a aVar = new ld5.a();
        aVar.f6623a = 0;
        aVar.b = 24;
        aVar.e.put("no-notify", "1");
        aVar.f = m65.G(list.size(), "_data");
        aVar.g = (String[]) list.toArray(new String[0]);
        Integer a2 = new ld5(aVar).a();
        kg8.e("SeniorMediaDBOperation", "deleteSeniorMediaByFilePathList, delete count = " + a2, null);
        return CollectionsKt.emptyList();
    }
}
