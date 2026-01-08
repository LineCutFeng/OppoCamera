package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorGroupPhotoUIController.kt */
/* loaded from: classes10.dex */
public final class ij6 extends Lambda implements Function2<nc9, Boolean, Unit> {
    final /* synthetic */ Function1<Boolean, Unit> $canOperateOptimization;
    final /* synthetic */ bj6 this$0;

    /* compiled from: EditorGroupPhotoUIController.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<autoStartResolutionOptimization> the main photo is optimized, no need to optimize.";
        }
    }

    /* compiled from: EditorGroupPhotoUIController.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $canOperateOptimization;
        final /* synthetic */ boolean $isNotSupportResOpt;
        final /* synthetic */ nc9 $originalOptState;
        final /* synthetic */ bj6 this$0;

        /* compiled from: EditorGroupPhotoUIController.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[autoStartResolutionOptimization] image not support resolution opt! opt skip.";
            }
        }

        /* compiled from: EditorGroupPhotoUIController.kt */
        /* renamed from: com.oplus.aiunit.vision.ij6$b$b  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0255b extends Lambda implements Function0<String> {
            public static final C0255b INSTANCE = new C0255b();

            public C0255b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<autoStartResolutionOptimization> groupPhotoState is null, skip optimize.";
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(bj6 bj6, boolean z, Function1<? super Boolean, Unit> function1, nc9 nc9) {
            super(0);
            this.this$0 = bj6;
            this.$isNotSupportResOpt = z;
            this.$canOperateOptimization = function1;
            this.$originalOptState = nc9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            ni6 K0 = this.this$0.K0();
            if (K0 == null) {
                bj6 bj6 = this.this$0;
                Function1<Boolean, Unit> function1 = this.$canOperateOptimization;
                nc9 nc9 = this.$originalOptState;
                kg8.s("EditorGroupPhotoUIController", 3, null, C0255b.INSTANCE, 4);
                function1.invoke(Boolean.FALSE);
                bj6.W0(nc9);
            } else if (this.$isNotSupportResOpt) {
                kg8.H("EditorGroupPhotoUIController", 3, a.INSTANCE);
                this.$canOperateOptimization.invoke(Boolean.FALSE);
                this.this$0.W0(this.$originalOptState);
            } else {
                K0.a0(this.$canOperateOptimization);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ij6(Function1<? super Boolean, Unit> function1, bj6 bj6) {
        super(2);
        this.$canOperateOptimization = function1;
        this.this$0 = bj6;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(nc9 nc9, Boolean bool) {
        invoke(nc9, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(nc9 nc9, boolean z) {
        Intrinsics.checkNotNullParameter(nc9, "originalOptState");
        if (nc9.c()) {
            kg8.H("EditorGroupPhotoUIController", 3, a.INSTANCE);
            this.$canOperateOptimization.invoke(Boolean.FALSE);
            this.this$0.W0(nc9);
            return;
        }
        fw4.b(y41.f12395a, new b(this.this$0, z, this.$canOperateOptimization, nc9));
    }
}
