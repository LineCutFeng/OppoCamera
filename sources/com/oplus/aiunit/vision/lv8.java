package com.oplus.aiunit.vision;

import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: GeneralSceneFilter.kt */
/* loaded from: classes7.dex */
public final class lv8 extends Lambda implements Function0<Unit> {
    final /* synthetic */ oyc $lookupTable;
    final /* synthetic */ List<String> $matchedKeywords;
    final /* synthetic */ ev1<xt0, ? extends dv1> $response;

    /* compiled from: GeneralSceneFilter.kt */
    @SourceDebugExtension({"SMAP\nGeneralSceneFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeneralSceneFilter.kt\ncom/oplus/andes/photos/kit/search/filter/GeneralSceneFilter$filterResponseByTextIntent$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,813:1\n1747#2,3:814\n*S KotlinDebug\n*F\n+ 1 GeneralSceneFilter.kt\ncom/oplus/andes/photos/kit/search/filter/GeneralSceneFilter$filterResponseByTextIntent$1$1\n*L\n207#1:814,3\n*E\n"})
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function1<xt0, Boolean> {
        final /* synthetic */ oyc $lookupTable;
        final /* synthetic */ List<String> $matchedKeywords;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(oyc oyc, List<String> list) {
            super(1);
            this.$lookupTable = oyc;
            this.$matchedKeywords = list;
        }

        public final Boolean invoke(xt0 xt0) {
            boolean z;
            Intrinsics.checkNotNullParameter(xt0, "it");
            nyc a2 = ((f5l) this.$lookupTable).a(xt0.f12256a);
            if (a2 == null) {
                return Boolean.TRUE;
            }
            String str = a2.e;
            String str2 = "";
            if (str == null) {
                str = str2;
            }
            String str3 = a2.f;
            if (str3 != null) {
                str2 = str3;
            }
            String a3 = fq.a(str, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, str2);
            List<String> list = this.$matchedKeywords;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (String str4 : list) {
                    if (StringsKt__StringsKt.contains(a3, (CharSequence) str4, true)) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
            return Boolean.valueOf(!z);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lv8(ev1<xt0, ? extends dv1> ev1, oyc oyc, List<String> list) {
        super(0);
        this.$response = ev1;
        this.$lookupTable = oyc;
        this.$matchedKeywords = list;
    }

    /* access modifiers changed from: private */
    public static final boolean invoke$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$response.d.removeIf(new kv8(new a(this.$lookupTable, this.$matchedKeywords), 0));
    }
}
