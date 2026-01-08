package com.oplus.gallery.videoeditorpage.video.business.replace;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.o7h;
import com.oplus.aiunit.vision.rpa;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.video.business.replace.a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorReplaceVM.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/replace/EditorReplaceVM;", "Landroidx/lifecycle/ViewModel;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditorReplaceVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorReplaceVM.kt\ncom/oplus/gallery/videoeditorpage/video/business/replace/EditorReplaceVM\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,195:1\n1#2:196\n*E\n"})
/* loaded from: classes11.dex */
public final class EditorReplaceVM extends ViewModel {

    /* renamed from: a  reason: collision with root package name */
    public final ch6 f15776a;
    public final ITimeline b;
    public final o7h c;
    public final long d;
    public final a.AbstractC1041a e;
    public final MutableLiveData<Float> f = new MutableLiveData<>(Float.valueOf(0.0f));
    public final ITimeline g;
    public final long h;
    public final b i;
    public long j;

    /* compiled from: EditorReplaceVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.replace.EditorReplaceVM$1", f = "EditorReplaceVM.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EditorReplaceVM this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditorReplaceVM editorReplaceVM, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = editorReplaceVM;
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
                this.label = 1;
                if (DelayKt.delay(100, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            EditorReplaceVM editorReplaceVM = this.this$0;
            editorReplaceVM.f15776a.m0(editorReplaceVM.j, editorReplaceVM.y());
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public EditorReplaceVM(ch6 ch6, ITimeline iTimeline, o7h o7h, long j, a.AbstractC1041a aVar) {
        Intrinsics.checkNotNullParameter(ch6, "engine");
        Intrinsics.checkNotNullParameter(iTimeline, "newTimeline");
        Intrinsics.checkNotNullParameter(o7h, "itemInfo");
        Intrinsics.checkNotNullParameter(aVar, "onSelectionListener");
        this.f15776a = ch6;
        this.b = iTimeline;
        this.c = o7h;
        this.d = j;
        this.e = aVar;
        MeicamTimeline t = ch6.t();
        Intrinsics.checkNotNullExpressionValue(t, "getCurrentTimeline(...)");
        this.g = t;
        this.h = ch6.B();
        b bVar = new b(this);
        this.i = bVar;
        ch6.c(bVar);
        ch6.W(iTimeline, false);
        ch6.a0(0, 0);
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getMain(), null, new a(this, null), 2, null);
    }

    public final long y() {
        long j = this.j + this.d;
        long duration = this.b.getDuration();
        if (j > duration) {
            return duration;
        }
        return j;
    }

    /* compiled from: EditorReplaceVM.kt */
    /* loaded from: classes11.dex */
    public static final class b implements rpa {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ EditorReplaceVM f15777a;

        public b(EditorReplaceVM editorReplaceVM) {
            this.f15777a = editorReplaceVM;
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void Q0(long j) {
            EditorReplaceVM editorReplaceVM = this.f15777a;
            editorReplaceVM.f.setValue(Float.valueOf((((float) (j - editorReplaceVM.j)) * 1.0f) / ((float) editorReplaceVM.d)));
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void onHardwareError(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "stringInfo");
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void s0(long j) {
            EditorReplaceVM editorReplaceVM = this.f15777a;
            editorReplaceVM.f15776a.m0(editorReplaceVM.j, editorReplaceVM.y());
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void u1(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "exceptionString");
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void U() {
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void p() {
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void L(long j, boolean z) {
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void d1(long j, long j2, boolean z) {
        }
    }
}
