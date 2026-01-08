package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.eraser.client.InpaintClient;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EliminateCompleteClient.kt */
/* loaded from: classes10.dex */
public final class q07 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8768a;
    public final InpaintClient b;

    public q07(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f8768a = context;
        this.b = new InpaintClient(context);
    }
}
