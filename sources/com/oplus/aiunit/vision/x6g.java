package com.oplus.aiunit.vision;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.SurfaceControl;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.ViewModelKt;
import com.meicam.sdk.NvsARFaceContext;
import com.oplus.aiunit.vision.eqa;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.model.config.PhotoEditorType;
import com.oplus.gallery.business_lib.videoedit.VideoEditSpecHelper;
import com.oplus.gallery.business_lib.videoedit.j;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.foundation.util.multiprocess.ITransBitmap;
import com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController;
import com.oplus.gallery.framework.abilities.hardware.f;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.a;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.e;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.tbluniformeditor.plugins.imagereplace.constvalue.Const;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoMenuEditActionRule.kt */
@SourceDebugExtension({"SMAP\nPhotoMenuEditActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuEditActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuEditActionRule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n+ 4 Timing.kt\nkotlin/system/TimingKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 6 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1799:1\n1#2:1800\n127#3:1801\n127#3:1811\n17#4,5:1802\n22#4:1810\n50#5:1807\n29#5:1808\n50#5:1812\n29#5:1813\n81#6:1809\n81#6:1814\n*S KotlinDebug\n*F\n+ 1 PhotoMenuEditActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuEditActionRule\n*L\n1051#1:1801\n1224#1:1811\n1146#1:1802,5\n1146#1:1810\n1162#1:1807\n1162#1:1808\n1375#1:1812\n1375#1:1813\n1162#1:1809\n1375#1:1814\n*E\n"})
/* loaded from: classes8.dex */
public final class x6g extends j3g {
    public static final VideoEditSpecHelper z;
    public final BaseFragment k;
    public final BaseActivity l;
    public final PhotoEditorType m;
    public final String n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;
    public com.oplus.gallery.photo_page.viewmodel.pagemanagement.a v;
    public dy2 w;
    public long x;
    public final mtg y;

    /* compiled from: PhotoMenuEditActionRule.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11995a;

        static {
            int[] iArr = new int[PhotoEditorType.values().length];
            try {
                iArr[PhotoEditorType.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoEditorType.PRIVACY_WATERMARK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PhotoEditorType.TRANSFORM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PhotoEditorType.ENHANCE_TEXT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PhotoEditorType.AI_ID_PHOTO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PhotoEditorType.PORTRAIT_BLUR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PhotoEditorType.GROUP_PHOTO.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PhotoEditorType.DROP_PICTURE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[PhotoEditorType.AI_BESTTAKE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[PhotoEditorType.SUPER_TEXT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[PhotoEditorType.IMAGE_QUALITY_ENHANCE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[PhotoEditorType.AI_REPAIR_DEBLUR.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[PhotoEditorType.AI_REPAIR_DEREFLECTION.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[PhotoEditorType.PASSERBY_ELIMINATE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[PhotoEditorType.AI_LIGHTING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[PhotoEditorType.OLIVE_SLOW_MOTION.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[PhotoEditorType.AI_SCENERY.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[PhotoEditorType.AI_COMPOSITION.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            f11995a = iArr;
        }
    }

    /* compiled from: PhotoMenuEditActionRule.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuEditActionRule$doEditImageAfterCheck$1", f = "PhotoMenuEditActionRule.kt", i = {}, l = {1084}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nPhotoMenuEditActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuEditActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuEditActionRule$doEditImageAfterCheck$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1799:1\n1#2:1800\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isCallFromXDRDialog;
        final /* synthetic */ qlc $mediaItem;
        final /* synthetic */ Function0<Unit> $onDone;
        final /* synthetic */ Drawable $preThumbnail;
        int label;
        final /* synthetic */ x6g this$0;

        /* compiled from: PhotoMenuEditActionRule.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ Function0<Unit> $enterEditor;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function0<Unit> function0) {
                super(0);
                this.$enterEditor = function0;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.$enterEditor.invoke();
            }
        }

        /* compiled from: PhotoMenuEditActionRule.kt */
        /* renamed from: com.oplus.aiunit.vision.x6g$b$b  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0544b extends Lambda implements Function0<Unit> {
            final /* synthetic */ Function0<Unit> $onDone;
            final /* synthetic */ Map<String, Object> $paramMap;
            final /* synthetic */ x6g this$0;

            /* compiled from: PhotoMenuEditActionRule.kt */
            /* renamed from: com.oplus.aiunit.vision.x6g$b$b$a */
            /* loaded from: classes8.dex */
            public static final class a extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
                final /* synthetic */ Function0<Unit> $onDone;
                final /* synthetic */ x6g this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(x6g x6g, Function0<Unit> function0) {
                    super(2);
                    this.this$0 = x6g;
                    this.$onDone = function0;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
                    invoke(str, map);
                    return Unit.INSTANCE;
                }

