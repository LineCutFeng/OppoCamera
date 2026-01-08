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

/* compiled from: PageManagementVM.kt */
@SourceDebugExtension({"SMAP\nPageManagementVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageManagementVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/pagecontainer/PageManagementVM$checkSupportabilityExceptComponent$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,508:1\n1#2:509\n*E\n"})
/* loaded from: classes10.dex */
public final class jpe extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ Continuation<Boolean> $continuation;
    final /* synthetic */ Ref.BooleanRef $isResumed;
    final /* synthetic */ npe this$0;

    /* compiled from: PageManagementVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isContinuable;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$isContinuable = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "checkSupportabilityExceptComponent: isContinuable = " + this.$isContinuable;
        }
    }

    /* compiled from: PageManagementVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "checkSupportabilityExceptComponent: continuation is resumed, illegal callback.";
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.coroutines.Continuation<? super java.lang.Boolean> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jpe(Ref.BooleanRef booleanRef, npe npe, Continuation<? super Boolean> continuation) {
        super(1);
        this.$isResumed = booleanRef;
        this.this$0 = npe;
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
        kg8.c("PageManagementVM", 3, new a(z));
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
            this.$isResumed.element = true;
            return;
        }
        kg8.H("PageManagementVM", 3, b.INSTANCE);
    }
}
