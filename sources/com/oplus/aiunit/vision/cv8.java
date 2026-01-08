package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: GeneralSceneFilter.kt */
/* loaded from: classes7.dex */
public final class cv8 extends Lambda implements Function0<Unit> {
    final /* synthetic */ String $bankKeyword;
    final /* synthetic */ oyc $lookupTable;
    final /* synthetic */ ev1<xt0, ? extends dv1> $response;

    /* compiled from: GeneralSceneFilter.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function1<xt0, Boolean> {
        final /* synthetic */ String $bankKeyword;
        final /* synthetic */ oyc $lookupTable;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(oyc oyc, String str) {
            super(1);
            this.$lookupTable = oyc;
            this.$bankKeyword = str;
        }

        public final Boolean invoke(xt0 xt0) {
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
            for (String str4 : StringsKt__StringsKt.split$default(this.$bankKeyword, new String[]{","}, false, 0, 6, (Object) null)) {
                if (StringsKt__StringsKt.contains$default(str, str4, false, 2, (Object) null)) {
                    return Boolean.FALSE;
                }
                if (StringsKt__StringsKt.contains$default(str2, str4, false, 2, (Object) null)) {
                    return Boolean.FALSE;
                }
            }
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cv8(ev1<xt0, ? extends dv1> ev1, oyc oyc, String str) {
        super(0);
        this.$response = ev1;
        this.$lookupTable = oyc;
        this.$bankKeyword = str;
    }

    /* access modifiers changed from: private */
    public static final boolean invoke$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$response.d.removeIf(new bv8(new a(this.$lookupTable, this.$bankKeyword), 0));
    }
}
