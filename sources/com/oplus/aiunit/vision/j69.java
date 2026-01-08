package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifSynthesisViewModel.kt */
/* loaded from: classes10.dex */
public final class j69 extends Lambda implements Function1<Throwable, Unit> {
    public static final j69 INSTANCE = new j69();

    /* compiled from: GifSynthesisViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updatePreviewResDataFromPath] requestDecodeAllSelectionPhoto error !!";
        }
    }

    public j69() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke(th);
        return Unit.INSTANCE;
    }

    public final void invoke(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "it");
        kg8.u("GifSynthesisViewModel", null, a.INSTANCE, 2);
    }
}
