package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BasicToneProcessor.kt */
/* loaded from: classes.dex */
public final class gz1 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4859a;
    public boolean b;
    public final Lazy c = LazyKt.lazy(new a(this));
    public final Lazy d = LazyKt.lazy(new b(this));

    /* compiled from: BasicToneProcessor.kt */
    /* loaded from: classes.dex */
    public static final class a extends Lambda implements Function0<ez1> {
        final /* synthetic */ gz1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gz1 gz1) {
            super(0);
            this.this$0 = gz1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ez1 invoke() {
            return new ez1(this.this$0.f4859a);
        }
    }

    /* compiled from: BasicToneProcessor.kt */
    /* loaded from: classes.dex */
    public static final class b extends Lambda implements Function0<jz1> {
        final /* synthetic */ gz1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(gz1 gz1) {
            super(0);
            this.this$0 = gz1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final jz1 invoke() {
            return new jz1(this.this$0.f4859a);
        }
    }

    public gz1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f4859a = context;
    }
}
