package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeCoreViewManager.kt */
/* loaded from: classes10.dex */
public final class x0 implements b5a {

    /* compiled from: AIBestTakeCoreViewManager.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "engine onDestroyed";
        }
    }

    /* compiled from: AIBestTakeCoreViewManager.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "engine onInit";
        }
    }

    /* compiled from: AIBestTakeCoreViewManager.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "engine onStart";
        }
    }

    @Override // com.oplus.aiunit.vision.b5a
    public final void b() {
        kg8.c("AIBestTakeCoreViewManager", 3, a.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.b5a
    public final void onInit() {
        kg8.c("AIBestTakeCoreViewManager", 3, b.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.b5a
    public final void onStart() {
        kg8.c("AIBestTakeCoreViewManager", 3, c.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.b5a
    public final void a() {
    }

    @Override // com.oplus.aiunit.vision.b5a
    public final void c() {
    }

    @Override // com.oplus.aiunit.vision.b5a
    public final void onRenderQuit() {
    }

    @Override // com.oplus.aiunit.vision.b5a
    public final void onRenderStart() {
    }
}
