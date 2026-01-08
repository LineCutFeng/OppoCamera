package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveViewModel.kt */
/* loaded from: classes8.dex */
public final class hhg extends Lambda implements Function0<Unit> {
    public static final hhg INSTANCE = new hhg();

    /* compiled from: PhotoOliveViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<checkCanHandleLongPressed> onDownloadOriginalSuccessAction do nothing. ";
        }
    }

    public hhg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.i("PhotoOliveViewModel", a.INSTANCE, 2);
    }
}
