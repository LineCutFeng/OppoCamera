package com.oplus.aiunit.vision;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PageManagementVM.kt */
@SourceDebugExtension({"SMAP\nPageManagementVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageManagementVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/pagecontainer/PageManagementVM$removeWatermarkBeforeLaunching$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,508:1\n1#2:509\n*E\n"})
/* loaded from: classes10.dex */
public final class qpe extends Lambda implements Function0<Unit> {
    final /* synthetic */ Continuation<Boolean> $continuation;
    final /* synthetic */ Ref.BooleanRef $isResumed;
    final /* synthetic */ npe this$0;

    /* compiled from: PageManagementVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeWatermarkBeforeLaunching: continuation isResumed, illegal callback.";
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.coroutines.Continuation<? super java.lang.Boolean> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qpe(Ref.BooleanRef booleanRef, npe npe, Continuation<? super Boolean> continuation) {
        super(0);
        this.$isResumed = booleanRef;
        this.this$0 = npe;
        this.$continuation = continuation;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (!this.$isResumed.element) {
            Continuation<Boolean> continuation = this.$continuation;
            try {
                Result.Companion companion = Result.Companion;
                continuation.resumeWith(Result.m99constructorimpl(Boolean.TRUE));
                Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            this.$isResumed.element = true;
            return;
        }
        kg8.H("PageManagementVM", 3, a.INSTANCE);
    }
}
