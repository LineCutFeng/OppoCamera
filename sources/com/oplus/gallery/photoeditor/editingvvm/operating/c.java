package com.oplus.gallery.photoeditor.editingvvm.operating;

import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.tp4;
import com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: RecoverPreviewInterceptor.kt */
/* loaded from: classes10.dex */
public final class c extends tp4 {

    /* renamed from: a  reason: collision with root package name */
    public final RecoverPreviewManager f14930a;
    public final String b = "RecoverPreviewIntercept";
    public boolean c;

    /* compiled from: RecoverPreviewInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[CheckTaskParametricRecoverInterceptor]: waiting ";
        }
    }

    public c(RecoverPreviewManager recoverPreviewManager) {
        Intrinsics.checkNotNullParameter(recoverPreviewManager, "recoverPreviewManager");
        this.f14930a = recoverPreviewManager;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        int i = bundle.getInt("result");
        boolean z = this.c;
        RecoverPreviewManager recoverPreviewManager = this.f14930a;
        if (!z && i == RecoverPreviewManager.ProcessType.ProcessIpu.getType()) {
            recoverPreviewManager.getClass();
            Job unused = BuildersKt__Builders_commonKt.launch$default(recoverPreviewManager, null, null, new v(recoverPreviewManager, null), 3, null);
            this.c = true;
        }
        int i2 = bundle.getInt("process data");
        recoverPreviewManager.getClass();
        if ((i2 & 2) == 2 && (i2 & 4) == 4 && (i2 & 8) == 8 && (i2 & 32) == 32 && (i2 & 16) == 16) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final void c(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        kg8.c(this.b, 3, a.INSTANCE);
    }
}
