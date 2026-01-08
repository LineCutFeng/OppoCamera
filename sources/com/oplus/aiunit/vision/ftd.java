package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.client.OcrServiceApi;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OcrClient.kt */
/* loaded from: classes8.dex */
public final class ftd {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4275a;
    public final Lazy b = LazyKt.lazy(new a(this));

    /* compiled from: OcrClient.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<OcrServiceApi> {
        final /* synthetic */ ftd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ftd ftd) {
            super(0);
            this.this$0 = ftd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final OcrServiceApi invoke() {
            return new OcrServiceApi(this.this$0.f4275a);
        }
    }

    public ftd(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f4275a = context;
    }
}
