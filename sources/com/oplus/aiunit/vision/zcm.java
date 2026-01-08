package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.widget.FloatingTipsView;
import com.oplus.gallery.business_lib.api.IQuestionnaireDM;
import com.oplus.gallery.timelinepage.TimelineTabFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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

/* compiled from: TimelineQuestionView.kt */
@SourceDebugExtension({"SMAP\nTimelineQuestionView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineQuestionView.kt\ncom/oplus/gallery/timelinepage/childview/TimelineQuestionView\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,131:1\n29#2:132\n81#3:133\n*S KotlinDebug\n*F\n+ 1 TimelineQuestionView.kt\ncom/oplus/gallery/timelinepage/childview/TimelineQuestionView\n*L\n62#1:132\n62#1:133\n*E\n"})
/* loaded from: classes10.dex */
public final class zcm {

    /* renamed from: a  reason: collision with root package name */
    public final Fragment f12940a;
    public final tbi b;
    public ViewStub c;
    public FloatingTipsView d;
    public boolean e;

    /* compiled from: TimelineQuestionView.kt */
    @DebugMetadata(c = "com.oplus.gallery.timelinepage.childview.TimelineQuestionView$refreshQuestionnaireFloatingView$1", f = "TimelineQuestionView.kt", i = {0}, l = {75, 77}, m = "invokeSuspend", n = {"activity"}, s = {"L$0"})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;
        final /* synthetic */ zcm this$0;

