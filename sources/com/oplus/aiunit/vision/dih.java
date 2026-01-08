package com.oplus.aiunit.vision;

import com.oplus.aiunit.breakframe.callback.CancelCallback;
import com.oplus.aiunit.breakframe.client.AiBreakFrameClient;
import com.oplus.aiunit.breakframe.request.BreakFrameRequest;
import com.oplus.aiunit.breakframe.request.CancelRequest;
import com.oplus.aiunit.vision.uih;
import com.oplus.gallery.collagepage.cache.TemporaryFileCategory;
import com.oplus.gallery.collagepage.viewmodel.popout.PopoutResultState;
import java.io.File;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PopoutFetcher.kt */
@SourceDebugExtension({"SMAP\nPopoutFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PopoutFetcher.kt\ncom/oplus/gallery/collagepage/viewmodel/popout/PopoutFetchingReply\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,966:1\n1#2:967\n*E\n"})
/* loaded from: classes8.dex */
public final class dih<T extends uih> implements ajh<T> {

    /* renamed from: a  reason: collision with root package name */
    public final AiBreakFrameClient f3291a;
    public final BreakFrameRequest b;
    public final Function2<TemporaryFileCategory, File, Unit> c;
    public float e;
    public bjh<T> f;
    public PopoutResultState g;
    public boolean h;
    public boolean i;
    public final Object d = new Object();
    public Function1<? super Float, Unit> j = i.INSTANCE;
    public Function1<? super bjh<T>, Unit> k = g.INSTANCE;
    public Function1<? super PopoutResultState, Unit> l = h.INSTANCE;

    /* compiled from: PopoutFetcher.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[cancel] request is null.";
        }
    }

    /* compiled from: PopoutFetcher.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[cancel] request is inactive.";
        }
    }

    /* compiled from: PopoutFetcher.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[cancel] request is in error state.";
        }
    }

    /* compiled from: PopoutFetcher.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[cancel] request result is already set.";
        }
    }

    /* compiled from: PopoutFetcher.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[cancel] both uri permissions are denied or both output files create failed.";
        }
    }

    /* compiled from: PopoutFetcher.kt */
    /* loaded from: classes8.dex */
    public static final class f implements CancelCallback {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ dih<T> f3292a;

