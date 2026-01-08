package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection;
import com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoDetailsInfoSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection$subscribeLiveDataFromViewModel$2", f = "PhotoDetailsInfoSection.kt", i = {}, l = {268}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class zof extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PhotoDetailsInfoSection this$0;

    /* compiled from: PhotoDetailsInfoSection.kt */
    /* loaded from: classes9.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoDetailsInfoSection f13079a;

        public a(PhotoDetailsInfoSection photoDetailsInfoSection) {
            this.f13079a = photoDetailsInfoSection;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            PhotoInfo photoInfo = (PhotoInfo) obj;
            PhotoDetailsInfoSection photoDetailsInfoSection = this.f13079a;
            photoDetailsInfoSection.h = null;
            photoDetailsInfoSection.g = false;
            photoDetailsInfoSection.j0("currentPhotoInfo");
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zof(PhotoDetailsInfoSection photoDetailsInfoSection, Continuation<? super zof> continuation) {
        super(2, continuation);
        this.this$0 = photoDetailsInfoSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new zof(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<PhotoInfo> mutableStateFlow = PhotoDetailsInfoSection.a0(this.this$0).I().f;
            a aVar = new a(this.this$0);
            this.label = 1;
            if (mutableStateFlow.collect(aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((zof) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
