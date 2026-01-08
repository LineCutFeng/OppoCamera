package com.oplus.aiunit.vision;

import android.content.Intent;
import com.oplus.gallery.collagepage.viewmodel.input.CollageInputArgumentViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollageInputArgumentViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.input.CollageInputArgumentViewModel$collectInputArgument$1", f = "CollageInputArgumentViewModel.kt", i = {1}, l = {82, 87, 88}, m = "invokeSuspend", n = {"userAssetPath"}, s = {"L$0"})
/* loaded from: classes8.dex */
public final class va4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Intent $intent;
    Object L$0;
    int label;
    final /* synthetic */ CollageInputArgumentViewModel this$0;

    /* compiled from: CollageInputArgumentViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.input.CollageInputArgumentViewModel$collectInputArgument$1$1", f = "CollageInputArgumentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Long> $assetDurations;
        final /* synthetic */ Intent $intent;
        final /* synthetic */ List<fue> $userAssetPath;
        int label;
        final /* synthetic */ CollageInputArgumentViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CollageInputArgumentViewModel collageInputArgumentViewModel, Intent intent, List<fue> list, List<Long> list2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = collageInputArgumentViewModel;
            this.$intent = intent;
            this.$userAssetPath = list;
            this.$assetDurations = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$intent, this.$userAssetPath, this.$assetDurations, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CollageInputArgumentViewModel.CollageType collageType;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CollageInputArgumentViewModel collageInputArgumentViewModel = this.this$0;
                Intent intent = this.$intent;
                collageInputArgumentViewModel.getClass();
                String stringExtra = intent.getStringExtra("collage_type");
                if (stringExtra == null) {
                    stringExtra = "collage_type_image";
                }
                kg8.c("CollageInputArgumentViewModel", 3, new za4(stringExtra));
                if (Intrinsics.areEqual(stringExtra, "collage_type_live_photo")) {
                    collageType = CollageInputArgumentViewModel.CollageType.LivePhoto;
                } else {
                    collageType = CollageInputArgumentViewModel.CollageType.Image;
                }
                collageInputArgumentViewModel.b.setValue(collageType);
                CollageInputArgumentViewModel collageInputArgumentViewModel2 = this.this$0;
                collageInputArgumentViewModel2.c.setValue(this.$userAssetPath);
                CollageInputArgumentViewModel collageInputArgumentViewModel3 = this.this$0;
                collageInputArgumentViewModel3.d.setValue(this.$assetDurations);
                CollageInputArgumentViewModel collageInputArgumentViewModel4 = this.this$0;
                Intent intent2 = this.$intent;
                collageInputArgumentViewModel4.getClass();
                boolean booleanExtra = intent2.getBooleanExtra("isWideColorGamut", false);
                kg8.c("CollageInputArgumentViewModel", 3, new ab4(booleanExtra));
                collageInputArgumentViewModel4.e.setValue(Boolean.valueOf(booleanExtra));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: CollageInputArgumentViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.input.CollageInputArgumentViewModel$collectInputArgument$1$userAssetPath$1", f = "CollageInputArgumentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nCollageInputArgumentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageInputArgumentViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/input/CollageInputArgumentViewModel$collectInputArgument$1$userAssetPath$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,179:1\n1549#2:180\n1620#2,3:181\n*S KotlinDebug\n*F\n+ 1 CollageInputArgumentViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/input/CollageInputArgumentViewModel$collectInputArgument$1$userAssetPath$1\n*L\n84#1:180\n84#1:181,3\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends fue>>, Object> {
        final /* synthetic */ Intent $intent;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Intent intent, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$intent = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$intent, continuation);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends fue>> continuation) {
            return invoke(coroutineScope, (Continuation<? super List<fue>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayList<String> stringArrayListExtra = this.$intent.getStringArrayListExtra("IMAGE_PATH_LIST");
                if (stringArrayListExtra == null) {
                    return CollectionsKt.emptyList();
                }
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(stringArrayListExtra, 10));
                for (String str : stringArrayListExtra) {
                    arrayList.add(fue.b(str));
                }
                return arrayList;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<fue>> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public va4(CollageInputArgumentViewModel collageInputArgumentViewModel, Intent intent, Continuation<? super va4> continuation) {
        super(2, continuation);
        this.this$0 = collageInputArgumentViewModel;
        this.$intent = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new va4(this.this$0, this.$intent, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0080 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L_0x002b
            if (r1 == r4) goto L_0x0027
            if (r1 == r3) goto L_0x001e
            if (r1 != r2) goto L_0x0016
            kotlin.ResultKt.throwOnFailure(r13)
            goto L_0x0081
        L_0x0016:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L_0x001e:
            java.lang.Object r1 = r12.L$0
            java.util.List r1 = (java.util.List) r1
            kotlin.ResultKt.throwOnFailure(r13)
        L_0x0025:
            r9 = r1
            goto L_0x0062
        L_0x0027:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L_0x0044
        L_0x002b:
            kotlin.ResultKt.throwOnFailure(r13)
            kotlinx.coroutines.Dispatchers r13 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.MainCoroutineDispatcher r13 = com.oplus.aiunit.vision.tfj.i(r13)
            com.oplus.aiunit.vision.va4$b r1 = new com.oplus.aiunit.vision.va4$b
            android.content.Intent r6 = r12.$intent
            r1.<init>(r6, r5)
            r12.label = r4
            java.lang.Object r13 = kotlinx.coroutines.BuildersKt.withContext(r13, r1, r12)
            if (r13 != r0) goto L_0x0044
            return r0
        L_0x0044:
            r1 = r13
            java.util.List r1 = (java.util.List) r1
            com.oplus.gallery.collagepage.viewmodel.input.CollageInputArgumentViewModel r13 = r12.this$0
            r12.L$0 = r1
            r12.label = r3
            r13.getClass()
            kotlinx.coroutines.Dispatchers r13 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.CoroutineDispatcher r13 = com.oplus.aiunit.vision.tfj.b(r13)
            com.oplus.aiunit.vision.wa4 r3 = new com.oplus.aiunit.vision.wa4
            r3.<init>(r1, r5)
            java.lang.Object r13 = kotlinx.coroutines.BuildersKt.withContext(r13, r3, r12)
            if (r13 != r0) goto L_0x0025
            return r0
        L_0x0062:
            r10 = r13
            java.util.List r10 = (java.util.List) r10
            kotlinx.coroutines.Dispatchers r13 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.MainCoroutineDispatcher r13 = com.oplus.aiunit.vision.tfj.i(r13)
            com.oplus.aiunit.vision.va4$a r1 = new com.oplus.aiunit.vision.va4$a
            com.oplus.gallery.collagepage.viewmodel.input.CollageInputArgumentViewModel r7 = r12.this$0
            android.content.Intent r8 = r12.$intent
            r11 = 0
            r6 = r1
            r6.<init>(r7, r8, r9, r10, r11)
            r12.L$0 = r5
            r12.label = r2
            java.lang.Object r12 = kotlinx.coroutines.BuildersKt.withContext(r13, r1, r12)
            if (r12 != r0) goto L_0x0081
            return r0
        L_0x0081:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.va4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((va4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
