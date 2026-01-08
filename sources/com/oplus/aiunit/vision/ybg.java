package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuOlivePlayActionRule.kt */
/* loaded from: classes8.dex */
public final class ybg extends Lambda implements Function2<Integer, String, Unit> {
    public static final ybg INSTANCE = new ybg();

    /* compiled from: PhotoMenuOlivePlayActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $errCode;
        final /* synthetic */ String $errMsg;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, String str) {
            super(0);
            this.$errCode = i;
            this.$errMsg = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<execute> onDownloadOriginalFailAction errCode=" + this.$errCode + " errMsg=" + this.$errMsg;
        }
    }

    public ybg() {
        super(2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
        invoke(num.intValue(), str);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, String str) {
        kg8.P("PhotoMenuOlivePlayActionRule", null, new a(i, str), 2);
    }
}
