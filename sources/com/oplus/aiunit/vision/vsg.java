package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.util.Size;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import com.oplus.gallery.photo_page.widget.seekbar.b;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoPlaybackViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoPlaybackViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPlaybackViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/playbackcontrol/PhotoPlaybackViewModel$videoSliceRetrieverFactory$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1774:1\n17#2,5:1775\n22#2:1782\n1855#3,2:1780\n*S KotlinDebug\n*F\n+ 1 PhotoPlaybackViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/playbackcontrol/PhotoPlaybackViewModel$videoSliceRetrieverFactory$1\n*L\n374#1:1775,5\n374#1:1782\n375#1:1780,2\n*E\n"})
/* loaded from: classes8.dex */
public final class vsg implements com.oplus.gallery.photo_page.widget.seekbar.c {

    /* renamed from: a  reason: collision with root package name */
    public volatile boolean f11400a = true;
    public final Set<com.oplus.gallery.photo_page.widget.seekbar.b> b;
    public final /* synthetic */ PhotoPlaybackViewModel c;

    /* compiled from: PhotoPlaybackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createSliceRetriever] emptyRetriever, playbackInfo not found";
        }
    }

    /* compiled from: PhotoPlaybackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createSliceRetriever] emptyRetriever, preview not supported";
        }
    }

    /* compiled from: PhotoPlaybackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createSliceRetriever] emptyRetriever, retriever not permitted";
        }
    }

    /* compiled from: PhotoPlaybackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createSliceRetriever] emptyRetriever, contentUri not found";
        }
    }

    /* compiled from: PhotoPlaybackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e implements com.oplus.gallery.photo_page.widget.seekbar.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ xhn f11401a;
        public final /* synthetic */ xhn b;
        public final /* synthetic */ vsg c;
        public final /* synthetic */ PhotoPlaybackViewModel d;

        /* compiled from: PhotoPlaybackViewModel.kt */
        @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel$videoSliceRetrieverFactory$1$create$5$release$1", f = "PhotoPlaybackViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ xhn $realRetriever;
            int label;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(xhn xhn, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$realRetriever = xhn;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$realRetriever, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.$realRetriever.release();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public e(xhn xhn, vsg vsg, PhotoPlaybackViewModel photoPlaybackViewModel) {
            this.b = xhn;
            this.c = vsg;
            this.d = photoPlaybackViewModel;
            this.f11401a = xhn;
            vsg.b.add(this);
        }

        @Override // com.oplus.gallery.photo_page.widget.seekbar.b
        public final Bitmap a(float f, Size size) {
            Intrinsics.checkNotNullParameter(size, "referSize");
            return this.f11401a.a(f, size);
        }

        @Override // com.oplus.gallery.photo_page.widget.seekbar.b
        public final void release() {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.d, Dispatchers.getIO(), null, new a(this.b, null), 2, null);
            this.c.b.remove(this);
        }
    }

    /* compiled from: PhotoPlaybackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createSliceRetriever] emptyRetriever, mediaItem not found";
        }
    }

    /* compiled from: PhotoPlaybackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createSliceRetriever] emptyRetriever, photoItemViewData not found";
        }
    }

    public vsg(PhotoPlaybackViewModel photoPlaybackViewModel) {
        this.c = photoPlaybackViewModel;
        Set<com.oplus.gallery.photo_page.widget.seekbar.b> synchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        Intrinsics.checkNotNullExpressionValue(synchronizedSet, "synchronizedSet(...)");
        this.b = synchronizedSet;
    }

    @Override // com.oplus.gallery.photo_page.widget.seekbar.c
    public final synchronized com.oplus.gallery.photo_page.widget.seekbar.b create() {
        lxb A;
        if (!this.c.r()) {
            if (!this.c.t()) {
                kg8.i("PhotoPlaybackViewModel", a.INSTANCE, 2);
                return b.a.f14677a;
            } else if (!Intrinsics.areEqual(this.c.j.getValue(), Boolean.TRUE)) {
                kg8.i("PhotoPlaybackViewModel", b.INSTANCE, 2);
                return b.a.f14677a;
            }
        }
        if (!this.f11400a) {
            kg8.i("PhotoPlaybackViewModel", c.INSTANCE, 2);
            return b.a.f14677a;
        }
        PhotoItemViewData f2 = e7j.f(this.c.c.H());
        if (f2 == null) {
            kg8.P("PhotoPlaybackViewModel", null, g.INSTANCE, 2);
            return b.a.f14677a;
        }
        qlc invoke = this.c.d.invoke(f2);
        if (!(invoke == null || (A = vlc.A(invoke)) == null)) {
            if (A.e() == null) {
                kg8.i("PhotoPlaybackViewModel", d.INSTANCE, 2);
                return b.a.f14677a;
            }
            kg8.e("PhotoPlaybackViewModel", "[createSliceRetriever] created", null);
            PhotoPlaybackViewModel photoPlaybackViewModel = this.c;
            photoPlaybackViewModel.q = true;
            return new e(new xhn(photoPlaybackViewModel.c.getContext(), this.c.e, A), this, this.c);
        }
        kg8.P("PhotoPlaybackViewModel", null, f.INSTANCE, 2);
        return b.a.f14677a;
    }
}
