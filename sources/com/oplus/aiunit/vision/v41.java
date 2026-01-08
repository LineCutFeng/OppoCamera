package com.oplus.aiunit.vision;

import android.content.Context;
import com.coloros.gallery3d.app.manager.AppModule;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: AppModule.kt */
/* loaded from: classes5.dex */
public final class v41 extends Lambda implements Function0<Unit> {
    final /* synthetic */ AppModule this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v41(AppModule appModule) {
        super(0);
        this.this$0 = appModule;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Map<String, cea> map = fd8.f4086a;
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new ed8(null), 3, null);
        md8 md8 = new md8();
        Context applicationContext = this.this$0.f15340a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        md8.a(md8, applicationContext, "group_public");
        im5.c(this.this$0.f15340a);
    }
}
