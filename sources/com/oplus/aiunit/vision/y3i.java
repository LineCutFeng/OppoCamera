package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import com.oplus.gallery.framework.abilities.watermark.file.PrivacyWatermarkEditableState;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem;
import java.util.HashSet;
import java.util.List;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PrivacyWatermarkFuncFactory.kt */
@SourceDebugExtension({"SMAP\nPrivacyWatermarkFuncFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivacyWatermarkFuncFactory.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/factory/PrivacyWatermarkFuncFactory\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,128:1\n29#2:129\n81#3:130\n*S KotlinDebug\n*F\n+ 1 PrivacyWatermarkFuncFactory.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/factory/PrivacyWatermarkFuncFactory\n*L\n46#1:129\n46#1:130\n*E\n"})
/* loaded from: classes8.dex */
public final class y3i extends pl {

    /* renamed from: a  reason: collision with root package name */
    public final PhotoViewModel f12391a;
    public final boolean b = bq4.e("feature_is_support_privacy_watermark", false, 6);
    public final cja c;

    /* compiled from: PrivacyWatermarkFuncFactory.kt */
    /* loaded from: classes8.dex */
    public final class a extends rl {
        public final qlc e;
        public final String f = "PrivacyWatermarkTask";
        public final List<FuncItem> g = CollectionsKt.listOf(new FuncItem.l(FuncItem.State.UNDETECTED));
        public final /* synthetic */ y3i h;

        /* compiled from: PrivacyWatermarkFuncFactory.kt */
        /* renamed from: com.oplus.aiunit.vision.y3i$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0580a extends Lambda implements Function0<String> {
            final /* synthetic */ long $time;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0580a(long j) {
                super(0);
                this.$time = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return gg8.a(SystemClock.elapsedRealtime(), this.$time, new StringBuilder("onDetect cost:"));
            }
        }

        public a(y3i y3i, qlc qlc) {
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            this.h = y3i;
            this.e = qlc;
        }

        @Override // com.oplus.aiunit.vision.s6f
        public final String a() {
            return this.f;
        }

        @Override // com.oplus.aiunit.vision.rl
        public final List<FuncItem> e() {
            return this.g;
        }

