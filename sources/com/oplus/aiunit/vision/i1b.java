package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecoverPreviewInterceptor.kt */
/* loaded from: classes10.dex */
public final class i1b extends tp4 {

    /* renamed from: a  reason: collision with root package name */
    public final RecoverPreviewManager f5318a;
    public final String b = "RecoverPreviewIntercept";

    /* compiled from: RecoverPreviewInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[InitConditionInterceptor]: waiting ";
        }
    }

    public i1b(RecoverPreviewManager recoverPreviewManager) {
        Intrinsics.checkNotNullParameter(recoverPreviewManager, "recoverPreviewManager");
        this.f5318a = recoverPreviewManager;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        int i = bundle.getInt("process data");
        this.f5318a.getClass();
        if ((i & 2) == 2 && (i & 4) == 4 && (i & 8) == 8) {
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
