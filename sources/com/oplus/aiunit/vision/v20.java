package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.l10;
import com.oplus.aiunit.vision.na1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiFilterManager.kt */
/* loaded from: classes10.dex */
public final class v20 extends Lambda implements Function1<Bitmap, Unit> {
    final /* synthetic */ g2a $callback;
    final /* synthetic */ l10 this$0;

    /* compiled from: AiFilterManager.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[addAiFilterStyle] failed! loadBitmapFromUri return null!";
        }
    }

    /* compiled from: AiFilterManager.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveAiFilterStyle], future is null!";
        }
    }

    /* compiled from: AiFilterManager.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveAiFilterStyle] failed! SaveStyleTask result null!";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v20(g2a g2a, l10 l10) {
        super(1);
        this.$callback = g2a;
        this.this$0 = l10;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(g2a g2a, l10 l10, e10 e10) {
        Intrinsics.checkNotNullParameter(g2a, "$callback");
        Intrinsics.checkNotNullParameter(l10, "this$0");
        if (e10 == null) {
            kg8.s("AiFilterManager", 3, null, c.INSTANCE, 4);
            g2a.b(4);
            return;
        }
        g2a.a(e10, l10.e.size());
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
        invoke(bitmap);
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap) {
        if (bitmap == null) {
            kg8.s("AiFilterManager", 3, null, a.INSTANCE, 4);
            this.$callback.b(3);
            return;
        }
        l10 l10 = this.this$0;
        if (l10.b.c(new l10.e(l10.d, bitmap, l10.f, l10.g, l10.h, l10.e), new na1.c(this.this$0) { // from class: com.oplus.aiunit.vision.u20
            public final /* synthetic */ l10 b;

            {
                this.b = r2;
            }

            @Override // com.oplus.aiunit.vision.na1.c
            public final void a(Object obj) {
                v20.invoke$lambda$0(g2a.this, this.b, (e10) obj);
            }
        }) == null) {
            kg8.s("AiFilterManager", 3, null, b.INSTANCE, 4);
            this.$callback.b(4);
        }
    }
}
