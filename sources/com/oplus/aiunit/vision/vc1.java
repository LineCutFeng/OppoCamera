package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AudioResample.kt */
/* loaded from: classes8.dex */
public final class vc1 extends Lambda implements Function1<mg2, Unit> {
    final /* synthetic */ uc1 this$0;

    /* compiled from: AudioResample.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Integer, ByteBuffer> {
        final /* synthetic */ uc1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(uc1 uc1) {
            super(1);
            this.this$0 = uc1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ByteBuffer invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final ByteBuffer invoke(int i) {
            return (ByteBuffer) this.this$0.c.f10746a.invoke(Integer.valueOf(i));
        }
    }

    /* compiled from: AudioResample.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<ByteBuffer, Unit> {
        final /* synthetic */ uc1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(uc1 uc1) {
            super(1);
            this.this$0 = uc1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ByteBuffer byteBuffer) {
            invoke(byteBuffer);
            return Unit.INSTANCE;
        }

        public final void invoke(ByteBuffer byteBuffer) {
            Intrinsics.checkNotNullParameter(byteBuffer, "it");
            this.this$0.c.getClass();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vc1(uc1 uc1) {
        super(1);
        this.this$0 = uc1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(mg2 mg2) {
        invoke(mg2);
        return Unit.INSTANCE;
    }

    public final void invoke(mg2 mg2) {
        Intrinsics.checkNotNullParameter(mg2, "$this$config");
        mg2.b(new a(this.this$0));
        mg2.a(new b(this.this$0));
    }
}
