package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.abilities.editing.sink.e;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.output.SaveType;
import com.oplus.gallery.photoeditor.editingvvm.output.task.SaveTaskException;
import kotlin.ExceptionsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OutputVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.output.OutputVM$executeSaveTaskAsync$3", f = "OutputVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class tme extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ laj $saveData;
    final /* synthetic */ SaveType $saveType;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ gme this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tme(laj laj, SaveType saveType, gme gme, Continuation<? super tme> continuation) {
        super(2, continuation);
        this.$saveData = laj;
        this.$saveType = saveType;
        this.this$0 = gme;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        tme tme = new tme(this.$saveData, this.$saveType, this.this$0, continuation);
        tme.L$0 = obj;
        return tme;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        lcj lcj;
        Unit unit;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            SaveType saveType = this.$saveType;
            laj laj = this.$saveData;
            gme gme = this.this$0;
            try {
                Result.Companion companion = Result.Companion;
                Intrinsics.checkNotNullParameter(saveType, "saveType");
                Intrinsics.checkNotNullParameter(laj, "saveData");
                ((tka) qi8.b("SaveFileTaskFactory.createTask", new mbj(saveType, laj))).run();
                k8i<lcj> k8i = gme.f;
                if (k8i != null) {
                    k8i.a(gme.t(laj, 0));
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                obj2 = Result.m99constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            gme gme2 = this.this$0;
            Throwable r7 = Result.m102exceptionOrNullimpl(obj2);
            if (r7 != null) {
                EditingVM editingVM = gme2.f9810a;
                e eVar = editingVM.n;
                if (eVar != null) {
                    editingVM.b.b(IAvSink.AvSinkType.PREVIEW, eVar, false);
                }
                if (r7 instanceof SaveTaskException) {
                    lcj = new lcj(((SaveTaskException) r7).getCode(), r7.getMessage(), null, 4);
                } else {
                    lcj = new lcj(3, ExceptionsKt.stackTraceToString(r7), null, 4);
                }
                k8i<lcj> k8i2 = gme2.f;
                if (k8i2 != null) {
                    k8i2.a(lcj);
                }
            }
            this.$saveData.f6685a.clear();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((tme) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
