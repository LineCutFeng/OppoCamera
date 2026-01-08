package com.oplus.gallery.videoeditorpage.video.app;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.dh6;
import com.oplus.aiunit.vision.e0b;
import com.oplus.aiunit.vision.e6b;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mom;
import com.oplus.aiunit.vision.mt;
import com.oplus.aiunit.vision.n7h;
import com.oplus.aiunit.vision.oom;
import com.oplus.aiunit.vision.p7b;
import com.oplus.aiunit.vision.tgn;
import com.oplus.aiunit.vision.ubm;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.xmm;
import com.oplus.aiunit.vision.xza;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.basebiz.R$anim;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper;
import com.oplus.gallery.videoeditorpage.video.invoker.InvokerManager;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: EditorIntroActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/app/EditorIntroActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity;", "<init>", "()V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditorIntroActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorIntroActivity.kt\ncom/oplus/gallery/videoeditorpage/video/app/EditorIntroActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,370:1\n1#2:371\n314#3,11:372\n*S KotlinDebug\n*F\n+ 1 EditorIntroActivity.kt\ncom/oplus/gallery/videoeditorpage/video/app/EditorIntroActivity\n*L\n283#1:372,11\n*E\n"})
/* loaded from: classes11.dex */
public final class EditorIntroActivity extends BaseActivity {
    public static final /* synthetic */ int P = 0;
    public ch6 A;
    public InvokerManager B;
    public Job C;
    public Job D;
    public boolean F;
    public final Lazy E = LazyKt.lazy(new a(this));
    public final b G = new b(this);
    public final Lazy H = LazyKt.lazy(e.INSTANCE);
    public final f O = new f(this);

