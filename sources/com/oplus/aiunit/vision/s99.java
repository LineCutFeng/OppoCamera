package com.oplus.aiunit.vision;

import com.oplus.aiuint.open.bestface.plugin.GroupPhotoFeature;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GroupPhotoAbilityImpl.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.groupphoto.GroupPhotoAbilityImpl$debugExpressionOptLog$1", f = "GroupPhotoAbilityImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nGroupPhotoAbilityImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/groupphoto/GroupPhotoAbilityImpl$debugExpressionOptLog$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1254:1\n1855#2,2:1255\n*S KotlinDebug\n*F\n+ 1 GroupPhotoAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/groupphoto/GroupPhotoAbilityImpl$debugExpressionOptLog$1\n*L\n507#1:1255,2\n*E\n"})
/* loaded from: classes9.dex */
public final class s99 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ykh $frameFaceFeatureList;
    final /* synthetic */ String $reason;
    int label;

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ GroupPhotoFeature $face;
        final /* synthetic */ String $reason;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, GroupPhotoFeature groupPhotoFeature) {
            super(0);
            this.$reason = str;
            this.$face = groupPhotoFeature;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<" + this.$reason + "> faceInfo isBase=" + this.$face.isBase() + ", isEyeOpen=" + this.$face.isEyeOpen() + ", faceRect=" + this.$face.getFaceRect();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s99(ykh ykh, String str, Continuation<? super s99> continuation) {
        super(2, continuation);
        this.$frameFaceFeatureList = ykh;
        this.$reason = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new s99(this.$frameFaceFeatureList, this.$reason, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z = false;
            if (bi8.f2380a) {
                i = ((Number) ci8.K0.getValue()).intValue();
            } else {
                i = 0;
            }
            if (i == 1) {
                z = true;
            }
            if (!z) {
                return Unit.INSTANCE;
            }
            ykh ykh = this.$frameFaceFeatureList;
            String str = this.$reason;
            for (GroupPhotoFeature groupPhotoFeature : ykh.f12589a) {
                kg8.H("GroupPhotoAbilityImpl", 3, new a(str, groupPhotoFeature));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((s99) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
