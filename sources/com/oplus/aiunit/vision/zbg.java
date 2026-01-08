package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuOlivePlayActionRule.kt */
/* loaded from: classes8.dex */
public final class zbg extends Lambda implements Function0<Unit> {
    public static final zbg INSTANCE = new zbg();

    /* compiled from: PhotoMenuOlivePlayActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<execute> onDownloadOriginalSuccessAction do nothing.";
        }
    }

    public zbg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.i("PhotoMenuOlivePlayActionRule", a.INSTANCE, 2);
    }
}
