package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.eraser.client.ImageInteractiveSegClient;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: InteractiveSegmentClient.kt */
/* loaded from: classes10.dex */
public final class u7b {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10689a;
    public final Lazy b = LazyKt.lazy(new a(this));

    /* compiled from: InteractiveSegmentClient.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<ImageInteractiveSegClient> {
        final /* synthetic */ u7b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(u7b u7b) {
            super(0);
            this.this$0 = u7b;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageInteractiveSegClient invoke() {
            return new ImageInteractiveSegClient(this.this$0.f10689a);
        }
    }

    public u7b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10689a = context;
    }
}
