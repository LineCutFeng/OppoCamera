package com.oplus.gallery.videoeditorpage.video.business.replace;

import com.oplus.aiunit.vision.e0b;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.fwb;
import com.oplus.aiunit.vision.gub;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mom;
import com.oplus.aiunit.vision.o7h;
import com.oplus.aiunit.vision.oom;
import com.oplus.aiunit.vision.ptb;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qom;
import com.oplus.aiunit.vision.tgn;
import com.oplus.aiunit.vision.uoa;
import com.oplus.aiunit.vision.xza;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.oplus.gallery.videoeditorpage.video.business.replace.a;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditorReplaceHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.replace.EditorReplaceHelper$importVideoClip$1", f = "EditorReplaceHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ EditorActivity $context;
    final /* synthetic */ EditorControlView $controlView;
    final /* synthetic */ ipa $currentClip;
    final /* synthetic */ a.AbstractC1041a $onSelectionListener;
    final /* synthetic */ String $pathStr;
    int label;

    /* compiled from: EditorReplaceHelper.kt */
    /* renamed from: com.oplus.gallery.videoeditorpage.video.business.replace.b$b  reason: collision with other inner class name */
    /* loaded from: classes11.dex */
    public static final class C1042b implements ptb<Pair<? extends qlc, ? extends o7h>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ EditorActivity f15781a;
        public final /* synthetic */ EditorControlView b;
        public final /* synthetic */ ipa c;
        public final /* synthetic */ a.AbstractC1041a d;
        public final /* synthetic */ e0b e;

        public C1042b(EditorActivity editorActivity, EditorControlView editorControlView, ipa ipa, a.AbstractC1041a aVar, e0b e0b) {
            this.f15781a = editorActivity;
            this.b = editorControlView;
            this.c = ipa;
            this.d = aVar;
            this.e = e0b;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.ptb
        public final void a(Pair<? extends qlc, ? extends o7h> pair) {
            Pair<? extends qlc, ? extends o7h> pair2 = pair;
            Intrinsics.checkNotNullParameter(pair2, "data");
            a.a(a.f15779a, this.f15781a, this.b, this.c, this.d, pair2);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.ptb
        public final long b(Pair<? extends qlc, ? extends o7h> pair) {
            Intrinsics.checkNotNullParameter(pair, "data");
            this.e.f(false, null);
            return 500;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.ptb
        public final void c(Pair<? extends qlc, ? extends o7h> pair) {
            Pair<? extends qlc, ? extends o7h> pair2 = pair;
            Intrinsics.checkNotNullParameter(pair2, "data");
            this.e.a(false);
            a.a(a.f15779a, this.f15781a, this.b, this.c, this.d, pair2);
        }
    }

    /* compiled from: EditorReplaceHelper.kt */
    /* loaded from: classes11.dex */
    public static final class c implements oom {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ e0b f15782a;

        /* compiled from: EditorReplaceHelper.kt */
        /* loaded from: classes11.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $code;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i) {
                super(0);
                this.$code = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[handleTimelineCreation] onError, code: " + this.$code;
            }
        }

        public c(e0b e0b) {
            this.f15782a = e0b;
        }

        @Override // com.oplus.aiunit.vision.oom
        public final void a(mom mom) {
            this.f15782a.e(mom);
        }

        @Override // com.oplus.aiunit.vision.oom
        public final void onError(int i) {
            kg8.s("EditorReplaceHelper", 3, null, new a(i), 4);
            this.f15782a.b();
        }

        @Override // com.oplus.aiunit.vision.oom
        public final void onFinish() {
            this.f15782a.b();
        }

        @Override // com.oplus.aiunit.vision.oom
        public final void onProgress(int i) {
            this.f15782a.h = i;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(EditorActivity editorActivity, String str, EditorControlView editorControlView, ipa ipa, a.AbstractC1041a aVar, Continuation<? super b> continuation) {
        super(2, continuation);
        this.$context = editorActivity;
        this.$pathStr = str;
        this.$controlView = editorControlView;
        this.$currentClip = ipa;
        this.$onSelectionListener = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new b(this.$context, this.$pathStr, this.$controlView, this.$currentClip, this.$onSelectionListener, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            e0b e0b = new e0b(this.$context);
            gub gub = new gub(200, new C1042b(this.$context, this.$controlView, this.$currentClip, this.$onSelectionListener, e0b));
            e0b.b = new a(gub, booleanRef);
            gub.d(new Pair(qlc.U, null));
            qlc i = fwb.i(fue.b(this.$pathStr), false, false);
            if (i == null) {
                return Unit.INSTANCE;
            }
            ArrayList g = tgn.e.a().g(CollectionsKt.listOf(o7h.a.a(i)), new c(e0b), null);
            if (!booleanRef.element) {
                gub.b(new Pair(i, CollectionsKt.firstOrNull((List<? extends Object>) g)));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: EditorReplaceHelper.kt */
    /* loaded from: classes11.dex */
    public static final class a implements xza {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gub<Pair<qlc, o7h>> f15780a;
        public final /* synthetic */ Ref.BooleanRef b;

        public a(gub<Pair<qlc, o7h>> gub, Ref.BooleanRef booleanRef) {
            this.f15780a = gub;
            this.b = booleanRef;
        }

        @Override // com.oplus.aiunit.vision.xza
        public final void a() {
            this.f15780a.a();
            qom qom = tgn.e.a().d;
            if (qom != null) {
                uoa uoa = (uoa) qom.e.getValue();
                if (uoa != null) {
                    uoa.cancel();
                }
                uoa uoa2 = (uoa) qom.f.getValue();
                if (uoa2 != null) {
                    uoa2.cancel();
                }
                uoa uoa3 = (uoa) qom.d.getValue();
                if (uoa3 != null) {
                    uoa3.cancel();
                }
            }
            this.b.element = true;
        }

        @Override // com.oplus.aiunit.vision.xza
        public final void onFinished() {
        }
    }
}
