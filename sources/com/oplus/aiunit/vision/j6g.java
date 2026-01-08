package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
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

/* compiled from: PhotoMenuControlViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel$subscribeStatesFromViewModel$6", f = "PhotoMenuControlViewModel.kt", i = {}, l = {849}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class j6g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PhotoMenuControlViewModel this$0;

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoMenuControlViewModel f5777a;

        public a(PhotoMenuControlViewModel photoMenuControlViewModel) {
            this.f5777a = photoMenuControlViewModel;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            PhotoInfo photoInfo = (PhotoInfo) obj;
            kg8.c("PhotoMenuControlViewModel", 3, new i6g(photoInfo));
            if (photoInfo == null) {
                return Unit.INSTANCE;
            }
            Bundle bundle = photoInfo.c;
            String string = bundle.getString(FFmpegMediaMetadataRetriever.METADATA_KEY_DATE);
            String string2 = bundle.getString("time");
            String string3 = bundle.getString("format_date_time");
            String string4 = bundle.getString("location");
            MutableStateFlow<bim> mutableStateFlow = this.f5777a.R;
            mutableStateFlow.tryEmit(bim.a(mutableStateFlow.getValue(), null, null, 0, photoInfo.b, string, string2, string3, string4, 7));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j6g(PhotoMenuControlViewModel photoMenuControlViewModel, Continuation<? super j6g> continuation) {
        super(2, continuation);
        this.this$0 = photoMenuControlViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new j6g(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<PhotoInfo> mutableStateFlow = this.this$0.c.I().f;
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
        return ((j6g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
