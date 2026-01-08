package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.GlobalContext;
import com.oplus.dmp.sdk.aiask.AIAskState;
import com.oplus.dmp.sdk.aiask.data.QueryScope;
import com.oplus.dmp.sdk.aiask.data.Reference;
import com.oplus.support.dmp.aiask.R$array;
import java.util.ArrayList;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIAskInterface.kt */
/* loaded from: classes8.dex */
public interface l0 {

    /* compiled from: AIAskInterface.kt */
    @SourceDebugExtension({"SMAP\nAIAskInterface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIAskInterface.kt\ncom/oplus/support/dmp/aiask/interfaces/AIAskInterface$DefaultImpls\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,71:1\n3792#2:72\n4307#2,2:73\n37#3,2:75\n26#4:77\n*S KotlinDebug\n*F\n+ 1 AIAskInterface.kt\ncom/oplus/support/dmp/aiask/interfaces/AIAskInterface$DefaultImpls\n*L\n57#1:72\n57#1:73,2\n57#1:75,2\n69#1:77\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a {
        public static QueryScope[] a() {
            boolean z;
            String[] stringArray = GlobalContext.getContext().getResources().getStringArray(R$array.support_setting_data);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            if (ArraysKt.contains(stringArray, GlobalContext.getContext().getPackageName())) {
                return QueryScope.values();
            }
            QueryScope[] values = QueryScope.values();
            ArrayList arrayList = new ArrayList();
            for (QueryScope queryScope : values) {
                if (queryScope != QueryScope.SETTINGS) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    arrayList.add(queryScope);
                }
            }
            return (QueryScope[]) arrayList.toArray(new QueryScope[0]);
        }
    }

    QueryScope[] a();

    void b(String str);

    void c(Reference reference);

    QueryScope[] d();

    void onAIAskStateChanged(AIAskState<?, ?> aIAskState);
}
