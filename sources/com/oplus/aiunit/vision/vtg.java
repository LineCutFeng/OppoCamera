package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoSharedMediaProxy.kt */
@SourceDebugExtension({"SMAP\nPhotoSharedMediaProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSharedMediaProxy.kt\ncom/oplus/gallery/photo_page/viewmodel/sharedmedia/PhotoSharedMediaProxy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,466:1\n1#2:467\n*E\n"})
/* loaded from: classes8.dex */
public final class vtg {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11412a;
    public final Function1<Integer, qlc> b;
    public final CoroutineScope c;
    public nik f;
    public volatile boolean h;
    public final MutableLiveData<qug> d = new MutableLiveData<>();
    public final MutableLiveData<String> e = new MutableLiveData<>();
    public zs5 g = new zs5(null);

    /* compiled from: PhotoSharedMediaProxy.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.sharedmedia.PhotoSharedMediaProxy$postDataValue$1", f = "PhotoSharedMediaProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableLiveData<T> $liveData;
        final /* synthetic */ T $value;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(MutableLiveData<T> mutableLiveData, T t, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$liveData = mutableLiveData;
            this.$value = t;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$liveData, this.$value, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                qi8.d("PhotoShareAlbumProxy.postDataValue");
                this.$liveData.setValue(this.$value);
                qi8.g();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public vtg(Context context, d3g d3g, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(d3g, "mediaItemGetter");
        Intrinsics.checkNotNullParameter(coroutineScope, "queueWorkScope");
        this.f11412a = context;
        this.b = d3g;
        this.c = coroutineScope;
    }

    public final SharedAlbumResponse a() {
        String str;
        String str2;
        nik nik = this.f;
        if (nik != null) {
            str = nik.W;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual((Object) null, str)) {
            return null;
        }
        s6o.b();
        nik nik2 = this.f;
        if (nik2 == null || (str2 = nik2.W) == null) {
            return null;
        }
        return e01.k().e(str2);
    }

    public final <T> void b(MutableLiveData<T> mutableLiveData, T t) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.c, Dispatchers.getMain(), null, new a(mutableLiveData, t, null), 2, null);
    }
}
