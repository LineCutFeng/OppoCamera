package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: GeneralSceneFilter.kt */
/* loaded from: classes7.dex */
public final class ev8 extends Lambda implements Function0<Unit> {
    final /* synthetic */ String $longestDigitWord;
    final /* synthetic */ oyc $lookupTable;
    final /* synthetic */ bbi $queryParseData;
    final /* synthetic */ ev1<xt0, ? extends dv1> $response;

    /* compiled from: GeneralSceneFilter.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function1<xt0, Boolean> {
        final /* synthetic */ String $longestDigitWord;
        final /* synthetic */ oyc $lookupTable;
        final /* synthetic */ bbi $queryParseData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(oyc oyc, bbi bbi, String str) {
            super(1);
            this.$lookupTable = oyc;
            this.$queryParseData = bbi;
            this.$longestDigitWord = str;
        }

        public final Boolean invoke(xt0 xt0) {
            String str;
            String str2;
            String str3;
            Intrinsics.checkNotNullParameter(xt0, "it");
            nyc a2 = ((f5l) this.$lookupTable).a(xt0.f12256a);
            if (a2 == null) {
                return Boolean.TRUE;
            }
            return Boolean.valueOf(!(!this.$queryParseData.i(9) ? !((str = a2.e) == null || !(StringsKt__StringsKt.contains(str, (CharSequence) this.$longestDigitWord, true))) : !((str2 = a2.e) == null || (str3 = StringsKt__StringsJVMKt.replace$default(str2, "·", "", false, 4, (Object) null)) == null || !(StringsKt__StringsKt.contains(str3, (CharSequence) StringsKt__StringsJVMKt.replace$default(this.$longestDigitWord, "·", "", false, 4, (Object) null), true)))));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ev8(ev1<xt0, ? extends dv1> ev1, oyc oyc, bbi bbi, String str) {
        super(0);
        this.$response = ev1;
        this.$lookupTable = oyc;
        this.$queryParseData = bbi;
        this.$longestDigitWord = str;
    }

    /* access modifiers changed from: private */
    public static final boolean invoke$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$response.d.removeIf(new dv8(new a(this.$lookupTable, this.$queryParseData, this.$longestDigitWord), 0));
    }
}
