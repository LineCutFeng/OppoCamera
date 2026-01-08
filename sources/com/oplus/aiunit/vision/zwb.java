package com.oplus.aiunit.vision;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LocalSyncDataVisitor.kt */
@SourceDebugExtension({"SMAP\nLocalSyncDataVisitor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalSyncDataVisitor.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/db/LocalSyncDataVisitor$batchDeleteDataIsInvalid$1\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,893:1\n37#2,2:894\n*S KotlinDebug\n*F\n+ 1 LocalSyncDataVisitor.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/db/LocalSyncDataVisitor$batchDeleteDataIsInvalid$1\n*L\n577#1:894,2\n*E\n"})
/* loaded from: classes9.dex */
public final class zwb extends Lambda implements Function1<List<? extends String>, Unit> {
    final /* synthetic */ Ref.IntRef $trackFailDeleteTotalCount;
    final /* synthetic */ ArrayList<String> $trackFailFilePathList;
    final /* synthetic */ int $trackFailMaxCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zwb(Ref.IntRef intRef, ArrayList<String> arrayList, int i) {
        super(1);
        this.$trackFailDeleteTotalCount = intRef;
        this.$trackFailFilePathList = arrayList;
        this.$trackFailMaxCount = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends String> list) {
        invoke((List<String>) list);
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: com.oplus.aiunit.vision.ixb */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Throwable, java.lang.String] */
    public final void invoke(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "pageItem");
        String str = "invalid = 1 AND " + ((Object) ut1.c(list.size(), "_data"));
        String[] strArr = (String[]) list.toArray(new String[0]);
        ixb ixb = ixb.f5668a;
        ArrayList arrayList = new ArrayList();
        th = 0;
        Cursor c = ixb.c(new String[]{"_data"}, str, strArr, th);
        if (c != null) {
            Cursor cursor = c;
            try {
                Cursor cursor2 = cursor;
                if (cursor2.getCount() > 0) {
                    while (cursor2.moveToNext()) {
                        arrayList.add(cursor2.getString(0));
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    CloseableKt.closeFinally(cursor, th);
                }
            }
        }
        int size = arrayList.size() - ixb.f5668a.b(str, strArr);
        this.$trackFailDeleteTotalCount.element += size;
        if (size > 0 && this.$trackFailFilePathList.size() < this.$trackFailMaxCount) {
            this.$trackFailFilePathList.addAll(arrayList);
        }
    }
}