                public final void invoke(String str, Map<String, ? extends Object> map) {
                    Intrinsics.checkNotNullParameter(str, AIAskManager.TRACE_EVENT_KEY_RESULT_CODE);
                    if (Intrinsics.areEqual(str, "result_success")) {
                        x6g x6g = this.this$0;
                        VideoEditSpecHelper videoEditSpecHelper = x6g.z;
                        eoa eoa = (eoa) x6g.o.getValue();
                        if (eoa != null) {
                            prf prf = prf.f8635a;
                            prf.b = true;
                            eoa.S4(prf);
                        }
                    }
                    if (!Intrinsics.areEqual(str, "result_success")) {
                        PhotoPageManagementViewModel.n(this.this$0.c.S(), false, null, 6);
                    }
                    this.$onDone.invoke();
                    PhotoPageManagementViewModel.I(this.this$0.c.S().h, PhotoPageManagementViewModel.JumpablePage.EDITOR_PAGE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0544b(Map<String, ? extends Object> map, x6g x6g, Function0<Unit> function0) {
                super(0);
                this.$paramMap = map;
                this.this$0 = x6g;
                this.$onDone = function0;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                jxc.f(22, this.$paramMap, new a(this.this$0, this.$onDone), 8);
            }
        }

        /* compiled from: PhotoMenuEditActionRule.kt */
        @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuEditActionRule$doEditImageAfterCheck$1$paramMap$1", f = "PhotoMenuEditActionRule.kt", i = {}, l = {1085}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends Object>>, Object> {
            final /* synthetic */ boolean $isCallFromXDRDialog;
            final /* synthetic */ qlc $mediaItem;
            final /* synthetic */ Function0<Unit> $onDone;
            final /* synthetic */ Drawable $preThumbnail;
            int label;
            final /* synthetic */ x6g this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(x6g x6g, qlc qlc, Function0<Unit> function0, Drawable drawable, boolean z, Continuation<? super c> continuation) {
                super(2, continuation);
                this.this$0 = x6g;
                this.$mediaItem = qlc;
                this.$onDone = function0;
                this.$preThumbnail = drawable;
                this.$isCallFromXDRDialog = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.this$0, this.$mediaItem, this.$onDone, this.$preThumbnail, this.$isCallFromXDRDialog, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    x6g x6g = this.this$0;
                    qlc qlc = this.$mediaItem;
                    Function0<Unit> function0 = this.$onDone;
                    Drawable drawable = this.$preThumbnail;
                    boolean z = this.$isCallFromXDRDialog;
                    this.label = 1;
                    obj = x6g.r(x6g, qlc, function0, drawable, z, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return obj;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, ? extends Object>> continuation) {
                return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(x6g x6g, qlc qlc, Function0<Unit> function0, Drawable drawable, boolean z, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = x6g;
            this.$mediaItem = qlc;
            this.$onDone = function0;
            this.$preThumbnail = drawable;
            this.$isCallFromXDRDialog = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, this.$mediaItem, this.$onDone, this.$preThumbnail, this.$isCallFromXDRDialog, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Float f;
            View view;
            SurfaceControl b;
            pba pba;
            f v5;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher b2 = tfj.b(Dispatchers.INSTANCE);
                c cVar = new c(this.this$0, this.$mediaItem, this.$onDone, this.$preThumbnail, this.$isCallFromXDRDialog, null);
                this.label = 1;
                obj = BuildersKt.withContext(b2, cVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Map map = (Map) obj;
            if (map == null) {
                return Unit.INSTANCE;
            }
            C0544b bVar = new C0544b(map, this.this$0, this.$onDone);
            x6g x6g = this.this$0;
            qlc qlc = this.$mediaItem;
            VideoEditSpecHelper videoEditSpecHelper = x6g.z;
            PhotoViewModel photoViewModel = x6g.c;
            if (photoViewModel.C().r() && !photoViewModel.C().u(qlc) && photoViewModel.C().j() && x6g.A(qlc) && (view = x6g.k.getView()) != null && (b = wx6.b(view)) != null && (pba = (pba) x6g.r.getValue()) != null && (v5 = pba.v5()) != null) {
                v5.m(b, IBrightenSession.SessionEvent.DISABLE_HDR_IMAGE);
            }
            e.a aVar = new e.a(null, new a(bVar), 15);
            Float boxFloat = Boxing.boxFloat(0.6f);
            boxFloat.floatValue();
            if (!bq4.e("is_product_light", false, 6)) {
                f = boxFloat;
            } else {
                f = null;
            }
            e.b bVar2 = new e.b(aVar, false, f, null, 8);
            PhotoPageManagementViewModel S = this.this$0.c.S();
            S.getClass();
            Intrinsics.checkNotNullParameter(bVar2, "photoDecorationState");
            PhotoPageManagementViewModel.I(S.z, bVar2);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoMenuEditActionRule.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuEditActionRule", f = "PhotoMenuEditActionRule.kt", i = {0, 0}, l = {Const.CODE_INVALID_INPUT_MAP_HEIGHT}, m = "doPrepareEditImageParam$removeWatermark", n = {"hdrImageContent", "thumbnail"}, s = {"L$0", "L$1"})
    /* loaded from: classes8.dex */
    public static final class c extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return x6g.z(null, null, null, null, null, null, this);
        }
    }

    /* compiled from: PhotoMenuEditActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isBrightDisable;
        final /* synthetic */ boolean $isSupportHdrEdit;
        final /* synthetic */ qlc $mediaItem;
        final /* synthetic */ x6g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z, x6g x6g, qlc qlc, boolean z2) {
            super(0);
            this.$isBrightDisable = z;
            this.this$0 = x6g;
            this.$mediaItem = qlc;
            this.$isSupportHdrEdit = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "needShowHdrImageNotSupportDialog isBrightDisable: " + this.$isBrightDisable + ",isSupportHdrImagePresent: " + this.this$0.c.C().r() + ", \nisLocalHdrEditBrightenFeatureEnabled: " + this.this$0.c.C().p() + ",  isLHdrImage: " + vlc.p(this.$mediaItem) + ", \nisUHdrEditBrightenFeatureEnabled: " + this.this$0.c.C().w() + ",  isUHdrImage: " + vlc.w(this.$mediaItem) + ", editType: " + this.this$0.m + ", isSupportHdrEdit:" + this.$isSupportHdrEdit;
        }
    }

    static {
        VideoEditSpecHelper.EngineType engineType = VideoEditSpecHelper.EngineType.Meicam;
        Intrinsics.checkNotNullParameter(engineType, "engineType");
        if (j.f13724a[engineType.ordinal()] == 1) {
            z = new VideoEditSpecHelper(new com.oplus.gallery.business_lib.videoedit.b());
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public x6g(int r13, com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r14, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment r15, com.oplus.gallery.basebiz.uikit.activity.BaseActivity r16, com.oplus.gallery.business_lib.model.config.PhotoEditorType r17, com.oplus.aiunit.vision.csf r18, int[] r19, int r20) {
        /*
            r12 = this;
            r6 = r12
            r7 = r14
            r8 = r15
            r9 = r16
            r10 = r17
            r0 = r20
            r1 = r0 & 32
            r2 = 0
            if (r1 == 0) goto L_0x0010
            r5 = r2
            goto L_0x0012
        L_0x0010:
            r5 = r18
        L_0x0012:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0018
            r4 = r2
            goto L_0x001a
        L_0x0018:
            r4 = r19
        L_0x001a:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L_0x0020
            java.lang.String r2 = ""
        L_0x0020:
            r11 = r2
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "editType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "invokerToken"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r1 = "PhotoMenuEditActionRule"
            r0 = r12
            r2 = r13
            r3 = r14
            r0.<init>(r1, r2, r3, r4, r5)
            r6.k = r8
            r6.l = r9
            r6.m = r10
            r6.n = r11
            com.oplus.aiunit.vision.u8g r0 = new com.oplus.aiunit.vision.u8g
            r0.<init>(r12)
            kotlin.Lazy r0 = kotlin.LazyKt.lazy(r0)
            r6.o = r0
            com.oplus.aiunit.vision.y6g r0 = new com.oplus.aiunit.vision.y6g
            r0.<init>(r12)
            kotlin.Lazy r0 = kotlin.LazyKt.lazy(r0)
            r6.p = r0
            com.oplus.aiunit.vision.p8g r0 = new com.oplus.aiunit.vision.p8g
            r0.<init>(r12)
            kotlin.Lazy r0 = kotlin.LazyKt.lazy(r0)
            r6.q = r0
            com.oplus.aiunit.vision.f8g r0 = new com.oplus.aiunit.vision.f8g
            r0.<init>(r12)
            kotlin.Lazy r0 = kotlin.LazyKt.lazy(r0)
            r6.r = r0
            com.oplus.aiunit.vision.x8g r0 = new com.oplus.aiunit.vision.x8g
            r0.<init>(r12)
            kotlin.Lazy r0 = kotlin.LazyKt.lazy(r0)
            r6.s = r0
            com.oplus.aiunit.vision.y8g r0 = new com.oplus.aiunit.vision.y8g
            r0.<init>(r12)
            kotlin.Lazy r0 = kotlin.LazyKt.lazy(r0)
            r6.t = r0
            com.oplus.aiunit.vision.o8g r0 = new com.oplus.aiunit.vision.o8g
            r0.<init>(r12)
            kotlin.Lazy r0 = kotlin.LazyKt.lazy(r0)
            r6.u = r0
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.a$h r0 = com.oplus.gallery.photo_page.viewmodel.pagemanagement.a.h.b
            r6.v = r0
            long r0 = java.lang.System.currentTimeMillis()
            r6.x = r0
            com.oplus.aiunit.vision.mtg r0 = new com.oplus.aiunit.vision.mtg
            r1 = 1
            r0.<init>(r1, r12, r14)
            r6.y = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.x6g.<init>(int, com.oplus.gallery.photo_page.viewmodel.PhotoViewModel, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.business_lib.model.config.PhotoEditorType, com.oplus.aiunit.vision.csf, int[], int):void");
    }

    public static boolean A(qlc qlc) {
        if (qlc.O(NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS) == NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS || qlc.O(67108864) == 67108864 || qlc.O(2147483648L) == 2147483648L) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r3v9. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r3v11. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r3v13. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r3v15. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r2v19. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r10v12. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r1v4. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r6v50. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r1v43. Raw type applied. Possible types: T */
    /* JADX WARN: Type inference failed for: r10v14, types: [android.os.Bundle, T] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r1v6, types: [T] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v20, types: [T] */
    /* JADX WARN: Type inference failed for: r5v11, types: [T] */
    /* JADX WARN: Type inference failed for: r9v0, types: [T] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r6v32, types: [T] */
    /* JADX WARN: Type inference failed for: r7v41, types: [T] */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r6v62 */
    /* JADX WARN: Type inference failed for: r0v84, types: [android.os.Bundle, T, android.os.BaseBundle] */
    /* JADX WARN: Type inference failed for: r5v86 */
    /* JADX WARN: Type inference failed for: r6v75 */
    /* JADX WARN: Type inference failed for: r7v89 */
    /* JADX WARN: Type inference failed for: r9v56 */
    /* JADX WARN: Type inference failed for: r3v83 */
    /* JADX WARN: Type inference failed for: r3v84 */
    /* JADX WARN: Type inference failed for: r1v70 */
    /* JADX WARN: Type inference failed for: r10v69 */
    /* JADX WARN: Type inference failed for: r10v70 */
    /* JADX WARNING: Code restructure failed: missing block: B:222:0x0ad7, code lost:
        if (kotlinx.coroutines.BuildersKt.withContext(r2, r3, r4) == r0) goto L_0x0ad9;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x05cd  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x05d8  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x068b  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x07b9  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x010b  */
    /* JADX WARNING: Removed duplicated region for block: B:166:0x0845  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0179  */
    /* JADX WARNING: Removed duplicated region for block: B:179:0x090b  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x01d5  */
    /* JADX WARNING: Removed duplicated region for block: B:188:0x09ea  */
    /* JADX WARNING: Removed duplicated region for block: B:192:0x0a06  */
    /* JADX WARNING: Removed duplicated region for block: B:193:0x0a09  */
    /* JADX WARNING: Removed duplicated region for block: B:195:0x0a0c  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0228  */
    /* JADX WARNING: Removed duplicated region for block: B:200:0x0a2a  */
    /* JADX WARNING: Removed duplicated region for block: B:203:0x0a62  */
    /* JADX WARNING: Removed duplicated region for block: B:204:0x0a64  */
    /* JADX WARNING: Removed duplicated region for block: B:205:0x0a66  */
    /* JADX WARNING: Removed duplicated region for block: B:206:0x0a69  */
    /* JADX WARNING: Removed duplicated region for block: B:207:0x0a6c  */
    /* JADX WARNING: Removed duplicated region for block: B:208:0x0a6f  */
    /* JADX WARNING: Removed duplicated region for block: B:209:0x0a71  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x027c  */
    /* JADX WARNING: Removed duplicated region for block: B:210:0x0a74  */
    /* JADX WARNING: Removed duplicated region for block: B:211:0x0a77  */
    /* JADX WARNING: Removed duplicated region for block: B:214:0x0a7f  */
    /* JADX WARNING: Removed duplicated region for block: B:219:0x0a93  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x02cf  */
    /* JADX WARNING: Removed duplicated region for block: B:227:0x0aee  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0307  */
    /* JADX WARNING: Removed duplicated region for block: B:244:0x0b42  */
    /* JADX WARNING: Removed duplicated region for block: B:252:0x0bb5  */
    /* JADX WARNING: Removed duplicated region for block: B:253:0x0bb8  */
    /* JADX WARNING: Removed duplicated region for block: B:256:0x0bd2  */
    /* JADX WARNING: Removed duplicated region for block: B:257:0x0bd5  */
    /* JADX WARNING: Removed duplicated region for block: B:260:0x0bdb  */
    /* JADX WARNING: Removed duplicated region for block: B:263:0x0c0e  */
    /* JADX WARNING: Removed duplicated region for block: B:264:0x0c11  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0476  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0478  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x049c  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x04a0  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x04a3  */
    /* JADX WARNING: Unknown variable types count: 7 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object r(com.oplus.aiunit.vision.x6g r54, com.oplus.aiunit.vision.qlc r55, kotlin.jvm.functions.Function0 r56, android.graphics.drawable.Drawable r57, boolean r58, kotlin.coroutines.Continuation r59) {
        /*
        // Method dump skipped, instructions count: 3180
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.x6g.r(com.oplus.aiunit.vision.x6g, com.oplus.aiunit.vision.qlc, kotlin.jvm.functions.Function0, android.graphics.drawable.Drawable, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r4v7. Raw type applied. Possible types: T */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.oplus.aiunit.vision.f5m] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.aiunit.vision.f5m s(com.oplus.aiunit.vision.qlc r20, com.oplus.aiunit.vision.x6g r21) {
        /*
            r21.getClass()
            long r0 = java.lang.System.currentTimeMillis()
            com.oplus.aiunit.vision.qlc r2 = com.oplus.aiunit.vision.vlc.B(r20)
            boolean r3 = r2 instanceof com.oplus.aiunit.vision.qwb
            r4 = 0
            if (r3 == 0) goto L_0x001f
            r3 = r2
            com.oplus.aiunit.vision.qwb r3 = (com.oplus.aiunit.vision.qwb) r3
            boolean r5 = r3.W()
            if (r5 != 0) goto L_0x001f
            com.oplus.aiunit.vision.fue r2 = r3.b
            com.oplus.aiunit.vision.qlc r2 = com.oplus.aiunit.vision.fwb.i(r2, r4, r4)
        L_0x001f:
            r3 = 0
            r5 = 3
            java.lang.String r6 = "PhotoMenuEditActionRule"
            if (r2 == 0) goto L_0x00bf
            com.oplus.aiunit.vision.sxi r7 = com.oplus.aiunit.vision.txi.b(r2)
            if (r7 != 0) goto L_0x002d
            goto L_0x00bf
        L_0x002d:
            java.lang.String r8 = r2.H()
            boolean r8 = com.oplus.aiunit.vision.t0d.f(r8)
            if (r8 != 0) goto L_0x003d
            boolean r8 = com.oplus.aiunit.vision.qf0.d(r2)
            if (r8 == 0) goto L_0x003e
        L_0x003d:
            r4 = 1
        L_0x003e:
            int r9 = com.oplus.aiunit.vision.m6m.b()
            com.oplus.aiunit.vision.yu2$j r8 = com.oplus.aiunit.vision.yu2.j.b
            java.lang.String r10 = "other"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r10)
            com.oplus.aiunit.vision.yu2$a r15 = new com.oplus.aiunit.vision.yu2$a
            r8 = 11
            r15.<init>(r8)
            com.oplus.aiunit.vision.tjd r14 = com.oplus.aiunit.vision.tjd.f10378a
            if (r4 == 0) goto L_0x0058
            com.oplus.gallery.framework.abilities.caching.StorageQuality r4 = com.oplus.gallery.framework.abilities.caching.StorageQuality.LOSSLESS
            goto L_0x005a
        L_0x0058:
            com.oplus.gallery.framework.abilities.caching.StorageQuality r4 = com.oplus.gallery.framework.abilities.caching.StorageQuality.NOT_CARE
        L_0x005a:
            r13 = r4
            com.oplus.aiunit.vision.rxi r4 = new com.oplus.aiunit.vision.rxi
            r10 = 0
            r11 = 0
            r12 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 3886(0xf2e, float:5.445E-42)
            r8 = r4
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r8 = r21
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r8 = r8.c
            android.content.Context r8 = r8.getContext()
            android.content.Context r8 = r8.getApplicationContext()
            boolean r9 = r8 instanceof com.oplus.gallery.framework.app.GalleryApplication
            if (r9 == 0) goto L_0x007f
            com.oplus.gallery.framework.app.GalleryApplication r8 = (com.oplus.gallery.framework.app.GalleryApplication) r8
            goto L_0x0080
        L_0x007f:
            r8 = r3
        L_0x0080:
            if (r8 == 0) goto L_0x0089
            java.lang.Class<com.oplus.aiunit.vision.dka> r9 = com.oplus.aiunit.vision.dka.class
            java.lang.AutoCloseable r8 = r8.a(r9)
            goto L_0x008a
        L_0x0089:
            r8 = r3
        L_0x008a:
            r9 = r8
            com.oplus.aiunit.vision.dka r9 = (com.oplus.aiunit.vision.dka) r9     // Catch: all -> 0x00b6
            if (r9 == 0) goto L_0x009c
            r10 = 12
            com.oplus.aiunit.vision.pxa r4 = com.oplus.aiunit.vision.dka.a.a(r9, r7, r4, r3, r10)     // Catch: all -> 0x00b6
            if (r4 == 0) goto L_0x009c
            T r4 = r4.f8733a     // Catch: all -> 0x00b6
            android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4     // Catch: all -> 0x00b6
            goto L_0x009d
        L_0x009c:
            r4 = r3
        L_0x009d:
            kotlin.jdk7.AutoCloseableKt.closeFinally(r8, r3)
            if (r4 == 0) goto L_0x00ab
            com.oplus.aiunit.vision.f5m r3 = new com.oplus.aiunit.vision.f5m
            int r2 = com.oplus.aiunit.vision.vlc.g(r2)
            r3.<init>(r4, r2)
        L_0x00ab:
            long r7 = java.lang.System.currentTimeMillis()
            long r7 = r7 - r0
            java.lang.String r0 = "[loadPreviewThumbnail], cost time:"
            com.oplus.aiunit.vision.vp1.d(r0, r7, r6, r5)
            goto L_0x00c4
        L_0x00b6:
            r0 = move-exception
            r1 = r0
            throw r1     // Catch: all -> 0x00b9
        L_0x00b9:
            r0 = move-exception
            r2 = r0
            kotlin.jdk7.AutoCloseableKt.closeFinally(r8, r1)
            throw r2
        L_0x00bf:
            com.oplus.aiunit.vision.g8g r0 = com.oplus.aiunit.vision.g8g.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r6, r5, r0)
        L_0x00c4:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.x6g.s(com.oplus.aiunit.vision.qlc, com.oplus.aiunit.vision.x6g):com.oplus.aiunit.vision.f5m");
    }

    public static final void t(x6g x6g, Intent intent, boolean z2, fue fue, fue fue2) {
        Bundle bundle;
        String str;
        Integer num;
        PhotoViewModel photoViewModel = x6g.c;
        if (z2) {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                bundle = new Bundle(extras);
            } else {
                bundle = new Bundle();
            }
            bundle.putString("media-set-path", fue2.toString());
            bundle.putString("media-item-path", fue.toString());
            bundle.putString("media_model_type", "/Local/LocalAlbum");
            bundle.putBoolean("not_display_cshot_btn", true);
            bundle.putBoolean("key_should_decode_micro_preview_shot", true);
            PhotoInputArgumentsViewModel.h value = photoViewModel.J().h.getValue();
            if (value != null) {
                str = value.a();
            } else {
                str = null;
            }
            bundle.putCharSequence("navigate_title_text", str);
            PhotoInputArgumentsViewModel.c value2 = photoViewModel.J().n.getValue();
            if (!(value2 == null || (num = value2.s) == null)) {
                bundle.putInt("init_screen_orientation", num.intValue());
            }
            bundle.putBoolean("display_set_cover_menu", photoViewModel.H().w());
            kg8.b("PhotoMenuEditActionRule", 3, "doUpdateSlotOrStartNewPhotoPage, startPage");
            tjf E = photoViewModel.E();
            E.getClass();
            kg8.x("PhotoContentLoadingViewModel", 3, new qkf(true));
            E.s = true;
            oxc oxc = x6g.e;
            if (oxc != null) {
                oxc.b(e65.c(x6g.l), bundle);
                return;
            }
            return;
        }
        kg8.b("PhotoMenuEditActionRule", 3, "doUpdateSlotOrStartNewPhotoPage, notifyChangeFocusHint");
        i9f C = photoViewModel.C();
        C.getClass();
        Intrinsics.checkNotNullParameter("PhotoMenuEditActionRule", "reason");
        if (C.r()) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(C.c), tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new faf(C, 1000, "PhotoMenuEditActionRule", null), 2, null);
        }
        PhotoInputArgumentsViewModel.r(photoViewModel.J(), 0, fue.toString(), intent.getData(), intent.getType(), 1);
        photoViewModel.M().o = true;
    }

    public static final Pair u(x6g x6g, eqa eqa, jsn jsn, fqa fqa, qlc qlc, Drawable drawable, Rect rect, Bitmap bitmap, rba rba) {
        boolean z2;
        Pair pair;
        boolean z3;
        List<q90> list;
        q90 q90;
        RectF rectF;
        RectF rectF2;
        Bitmap f;
        RectF rectF3;
        x6g.getClass();
        kg8.c("PhotoMenuEditActionRule", 3, new j8g(jsn));
        nwn nwn = jsn.b;
        up9 up9 = null;
        if (nwn == null) {
            return null;
        }
        boolean z4 = false;
        boolean z5 = true;
        t90 t90 = jsn.j;
        if (t90 == null || !t90.d()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            kg8.c("PhotoMenuEditActionRule", 3, k8g.INSTANCE);
            if (x6g.m == PhotoEditorType.TRANSFORM) {
                z5 = false;
            }
            int K = qlc.K();
            if (t90 != null) {
                rectF2 = t90.f;
            } else {
                rectF2 = null;
            }
            Bitmap R5 = fqa.R5(K, rectF2, bitmap, jsn.d, z5);
            if (!(rba == null || (f = rba.f()) == null)) {
                if (t90 != null) {
                    rectF3 = t90.f;
                } else {
                    rectF3 = null;
                }
                Bitmap R52 = fqa.R5(0, rectF3, f, jsn.d, z5);
                if (R52 != null) {
                    up9 = new up9(R52, rba.getMetadata());
                }
            }
            f5m f5m = new f5m(R5, 0);
            x6g.w(rect, drawable, f5m, qlc, nwn);
            pair = new Pair(f5m, up9);
        } else {
            if (t90 == null || !t90.e()) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3) {
                kg8.c("PhotoMenuEditActionRule", 3, l8g.INSTANCE);
                float coerceAtLeast = ((float) RangesKt.coerceAtLeast(qlc.R(), qlc.y())) / ((float) RangesKt.coerceAtLeast(bitmap.getWidth(), bitmap.getHeight()));
                Bitmap r4 = eqa.r4(bitmap.getColorSpace(), coerceAtLeast, jsn);
                if (r4 == null) {
                    return null;
                }
                Rect rect2 = new Rect();
                if (!(t90 == null || (list = t90.e) == null || (q90 = list.get(0)) == null || (rectF = q90.c) == null)) {
                    rect2.set((int) ((float) Math.floor((double) (rectF.left / coerceAtLeast))), (int) ((float) Math.floor((double) (rectF.top / coerceAtLeast))), (int) ((float) Math.ceil((double) (rectF.right / coerceAtLeast))), (int) ((float) Math.ceil((double) (rectF.bottom / coerceAtLeast))));
                }
                pair = new Pair(new f5m(fqa.c6(qlc.K(), rect2, bitmap, r4), 0), null);
            } else {
                if (t90 != null && t90.c()) {
                    z4 = true;
                }
                if (!z4) {
                    return null;
                }
                kg8.c("PhotoMenuEditActionRule", 3, m8g.INSTANCE);
                return null;
            }
        }
        return pair;
    }

    public static final Pair v(x6g x6g, qlc qlc, Drawable drawable, Rect rect, Bitmap bitmap, rba rba) {
        up9 up9;
        Bitmap f;
        Bitmap a8;
        aqa aqa = (aqa) x6g.s.getValue();
        if (aqa == null) {
            return null;
        }
        Uri e = qlc.e();
        Intrinsics.checkNotNullExpressionValue(e, "getContentUri(...)");
        eqa eqa = aqa.x(e, OpenFileMode.MODE_READ);
        if (eqa == null) {
            return null;
        }
        try {
            nwn nwn = ((orn) eqa).f8(null).b;
            kg8.c("PhotoMenuEditActionRule", 3, new n8g(nwn));
            if (nwn == null) {
                CloseableKt.closeFinally(eqa, null);
                return null;
            }
            WatermarkPattern watermarkPattern = nwn.f7819a;
            boolean b2 = ssn.b(watermarkPattern);
            RectF rectF = nwn.g;
            if (b2) {
                Bitmap a82 = aqa.a8(qlc.K(), rectF, bitmap);
                if (rba == null || (f = rba.f()) == null || (a8 = aqa.a8(0, rectF, f)) == null) {
                    up9 = null;
                } else {
                    up9 = new up9(a8, rba.getMetadata());
                }
                f5m f5m = new f5m(a82, 0);
                x6g.w(rect, drawable, f5m, qlc, nwn);
                Pair pair = new Pair(f5m, up9);
                CloseableKt.closeFinally(eqa, null);
                return pair;
            } else if (watermarkPattern == WatermarkPattern.PATTERN_NORMAL) {
                float coerceAtLeast = ((float) RangesKt.coerceAtLeast(qlc.R(), qlc.y())) / ((float) RangesKt.coerceAtLeast(bitmap.getWidth(), bitmap.getHeight()));
                Bitmap a2 = eqa.a.a(eqa, bitmap.getColorSpace(), coerceAtLeast, 4);
                if (a2 == null) {
                    CloseableKt.closeFinally(eqa, null);
                    return null;
                }
                Rect rect2 = new Rect();
                rect2.set((int) ((float) Math.floor((double) (rectF.left / coerceAtLeast))), (int) ((float) Math.floor((double) (rectF.top / coerceAtLeast))), (int) ((float) Math.ceil((double) (rectF.right / coerceAtLeast))), (int) ((float) Math.ceil((double) (rectF.bottom / coerceAtLeast))));
                Pair pair2 = new Pair(new f5m(aqa.Y4(qlc.K(), rect2, bitmap, a2), 0), null);
                CloseableKt.closeFinally(eqa, null);
                return pair2;
            } else {
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(eqa, null);
                return null;
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(eqa, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0072  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object z(com.oplus.aiunit.vision.x6g r14, com.oplus.aiunit.vision.qlc r15, android.graphics.drawable.Drawable r16, android.graphics.Rect r17, kotlin.jvm.internal.Ref.ObjectRef<com.oplus.aiunit.vision.rba> r18, kotlin.jvm.internal.Ref.ObjectRef<android.graphics.drawable.Drawable> r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
        /*
            r0 = r18
            r1 = r20
            boolean r2 = r1 instanceof com.oplus.aiunit.vision.x6g.c
            if (r2 == 0) goto L_0x0017
            r2 = r1
            com.oplus.aiunit.vision.x6g$c r2 = (com.oplus.aiunit.vision.x6g.c) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.label = r3
            goto L_0x001c
        L_0x0017:
            com.oplus.aiunit.vision.x6g$c r2 = new com.oplus.aiunit.vision.x6g$c
            r2.<init>(r1)
        L_0x001c:
            java.lang.Object r1 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r2.label
            r5 = 1
            if (r4 == 0) goto L_0x0041
            if (r4 != r5) goto L_0x0039
            java.lang.Object r0 = r2.L$1
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            java.lang.Object r2 = r2.L$0
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref.ObjectRef) r2
            kotlin.ResultKt.throwOnFailure(r1)
            r13 = r1
            r1 = r0
            r0 = r2
            r2 = r13
            goto L_0x006e
        L_0x0039:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0041:
            kotlin.ResultKt.throwOnFailure(r1)
            T r1 = r0.element
            r10 = r1
            com.oplus.aiunit.vision.rba r10 = (com.oplus.aiunit.vision.rba) r10
            r2.L$0 = r0
            r1 = r19
            r2.L$1 = r1
            r2.label = r5
            r14.getClass()
            kotlinx.coroutines.Dispatchers r4 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.CoroutineDispatcher r4 = com.oplus.aiunit.vision.tfj.b(r4)
            com.oplus.aiunit.vision.t7g r5 = new com.oplus.aiunit.vision.t7g
            r12 = 0
            r6 = r5
            r7 = r16
            r8 = r14
            r9 = r15
            r11 = r17
            r6.<init>(r7, r8, r9, r10, r11, r12)
            java.lang.Object r2 = kotlinx.coroutines.BuildersKt.withContext(r4, r5, r2)
            if (r2 != r3) goto L_0x006e
            return r3
        L_0x006e:
            kotlin.Pair r2 = (kotlin.Pair) r2
            if (r2 == 0) goto L_0x007e
            java.lang.Object r3 = r2.getFirst()
            r1.element = r3
            java.lang.Object r1 = r2.getSecond()
            r0.element = r1
        L_0x007e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.x6g.z(com.oplus.aiunit.vision.x6g, com.oplus.aiunit.vision.qlc, android.graphics.drawable.Drawable, android.graphics.Rect, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0014, code lost:
        if (com.oplus.aiunit.vision.ys9.b.a() == false) goto L_0x0016;
     */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0043  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean B(com.oplus.aiunit.vision.qlc r7, com.oplus.aiunit.vision.rba r8) {
        /*
            r6 = this;
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = r6.c
            com.oplus.aiunit.vision.i9f r1 = r0.C()
            boolean r1 = r1.j()
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L_0x0016
            kotlin.Lazy<java.lang.Boolean> r1 = com.oplus.aiunit.vision.ys9.f
            boolean r1 = com.oplus.aiunit.vision.ys9.b.a()
            if (r1 != 0) goto L_0x0020
        L_0x0016:
            com.oplus.aiunit.vision.i9f r1 = r0.C()
            boolean r1 = r1.r()
            if (r1 != 0) goto L_0x0022
        L_0x0020:
            r1 = r2
            goto L_0x0023
        L_0x0022:
            r1 = r3
        L_0x0023:
            if (r8 == 0) goto L_0x0030
            android.graphics.Bitmap r8 = r8.f()
            if (r8 == 0) goto L_0x0030
            android.graphics.Bitmap$Config r8 = r8.getConfig()
            goto L_0x0031
        L_0x0030:
            r8 = 0
        L_0x0031:
            java.lang.String r4 = "feature_is_support_uhdr_transform"
            r5 = 6
            boolean r4 = com.oplus.aiunit.vision.bq4.e(r4, r3, r5)
            if (r8 != 0) goto L_0x0043
            com.oplus.aiunit.vision.i9f r8 = r0.C()
            boolean r8 = r8.u(r7)
            goto L_0x0084
        L_0x0043:
            boolean r5 = com.oplus.aiunit.vision.vlc.p(r7)
            if (r5 == 0) goto L_0x0057
            android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.ALPHA_8
            if (r8 != r5) goto L_0x0057
            com.oplus.aiunit.vision.i9f r5 = r0.C()
            boolean r5 = r5.p()
            if (r5 != 0) goto L_0x0081
        L_0x0057:
            boolean r5 = com.oplus.aiunit.vision.vlc.w(r7)
            if (r5 == 0) goto L_0x006b
            android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.ALPHA_8
            if (r8 != r5) goto L_0x006b
            com.oplus.aiunit.vision.i9f r5 = r0.C()
            boolean r5 = r5.w()
            if (r5 != 0) goto L_0x0081
        L_0x006b:
            boolean r5 = com.oplus.aiunit.vision.vlc.w(r7)
            if (r5 == 0) goto L_0x0083
            android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.ALPHA_8
            if (r8 == r5) goto L_0x0083
            com.oplus.aiunit.vision.i9f r8 = r0.C()
            boolean r8 = r8.w()
            if (r8 == 0) goto L_0x0083
            if (r4 == 0) goto L_0x0083
        L_0x0081:
            r8 = r2
            goto L_0x0084
        L_0x0083:
            r8 = r3
        L_0x0084:
            com.oplus.aiunit.vision.x6g$d r0 = new com.oplus.aiunit.vision.x6g$d
            r0.<init>(r1, r6, r7, r8)
            java.lang.String r4 = "PhotoMenuEditActionRule"
            r5 = 3
            com.oplus.aiunit.vision.kg8.c(r4, r5, r0)
            if (r8 != 0) goto L_0x00ba
            if (r1 != 0) goto L_0x00ba
            com.oplus.gallery.business_lib.model.config.PhotoEditorType r8 = r6.m
            com.oplus.gallery.business_lib.model.config.PhotoEditorType r0 = com.oplus.gallery.business_lib.model.config.PhotoEditorType.NORMAL
            if (r8 != r0) goto L_0x00ba
            boolean r7 = A(r7)
            if (r7 != 0) goto L_0x00a0
            goto L_0x00ba
        L_0x00a0:
            kotlin.Lazy r6 = r6.p
            java.lang.Object r6 = r6.getValue()
            com.oplus.aiunit.vision.h7a r6 = (com.oplus.aiunit.vision.h7a) r6
            if (r6 == 0) goto L_0x00ba
            java.lang.String r7 = "no_more_remind_when_edit_local_hdr"
            java.lang.Boolean r6 = r6.l6(r7, r3)
            if (r6 == 0) goto L_0x00b7
            boolean r3 = r6.booleanValue()
        L_0x00b7:
            r6 = r3 ^ 1
            return r6
        L_0x00ba:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.x6g.B(com.oplus.aiunit.vision.qlc, com.oplus.aiunit.vision.rba):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0107, code lost:
        if (com.oplus.aiunit.vision.ys9.b.a() == false) goto L_0x0109;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01e3, code lost:
        if (r0 == false) goto L_0x01e7;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x020d  */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x0210  */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x0213  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x0216  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x0219  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x021c  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x021f  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x0224  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x0231  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0177 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0192  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0198  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x01a5  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01f3  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01f5  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x01f8  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x01fb  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x01fe  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0201  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0204  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0207  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x020a  */
    @Override // com.oplus.aiunit.vision.j3g
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(com.oplus.aiunit.vision.qlc r23, com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r24, kotlin.jvm.functions.Function0 r25) {
        /*
        // Method dump skipped, instructions count: 650
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.x6g.b(com.oplus.aiunit.vision.qlc, com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData, kotlin.jvm.functions.Function0):void");
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void i(int i, int i2, Intent intent) {
        boolean z2;
        String str;
        Unit unit;
        boolean z3;
        SurfaceControl b2;
        pba pba;
        f v5;
        Unit unit2;
        IAudioVolumeController m;
        IAudioVolumeController m2;
        boolean z4;
        boolean z5;
        String str2;
        boolean z6;
        View decorView;
        PhotoViewModel photoViewModel = this.c;
        PhotoPageManagementViewModel.K(photoViewModel.S(), a.c.b, "operator_token_data_loading_reload");
        boolean z7 = true;
        if (intent == null || intent.getBooleanExtra("is_cancel_from_edit", true)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            bd2.f(photoViewModel.S().d0, Boolean.TRUE);
        }
        if (intent != null) {
            str = intent.getStringExtra("invoker");
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "gallery_export_olive")) {
            bd2.g(photoViewModel.C().G, Boolean.TRUE);
        }
        if (intent != null) {
            Window window = this.l.getWindow();
            if (!(window == null || (decorView = window.getDecorView()) == null)) {
                decorView.removeCallbacks(this.y);
            }
            dy2 dy2 = this.w;
            if (dy2 != null) {
                dy2.cancel();
            }
            if (i2 == -1 && i == 3) {
                z4 = true;
            } else {
                z4 = false;
            }
            PhotoInputArgumentsViewModel.c value = photoViewModel.J().n.getValue();
            if (value != null) {
                z5 = value.v;
            } else {
                z5 = false;
            }
            String stringExtra = intent.getStringExtra("media-item-path");
            PhotoItemViewData f = e7j.f(photoViewModel.H());
            if (f != null) {
                str2 = f.c;
            } else {
                str2 = null;
            }
            String stringExtra2 = intent.getStringExtra("invoker");
            kg8.c("PhotoMenuEditActionRule", 3, new r8g(i, stringExtra2));
            if (Intrinsics.areEqual("gallery_export_olive", stringExtra2) || (z4 && z5 && stringExtra != null && !Intrinsics.areEqual(stringExtra, str2))) {
                z6 = false;
            } else {
                z6 = true;
            }
            if (z6) {
                kg8.c("PhotoMenuEditActionRule", 3, new s8g(z4, z5, stringExtra, str2));
            } else {
                PhotoInputArgumentsViewModel.t(photoViewModel.J(), intent, new t8g(stringExtra2, this, stringExtra));
            }
        }
        if (i == 5 && (m2 = photoViewModel.U().m()) != null) {
            m2.d(true);
        }
        if (i2 == -1) {
            if (i == 5 && (m = photoViewModel.U().m()) != null) {
                m.a();
                m.g();
            }
            int[] iArr = a.f11995a;
            PhotoEditorType photoEditorType = this.m;
            switch (iArr[photoEditorType.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 6:
                case 8:
                case 9:
                    kg8.b("PhotoMenuEditActionRule", 3, "handleResultForNormalInvokerType");
                    if (intent != null) {
                        if (!photoViewModel.C().r()) {
                            kg8.H("PhotoMenuEditActionRule", 3, u7g.INSTANCE);
                        } else {
                            if (photoViewModel.C().p() || photoViewModel.C().w()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (!z3) {
                                kg8.H("PhotoMenuEditActionRule", 3, v7g.INSTANCE);
                            } else {
                                if (!intent.getBooleanExtra("is_cancel_from_edit", true)) {
                                    z7 = false;
                                }
                                if (z7 && !photoViewModel.C().j()) {
                                    kg8.H("PhotoMenuEditActionRule", 3, w7g.INSTANCE);
                                } else if (!z7 || photoEditorType != PhotoEditorType.TRANSFORM) {
                                    View view = this.k.getView();
                                    if (!(view == null || (b2 = wx6.b(view)) == null || (pba = (pba) this.r.getValue()) == null || (v5 = pba.v5()) == null)) {
                                        v5.m(b2, IBrightenSession.SessionEvent.EXIT_EDIT_PAGE);
                                    }
                                    Bundle extras = intent.getExtras();
                                    if (extras == null) {
                                        kg8.H("PhotoMenuEditActionRule", 3, z7g.INSTANCE);
                                    } else {
                                        IBinder binder = extras.getBinder("brighten_gray_image");
                                        if (binder == null) {
                                            kg8.H("PhotoMenuEditActionRule", 3, a8g.INSTANCE);
                                        } else {
                                            try {
                                                ITransBitmap asInterface = ITransBitmap.Stub.asInterface(binder);
                                                if (asInterface == null) {
                                                    kg8.H("PhotoMenuEditActionRule", 3, c8g.INSTANCE);
                                                } else {
                                                    Bitmap bitmap = asInterface.getBitmap();
                                                    IHdrMetadataPack iHdrMetadataPack = (IHdrMetadataPack) extras.getParcelable("brighten_metadata");
                                                    if (iHdrMetadataPack == null) {
                                                        kg8.H("PhotoMenuEditActionRule", 3, b8g.INSTANCE);
                                                    } else {
                                                        int i3 = extras.getInt(GalleryOpenProvider.COLUMN_MEDIA_ID);
                                                        int i4 = extras.getInt("rotation");
                                                        if (bitmap.isRecycled()) {
                                                            kg8.l("PhotoMenuEditActionRule", 3, "[handleHdrImageResult] maskImage isRecycled true", null);
                                                        } else {
                                                            Intrinsics.checkNotNull(bitmap);
                                                            Bitmap copy = bitmap.copy(a42.f(bitmap), bitmap.isMutable());
                                                            w52.r(bitmap);
                                                            Intrinsics.checkNotNull(copy);
                                                            wrf wrf = new wrf(i3, new up9(copy, iHdrMetadataPack), Integer.valueOf(i4));
                                                            i9f C = photoViewModel.C();
                                                            C.getClass();
                                                            qi8.b("setTargetHdrImageArgument", new haf(C, wrf));
                                                        }
                                                    }
                                                }
                                            } catch (RemoteException e) {
                                                kg8.H("PhotoMenuEditActionRule", 3, new y7g(e));
                                            }
                                        }
                                    }
                                } else {
                                    kg8.H("PhotoMenuEditActionRule", 3, x7g.INSTANCE);
                                }
                            }
                        }
                        PhotoInputArgumentsViewModel.t(photoViewModel.J(), intent, new Function4<Intent, Boolean, fue, fue, Unit>(this) { // from class: com.oplus.aiunit.vision.e8g
                            /* Return type fixed from 'java.lang.Object' to match base method */
                            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function4
                            public /* bridge */ /* synthetic */ Unit invoke(Intent intent2, Boolean bool, fue fue, fue fue2) {
                                invoke(intent2, bool.booleanValue(), fue, fue2);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Intent intent2, boolean z8, fue fue, fue fue2) {
                                Intrinsics.checkNotNullParameter(intent2, "p0");
                                Intrinsics.checkNotNullParameter(fue, "p2");
                                Intrinsics.checkNotNullParameter(fue2, "p3");
                                x6g.t((x6g) this.receiver, intent2, z8, fue, fue2);
                            }
                        });
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        kg8.G(3, "PhotoMenuEditActionRule", "handleResultForNormalInvokerType, intent is null");
                        break;
                    }
                    break;
                case 4:
                case 5:
                default:
                    kg8.b("PhotoMenuEditActionRule", 3, "handleResult, else branch.");
                    break;
                case 7:
                    kg8.b("PhotoMenuEditActionRule", 3, "handleResultForGroupPhotoInvokerType");
                    if (intent != null) {
                        PhotoInputArgumentsViewModel.t(photoViewModel.J(), intent, new Function4<Intent, Boolean, fue, fue, Unit>(this) { // from class: com.oplus.aiunit.vision.d8g
                            /* Return type fixed from 'java.lang.Object' to match base method */
                            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function4
                            public /* bridge */ /* synthetic */ Unit invoke(Intent intent2, Boolean bool, fue fue, fue fue2) {
                                invoke(intent2, bool.booleanValue(), fue, fue2);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Intent intent2, boolean z8, fue fue, fue fue2) {
                                Intrinsics.checkNotNullParameter(intent2, "p0");
                                Intrinsics.checkNotNullParameter(fue, "p2");
                                Intrinsics.checkNotNullParameter(fue2, "p3");
                                x6g.t((x6g) this.receiver, intent2, z8, fue, fue2);
                            }
                        });
                        unit2 = Unit.INSTANCE;
                    } else {
                        unit2 = null;
                    }
                    if (unit2 == null) {
                        kg8.G(3, "PhotoMenuEditActionRule", "handleResultForGroupPhotoInvokerType, intent is null");
                        break;
                    }
                    break;
            }
        }
        eoa eoa = (eoa) this.o.getValue();
        if (eoa != null) {
            prf prf = prf.f8635a;
            prf.b = false;
            eoa.W3(prf);
            zcn zcn = zcn.f12941a;
            zcn.b = false;
            eoa.W3(zcn);
        }
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void l() {
        super.l();
        eoa eoa = (eoa) this.o.getValue();
        if (eoa != null) {
            eoa.close();
        }
        h7a h7a = (h7a) this.p.getValue();
        if (h7a != null) {
            h7a.close();
        }
        yla yla = (yla) this.q.getValue();
        if (yla != null) {
            yla.close();
        }
        pba pba = (pba) this.r.getValue();
        if (pba != null) {
            pba.close();
        }
        aqa aqa = (aqa) this.s.getValue();
        if (aqa != null) {
            aqa.close();
        }
        fqa fqa = (fqa) this.t.getValue();
        if (fqa != null) {
            fqa.close();
        }
        dka dka = (dka) this.u.getValue();
        if (dka != null) {
            dka.close();
        }
    }

    public final void w(Rect rect, Drawable drawable, f5m f5m, qlc qlc, nwn nwn) {
        if (drawable != null) {
            BaseActivity baseActivity = this.l;
            boolean z2 = true;
            if (!(baseActivity == null || baseActivity.getResources().getConfiguration().orientation == 1)) {
                z2 = false;
            }
            if (z2 && vlc.g(qlc) == 0 && nwn.h == 0 && drawable.getIntrinsicHeight() != f5m.getIntrinsicHeight()) {
                rect.bottom -= (int) (((float) (rect.height() * (drawable.getIntrinsicHeight() - f5m.getIntrinsicHeight()))) / ((float) drawable.getIntrinsicHeight()));
            }
        }
    }

    public final void x(qlc qlc, Function0<Unit> function0, Drawable drawable, boolean z2) {
        if (Intrinsics.areEqual(this.m.getTag(), PhotoEditorType.GROUP_PHOTO.getTag())) {
            fw4.b(y41.f12395a, new b7g(this, qlc, function0, drawable, z2));
        } else if (vlc.r(qlc)) {
            fw4.g(Dispatchers.getIO(), new c7g(qlc, this, function0, drawable, z2), 1);
        } else {
            y(qlc, function0, drawable, z2);
        }
    }

    public final void y(qlc qlc, Function0<Unit> function0, Drawable drawable, boolean z2) {
        if (!ypc.c().a().booleanValue()) {
            kim.g(R$string.photopage_menu_can_not_create_multiple_editor_and_export);
            kg8.b("PhotoMenuEditActionRule", 3, "[doEditImageAfterCheck] have exist an editor, can't do edit. ignore!");
            function0.invoke();
            return;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.c), tfj.i(Dispatchers.INSTANCE), null, new b(this, qlc, function0, drawable, z2, null), 2, null);
    }
}
