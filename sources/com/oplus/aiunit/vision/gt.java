package com.oplus.aiunit.vision;

import android.app.Activity;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ActivityInstanceManager.kt */
@DebugMetadata(c = "com.oplus.gallery.foundation.uikit.lifecycle.ActivityInstanceManager$checkAndFinishExistingInstances$2", f = "ActivityInstanceManager.kt", i = {0}, l = {59}, m = "invokeSuspend", n = {"destination$iv$iv"}, s = {"L$1"})
@SourceDebugExtension({"SMAP\nActivityInstanceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityInstanceManager.kt\ncom/oplus/gallery/foundation/uikit/lifecycle/ActivityInstanceManager$checkAndFinishExistingInstances$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,143:1\n1#2:144\n1549#3:145\n1620#3,3:146\n1726#3,3:149\n*S KotlinDebug\n*F\n+ 1 ActivityInstanceManager.kt\ncom/oplus/gallery/foundation/uikit/lifecycle/ActivityInstanceManager$checkAndFinishExistingInstances$2\n*L\n59#1:145\n59#1:146,3\n62#1:149,3\n*E\n"})
/* loaded from: classes9.dex */
public final class gt extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ mt<Activity> this$0;

    /* compiled from: ActivityInstanceManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ List<Activity> $existingActivities;
        final /* synthetic */ mt<Activity> this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends android.app.Activity> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<? extends Activity> list, mt<Activity> mtVar) {
            super(0);
            this.$existingActivities = list;
            this.this$0 = mtVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkAndFinishExistingInstances] Found " + this.$existingActivities.size() + ' ' + this.this$0.f7318a.getSimpleName() + " instances, finishing them";
        }
    }

    /* compiled from: ActivityInstanceManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ mt<Activity> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(mt<Activity> mtVar) {
            super(0);
            this.this$0 = mtVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkAndFinishExistingInstances] All " + this.this$0.f7318a.getSimpleName() + " instances finished successfully";
        }
    }

    /* compiled from: ActivityInstanceManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ mt<Activity> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(mt<Activity> mtVar) {
            super(0);
            this.this$0 = mtVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkAndFinishExistingInstances] Some " + this.this$0.f7318a.getSimpleName() + " instances failed to finish within timeout";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gt(mt<Activity> mtVar, Continuation<? super gt> continuation) {
        super(2, continuation);
        this.this$0 = mtVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new gt(this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x008c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 3
            r3 = 1
            if (r1 == 0) goto L_0x0028
            if (r1 != r3) goto L_0x0020
            java.lang.Object r1 = r7.L$3
            java.util.Collection r1 = (java.util.Collection) r1
            java.lang.Object r4 = r7.L$2
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r5 = r7.L$1
            java.util.Collection r5 = (java.util.Collection) r5
            java.lang.Object r6 = r7.L$0
            com.oplus.aiunit.vision.mt r6 = (com.oplus.aiunit.vision.mt) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L_0x007d
        L_0x0020:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0028:
            kotlin.ResultKt.throwOnFailure(r8)
            com.oplus.aiunit.vision.mt<android.app.Activity> r8 = r7.this$0
            java.util.ArrayList r8 = r8.b()
            boolean r1 = r8.isEmpty()
            r1 = r1 ^ r3
            if (r1 == 0) goto L_0x0039
            goto L_0x003a
        L_0x0039:
            r8 = 0
        L_0x003a:
            if (r8 != 0) goto L_0x0041
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r7
        L_0x0041:
            com.oplus.aiunit.vision.mt<android.app.Activity> r1 = r7.this$0
            java.lang.String r4 = r1.c
            com.oplus.aiunit.vision.gt$a r5 = new com.oplus.aiunit.vision.gt$a
            r5.<init>(r8, r1)
            com.oplus.aiunit.vision.kg8.x(r4, r2, r5)
            com.oplus.aiunit.vision.mt<android.app.Activity> r1 = r7.this$0
            java.util.ArrayList r4 = new java.util.ArrayList
            int r5 = kotlin.collections.CollectionsKt.h(r8)
            r4.<init>(r5)
            java.util.Iterator r8 = r8.iterator()
            r6 = r1
            r1 = r4
            r4 = r8
        L_0x005f:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto L_0x008c
            java.lang.Object r8 = r4.next()
            android.app.Activity r8 = (android.app.Activity) r8
            r7.L$0 = r6
            r7.L$1 = r1
            r7.L$2 = r4
            r7.L$3 = r1
            r7.label = r3
            java.lang.Object r8 = com.oplus.aiunit.vision.mt.a(r8, r6, r7)
            if (r8 != r0) goto L_0x007c
            return r0
        L_0x007c:
            r5 = r1
        L_0x007d:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
            r1.add(r8)
            r1 = r5
            goto L_0x005f
        L_0x008c:
            java.util.List r1 = (java.util.List) r1
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r8 = r1 instanceof java.util.Collection
            if (r8 == 0) goto L_0x009e
            r8 = r1
            java.util.Collection r8 = (java.util.Collection) r8
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L_0x009e
            goto L_0x00b5
        L_0x009e:
            java.util.Iterator r8 = r1.iterator()
        L_0x00a2:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L_0x00b5
            java.lang.Object r0 = r8.next()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x00a2
            r3 = 0
        L_0x00b5:
            if (r3 == 0) goto L_0x00c4
            com.oplus.aiunit.vision.mt<android.app.Activity> r7 = r7.this$0
            java.lang.String r8 = r7.c
            com.oplus.aiunit.vision.gt$b r0 = new com.oplus.aiunit.vision.gt$b
            r0.<init>(r7)
            com.oplus.aiunit.vision.kg8.x(r8, r2, r0)
            goto L_0x00d0
        L_0x00c4:
            com.oplus.aiunit.vision.mt<android.app.Activity> r7 = r7.this$0
            java.lang.String r8 = r7.c
            com.oplus.aiunit.vision.gt$c r0 = new com.oplus.aiunit.vision.gt$c
            r0.<init>(r7)
            com.oplus.aiunit.vision.kg8.H(r8, r2, r0)
        L_0x00d0:
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gt.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((gt) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