    /* compiled from: EditorIntroActivity.kt */
    @SourceDebugExtension({"SMAP\nEditorIntroActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorIntroActivity.kt\ncom/oplus/gallery/videoeditorpage/video/app/EditorIntroActivity$importingDialog$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,370:1\n1#2:371\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<e0b> {
        final /* synthetic */ EditorIntroActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditorIntroActivity editorIntroActivity) {
            super(0);
            this.this$0 = editorIntroActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final e0b invoke() {
            e0b e0b = new e0b(this.this$0);
            e0b.b = this.this$0.G;
            return e0b;
        }
    }

    /* compiled from: EditorIntroActivity.kt */
    /* loaded from: classes11.dex */
    public static final class b implements xza {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ EditorIntroActivity f15702a;

        /* compiled from: EditorIntroActivity.kt */
        @SourceDebugExtension({"SMAP\nEditorIntroActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorIntroActivity.kt\ncom/oplus/gallery/videoeditorpage/video/app/EditorIntroActivity$importingListener$1$onFinished$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,370:1\n1#2:371\n*E\n"})
        /* loaded from: classes11.dex */
        public static final class a extends Lambda implements Function1<Intent, Unit> {
            final /* synthetic */ EditorIntroActivity this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(EditorIntroActivity editorIntroActivity) {
                super(1);
                this.this$0 = editorIntroActivity;
            }

            public final void invoke(Intent intent) {
                Intrinsics.checkNotNullParameter(intent, "outIntent");
                Bundle extras = this.this$0.getIntent().getExtras();
                if (extras != null) {
                    intent.putExtras(extras);
                }
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
                invoke(intent);
                return Unit.INSTANCE;
            }
        }

        public b(EditorIntroActivity editorIntroActivity) {
            this.f15702a = editorIntroActivity;
        }

        @Override // com.oplus.aiunit.vision.xza
        public final void a() {
            EditorIntroActivity editorIntroActivity = this.f15702a;
            editorIntroActivity.F = true;
            editorIntroActivity.n0();
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v16, resolved type: androidx.fragment.app.Fragment */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x007d  */
        @Override // com.oplus.aiunit.vision.xza
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void onFinished() {
            /*
                r13 = this;
                com.oplus.aiunit.vision.a7l$a r10 = new com.oplus.aiunit.vision.a7l$a
                com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity r13 = r13.f15702a
                com.oplus.gallery.videoeditorpage.video.invoker.InvokerManager r0 = r13.B
                r11 = 1
                r12 = 0
                if (r0 == 0) goto L_0x0012
                boolean r0 = r0.s()
                if (r0 != r11) goto L_0x0012
                r0 = r11
                goto L_0x0013
            L_0x0012:
                r0 = r12
            L_0x0013:
                if (r0 != 0) goto L_0x0049
                android.content.Intent r0 = r13.getIntent()
                java.lang.String r1 = "start_from_video_list"
                java.lang.String r0 = com.oplus.aiunit.vision.p7b.g(r0, r1)
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                if (r0 == 0) goto L_0x0026
                goto L_0x0049
            L_0x0026:
                java.lang.ref.WeakReference<java.lang.Object> r0 = com.oplus.aiunit.vision.a7l.b
                java.lang.Object r0 = r0.get()
                boolean r1 = r0 instanceof android.content.Context
                if (r1 == 0) goto L_0x0031
                goto L_0x0044
            L_0x0031:
                boolean r1 = r0 instanceof androidx.fragment.app.Fragment
                if (r1 == 0) goto L_0x0043
                androidx.fragment.app.Fragment r0 = (androidx.fragment.app.Fragment) r0
                boolean r1 = r0.isAdded()
                if (r1 == 0) goto L_0x003e
                goto L_0x0044
            L_0x003e:
                java.lang.ref.WeakReference<java.lang.Object> r0 = com.oplus.aiunit.vision.a7l.b
                r0.clear()
            L_0x0043:
                r0 = 0
            L_0x0044:
                if (r0 != 0) goto L_0x0047
                goto L_0x0049
            L_0x0047:
                r1 = r0
                goto L_0x004a
            L_0x0049:
                r1 = r13
            L_0x004a:
                r2 = 0
                com.oplus.aiunit.vision.pkh r3 = new com.oplus.aiunit.vision.pkh
                java.lang.String r0 = "router://videoeditor/video_editor_activity"
                r3.<init>(r0)
                android.content.Intent r0 = r13.getIntent()
                java.lang.String r4 = "extraRequestCode"
                r5 = 5
                int r0 = r0.getIntExtra(r4, r5)
                java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
                r5 = 0
                r6 = 0
                r7 = 0
                com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity$b$a r8 = new com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity$b$a
                r8.<init>(r13)
                r9 = 242(0xf2, float:3.39E-43)
                r0 = r10
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                r10.a()
                int r0 = com.oplus.gallery.basebiz.R$anim.business_lib_open_slide_enter_no_alpha
                int r1 = com.oplus.gallery.basebiz.R$anim.business_lib_close_slide_exit_no_alpha
                r13.overridePendingTransition(r0, r1)
                com.oplus.gallery.videoeditorpage.video.invoker.InvokerManager r0 = r13.B
                if (r0 == 0) goto L_0x0087
                boolean r0 = r0.s()
                if (r0 != 0) goto L_0x0084
                goto L_0x0085
            L_0x0084:
                r11 = r12
            L_0x0085:
                if (r11 == 0) goto L_0x008a
            L_0x0087:
                r13.finish()
            L_0x008a:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity.b.onFinished():void");
        }
    }

    /* compiled from: EditorIntroActivity.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $requestCode;
        final /* synthetic */ int $resultCode;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, int i2) {
            super(0);
            this.$requestCode = i;
            this.$resultCode = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onActivityResult] requestCode:" + this.$requestCode + ", resultCode:" + this.$resultCode;
        }
    }

    /* compiled from: EditorIntroActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity$onCreate$1", f = "EditorIntroActivity.kt", i = {0, 1}, l = {181, Downloads.Impl.STATUS_PENDING}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
    /* loaded from: classes11.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $invoker;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ EditorIntroActivity this$0;

        /* compiled from: EditorIntroActivity.kt */
        /* loaded from: classes11.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onCreate] Failed to finish existing EditorActivity instances within timeout";
            }
        }

        /* compiled from: EditorIntroActivity.kt */
        @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity$onCreate$1$2$1", f = "EditorIntroActivity.kt", i = {}, l = {201, EventType.SCENE_MODE_AUDIO_IN, EventType.SCENE_MODE_AUDIO_CALL, EventType.SCENE_MODE_VIDEO_CALL, EventType.SCENE_MODE_FILE_DOWNLOAD}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes11.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ EditorIntroActivity this$0;

            /* compiled from: EditorIntroActivity.kt */
            @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity$onCreate$1$2$1$1", f = "EditorIntroActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* loaded from: classes11.dex */
            public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ EditorIntroActivity this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(EditorIntroActivity editorIntroActivity, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.this$0 = editorIntroActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new a(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        EditorIntroActivity editorIntroActivity = this.this$0;
                        int i = EditorIntroActivity.P;
                        editorIntroActivity.n0();
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* compiled from: EditorIntroActivity.kt */
            @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity$onCreate$1$2$1$2", f = "EditorIntroActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity$d$b$b  reason: collision with other inner class name */
            /* loaded from: classes11.dex */
            public static final class C1032b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ EditorIntroActivity this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C1032b(EditorIntroActivity editorIntroActivity, Continuation<? super C1032b> continuation) {
                    super(2, continuation);
                    this.this$0 = editorIntroActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1032b(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        EditorIntroActivity editorIntroActivity = this.this$0;
                        int i = EditorIntroActivity.P;
                        editorIntroActivity.l0().c();
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C1032b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(EditorIntroActivity editorIntroActivity, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = editorIntroActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.this$0, continuation);
            }

            /* JADX WARNING: Removed duplicated region for block: B:31:0x0077 A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:34:0x008b A[RETURN] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r8.label
                    r2 = 0
                    r3 = 5
                    r4 = 4
                    r5 = 3
                    r6 = 2
                    r7 = 1
                    if (r1 == 0) goto L_0x0035
                    if (r1 == r7) goto L_0x0031
                    if (r1 == r6) goto L_0x002d
                    if (r1 == r5) goto L_0x0029
                    if (r1 == r4) goto L_0x0025
                    if (r1 != r3) goto L_0x001d
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L_0x008c
                L_0x001d:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L_0x0025:
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L_0x0078
                L_0x0029:
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L_0x006d
                L_0x002d:
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L_0x005f
                L_0x0031:
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L_0x0043
                L_0x0035:
                    kotlin.ResultKt.throwOnFailure(r9)
                    com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity r9 = r8.this$0
                    r8.label = r7
                    java.lang.Object r9 = com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity.i0(r9, r8)
                    if (r9 != r0) goto L_0x0043
                    return r0
                L_0x0043:
                    java.lang.Boolean r9 = (java.lang.Boolean) r9
                    boolean r9 = r9.booleanValue()
                    if (r9 != 0) goto L_0x0062
                    kotlinx.coroutines.MainCoroutineDispatcher r9 = kotlinx.coroutines.Dispatchers.getMain()
                    com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity$d$b$a r1 = new com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity$d$b$a
                    com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity r3 = r8.this$0
                    r1.<init>(r3, r2)
                    r8.label = r6
                    java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r9, r1, r8)
                    if (r8 != r0) goto L_0x005f
                    return r0
                L_0x005f:
                    kotlin.Unit r8 = kotlin.Unit.INSTANCE
                    return r8
                L_0x0062:
                    com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity r9 = r8.this$0
                    r8.label = r5
                    java.lang.Object r9 = com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity.k0(r9, r8)
                    if (r9 != r0) goto L_0x006d
                    return r0
                L_0x006d:
                    com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity r9 = r8.this$0
                    r8.label = r4
                    java.lang.Object r9 = com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity.j0(r9, r8)
                    if (r9 != r0) goto L_0x0078
                    return r0
                L_0x0078:
                    kotlinx.coroutines.MainCoroutineDispatcher r9 = kotlinx.coroutines.Dispatchers.getMain()
                    com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity$d$b$b r1 = new com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity$d$b$b
                    com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity r4 = r8.this$0
                    r1.<init>(r4, r2)
                    r8.label = r3
                    java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r9, r1, r8)
                    if (r8 != r0) goto L_0x008c
                    return r0
                L_0x008c:
                    kotlin.Unit r8 = kotlin.Unit.INSTANCE
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity.d.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(EditorIntroActivity editorIntroActivity, String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.this$0 = editorIntroActivity;
            this.$invoker = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.this$0, this.$invoker, continuation);
            dVar.L$0 = obj;
            return dVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:24:0x00a7  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x00bd  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
            // Method dump skipped, instructions count: 235
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: EditorIntroActivity.kt */
    /* loaded from: classes11.dex */
    public static final class e extends Lambda implements Function0<ubm> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ubm invoke() {
            return new ubm();
        }
    }

    /* compiled from: EditorIntroActivity.kt */
    /* loaded from: classes11.dex */
    public static final class f implements oom {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ EditorIntroActivity f15703a;

        /* compiled from: EditorIntroActivity.kt */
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

        public f(EditorIntroActivity editorIntroActivity) {
            this.f15703a = editorIntroActivity;
        }

        @Override // com.oplus.aiunit.vision.oom
        public final void a(mom mom) {
            int i = EditorIntroActivity.P;
            this.f15703a.l0().e(mom);
        }

        @Override // com.oplus.aiunit.vision.oom
        public final void onError(int i) {
            kg8.s("EditorIntroActivity", 3, null, new a(i), 4);
            int i2 = EditorIntroActivity.P;
            this.f15703a.l0().b();
        }

        @Override // com.oplus.aiunit.vision.oom
        public final void onFinish() {
            int i = EditorIntroActivity.P;
            this.f15703a.l0().b();
        }

        @Override // com.oplus.aiunit.vision.oom
        public final void onProgress(int i) {
            int i2 = EditorIntroActivity.P;
            this.f15703a.l0().h = i;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0066, code lost:
        if (r1 == null) goto L_0x0068;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0168  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object i0(com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity r25, kotlin.coroutines.Continuation r26) {
        /*
        // Method dump skipped, instructions count: 366
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity.i0(com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0034  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object j0(com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity r6, kotlin.coroutines.Continuation r7) {
        /*
            r6.getClass()
            boolean r0 = r7 instanceof com.oplus.gallery.videoeditorpage.video.app.b
            if (r0 == 0) goto L_0x0016
            r0 = r7
            com.oplus.gallery.videoeditorpage.video.app.b r0 = (com.oplus.gallery.videoeditorpage.video.app.b) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            com.oplus.gallery.videoeditorpage.video.app.b r0 = new com.oplus.gallery.videoeditorpage.video.app.b
            r0.<init>(r6, r7)
        L_0x001b:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            kotlin.ResultKt.throwOnFailure(r7)
            goto L_0x007f
        L_0x002c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0034:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.String r7 = r6.m0()
            r2 = 0
            if (r7 == 0) goto L_0x0050
            java.lang.String r4 = "gallery_export_olive"
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r4)
            if (r4 != 0) goto L_0x004e
            java.lang.String r4 = "gallery_wallpaper"
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r4)
            if (r7 == 0) goto L_0x0050
        L_0x004e:
            r7 = r3
            goto L_0x0051
        L_0x0050:
            r7 = r2
        L_0x0051:
            if (r7 != 0) goto L_0x007f
            com.oplus.aiunit.vision.ch6 r6 = r6.A
            if (r6 == 0) goto L_0x007f
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline r6 = r6.t()
            if (r6 == 0) goto L_0x007f
            com.oplus.aiunit.vision.spa r6 = r6.getVideoTrack(r2)
            if (r6 == 0) goto L_0x007f
            com.oplus.aiunit.vision.d6a r6 = r6.O3(r2)
            if (r6 == 0) goto L_0x007f
            boolean r7 = r6 instanceof com.oplus.aiunit.vision.brc
            if (r7 == 0) goto L_0x0070
            com.oplus.aiunit.vision.brc r6 = (com.oplus.aiunit.vision.brc) r6
            goto L_0x0071
        L_0x0070:
            r6 = 0
        L_0x0071:
            if (r6 == 0) goto L_0x007f
            com.oplus.aiunit.vision.xmm r7 = com.oplus.aiunit.vision.xmm.f12190a
            long r4 = (long) r2
            r0.label = r3
            java.lang.Object r6 = r7.b(r6, r4, r0)
            if (r6 != r1) goto L_0x007f
            goto L_0x0081
        L_0x007f:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x0081:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity.j0(com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [com.oplus.aiunit.vision.jla, com.oplus.aiunit.vision.xk6, T] */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object k0(com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity r6, kotlin.coroutines.Continuation r7) {
        /*
            r6.getClass()
            boolean r0 = r7 instanceof com.oplus.gallery.videoeditorpage.video.app.c
            if (r0 == 0) goto L_0x0016
            r0 = r7
            com.oplus.gallery.videoeditorpage.video.app.c r0 = (com.oplus.gallery.videoeditorpage.video.app.c) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            com.oplus.gallery.videoeditorpage.video.app.c r0 = new com.oplus.gallery.videoeditorpage.video.app.c
            r0.<init>(r6, r7)
        L_0x001b:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x004b
            if (r2 == r4) goto L_0x0043
            if (r2 != r3) goto L_0x003b
            java.lang.Object r6 = r0.L$2
            com.oplus.gallery.videoeditorpage.video.app.c r6 = (com.oplus.gallery.videoeditorpage.video.app.c) r6
            java.lang.Object r6 = r0.L$1
            kotlin.jvm.internal.Ref$ObjectRef r6 = (kotlin.jvm.internal.Ref.ObjectRef) r6
            java.lang.Object r0 = r0.L$0
            com.oplus.aiunit.vision.ch6 r0 = (com.oplus.aiunit.vision.ch6) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L_0x00a6
        L_0x003b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0043:
            java.lang.Object r6 = r0.L$0
            com.oplus.aiunit.vision.ch6 r6 = (com.oplus.aiunit.vision.ch6) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L_0x0069
        L_0x004b:
            kotlin.ResultKt.throwOnFailure(r7)
            com.oplus.aiunit.vision.ch6 r6 = r6.A
            if (r6 == 0) goto L_0x00b1
            kotlinx.coroutines.Dispatchers r7 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.MainCoroutineDispatcher r7 = com.oplus.aiunit.vision.tfj.i(r7)
            com.oplus.aiunit.vision.wk6 r2 = new com.oplus.aiunit.vision.wk6
            r5 = 0
            r2.<init>(r6, r5)
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L_0x0069
            goto L_0x00b3
        L_0x0069:
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r0
            r0.label = r3
            kotlinx.coroutines.CancellableContinuationImpl r2 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r0)
            r2.<init>(r3, r4)
            r2.initCancellability()
            com.oplus.aiunit.vision.xk6 r3 = new com.oplus.aiunit.vision.xk6
            r3.<init>(r2)
            r7.element = r3
            r6.a(r3)
            com.oplus.aiunit.vision.yk6 r3 = new com.oplus.aiunit.vision.yk6
            r3.<init>(r6, r7)
            r2.invokeOnCancellation(r3)
            java.lang.Object r2 = r2.getResult()
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r3) goto L_0x00a1
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)
        L_0x00a1:
            if (r2 != r1) goto L_0x00a4
            goto L_0x00b3
        L_0x00a4:
            r0 = r6
            r6 = r7
        L_0x00a6:
            T r6 = r6.element
            com.oplus.aiunit.vision.jla r6 = (com.oplus.aiunit.vision.jla) r6
            if (r6 == 0) goto L_0x00b1
            java.util.ArrayList r7 = r0.d
            r7.remove(r6)
        L_0x00b1:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x00b3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity.k0(com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R$anim.business_lib_open_slide_enter_no_alpha, 0);
    }

    public final e0b l0() {
        return (e0b) this.E.getValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0011, code lost:
        if (r0 == null) goto L_0x0013;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String m0() {
        /*
            r3 = this;
            com.oplus.gallery.videoeditorpage.video.invoker.InvokerManager r0 = r3.B
            if (r0 == 0) goto L_0x0013
            android.content.Intent r1 = r3.getIntent()
            java.lang.String r2 = "getIntent(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            android.content.Intent r0 = r0.x(r1)
            if (r0 != 0) goto L_0x0017
        L_0x0013:
            android.content.Intent r0 = r3.getIntent()
        L_0x0017:
            java.lang.String r3 = "invoker"
            java.lang.String r3 = com.oplus.aiunit.vision.p7b.g(r0, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity.m0():java.lang.String");
    }

    @MainThread
    public final void n0() {
        tgn.e.a().h();
        n7h.f7473a.getClass();
        n7h.b().clear();
        n7h.c = 0;
        xmm.f12190a.getClass();
        xmm.h();
        VideoEditorTrackerHelper.f();
        Job job = this.C;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.C = null;
        Job job2 = this.D;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.D = null;
        ch6 ch6 = this.A;
        if (ch6 != null) {
            ch6.q0(hashCode());
        }
        e6b.b().a("data_timeline");
        l0().a(false);
        ch6 ch62 = this.A;
        if (ch62 != null) {
            ch62.P();
        }
        dh6.c();
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        kg8.c("EditorIntroActivity", 3, new c(i, i2));
        InvokerManager invokerManager = this.B;
        boolean z = false;
        if (invokerManager != null && invokerManager.s()) {
            z = true;
        }
        if (z) {
            setResult(-1, intent);
            finish();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        a0();
        l0().a(false);
        finish();
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        String m0 = m0();
        if (!Intrinsics.areEqual(m0, "fileEncryption") || bundle == null || !(!new mt(0).b().isEmpty())) {
            l0().f(true, Long.valueOf(p7b.e(getIntent(), "start_time_millis", 0)));
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new d(this, m0, null), 3, null);
            return;
        }
        kg8.K("EditorIntroActivity", "[onCreate] finish it for uiMode change", null);
        setResult(-1, null);
        finish();
    }
}
