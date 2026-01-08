package com.oplus.aiunit.vision;

import androidx.graphics.surface.SurfaceControlCompat;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HdrModeManager.kt */
@SourceDebugExtension({"SMAP\nHdrModeManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrModeManager.kt\ncom/oplus/gallery/photoeditor/renderer/brighten/HdrModeManager$render$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,344:1\n1#2:345\n*E\n"})
/* loaded from: classes10.dex */
public final class hs9 extends Lambda implements Function0<Unit> {
    final /* synthetic */ eri $renderArgs;
    final /* synthetic */ SurfaceControlCompat $surfaceControl;
    final /* synthetic */ SurfaceControlCompat.Transaction $transaction;
    final /* synthetic */ es9 this$0;

    /* compiled from: HdrModeManager.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ jna $hdrMode;
        final /* synthetic */ es9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(es9 es9, jna jna) {
            super(0);
            this.this$0 = es9;
            this.$hdrMode = jna;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "render: lastMode: " + this.this$0.e + ", current: " + this.$hdrMode;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hs9(es9 es9, eri eri, SurfaceControlCompat surfaceControlCompat, SurfaceControlCompat.Transaction transaction) {
        super(0);
        this.this$0 = es9;
        this.$renderArgs = eri;
        this.$surfaceControl = surfaceControlCompat;
        this.$transaction = transaction;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        jna jna;
        jna[] jnaArr = this.this$0.d;
        eri eri = this.$renderArgs;
        int length = jnaArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                jna = null;
                break;
            }
            jna = jnaArr[i];
            if (jna.a(eri)) {
                break;
            }
            i++;
        }
        if (!Intrinsics.areEqual(this.this$0.e, jna)) {
            kg8.c("HdrModeManager", 3, new a(this.this$0, jna));
            jna jna2 = this.this$0.e;
            if (jna2 != null) {
                jna2.c(this.$renderArgs, this.$transaction, this.$surfaceControl);
            }
            jna jna3 = this.this$0.e;
            if (jna3 != null) {
                jna3.f();
            }
            if (jna != null) {
                jna.b();
            }
            this.this$0.e = jna;
        }
        es9 es9 = this.this$0;
        if (es9.h) {
            jna jna4 = es9.e;
            if (jna4 != null) {
                jna4.c(this.$renderArgs, this.$transaction, this.$surfaceControl);
                return;
            }
            return;
        }
        jna jna5 = es9.e;
        if (jna5 != null) {
            jna5.e(this.$renderArgs, this.$transaction, this.$surfaceControl);
        }
    }
}
