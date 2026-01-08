package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.oplus.aiunit.vision.ie6;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.pictureeditorpage.app.supertext.EditorBaseSuperTextState$startWpsOnActive$observer$1;
import com.oplus.gallery.pictureeditorpage.app.supertext.docconvert.DocType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorBaseSuperTextState.kt */
/* loaded from: classes10.dex */
public final class ge6 implements eq5 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f4547a;
    public final /* synthetic */ he6 b;
    public final /* synthetic */ DocType c;

    /* compiled from: EditorBaseSuperTextState.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.supertext.EditorBaseSuperTextState$convertDocument$convertListener$1$onError$1", f = "EditorBaseSuperTextState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ he6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(he6 he6, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = he6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ie6 ie6;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                pe6 pe6 = this.this$0.h;
                if (pe6 instanceof ie6) {
                    ie6 = (ie6) pe6;
                } else {
                    ie6 = null;
                }
                if (ie6 != null) {
                    kim.g(R$string.picture3d_super_text_convert_doc_fail);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: EditorBaseSuperTextState.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.supertext.EditorBaseSuperTextState$convertDocument$convertListener$1$onSucceed$1", f = "EditorBaseSuperTextState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DocType $docType;
        final /* synthetic */ tt7 $file;
        int label;
        final /* synthetic */ he6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(he6 he6, tt7 tt7, DocType docType, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = he6;
            this.$file = tt7;
            this.$docType = docType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, this.$file, this.$docType, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                he6 he6 = this.this$0;
                tt7 tt7 = this.$file;
                String mimeType = this.$docType.getMimeType();
                he6.getClass();
                Intrinsics.checkNotNullParameter(mimeType, "mimeType");
                ViewGroup viewGroup = he6.f;
                Intrinsics.checkNotNullExpressionValue(viewGroup, "mRootView");
                LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(viewGroup);
                if (lifecycleOwner != null) {
                    if (lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                        he6.W(tt7, mimeType);
                    } else {
                        MutableLiveData mutableLiveData = new MutableLiveData();
                        mutableLiveData.observe(lifecycleOwner, new EditorBaseSuperTextState$startWpsOnActive$observer$1(he6, mimeType, mutableLiveData));
                        mutableLiveData.setValue(tt7);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ge6(ie6.a.b bVar, he6 he6, DocType docType) {
        this.f4547a = bVar;
        this.b = he6;
        this.c = docType;
    }

    @Override // com.oplus.aiunit.vision.eq5
    public final void a(tt7 tt7) {
        this.f4547a.invoke();
        he6 he6 = this.b;
        Job unused = BuildersKt__Builders_commonKt.launch$default(he6.u, tfj.i(Dispatchers.INSTANCE), null, new b(he6, tt7, this.c, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.eq5
    public final void onError(String str) {
        Intrinsics.checkNotNullParameter(str, "message");
        this.f4547a.invoke();
        he6 he6 = this.b;
        Job unused = BuildersKt__Builders_commonKt.launch$default(he6.u, tfj.i(Dispatchers.INSTANCE), null, new a(he6, null), 2, null);
    }
}
