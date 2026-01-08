package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveCoverProXDRModelDownloader.kt */
/* loaded from: classes10.dex */
public final class rxd extends Lambda implements Function1<Boolean, Unit> {
    public static final rxd INSTANCE = new rxd();

    /* compiled from: OliveCoverProXDRModelDownloader.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[update] refreshVersionInfo fail, return.";
        }
    }

    /* compiled from: OliveCoverProXDRModelDownloader.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[update] isUpgradable = false, return.";
        }
    }

    public rxd() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        if (!z) {
            kg8.c("OliveCoverProXDRModelDownloader", 3, a.INSTANCE);
            return;
        }
        Integer num = jxd.f6083a;
        if (!jxd.a()) {
            kg8.c("OliveCoverProXDRModelDownloader", 3, b.INSTANCE);
        } else {
            jxd.c(false);
        }
    }
}
