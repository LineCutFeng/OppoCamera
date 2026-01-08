package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.eraser.client.ImageDefectClient;
import com.oplus.aiunit.eraser.data.DefectData;
import com.oplus.aiunit.eraser.data.DefectResult;
import com.oplus.aiunit.vision.ng5;
import com.oplus.gallery.photoeditor.editingvvm.detect.DetectAlgo;
import com.oplus.gallery.photoeditor.editingvvm.detect.HasPersonState;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: DetectingVM.kt */
/* loaded from: classes10.dex */
public final class ug5 extends Lambda implements Function1<Bitmap, Unit> {
    final /* synthetic */ lg5 $arg;
    final /* synthetic */ vg5 this$0;

    /* compiled from: DetectingVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.detect.DetectingVM$detectPerson$1$1", f = "DetectingVM.kt", i = {}, l = {558}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ lg5 $arg;
        final /* synthetic */ Bitmap $bitmap;
        int label;
        final /* synthetic */ vg5 this$0;

        /* compiled from: DetectingVM.kt */
        /* renamed from: com.oplus.aiunit.vision.ug5$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0487a extends Lambda implements Function2<Boolean, Boolean, Unit> {
            final /* synthetic */ lg5 $arg;
            final /* synthetic */ Bitmap $bitmap;
            final /* synthetic */ vg5 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0487a(Bitmap bitmap, vg5 vg5, lg5 lg5) {
                super(2);
                this.$bitmap = bitmap;
                this.this$0 = vg5;
                this.$arg = lg5;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
                invoke(bool.booleanValue(), bool2.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z, boolean z2) {
                this.$bitmap.recycle();
                if (z2) {
                    lg5 lg5 = (lg5) this.this$0.g.get(Integer.valueOf(this.$arg.f6753a));
                    if (lg5 != null) {
                        lg5.a(this.this$0.g, new ng5.b(HasPersonState.UNKNOW));
                        return;
                    }
                    return;
                }
                ng5.b bVar = new ng5.b(z ? HasPersonState.PERSON : HasPersonState.NO_PERSON);
                vg5 vg5 = this.this$0;
                lg5 lg52 = this.$arg;
                vg5.f.put(DetectAlgo.DETECT_PERSON, bVar);
                LinkedHashMap linkedHashMap = vg5.g;
                lg5 lg53 = (lg5) linkedHashMap.get(Integer.valueOf(lg52.f6753a));
                if (lg53 != null) {
                    lg53.a(linkedHashMap, bVar);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(vg5 vg5, Bitmap bitmap, lg5 lg5, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = vg5;
            this.$bitmap = bitmap;
            this.$arg = lg5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$bitmap, this.$arg, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Unit unit;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                vg5 vg5 = this.this$0;
                Bitmap bitmap = this.$bitmap;
                C0487a aVar = new C0487a(bitmap, vg5, this.$arg);
                this.label = 1;
                vg5.getClass();
                ImageDefectClient imageDefectClient = new ImageDefectClient(vg5.d.getApplicationContext());
                long currentTimeMillis = System.currentTimeMillis();
                imageDefectClient.initSync();
                kg8.b("DetectingVM", 3, "[executePersonDetect] init cost:" + (System.currentTimeMillis() - currentTimeMillis));
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList = new ArrayList();
                arrayList.add(DefectData.JUDGE_RELIGHT);
                try {
                    Result.Companion companion = Result.Companion;
                    obj2 = Result.m99constructorimpl(imageDefectClient.processStage(bitmap, arrayList));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r1 = Result.m102exceptionOrNullimpl(obj2);
                if (r1 != null) {
                    kg8.l("DetectingVM", 3, "[executePersonDetect] detect fail, ", r1);
                    aVar.invoke((C0487a) Boxing.boxBoolean(false), Boxing.boxBoolean(true));
                    unit = Unit.INSTANCE;
                } else {
                    if (Result.m105isFailureimpl(obj2)) {
                        obj2 = null;
                    }
                    DefectResult defectResult = (DefectResult) obj2;
                    if (defectResult == null) {
                        kg8.l("DetectingVM", 3, "[executePersonDetect] detect result is null", null);
                        aVar.invoke((C0487a) Boxing.boxBoolean(false), Boxing.boxBoolean(true));
                        unit = Unit.INSTANCE;
                    } else {
                        imageDefectClient.stopAndClear();
                        if (defectResult.isReLightFlag() == -1) {
                            aVar.invoke((C0487a) Boxing.boxBoolean(false), Boxing.boxBoolean(true));
                            unit = Unit.INSTANCE;
                        } else {
                            kg8.c("DetectingVM", 3, new ch5(currentTimeMillis2, defectResult));
                            if (defectResult.isReLightFlag() != 1) {
                                z = false;
                            }
                            aVar.invoke((C0487a) Boxing.boxBoolean(z), Boxing.boxBoolean(false));
                            unit = Unit.INSTANCE;
                        }
                    }
                }
                if (unit == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ug5(vg5 vg5, lg5 lg5) {
        super(1);
        this.this$0 = vg5;
        this.$arg = lg5;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
        invoke(bitmap);
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0, Dispatchers.getIO(), null, new a(this.this$0, bitmap, this.$arg, null), 2, null);
    }
}