        /* compiled from: PopoutFetcher.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $errorCode;
            final /* synthetic */ String $errorMsg;
            final /* synthetic */ String $extraMsg;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, String str, String str2) {
                super(0);
                this.$errorCode = i;
                this.$errorMsg = str;
                this.$extraMsg = str2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onError] errorCode = " + this.$errorCode + " , errorMsg = " + this.$errorMsg + " , extraMsg = " + this.$extraMsg;
            }
        }

        /* compiled from: PopoutFetcher.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onError] onResult";
            }
        }

        public f(dih<T> dih) {
            this.f3292a = dih;
        }

        @Override // com.oplus.aiunit.aikit.base.callback.BaseCallback
        public final void onError(int i, String str, String str2) {
            kg8.c("PopoutFetchingReply", 3, new a(i, str, str2));
            dih.a(this.f3292a);
        }

        @Override // com.oplus.aiunit.breakframe.callback.CancelCallback
        public final void onResult() {
            kg8.c("PopoutFetchingReply", 3, b.INSTANCE);
            dih.a(this.f3292a);
        }
    }

    /* compiled from: PopoutFetcher.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function1<bjh<T>, Unit> {
        public static final g INSTANCE = new g();

        public g() {
            super(1);
        }

        public final void invoke(bjh<T> bjh) {
            Intrinsics.checkNotNullParameter(bjh, "it");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke((bjh) ((bjh) obj));
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PopoutFetcher.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function1<PopoutResultState, Unit> {
        public static final h INSTANCE = new h();

        public h() {
            super(1);
        }

        public final void invoke(PopoutResultState popoutResultState) {
            Intrinsics.checkNotNullParameter(popoutResultState, "it");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopoutResultState popoutResultState) {
            invoke(popoutResultState);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PopoutFetcher.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function1<Float, Unit> {
        public static final i INSTANCE = new i();

        public i() {
            super(1);
        }

        public final void invoke(float f) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f) {
            invoke(f.floatValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PopoutFetcher.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function1<Float, Unit> {
        public static final j INSTANCE = new j();

        public j() {
            super(1);
        }

        public final void invoke(float f) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f) {
            invoke(f.floatValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PopoutFetcher.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function1<bjh<T>, Unit> {
        public static final k INSTANCE = new k();

        public k() {
            super(1);
        }

        public final void invoke(bjh<T> bjh) {
            Intrinsics.checkNotNullParameter(bjh, "it");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke((bjh) ((bjh) obj));
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PopoutFetcher.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function1<PopoutResultState, Unit> {
        public static final l INSTANCE = new l();

        public l() {
            super(1);
        }

        public final void invoke(PopoutResultState popoutResultState) {
            Intrinsics.checkNotNullParameter(popoutResultState, "it");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopoutResultState popoutResultState) {
            invoke(popoutResultState);
            return Unit.INSTANCE;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function2<? super com.oplus.gallery.collagepage.cache.TemporaryFileCategory, ? super java.io.File, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public dih(AiBreakFrameClient aiBreakFrameClient, BreakFrameRequest breakFrameRequest, Function2<? super TemporaryFileCategory, ? super File, Unit> function2) {
        Intrinsics.checkNotNullParameter(aiBreakFrameClient, "client");
        Intrinsics.checkNotNullParameter(function2, "onReleaseTemporaryFile");
        this.f3291a = aiBreakFrameClient;
        this.b = breakFrameRequest;
        this.c = function2;
    }

    public static final void a(dih dih) {
        String videoBackUri;
        File b2;
        String imageBackUri;
        File b3;
        dih.h = true;
        dih.f(new bjh<>(null, true, 1));
        Function2<TemporaryFileCategory, File, Unit> function2 = dih.c;
        BreakFrameRequest breakFrameRequest = dih.b;
        if (!(breakFrameRequest == null || (imageBackUri = breakFrameRequest.getImageBackUri()) == null || (b3 = m81.b(imageBackUri)) == null)) {
            function2.invoke(TemporaryFileCategory.Popout, b3);
        }
        if (breakFrameRequest != null && (videoBackUri = breakFrameRequest.getVideoBackUri()) != null && (b2 = m81.b(videoBackUri)) != null) {
            function2.invoke(TemporaryFileCategory.Popout, b2);
        }
    }

    @Override // com.oplus.aiunit.vision.ajh
    public final boolean b() {
        return this.i;
    }

    public final void c(Function1<? super bjh<T>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "value");
        if (!Intrinsics.areEqual(function1, this.k)) {
            this.k = function1;
        }
        synchronized (this.d) {
            bjh<T> bjh = this.f;
            if (bjh != null) {
                function1.invoke(bjh);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ajh
    public final void cancel() {
        synchronized (this.d) {
            this.i = true;
            BreakFrameRequest breakFrameRequest = this.b;
            if (breakFrameRequest == null) {
                kg8.H("PopoutFetchingReply", 3, a.INSTANCE);
                a(this);
            } else if (!this.f3291a.isActive(breakFrameRequest)) {
                kg8.H("PopoutFetchingReply", 3, b.INSTANCE);
                a(this);
            } else if (this.g != null) {
                kg8.H("PopoutFetchingReply", 3, c.INSTANCE);
                a(this);
            } else if (this.f != null) {
                kg8.H("PopoutFetchingReply", 3, d.INSTANCE);
                a(this);
            } else {
                ArrayList arrayList = new ArrayList();
                String imageRequestId = this.b.getImageRequestId();
                if (imageRequestId != null) {
                    CancelRequest cancelRequest = new CancelRequest();
                    cancelRequest.setRequestId(imageRequestId);
                    arrayList.add(cancelRequest);
                }
                String videoRequestId = this.b.getVideoRequestId();
                if (videoRequestId != null) {
                    CancelRequest cancelRequest2 = new CancelRequest();
                    cancelRequest2.setRequestId(videoRequestId);
                    arrayList.add(cancelRequest2);
                }
                if (arrayList.isEmpty()) {
                    kg8.H("PopoutFetchingReply", 3, e.INSTANCE);
                    a(this);
                    return;
                }
                this.f3291a.cancelBreakFrame(arrayList, new f(this));
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void d(Function1<? super PopoutResultState, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "value");
        if (!Intrinsics.areEqual(function1, this.l)) {
            this.l = function1;
        }
        synchronized (this.d) {
            PopoutResultState popoutResultState = this.g;
            if (popoutResultState != null) {
                function1.invoke(popoutResultState);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void e(Function1<? super Float, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "value");
        if (!Intrinsics.areEqual(function1, this.j)) {
            this.j = function1;
        }
        function1.invoke(Float.valueOf(this.e));
    }

    public final void f(bjh<T> bjh) {
        synchronized (this.d) {
            if (!Intrinsics.areEqual(bjh, this.f)) {
                this.f = bjh;
            }
            this.k.invoke(bjh);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.ajh
    public final boolean isCancelled() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.ajh
    public final void release() {
        e(j.INSTANCE);
        c(k.INSTANCE);
        d(l.INSTANCE);
    }
}
