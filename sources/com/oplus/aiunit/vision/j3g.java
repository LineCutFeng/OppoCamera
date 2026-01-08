package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.IdRes;
import androidx.annotation.VisibleForTesting;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.transition.InvokeFrom;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuActionRule$getUnlockReceiver$1;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoMenuActionRule.kt */
@SourceDebugExtension({"SMAP\nPhotoMenuActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuActionRule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,538:1\n1#2:539\n*E\n"})
/* loaded from: classes8.dex */
public abstract class j3g {

    /* renamed from: a  reason: collision with root package name */
    public final String f5737a;
    public final int b;
    public final PhotoViewModel c;
    public final int[] d;
    public final oxc e;
    public final Lazy f;
    public Function0<Unit> g;
    public PhotoMenuActionRule$getUnlockReceiver$1 h;
    public final mdi i;
    public Bundle j;

    /* compiled from: PhotoMenuActionRule.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuActionRule$onTransformFormatActionResult$2", f = "PhotoMenuActionRule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nPhotoMenuActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuActionRule$onTransformFormatActionResult$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,538:1\n1#2:539\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseFragment $fragment;
        final /* synthetic */ Function0<Unit> $onDone;
        final /* synthetic */ fue $resultItemPath;
        final /* synthetic */ Uri $resultItemUri;
        final /* synthetic */ fue $resultSetPath;
        int label;
        final /* synthetic */ j3g this$0;

        /* compiled from: PhotoMenuActionRule.kt */
        @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuActionRule$onTransformFormatActionResult$2$1", f = "PhotoMenuActionRule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.j3g$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0261a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ BaseFragment $fragment;
            final /* synthetic */ Function0<String> $logMsgFun;
            final /* synthetic */ Function0<Unit> $onDone;
            final /* synthetic */ Uri $resultItemUri;
            final /* synthetic */ fue $resultSetPath;
            final /* synthetic */ int $targetFocusHint;
            final /* synthetic */ fue $targetItemPath;
            int label;
            final /* synthetic */ j3g this$0;

            /* compiled from: PhotoMenuActionRule.kt */
            @SourceDebugExtension({"SMAP\nPhotoMenuActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuActionRule$onTransformFormatActionResult$2$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,538:1\n1#2:539\n*E\n"})
            /* renamed from: com.oplus.aiunit.vision.j3g$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0262a extends Lambda implements Function0<Unit> {
                final /* synthetic */ BaseFragment $fragment;
                final /* synthetic */ Function0<String> $logMsgFun;
                final /* synthetic */ Function0<Unit> $onDone;
                final /* synthetic */ Uri $resultItemUri;
                final /* synthetic */ fue $resultSetPath;
                final /* synthetic */ int $targetFocusHint;
                final /* synthetic */ fue $targetItemPath;
                final /* synthetic */ j3g this$0;

                /* compiled from: PhotoMenuActionRule.kt */
                /* renamed from: com.oplus.aiunit.vision.j3g$a$a$a$a  reason: collision with other inner class name */
                /* loaded from: classes8.dex */
                public static final class C0263a extends Lambda implements Function0<String> {
                    final /* synthetic */ Function0<String> $logMsgFun;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C0263a(Function0<String> function0) {
                        super(0);
                        this.$logMsgFun = function0;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "[onTransformFormatActionResult] notifyChangeFocusHint: " + this.$logMsgFun.invoke();
                    }
                }

                /* compiled from: PhotoMenuActionRule.kt */
                /* renamed from: com.oplus.aiunit.vision.j3g$a$a$a$b */
                /* loaded from: classes8.dex */
                public static final class b extends Lambda implements Function0<String> {
                    final /* synthetic */ Function0<String> $logMsgFun;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public b(Function0<String> function0) {
                        super(0);
                        this.$logMsgFun = function0;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "[onTransformFormatActionResult] need goto new photoPage, but modelType not found, " + this.$logMsgFun.invoke();
                    }
                }

