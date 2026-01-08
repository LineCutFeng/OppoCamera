package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIUnitModelDownloadInterceptor.kt */
/* loaded from: classes8.dex */
public final class th extends Lambda implements Function0<Unit> {
    final /* synthetic */ uh this$0;

    /* compiled from: AIUnitModelDownloadInterceptor.kt */
    @SourceDebugExtension({"SMAP\nAIUnitModelDownloadInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIUnitModelDownloadInterceptor.kt\ncom/oplus/gallery/basebiz/uiflowinterceptor/aiunit/AIUnitModelDownloadInterceptor$listener$1$notifySuccess$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,484:1\n1#2:485\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ uh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(uh uhVar) {
            super(0);
            this.this$0 = uhVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Bundle param;
            hca.a<Bundle, Unit> aVar;
            Bundle param2;
            hca.a<Bundle, Unit> aVar2 = this.this$0.h;
            if (!(aVar2 == null || (param2 = aVar2.getParam()) == null)) {
                param2.putBoolean("model_download_success", true);
            }
            hca.a<Bundle, Unit> aVar3 = this.this$0.h;
            if (aVar3 != null && (param = aVar3.getParam()) != null && (aVar = this.this$0.h) != null) {
                aVar.proceed(param);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public th(uh uhVar) {
        super(0);
        this.this$0 = uhVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        uh uhVar = this.this$0;
        uhVar.b.f(uhVar.f10805a);
        fw4.b(y41.f12395a, new a(this.this$0));
    }
}
