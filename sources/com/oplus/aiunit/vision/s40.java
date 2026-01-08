package com.oplus.aiunit.vision;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiIDPhotoBeautyManager.kt */
@SourceDebugExtension({"SMAP\nAiIDPhotoBeautyManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiIDPhotoBeautyManager.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/common/AiIDPhotoBeautyManager$startFaceDetect$2$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,218:1\n1#2:219\n*E\n"})
/* loaded from: classes10.dex */
public final class s40 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ Continuation<Boolean> $continuation;
    final /* synthetic */ Ref.BooleanRef $isResumed;
    final /* synthetic */ p40 this$0;

    /* compiled from: AiIDPhotoBeautyManager.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "startFaceDetect: continuation is resumed, illegal callback.";
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.coroutines.Continuation<? super java.lang.Boolean> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s40(Ref.BooleanRef booleanRef, p40 p40, Continuation<? super Boolean> continuation) {
        super(1);
        this.$isResumed = booleanRef;
        this.this$0 = p40;
        this.$continuation = continuation;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        if (!this.$isResumed.element) {
            Continuation<Boolean> continuation = this.$continuation;
            try {
                Result.Companion companion = Result.Companion;
                continuation.resumeWith(Result.m99constructorimpl(Boolean.valueOf(z)));
                Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            this.this$0.j = z;
            this.$isResumed.element = true;
            return;
        }
        kg8.H("AiIDPhotoBeautyManager", 3, a.INSTANCE);
    }
}