                /* compiled from: PhotoMenuActionRule.kt */
                /* renamed from: com.oplus.aiunit.vision.j3g$a$a$a$c */
                /* loaded from: classes8.dex */
                public static final class c extends Lambda implements Function0<String> {
                    final /* synthetic */ Function0<String> $logMsgFun;
                    final /* synthetic */ String $targetModelType;
                    final /* synthetic */ fue $targetSetPath;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public c(Function0<String> function0, fue fue, String str) {
                        super(0);
                        this.$logMsgFun = function0;
                        this.$targetSetPath = fue;
                        this.$targetModelType = str;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "[onTransformFormatActionResult] startByStack: " + this.$logMsgFun.invoke() + ", targetSetPath=" + this.$targetSetPath + ", targetModelType=" + this.$targetModelType;
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0262a(int i, j3g j3g, fue fue, Uri uri, fue fue2, Function0<Unit> function0, BaseFragment baseFragment, Function0<String> function02) {
                    super(0);
                    this.$targetFocusHint = i;
                    this.this$0 = j3g;
                    this.$targetItemPath = fue;
                    this.$resultItemUri = uri;
                    this.$resultSetPath = fue2;
                    this.$onDone = function0;
                    this.$fragment = baseFragment;
                    this.$logMsgFun = function02;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    String str;
                    wmc h;
                    String str2 = null;
                    if (this.$targetFocusHint >= 0) {
                        kg8.i("PhotoMenuActionRule", new C0263a(this.$logMsgFun), 2);
                        j3g j3g = this.this$0;
                        int i = this.$targetFocusHint;
                        fue fue = this.$targetItemPath;
                        if (fue != null) {
                            str2 = fue.toString();
                        }
                        PhotoInputArgumentsViewModel.r(j3g.c.J(), i, str2, this.$resultItemUri, null, 8);
                    } else {
                        fue fue2 = this.$resultSetPath;
                        if (fue2 == null) {
                            fue fue3 = this.$targetItemPath;
                            fue2 = fue3 != null ? j45.e(fue3) : null;
                        }
                        if (fue2 == null || (h = j45.h(fue2)) == null) {
                            str = null;
                        } else {
                            y45.f12397a.getClass();
                            str = y45.e(h);
                        }
                        if (str == null || str.length() == 0) {
                            kg8.u("PhotoMenuActionRule", null, new b(this.$logMsgFun), 2);
                            this.$onDone.invoke();
                            return;
                        }
                        kg8.i("PhotoMenuActionRule", new c(this.$logMsgFun, fue2, str), 2);
                        j3g j3g2 = this.this$0;
                        BaseFragment baseFragment = this.$fragment;
                        String fue4 = fue2.toString();
                        fue fue5 = this.$targetItemPath;
                        String fue6 = fue5 != null ? fue5.toString() : null;
                        j3g2.getClass();
                        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
                        Intrinsics.checkNotNullParameter(str, "modelType");
                        int c2 = e65.c(baseFragment.getActivity());
                        pkh pkh = new pkh("router://picture3d/picture_fragment");
                        String str3 = j3g2.f5737a + System.currentTimeMillis();
                        Bundle bundle = new Bundle();
                        bundle.putString("media_model_type", str);
                        bundle.putString("media-set-path", fue4);
                        bundle.putString("media-item-path", fue6);
                        bundle.putString("current_page", "photo_page");
                        bundle.putBoolean("not_display_cshot_btn", true);
                        PhotoViewModel photoViewModel = j3g2.c;
                        PhotoInputArgumentsViewModel.h value = photoViewModel.J().h.getValue();
                        if (value != null) {
                            str2 = value.a();
                        }
                        bundle.putString("navigate_title_text", str2);
                        bundle.putBoolean("display_set_cover_menu", photoViewModel.H().w());
                        Unit unit = Unit.INSTANCE;
                        BaseFragment.D2(baseFragment, null, c2, pkh, str3, null, bundle, null, 81);
                    }
                    this.$onDone.invoke();
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0261a(int i, j3g j3g, fue fue, Uri uri, fue fue2, Function0<Unit> function0, BaseFragment baseFragment, Function0<String> function02, Continuation<? super C0261a> continuation) {
                super(2, continuation);
                this.$targetFocusHint = i;
                this.this$0 = j3g;
                this.$targetItemPath = fue;
                this.$resultItemUri = uri;
                this.$resultSetPath = fue2;
                this.$onDone = function0;
                this.$fragment = baseFragment;
                this.$logMsgFun = function02;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0261a(this.$targetFocusHint, this.this$0, this.$targetItemPath, this.$resultItemUri, this.$resultSetPath, this.$onDone, this.$fragment, this.$logMsgFun, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    qi8.b("PhotoMenuActionRule.onTransformFormatActionResult.notifyChangeFocusHint", new C0262a(this.$targetFocusHint, this.this$0, this.$targetItemPath, this.$resultItemUri, this.$resultSetPath, this.$onDone, this.$fragment, this.$logMsgFun));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0261a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: PhotoMenuActionRule.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ Uri $resultItemUri;
            final /* synthetic */ int $targetFocusHint;
            final /* synthetic */ fue $targetItemPath;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i, fue fue, Uri uri) {
                super(0);
                this.$targetFocusHint = i;
                this.$targetItemPath = fue;
                this.$resultItemUri = uri;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "targetFocusHint=" + this.$targetFocusHint + ", targetItemPath=" + this.$targetItemPath + ", resultItemUri=" + this.$resultItemUri;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(fue fue, Uri uri, j3g j3g, fue fue2, Function0<Unit> function0, BaseFragment baseFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$resultItemPath = fue;
            this.$resultItemUri = uri;
            this.this$0 = j3g;
            this.$resultSetPath = fue2;
            this.$onDone = function0;
            this.$fragment = baseFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$resultItemPath, this.$resultItemUri, this.this$0, this.$resultSetPath, this.$onDone, this.$fragment, continuation);
        }

        /* JADX WARNING: Removed duplicated region for block: B:12:0x0024  */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x0033  */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x003e  */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x0041  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                r18 = this;
                r0 = r18
                kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r0.label
                if (r1 != 0) goto L_0x00c8
                kotlin.ResultKt.throwOnFailure(r19)
                java.lang.String r1 = "PhotoMenuActionRule.onTransformFormatActionResult.targetFocusHint"
                com.oplus.aiunit.vision.qi8.d(r1)
                com.oplus.aiunit.vision.fue r1 = r0.$resultItemPath
                r2 = 0
                if (r1 != 0) goto L_0x0021
                android.net.Uri r1 = r0.$resultItemUri
                if (r1 == 0) goto L_0x001f
                com.oplus.aiunit.vision.fue r1 = com.oplus.aiunit.vision.j45.c(r1, r2)
                goto L_0x0021
            L_0x001f:
                r6 = r2
                goto L_0x0022
            L_0x0021:
                r6 = r1
            L_0x0022:
                if (r6 == 0) goto L_0x002f
                com.oplus.gallery.business_lib.model.data.base.MediaObject r1 = com.oplus.aiunit.vision.j45.g(r6)
                boolean r3 = r1 instanceof com.oplus.aiunit.vision.qlc
                if (r3 == 0) goto L_0x002f
                com.oplus.aiunit.vision.qlc r1 = (com.oplus.aiunit.vision.qlc) r1
                goto L_0x0030
            L_0x002f:
                r1 = r2
            L_0x0030:
                r3 = -1
                if (r1 == 0) goto L_0x003e
                java.lang.String r4 = "mediaItem"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
                com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r4 = new com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData
                r4.<init>(r1, r3)
                goto L_0x003f
            L_0x003e:
                r4 = r2
            L_0x003f:
                if (r4 == 0) goto L_0x0094
                com.oplus.aiunit.vision.j3g r1 = r0.this$0
                com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r1 = r1.c
                com.oplus.gallery.photo_page.viewmodel.dataloading.j r1 = r1.H()
                java.lang.String r5 = "<this>"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r5)
                java.lang.String r5 = "itemViewData"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r5)
                com.oplus.aiunit.vision.v2h r1 = com.oplus.aiunit.vision.e7j.i(r1)
                if (r1 == 0) goto L_0x0094
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r5)
                com.oplus.aiunit.vision.z55<com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData> r1 = r1.f11076a
                kotlin.ranges.IntRange r5 = r1.c
                java.util.Iterator r5 = r5.iterator()
            L_0x0064:
                boolean r7 = r5.hasNext()
                if (r7 == 0) goto L_0x008a
                java.lang.Object r7 = r5.next()
                r8 = r7
                java.lang.Number r8 = (java.lang.Number) r8
                int r8 = r8.intValue()
                java.lang.Object r8 = r1.a(r8)
                com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r8 = (com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData) r8
                if (r8 == 0) goto L_0x0080
                java.lang.String r8 = r8.c
                goto L_0x0081
            L_0x0080:
                r8 = r2
            L_0x0081:
                java.lang.String r9 = r4.c
                boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r8)
                if (r8 == 0) goto L_0x0064
                r2 = r7
            L_0x008a:
                java.lang.Integer r2 = (java.lang.Integer) r2
                if (r2 == 0) goto L_0x0094
                int r1 = r2.intValue()
                r4 = r1
                goto L_0x0095
            L_0x0094:
                r4 = r3
            L_0x0095:
                com.oplus.aiunit.vision.j3g$a$b r11 = new com.oplus.aiunit.vision.j3g$a$b
                android.net.Uri r1 = r0.$resultItemUri
                r11.<init>(r4, r6, r1)
                com.oplus.aiunit.vision.qi8.g()
                com.oplus.aiunit.vision.j3g r1 = r0.this$0
                com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r1 = r1.c
                kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
                kotlinx.coroutines.MainCoroutineDispatcher r13 = r2.getImmediate()
                r14 = 0
                com.oplus.aiunit.vision.j3g$a$a r15 = new com.oplus.aiunit.vision.j3g$a$a
                com.oplus.aiunit.vision.j3g r5 = r0.this$0
                android.net.Uri r7 = r0.$resultItemUri
                com.oplus.aiunit.vision.fue r8 = r0.$resultSetPath
                kotlin.jvm.functions.Function0<kotlin.Unit> r9 = r0.$onDone
                com.oplus.gallery.basebiz.uikit.fragment.BaseFragment r10 = r0.$fragment
                r12 = 0
                r3 = r15
                r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
                r16 = 2
                r17 = 0
                r12 = r1
                kotlinx.coroutines.BuildersKt.launch$default(r12, r13, r14, r15, r16, r17)
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L_0x00c8:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.j3g.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoMenuActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<TrackCallerEntry> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final TrackCallerEntry invoke() {
            return new TrackCallerEntry("picture_fragment", null, null, null, null, 30, null);
        }
    }

    public /* synthetic */ j3g(String str, int i, PhotoViewModel photoViewModel, int[] iArr, int i2) {
        this(str, i, photoViewModel, (i2 & 8) != 0 ? null : iArr, (oxc) null);
    }

    public static void p(j3g j3g, String str, ExtraMap extraMap, Function1 function1, int i) {
        if ((i & 2) != 0) {
            extraMap = null;
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        j3g.getClass();
        Intrinsics.checkNotNullParameter(str, "trackValue");
        h2h a0 = j3g.c.a0();
        a0.o(a0, str, extraMap, function1);
    }

    public final boolean a(PhotoItemViewData photoItemViewData, qlc qlc) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (m65.I(qlc.n())) {
            String str = fue.b(photoItemViewData.c).b;
            Intrinsics.checkNotNullExpressionValue(str, "getSuffix(...)");
            Object unused = BuildersKt__BuildersKt.runBlocking$default(null, new i3g(this, Integer.parseInt(str), booleanRef, null), 1, null);
        }
        if (!booleanRef.element && photoItemViewData.a() == PhotoItemViewData.ContentQuality.HIGH) {
            return false;
        }
        return true;
    }

    @VisibleForTesting(otherwise = 2)
    public abstract void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0);

    public final void c(Function0 function0, boolean z) {
        PhotoItemViewData photoItemViewData;
        boolean z2;
        Intrinsics.checkNotNullParameter(function0, "onDone");
        PhotoViewModel photoViewModel = this.c;
        int g = e7j.g(photoViewModel.H());
        v2h i = e7j.i(photoViewModel.H());
        if (i != null) {
            photoItemViewData = i.a(g);
        } else {
            photoItemViewData = null;
        }
        String str = this.f5737a;
        if (photoItemViewData == null) {
            kg8.o(str, "[execute] error, viewData is null!", null);
            function0.invoke();
            return;
        }
        photoViewModel.H().getClass();
        qlc u = j.u(photoItemViewData);
        if (u == null) {
            kg8.u(str, null, h3g.INSTANCE, 2);
            function0.invoke();
            return;
        }
        kg8.e("PhotoMenuActionRule", "[doAction] Executing menu action for " + photoItemViewData.c + " isLongClicked=" + z, null);
        if (z) {
            d(u, photoItemViewData, function0);
            return;
        }
        if (photoItemViewData.a() != PhotoItemViewData.ContentQuality.HIGH) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (j() || !z2) {
            b(u, photoItemViewData, function0);
            return;
        }
        kg8.c("PhotoMenuActionRule", 3, g3g.INSTANCE);
        kim.g(R$string.base_loading_photo_tip);
        function0.invoke();
    }

    public void d(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        function0.invoke();
    }

    public final String e() {
        String str;
        PhotoInputArgumentsViewModel.DataSource value = this.c.J().f.getValue();
        if (value == null || (str = value.b) == null) {
            return "";
        }
        return str;
    }

    public final String f() {
        String str;
        PhotoInputArgumentsViewModel.DataSource value = this.c.J().f.getValue();
        if (value == null || (str = value.f14604a) == null) {
            return "";
        }
        return str;
    }

    public final String g() {
        InvokeFrom value = this.c.J().e.getValue();
        if (value != null) {
            return value.b;
        }
        return null;
    }

    public final TrackCallerEntry h() {
        return (TrackCallerEntry) this.f.getValue();
    }

    public boolean j() {
        return !(this instanceof x6g);
    }

    public void k(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
    }

    public void l() {
        PhotoMenuActionRule$getUnlockReceiver$1 photoMenuActionRule$getUnlockReceiver$1 = this.h;
        if (photoMenuActionRule$getUnlockReceiver$1 != null) {
            nf2 nf2 = nf2.f7573a;
            Context context = this.c.getContext();
            nf2.getClass();
            nf2.i(context, photoMenuActionRule$getUnlockReceiver$1);
        }
        this.h = null;
    }

    public void m(jj5 jj5) {
        Intrinsics.checkNotNullParameter(jj5, "diffedFocusViewData");
    }

    @VisibleForTesting(otherwise = 4)
    public final void o(BaseFragment baseFragment, Map<String, ? extends Object> map, Function0<Unit> function0) {
        String str;
        fue fue;
        String str2;
        fue fue2;
        Uri uri;
        j3g j3g;
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        Intrinsics.checkNotNullParameter(map, "resultMap");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        Object obj = map.get("media-item-path");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (str != null) {
            fue = fue.b(str);
        } else {
            fue = null;
        }
        Object obj2 = map.get("media-set-path");
        if (obj2 instanceof String) {
            str2 = (String) obj2;
        } else {
            str2 = null;
        }
        if (str2 != null) {
            fue2 = fue.b(str2);
        } else {
            fue2 = null;
        }
        Object obj3 = map.get("media-uri");
        if (obj3 instanceof Uri) {
            uri = (Uri) obj3;
            j3g = this;
        } else {
            j3g = this;
            uri = null;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(j3g.c, Dispatchers.getIO(), null, new a(fue, uri, this, fue2, function0, baseFragment, null), 2, null);
    }

    public final void q(String str) {
        Intrinsics.checkNotNullParameter(str, "trackValue");
        h2h a0 = this.c.a0();
        a0.n(a0, str);
    }

    public j3g(String str, @IdRes int i, PhotoViewModel photoViewModel, int[] iArr, oxc oxc) {
        Intrinsics.checkNotNullParameter(str, "ruleName");
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        this.f5737a = str;
        this.b = i;
        this.c = photoViewModel;
        this.d = iArr;
        this.e = oxc;
        this.f = LazyKt.lazy(b.INSTANCE);
        this.i = new mdi();
    }

    public void n() {
    }

    public void i(int i, int i2, Intent intent) {
    }
}