        /* compiled from: TimelineQuestionView.kt */
        /* renamed from: com.oplus.aiunit.vision.zcm$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0603a extends Lambda implements Function0<String> {
            public static final C0603a INSTANCE = new C0603a();

            public C0603a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "questionnaire module doesn't exit, cancel refreshQuestionnaireFloatingView";
            }
        }

        /* compiled from: TimelineQuestionView.kt */
        @DebugMetadata(c = "com.oplus.gallery.timelinepage.childview.TimelineQuestionView$refreshQuestionnaireFloatingView$1$2", f = "TimelineQuestionView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nTimelineQuestionView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineQuestionView.kt\ncom/oplus/gallery/timelinepage/childview/TimelineQuestionView$refreshQuestionnaireFloatingView$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,131:1\n1#2:132\n*E\n"})
        /* loaded from: classes10.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ FragmentActivity $activity;
            final /* synthetic */ boolean $shouldShowQuestionnaireFloatingView;
            int label;
            final /* synthetic */ zcm this$0;

            /* compiled from: TimelineQuestionView.kt */
            /* renamed from: com.oplus.aiunit.vision.zcm$a$b$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0604a extends Lambda implements Function0<Unit> {
                final /* synthetic */ FragmentActivity $activity;
                final /* synthetic */ boolean $shouldShowQuestionnaireFloatingView;
                final /* synthetic */ zcm this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0604a(zcm zcm, FragmentActivity fragmentActivity, boolean z) {
                    super(0);
                    this.this$0 = zcm;
                    this.$activity = fragmentActivity;
                    this.$shouldShowQuestionnaireFloatingView = z;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    zcm zcm = this.this$0;
                    FragmentActivity fragmentActivity = this.$activity;
                    if (!this.$shouldShowQuestionnaireFloatingView) {
                        zcm.getClass();
                    } else if (!zcm.e) {
                        IQuestionnaireDM.a aVar = new IQuestionnaireDM.a(R$layout.main_timeline_questionnaire_floating_tip_view, R$id.timeline_questionnaire);
                        nxh.d("os_version");
                        nxh.d("app_version");
                        nxh.d("duid");
                        nxh.d("device_brand");
                        nxh.d("language_and_regional_settings");
                        ((IQuestionnaireDM) tn4.c(u6j.b, IQuestionnaireDM.class)).b(fragmentActivity, zcm.f12940a, com.oplus.gallery.timelinepage.R$id.timeline_questionnaire_stub, aVar);
                        zcm.e = true;
                    }
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(zcm zcm, boolean z, FragmentActivity fragmentActivity, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = zcm;
                this.$shouldShowQuestionnaireFloatingView = z;
                this.$activity = fragmentActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.this$0, this.$shouldShowQuestionnaireFloatingView, this.$activity, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ViewGroup.LayoutParams layoutParams;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                ViewStub viewStub;
                FloatingTipsView floatingTipsView;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    qi8.b("requestQuestionnaireData", new C0604a(this.this$0, this.$activity, this.$shouldShowQuestionnaireFloatingView));
                    zcm zcm = this.this$0;
                    Integer num = null;
                    if (zcm.d == null) {
                        View view = zcm.f12940a.getView();
                        if (view != null) {
                            floatingTipsView = (FloatingTipsView) view.findViewById(R$id.timeline_questionnaire);
                        } else {
                            floatingTipsView = null;
                        }
                        zcm.d = floatingTipsView;
                    }
                    boolean z = false;
                    if (this.$shouldShowQuestionnaireFloatingView) {
                        FloatingTipsView floatingTipsView2 = this.this$0.d;
                        if (floatingTipsView2 != null) {
                            floatingTipsView2.setVisibility(0);
                        }
                    } else {
                        FloatingTipsView floatingTipsView3 = this.this$0.d;
                        if (floatingTipsView3 != null) {
                            floatingTipsView3.setVisibility(8);
                        }
                    }
                    zcm zcm2 = this.this$0;
                    if (zcm2.c == null) {
                        View view2 = zcm2.f12940a.getView();
                        if (view2 != null) {
                            viewStub = (ViewStub) view2.findViewById(com.oplus.gallery.timelinepage.R$id.timeline_questionnaire_stub);
                        } else {
                            viewStub = null;
                        }
                        zcm2.c = viewStub;
                    }
                    ViewStub viewStub2 = this.this$0.c;
                    if (viewStub2 != null) {
                        layoutParams = viewStub2.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    } else {
                        marginLayoutParams = null;
                    }
                    if (marginLayoutParams != null) {
                        zcm zcm3 = this.this$0;
                        Integer boxInt = Boxing.boxInt(zcm3.b.b());
                        if (boxInt.intValue() != marginLayoutParams.bottomMargin) {
                            z = true;
                        }
                        if (z) {
                            num = boxInt;
                        }
                        if (num != null) {
                            marginLayoutParams.bottomMargin = num.intValue();
                            ViewStub viewStub3 = zcm3.c;
                            if (viewStub3 != null) {
                                viewStub3.setLayoutParams(marginLayoutParams);
                            }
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

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(zcm zcm, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = zcm;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, kotlin.coroutines.Continuation, java.lang.Object] */
        /* JADX WARNING: Code restructure failed: missing block: B:44:0x00a8, code lost:
            if (r5 == false) goto L_0x00ab;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L_0x0024
                if (r1 == r4) goto L_0x001c
                if (r1 != r3) goto L_0x0014
                kotlin.ResultKt.throwOnFailure(r9)
                goto L_0x00c2
            L_0x0014:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L_0x001c:
                java.lang.Object r1 = r8.L$0
                androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
                kotlin.ResultKt.throwOnFailure(r9)
                goto L_0x005d
            L_0x0024:
                kotlin.ResultKt.throwOnFailure(r9)
                com.oplus.aiunit.vision.zcm r9 = r8.this$0
                androidx.fragment.app.Fragment r9 = r9.f12940a
                androidx.fragment.app.FragmentActivity r1 = r9.getActivity()
                if (r1 != 0) goto L_0x0034
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L_0x0034:
                com.oplus.aiunit.vision.tn4 r9 = com.oplus.aiunit.vision.u6j.b
                java.lang.Class<com.oplus.gallery.business_lib.api.IQuestionnaireDM> r5 = com.oplus.gallery.business_lib.api.IQuestionnaireDM.class
                java.lang.Object r9 = com.oplus.aiunit.vision.tn4.c(r9, r5)
                com.oplus.gallery.business_lib.api.IQuestionnaireDM r9 = (com.oplus.gallery.business_lib.api.IQuestionnaireDM) r9
                boolean r9 = r9.a(r1)
                if (r9 != 0) goto L_0x0050
                com.oplus.aiunit.vision.zcm$a$a r8 = com.oplus.aiunit.vision.zcm.a.C0603a.INSTANCE
                r9 = 4
                java.lang.String r0 = "TimelineQuestionViewProxy"
                r1 = 5
                com.oplus.aiunit.vision.kg8.s(r0, r1, r2, r8, r9)
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L_0x0050:
                r8.L$0 = r1
                r8.label = r4
                r5 = 500(0x1f4, double:2.47E-321)
                java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r5, r8)
                if (r9 != r0) goto L_0x005d
                return r0
            L_0x005d:
                com.oplus.aiunit.vision.zcm r9 = r8.this$0
                com.oplus.aiunit.vision.tbi r5 = r9.b
                boolean r5 = r5.a()
                r6 = 0
                if (r5 == 0) goto L_0x00ab
                boolean r5 = com.oplus.aiunit.vision.vid.d()
                if (r5 == 0) goto L_0x00ab
                androidx.fragment.app.Fragment r9 = r9.f12940a
                androidx.fragment.app.FragmentActivity r9 = r9.getActivity()
                if (r9 == 0) goto L_0x00a7
                android.content.Context r9 = r9.getApplicationContext()
                boolean r5 = r9 instanceof com.oplus.gallery.framework.app.GalleryApplication
                if (r5 == 0) goto L_0x0081
                com.oplus.gallery.framework.app.GalleryApplication r9 = (com.oplus.gallery.framework.app.GalleryApplication) r9
                goto L_0x0082
            L_0x0081:
                r9 = r2
            L_0x0082:
                if (r9 == 0) goto L_0x008b
                java.lang.Class<com.oplus.aiunit.vision.bja> r5 = com.oplus.aiunit.vision.bja.class
                java.lang.AutoCloseable r9 = r9.a(r5)
                goto L_0x008c
            L_0x008b:
                r9 = r2
            L_0x008c:
                com.oplus.aiunit.vision.bja r9 = (com.oplus.aiunit.vision.bja) r9
                if (r9 == 0) goto L_0x00a7
                java.lang.String r5 = "authorize_request_server_update_and_download"
                java.lang.Boolean r5 = r9.A1(r5)     // Catch: all -> 0x00a0
                java.lang.Boolean r7 = java.lang.Boolean.TRUE     // Catch: all -> 0x00a0
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r7)     // Catch: all -> 0x00a0
                kotlin.jdk7.AutoCloseableKt.closeFinally(r9, r2)
                goto L_0x00a8
            L_0x00a0:
                r8 = move-exception
                throw r8     // Catch: all -> 0x00a2
            L_0x00a2:
                r0 = move-exception
                kotlin.jdk7.AutoCloseableKt.closeFinally(r9, r8)
                throw r0
            L_0x00a7:
                r5 = r6
            L_0x00a8:
                if (r5 == 0) goto L_0x00ab
                goto L_0x00ac
            L_0x00ab:
                r4 = r6
            L_0x00ac:
                kotlinx.coroutines.MainCoroutineDispatcher r9 = kotlinx.coroutines.Dispatchers.getMain()
                com.oplus.aiunit.vision.zcm$a$b r5 = new com.oplus.aiunit.vision.zcm$a$b
                com.oplus.aiunit.vision.zcm r6 = r8.this$0
                r5.<init>(r6, r4, r1, r2)
                r8.L$0 = r2
                r8.label = r3
                java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r9, r5, r8)
                if (r8 != r0) goto L_0x00c2
                return r0
            L_0x00c2:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zcm.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public zcm(TimelineTabFragment timelineTabFragment, TimelineTabFragment.l0.a aVar) {
        Intrinsics.checkNotNullParameter(timelineTabFragment, "fragment");
        Intrinsics.checkNotNullParameter(aVar, "config");
        this.f12940a = timelineTabFragment;
        this.b = aVar;
    }

    public final void a() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.f12940a), tfj.b(Dispatchers.INSTANCE), null, new a(this, null), 2, null);
    }
}
