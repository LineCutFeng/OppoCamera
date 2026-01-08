package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.etk;
import com.oplus.aiunit.vision.vvg;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.apache.commons.io.FilenameUtils;

/* compiled from: PhotoSlotLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class wwg extends Lambda implements Function1<vvg.c, Unit> {
    final /* synthetic */ t7l $reply;
    final /* synthetic */ vvg this$0;

    /* compiled from: PhotoSlotLoadingProxy.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoSlotLoadingProxy$shouldPrepareThumbnail$1$1$1", f = "PhotoSlotLoadingProxy.kt", i = {0, 0}, l = {EventType.SCENE_MODE_DOWNLOAD}, m = "invokeSuspend", n = {"$this$launch", "newDrawable"}, s = {"L$0", "L$3"})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Drawable $drawable;
        final /* synthetic */ PhotoItemViewData $itemViewData;
        final /* synthetic */ t7l $reply;
        final /* synthetic */ vvg.c $this_watchReplyMethod;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ vvg this$0;

        /* compiled from: PhotoSlotLoadingProxy.kt */
        /* renamed from: com.oplus.aiunit.vision.wwg$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0542a extends Lambda implements Function0<String> {
            final /* synthetic */ PhotoItemViewData $itemViewData;
            final /* synthetic */ t7l $reply;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0542a(t7l t7l, PhotoItemViewData photoItemViewData) {
                super(0);
                this.$reply = t7l;
                this.$itemViewData = photoItemViewData;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "shouldPrepareThumbnail.finish." + this.$reply.f10242a.b + FilenameUtils.EXTENSION_SEPARATOR + this.$itemViewData.f();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Drawable drawable, vvg vvg, t7l t7l, vvg.c cVar, PhotoItemViewData photoItemViewData, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$drawable = drawable;
            this.this$0 = vvg;
            this.$reply = t7l;
            this.$this_watchReplyMethod = cVar;
            this.$itemViewData = photoItemViewData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.$drawable, this.this$0, this.$reply, this.$this_watchReplyMethod, this.$itemViewData, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:16:0x0074  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 1
                if (r1 == 0) goto L_0x0027
                if (r1 != r2) goto L_0x001f
                java.lang.Object r0 = r7.L$3
                android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
                java.lang.Object r1 = r7.L$2
                com.oplus.aiunit.vision.vvg r1 = (com.oplus.aiunit.vision.vvg) r1
                java.lang.Object r2 = r7.L$1
                com.oplus.aiunit.vision.t7l r2 = (com.oplus.aiunit.vision.t7l) r2
                java.lang.Object r3 = r7.L$0
                kotlinx.coroutines.CoroutineScope r3 = (kotlinx.coroutines.CoroutineScope) r3
                kotlin.ResultKt.throwOnFailure(r8)
                goto L_0x0067
            L_0x001f:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L_0x0027:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.L$0
                kotlinx.coroutines.CoroutineScope r8 = (kotlinx.coroutines.CoroutineScope) r8
                com.oplus.aiunit.vision.wwg$a$a r1 = new com.oplus.aiunit.vision.wwg$a$a
                com.oplus.aiunit.vision.t7l r3 = r7.$reply
                com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r4 = r7.$itemViewData
                r1.<init>(r3, r4)
                com.oplus.aiunit.vision.qi8.e(r1)
                android.graphics.drawable.Drawable r1 = r7.$drawable
                r3 = 0
                if (r1 == 0) goto L_0x0072
                com.oplus.aiunit.vision.t7l r4 = r7.$reply
                com.oplus.aiunit.vision.vvg r5 = r7.this$0
                com.oplus.gallery.photopager.d r6 = r4.f10242a
                r6.v(r3)
                com.oplus.aiunit.vision.vvg$e r3 = com.oplus.aiunit.vision.vvg.e.PREPARE_THUMBNAIL
                r5.getClass()
                com.oplus.aiunit.vision.vvg.z(r3, r4)
                com.oplus.aiunit.vision.vvg.p(r5, r4)
                r7.L$0 = r8
                r7.L$1 = r4
                r7.L$2 = r5
                r7.L$3 = r1
                r7.label = r2
                java.lang.Object r8 = com.oplus.aiunit.vision.vvg.e(r5, r4, r1, r7)
                if (r8 != r0) goto L_0x0064
                return r0
            L_0x0064:
                r0 = r1
                r2 = r4
                r1 = r5
            L_0x0067:
                r1.getClass()
                com.oplus.aiunit.vision.vvg.B(r2, r0)
                r2.e()
                kotlin.Unit r3 = kotlin.Unit.INSTANCE
            L_0x0072:
                if (r3 != 0) goto L_0x007c
                com.oplus.aiunit.vision.t7l r8 = r7.$reply
                java.lang.String r0 = "reply.failure.load_failed"
                r8.b(r0)
            L_0x007c:
                com.oplus.aiunit.vision.vvg r8 = r7.this$0
                com.oplus.aiunit.vision.t7l r0 = r7.$reply
                com.oplus.gallery.photopager.d r0 = r0.f10242a
                java.lang.String r1 = "shouldPrepareThumbnail"
                com.oplus.aiunit.vision.vvg.o(r8, r0, r1)
                com.oplus.aiunit.vision.vvg$c r7 = r7.$this_watchReplyMethod
                r7.a()
                com.oplus.aiunit.vision.qi8.g()
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wwg.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ t7l $reply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(t7l t7l) {
            super(0);
            this.$reply = t7l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return kj1.a(new StringBuilder("[shouldPrepareThumbnail] no viewData from replay("), this.$reply.f10242a.b, ')');
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wwg(vvg vvg, t7l t7l) {
        super(1);
        this.this$0 = vvg;
        this.$reply = t7l;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$1(vvg vvg, t7l t7l, vvg.c cVar, PhotoItemViewData photoItemViewData, Drawable drawable) {
        f5m f5m;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(vvg, "this$0");
        Intrinsics.checkNotNullParameter(t7l, "$reply");
        Intrinsics.checkNotNullParameter(cVar, "$this_watchReplyMethod");
        Intrinsics.checkNotNullParameter(photoItemViewData, "$itemViewData");
        if (drawable instanceof f5m) {
            f5m = (f5m) drawable;
        } else {
            f5m = null;
        }
        if (!(f5m == null || (bitmap = f5m.c) == null)) {
            bitmap.prepareToDraw();
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(vvg.b, Dispatchers.getMain().getImmediate(), null, new a(drawable, vvg, t7l, cVar, photoItemViewData, null), 2, null);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(vvg.c cVar) {
        invoke(cVar);
        return Unit.INSTANCE;
    }

    public final void invoke(vvg.c cVar) {
        etb etb;
        Intrinsics.checkNotNullParameter(cVar, "$this$watchReplyMethod");
        vvg.p(this.this$0, this.$reply);
        vvg vvg = this.this$0;
        t7l t7l = this.$reply;
        vvg.getClass();
        PhotoItemViewData photoItemViewData = vvg.s(t7l).b;
        String str = null;
        if (photoItemViewData == null) {
            vvg vvg2 = this.this$0;
            t7l t7l2 = this.$reply;
            vvg2.getClass();
            kg8.P("PhotoSlotLoadingProxy", null, new b(t7l2), 2);
            t7l2.b("reply.failure.invalid_data");
            cVar.a();
            return;
        }
        this.this$0.q(this.$reply, photoItemViewData);
        int n = this.this$0.b.E().n(photoItemViewData.d);
        tjf E = this.this$0.b.E();
        etk.b bVar = new etk.b(3, n);
        vvg vvg3 = this.this$0;
        t7l t7l3 = this.$reply;
        vvg3.getClass();
        PhotoItemViewData photoItemViewData2 = vvg.s(t7l3).b;
        boolean z = false;
        boolean z2 = true;
        if (photoItemViewData2 == null) {
            etb = new etb((tpm) null, false, 7);
        } else {
            PhotoViewModel photoViewModel = vvg3.b;
            PhotoInputArgumentsViewModel.c value = photoViewModel.J().n.getValue();
            boolean z3 = value != null && value.H;
            if (photoItemViewData2.a() == PhotoItemViewData.ContentQuality.LOW && !z3) {
                z = true;
            }
            tpm tpm = new tpm(new awg(vvg3));
            boolean o = photoViewModel.C().o(photoItemViewData2.d);
            if (z) {
                etb = new etb(15.0f, tpm, o);
            } else {
                etb = new etb(tpm, o, 1);
            }
        }
        tjf.t(E, photoItemViewData, bVar, etb, new tv5(cVar, this.this$0, photoItemViewData, this.$reply) { // from class: com.oplus.aiunit.vision.vwg

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ vvg f11447a;
            public final /* synthetic */ t7l b;
            public final /* synthetic */ vvg.c c;
            public final /* synthetic */ PhotoItemViewData d;

            {
                this.f11447a = r2;
                this.b = r4;
                this.c = r1;
                this.d = r3;
            }

            @Override // com.oplus.aiunit.vision.tv5
            public final void a(Drawable drawable) {
                wwg.invoke$lambda$1(this.f11447a, this.b, this.c, this.d, drawable);
            }
        }, 20);
        vvg vvg4 = this.this$0;
        t7l t7l4 = this.$reply;
        PhotoViewModel photoViewModel2 = vvg4.b;
        PhotoInputArgumentsViewModel.c value2 = photoViewModel2.J().n.getValue();
        if (value2 != null) {
            z2 = value2.x;
        }
        PhotoInputArgumentsViewModel.DataSource value3 = photoViewModel2.J().f.getValue();
        if (value3 != null) {
            str = value3.c;
        }
        if (Intrinsics.areEqual(photoItemViewData.c, str) && z2) {
            MutableLiveData<PhotoPageManagementViewModel.PageTransitionState> mutableLiveData = photoViewModel2.S().C;
            PhotoPageManagementViewModel.PageTransitionState pageTransitionState = PhotoPageManagementViewModel.PageTransitionState.PRESENTED;
            hxg hxg = new hxg(vvg4, photoItemViewData, t7l4);
            Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
            LifecycleOwner lifecycleOwner = vvg4.f11432a;
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(hxg, TrackHelper.KEY_ACTION_NAME);
            bd2.e(mutableLiveData, lifecycleOwner, new mob(pageTransitionState, hxg));
        }
    }
}
