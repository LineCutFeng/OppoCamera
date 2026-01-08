package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.util.ArraySet;
import com.oplus.aiunit.vision.ebi;
import com.oplus.andes.photos.kit.search.common.DataObserver$Operation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MediaDataEntryHelper.kt */
@SourceDebugExtension({"SMAP\nMediaDataEntryHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaDataEntryHelper.kt\ncom/oplus/gallery/framework/abilities/search/isolate/MediaDataEntryHelper$cursorBuildByQueryReq$1$2\n+ 2 CloseableExt.kt\ncom/oplus/gallery/foundation/util/ext/CloseableExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,834:1\n25#2,6:835\n31#2,2:842\n1#3:841\n*S KotlinDebug\n*F\n+ 1 MediaDataEntryHelper.kt\ncom/oplus/gallery/framework/abilities/search/isolate/MediaDataEntryHelper$cursorBuildByQueryReq$1$2\n*L\n356#1:835,6\n356#1:842,2\n356#1:841\n*E\n"})
/* loaded from: classes9.dex */
public final class ijc extends Lambda implements Function3<String, ArrayList<String>, ArraySet<String>, Unit> {
    final /* synthetic */ List<wt0> $mediaDataEntry;
    final /* synthetic */ DataObserver$Operation $operation;
    final /* synthetic */ String $table;
    final /* synthetic */ int $tableType;
    final /* synthetic */ hjc $this_runCatching;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ijc(DataObserver$Operation dataObserver$Operation, String str, int i, hjc hjc, List<wt0> list) {
        super(3);
        this.$operation = dataObserver$Operation;
        this.$table = str;
        this.$tableType = i;
        this.$this_runCatching = hjc;
        this.$mediaDataEntry = list;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(String str, ArrayList<String> arrayList, ArraySet<String> arraySet) {
        invoke(str, arrayList, arraySet);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, ArrayList<String> arrayList, ArraySet<String> arraySet) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(arrayList, "whereArgs");
        Intrinsics.checkNotNullParameter(arraySet, "projection");
        if (bi8.f2380a) {
            StringBuilder sb = new StringBuilder("cursorBuildByQueryReq ");
            sb.append(this.$operation.name());
            sb.append(" TABLE ");
            kg8.e("Search.MediaDataEntryHelper", fu.a(sb, this.$table, " WHERE:[", str, "] "), null);
        }
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = this.$tableType;
        aVar.f = (String[]) Arrays.copyOf(arraySet.toArray(), arraySet.size(), String[].class);
        aVar.g = String.valueOf(str);
        aVar.h = (String[]) Arrays.copyOf(arrayList.toArray(), arrayList.size(), String[].class);
        aVar.m = new e93();
        Cursor cursor = (Cursor) qci.a(aVar);
        if (cursor != null) {
            Cursor cursor2 = cursor;
            List<wt0> list = this.$mediaDataEntry;
            hjc hjc = this.$this_runCatching;
            String str2 = this.$table;
            try {
                hjc hjc2 = hjc.f5106a;
                hjc.getClass();
                bool = Boolean.valueOf(list.addAll(hjc.e(str2, cursor2)));
                try {
                    Result.Companion companion = Result.Companion;
                    cursor2.close();
                    Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.m99constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                try {
                    kg8.o("CloseableExt", "safeUse: ", th2);
                    try {
                        Result.Companion companion3 = Result.Companion;
                        cursor2.close();
                        Result.m99constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        Result.Companion companion4 = Result.Companion;
                        Result.m99constructorimpl(ResultKt.createFailure(th3));
                    }
                    bool = null;
                } catch (Throwable th4) {
                    try {
                        Result.Companion companion5 = Result.Companion;
                        cursor2.close();
                        Result.m99constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th5) {
                        Result.Companion companion6 = Result.Companion;
                        Result.m99constructorimpl(ResultKt.createFailure(th5));
                    }
                    throw th4;
                }
            }
            if (bool != null) {
                return;
            }
        }
        kg8.K("Search.MediaDataEntryHelper", "[cursorBuildByQueryReq] Cursor is null", null);
        Unit unit = Unit.INSTANCE;
    }
}
