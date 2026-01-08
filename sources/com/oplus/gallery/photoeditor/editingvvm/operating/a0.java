package com.oplus.gallery.photoeditor.editingvvm.operating;

import android.os.Bundle;
import com.oplus.aiunit.vision.kj1;
import com.oplus.tbl.exoplayer2.extractor.ts.PsExtractor;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: RecoverPreviewManager.kt */
/* loaded from: classes10.dex */
public final class a0 extends Lambda implements Function1<Bundle, Unit> {
    final /* synthetic */ RecoverPreviewManager this$0;

    /* compiled from: RecoverPreviewManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager$recoverPreviewInterceptorManager$1$1", f = "RecoverPreviewManager.kt", i = {0}, l = {PsExtractor.PRIVATE_STREAM_1}, m = "invokeSuspend", n = {"result"}, s = {"I$0"})
    @SourceDebugExtension({"SMAP\nRecoverPreviewManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecoverPreviewManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/RecoverPreviewManager$recoverPreviewInterceptorManager$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,998:1\n1#2:999\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bundle $bundle;
        int I$0;
        int label;
        final /* synthetic */ RecoverPreviewManager this$0;

        /* compiled from: RecoverPreviewManager.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.operating.a0$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0950a extends Lambda implements Function0<String> {
            final /* synthetic */ int $result;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0950a(int i) {
                super(0);
                this.$result = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return kj1.a(new StringBuilder("[recoverPreviewInterceptorManager]:result:"), this.$result, ' ');
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bundle bundle, RecoverPreviewManager recoverPreviewManager, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$bundle = bundle;
            this.this$0 = recoverPreviewManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$bundle, this.this$0, continuation);
        }

        /* JADX WARNING: Removed duplicated region for block: B:25:0x0064  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 1
                if (r1 == 0) goto L_0x0019
                if (r1 != r2) goto L_0x0011
                int r0 = r6.I$0
                kotlin.ResultKt.throwOnFailure(r7)
                goto L_0x005f
            L_0x0011:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L_0x0019:
                kotlin.ResultKt.throwOnFailure(r7)
                android.os.Bundle r7 = r6.$bundle
                com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager$ProcessType r1 = com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager.ProcessType.ProcessParametric
                int r1 = r1.getType()
                java.lang.String r3 = "result"
                int r7 = r7.getInt(r3, r1)
                kotlin.enums.EnumEntries r1 = com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager.ProcessType.getEntries()
                java.util.Iterator r1 = r1.iterator()
            L_0x0032:
                boolean r3 = r1.hasNext()
                r4 = 0
                if (r3 == 0) goto L_0x004c
                java.lang.Object r3 = r1.next()
                r5 = r3
                com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager$ProcessType r5 = (com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager.ProcessType) r5
                int r5 = r5.getType()
                if (r5 != r7) goto L_0x0048
                r5 = r2
                goto L_0x0049
            L_0x0048:
                r5 = 0
            L_0x0049:
                if (r5 == 0) goto L_0x0032
                goto L_0x004d
            L_0x004c:
                r3 = r4
            L_0x004d:
                com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager$ProcessType r3 = (com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager.ProcessType) r3
                if (r3 == 0) goto L_0x0062
                com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager r1 = r6.this$0
                r6.I$0 = r7
                r6.label = r2
                java.lang.Object r1 = com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager.a(r1, r3, r6)
                if (r1 != r0) goto L_0x005e
                return r0
            L_0x005e:
                r0 = r7
            L_0x005f:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                r7 = r0
            L_0x0062:
                if (r4 != 0) goto L_0x006f
                com.oplus.gallery.photoeditor.editingvvm.operating.a0$a$a r0 = new com.oplus.gallery.photoeditor.editingvvm.operating.a0$a$a
                r0.<init>(r7)
                java.lang.String r7 = "RecoverPreviewManager"
                r1 = 3
                com.oplus.aiunit.vision.kg8.H(r7, r1, r0)
            L_0x006f:
                com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager r6 = r6.this$0
                r6.d()
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.operating.a0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a0(RecoverPreviewManager recoverPreviewManager) {
        super(1);
        this.this$0 = recoverPreviewManager;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
        invoke(bundle);
        return Unit.INSTANCE;
    }

    public final void invoke(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        RecoverPreviewManager recoverPreviewManager = this.this$0;
        recoverPreviewManager.o = BuildersKt__Builders_commonKt.launch$default(recoverPreviewManager, null, null, new a(bundle, recoverPreviewManager, null), 3, null);
    }
}
