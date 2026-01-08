package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import com.oplus.aiunit.vision.h6n;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: VideoTypeUtilsKt.kt */
/* loaded from: classes8.dex */
public final class kkn {

    /* compiled from: VideoTypeUtilsKt.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.model.data.base.utils.VideoTypeUtilsKtKt", f = "VideoTypeUtilsKt.kt", i = {0}, l = {58}, m = "getCodecType", n = {"codecType"}, s = {"L$0"})
    /* loaded from: classes8.dex */
    public static final class a extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return kkn.a(null, this);
        }
    }

    /* compiled from: VideoTypeUtilsKt.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.model.data.base.utils.VideoTypeUtilsKtKt$getCodecType$2", f = "VideoTypeUtilsKt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nVideoTypeUtilsKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoTypeUtilsKt.kt\ncom/oplus/gallery/business_lib/model/data/base/utils/VideoTypeUtilsKtKt$getCodecType$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1#2:80\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
        final /* synthetic */ Ref.ObjectRef<String> $codecType;
        final /* synthetic */ qlc $mediaItem;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.ObjectRef<String> objectRef, qlc qlc, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$codecType = objectRef;
            this.$mediaItem = qlc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$codecType, this.$mediaItem, continuation);
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.String] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                kg8.K("VideoVyteUtils", "getCodecType, parseCodecTypeFromRetriever!", null);
                Ref.ObjectRef<String> objectRef = this.$codecType;
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                objectRef.element = jkn.j(context, this.$mediaItem.e());
                String str = this.$codecType.element;
                if (str == null) {
                    kg8.K("VideoVyteUtils", "getCodecType, parseCodecTypeFromRetriever return null", null);
                    this.$codecType.element = "";
                } else {
                    this.$mediaItem.F = str;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("codec_type", this.$codecType.element);
                h6n.a aVar = new h6n.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.g = "_id = ? ";
                aVar.h = new String[]{String.valueOf(this.$mediaItem.z())};
                aVar.f = new lkn(contentValues);
                return new h6n(aVar).a();
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* access modifiers changed from: private */
        public static final ContentValues invokeSuspend$lambda$1(ContentValues contentValues, Void r1) {
            return contentValues;
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.String] */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0035  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(com.oplus.aiunit.vision.qlc r8, kotlin.coroutines.Continuation<? super java.lang.String> r9) {
        /*
            boolean r0 = r9 instanceof com.oplus.aiunit.vision.kkn.a
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.oplus.aiunit.vision.kkn$a r0 = (com.oplus.aiunit.vision.kkn.a) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.aiunit.vision.kkn$a r0 = new com.oplus.aiunit.vision.kkn$a
            r0.<init>(r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r8 = r0.L$0
            kotlin.jvm.internal.Ref$ObjectRef r8 = (kotlin.jvm.internal.Ref.ObjectRef) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L_0x0083
        L_0x002d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0035:
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = 0
            if (r8 != 0) goto L_0x0043
            java.lang.String r8 = "VideoVyteUtils"
            java.lang.String r0 = "getCodecType, return false because localVideo is null"
            com.oplus.aiunit.vision.kg8.K(r8, r0, r9)
            return r9
        L_0x0043:
            r4 = 2097152(0x200000, double:1.036131E-317)
            long r6 = r8.O(r4)
            int r2 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r2 != 0) goto L_0x0052
            java.lang.String r8 = "video/dolby-vision"
            return r8
        L_0x0052:
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            java.lang.String r4 = r8.F
            r2.element = r4
            int r4 = r8.P()
            if (r4 == 0) goto L_0x0084
            T r4 = r2.element
            if (r4 != 0) goto L_0x0084
            int r4 = r8.G()
            r5 = 3
            if (r4 != r5) goto L_0x0084
            kotlinx.coroutines.Dispatchers r4 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.CoroutineDispatcher r4 = com.oplus.aiunit.vision.tfj.b(r4)
            com.oplus.aiunit.vision.kkn$b r5 = new com.oplus.aiunit.vision.kkn$b
            r5.<init>(r2, r8, r9)
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r4, r5, r0)
            if (r8 != r1) goto L_0x0082
            return r1
        L_0x0082:
            r8 = r2
        L_0x0083:
            r2 = r8
        L_0x0084:
            T r8 = r2.element
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.kkn.a(com.oplus.aiunit.vision.qlc, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