        @Override // com.oplus.aiunit.vision.rl
        public final List<FuncItem> g() {
            PrivacyWatermarkEditableState privacyWatermarkEditableState;
            FuncItem.l lVar;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            j63 j63 = j63.f5769a;
            j63.b();
            HashSet<Integer> hashSet = j63.i;
            boolean isEmpty = hashSet.isEmpty();
            y3i y3i = this.h;
            if (isEmpty) {
                tjb.f().j(y3i.f12391a.getContext(), false);
                j63.b();
            }
            cja cja = y3i.c;
            if (cja != null) {
                privacyWatermarkEditableState = cja.X7(this.e, hashSet);
            } else {
                privacyWatermarkEditableState = null;
            }
            if (privacyWatermarkEditableState == PrivacyWatermarkEditableState.EDITABLE) {
                lVar = new FuncItem.l(FuncItem.State.SUPPORTED);
            } else {
                lVar = new FuncItem.l(FuncItem.State.UNSUPPORTED);
            }
            List<FuncItem> listOf = CollectionsKt.listOf(lVar);
            kg8.c(this.f, 3, new C0580a(elapsedRealtime));
            return listOf;
        }
    }

    /* compiled from: PrivacyWatermarkFuncFactory.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12392a;

        static {
            int[] iArr = new int[PrivacyWatermarkEditableState.values().length];
            try {
                iArr[PrivacyWatermarkEditableState.UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PrivacyWatermarkEditableState.EDITABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f12392a = iArr;
        }
    }

    /* compiled from: PrivacyWatermarkFuncFactory.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ qlc $mediaItem;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(qlc qlc) {
            super(0);
            this.$mediaItem = qlc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getFromCache. Skip privacy watermark detect while from camera. id=" + this.$mediaItem.F();
        }
    }

    /* compiled from: PrivacyWatermarkFuncFactory.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.funcRecommend.factory.PrivacyWatermarkFuncFactory$release$1", f = "PrivacyWatermarkFuncFactory.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ y3i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(y3i y3i, Continuation<? super d> continuation) {
            super(2, continuation);
            this.this$0 = y3i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                cja cja = this.this$0.c;
                if (cja != null) {
                    cja.close();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public y3i(PhotoViewModel photoViewModel) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        this.f12391a = photoViewModel;
        Context applicationContext = photoViewModel.getContext().getApplicationContext();
        u3i u3i = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(aqa.class);
        } else {
            autoCloseable = null;
        }
        aqa aqa = (aqa) autoCloseable;
        this.c = aqa != null ? aqa.u3() : u3i;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0038  */
    @Override // com.oplus.aiunit.vision.pl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem> a(com.oplus.aiunit.vision.qlc r7) {
        /*
            r6 = this;
            java.lang.String r0 = "mediaItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r6.b
            if (r0 == 0) goto L_0x00a1
            com.oplus.aiunit.vision.sp4 r0 = com.oplus.aiunit.vision.sp4.f10029a
            r0.getClass()
            boolean r0 = com.oplus.aiunit.vision.sp4.a(r7)
            r1 = 1
            java.lang.String r2 = "PrivacyWatermarkFuncFactory"
            r3 = 3
            if (r0 != 0) goto L_0x0019
            goto L_0x0032
        L_0x0019:
            com.oplus.aiunit.vision.fue r0 = r7.b
            boolean r0 = com.oplus.aiunit.vision.qf0.c(r0)
            if (r0 == 0) goto L_0x0027
            com.oplus.aiunit.vision.z3i r0 = com.oplus.aiunit.vision.z3i.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r2, r3, r0)
            goto L_0x0032
        L_0x0027:
            boolean r0 = r7.T()
            if (r0 == 0) goto L_0x0034
            com.oplus.aiunit.vision.a4i r0 = com.oplus.aiunit.vision.a4i.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r2, r3, r0)
        L_0x0032:
            r0 = 0
            goto L_0x0035
        L_0x0034:
            r0 = r1
        L_0x0035:
            if (r0 != 0) goto L_0x0038
            goto L_0x00a1
        L_0x0038:
            r0 = 0
            com.oplus.aiunit.vision.cja r4 = r6.c
            if (r4 == 0) goto L_0x0042
            com.oplus.gallery.framework.abilities.watermark.file.PrivacyWatermarkEditableState r4 = r4.G8(r7)
            goto L_0x0043
        L_0x0042:
            r4 = r0
        L_0x0043:
            if (r4 != 0) goto L_0x0047
            r4 = -1
            goto L_0x004f
        L_0x0047:
            int[] r5 = com.oplus.aiunit.vision.y3i.b.f12392a
            int r4 = r4.ordinal()
            r4 = r5[r4]
        L_0x004f:
            if (r4 == r1) goto L_0x0064
            r1 = 2
            if (r4 == r1) goto L_0x005c
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$l r1 = new com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$l
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$State r4 = com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem.State.UNSUPPORTED
            r1.<init>(r4)
            goto L_0x006b
        L_0x005c:
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$l r1 = new com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$l
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$State r4 = com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem.State.SUPPORTED
            r1.<init>(r4)
            goto L_0x006b
        L_0x0064:
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$l r1 = new com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$l
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$State r4 = com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem.State.UNDETECTED
            r1.<init>(r4)
        L_0x006b:
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$State r4 = r1.f14600a
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$State r5 = com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem.State.UNDETECTED
            if (r4 != r5) goto L_0x009c
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r6 = r6.f12391a
            com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel r6 = r6.J()
            androidx.lifecycle.MutableLiveData<com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$c> r6 = r6.n
            java.lang.Object r6 = r6.getValue()
            com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$c r6 = (com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel.c) r6
            if (r6 == 0) goto L_0x0083
            java.lang.String r0 = r6.C
        L_0x0083:
            java.lang.String r6 = "camera"
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 == 0) goto L_0x009c
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$State r6 = com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem.State.UNSUPPORTED
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r1.f14600a = r6
            com.oplus.aiunit.vision.y3i$c r6 = new com.oplus.aiunit.vision.y3i$c
            r6.<init>(r7)
            com.oplus.aiunit.vision.kg8.c(r2, r3, r6)
        L_0x009c:
            java.util.List r6 = kotlin.collections.CollectionsKt.listOf(r1)
            return r6
        L_0x00a1:
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$l r6 = new com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$l
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$State r7 = com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem.State.UNSUPPORTED
            r6.<init>(r7)
            java.util.List r6 = kotlin.collections.CollectionsKt.listOf(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.y3i.a(com.oplus.aiunit.vision.qlc):java.util.List");
    }

    @Override // com.oplus.aiunit.vision.pl
    public final rl b(Bitmap bitmap, qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return new a(this, qlc);
    }

    @Override // com.oplus.aiunit.vision.pl
    public final void c() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new d(this, null), 2, null);
    }
}
