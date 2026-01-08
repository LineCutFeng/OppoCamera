package com.oplus.aiunit.vision;

import androidx.lifecycle.ViewModelKt;
import com.oplus.gallery.foundation.util.lifecycle.SingleLiveEvent;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoOneTouchShareViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoOneTouchShareViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoOneTouchShareViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/onetouchshare/PhotoOneTouchShareViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n1#2:139\n*E\n"})
/* loaded from: classes8.dex */
public final class zhg extends lyg {
    public final PhotoViewModel c;
    public boolean f;
    public Set<fue> g;
    public final SingleLiveEvent<Boolean> d = new SingleLiveEvent<>();
    public final SingleLiveEvent<Set<fue>> e = new SingleLiveEvent<>();
    public final whg h = new whg(this, 0);

    /* compiled from: PhotoOneTouchShareViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.onetouchshare.PhotoOneTouchShareViewModel$onCreate$1", f = "PhotoOneTouchShareViewModel.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ zhg this$0;

        /* compiled from: PhotoOneTouchShareViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.zhg$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0608a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ zhg f13007a;

            public C0608a(zhg zhg) {
                this.f13007a = zhg;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                String str;
                PhotoInfo photoInfo = (PhotoInfo) obj;
                zhg zhg = this.f13007a;
                if (!zhg.f) {
                    kg8.G(3, "PhotoOneTouchShareViewModel", "[details.currentPhotoInfo] Return : OneTouchShare is not supported!");
                    return Unit.INSTANCE;
                }
                if (photoInfo != null) {
                    str = photoInfo.b;
                } else {
                    str = null;
                }
                Set<fue> of = SetsKt.setOf(fue.b(str));
                zhg.g = of;
                bd2.f(zhg.e, of);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(zhg zhg, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = zhg;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow<PhotoInfo> mutableStateFlow = this.this$0.c.I().f;
                C0608a aVar = new C0608a(this.this$0);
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
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zhg(PhotoViewModel photoViewModel) {
        super(photoViewModel);
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        this.c = photoViewModel;
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onCreate() {
        PhotoViewModel photoViewModel = this.c;
        photoViewModel.J().f.observeForever(this.h);
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(photoViewModel), null, null, new a(this, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onResume() {
        Set<fue> set;
        if (this.f && (set = this.g) != null) {
            bd2.f(this.e, set);
        }
    }
}
