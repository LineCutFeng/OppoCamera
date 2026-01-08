package com.oplus.aiunit.vision;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PageManagementVM.kt */
@SourceDebugExtension({"SMAP\nPageManagementVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageManagementVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/pagecontainer/PageManagementVM$detectByAlgo$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,508:1\n1#2:509\n*E\n"})
/* loaded from: classes10.dex */
public final class kpe extends Lambda implements Function1<ng5, Unit> {
    final /* synthetic */ Continuation<ng5> $continuation;
    final /* synthetic */ Ref.BooleanRef $isResumed;
    final /* synthetic */ npe this$0;

    /* compiled from: PageManagementVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ ng5 $detectingResult;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ng5 ng5) {
            super(0);
            this.$detectingResult = ng5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "detectByAlgo: detectingResult = " + this.$detectingResult;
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
            return "detectByAlgo: continuation is resumed, illegal callback.";
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.coroutines.Continuation<? super com.oplus.aiunit.vision.ng5> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kpe(Ref.BooleanRef booleanRef, npe npe, Continuation<? super ng5> continuation) {
        super(1);
        this.$isResumed = booleanRef;
        this.this$0 = npe;
        this.$continuation = continuation;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ng5 ng5) {
        invoke(ng5);
        return Unit.INSTANCE;
    }

    public final void invoke(ng5 ng5) {
        Intrinsics.checkNotNullParameter(ng5, "detectingResult");
        kg8.c("PageManagementVM", 3, new a(ng5));
        if (!this.$isResumed.element) {
            try {
                this.$continuation.resumeWith(Result.m99constructorimpl(ng5));
                Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion = Result.Companion;
                Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            this.$isResumed.element = true;
            return;
        }
        kg8.H("PageManagementVM", 3, b.INSTANCE);
    }
}
