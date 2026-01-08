package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import com.meicam.sdk.NvsARFaceContext;
import com.oplus.aiunit.vision.pyn;
import com.oplus.aiunit.vision.y11;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.ui.transition.ITransitionBoundsProvider;
import com.oplus.gallery.foundation.util.multiprocess.ITransBitmap;
import com.oplus.gallery.framework.abilities.editing.asset.MetadataType;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.framework.datatmp.R$array;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.inputarguments.InputsEditFrom;
import com.oplus.gallery.photoeditor.editingvvm.inputarguments.OriginThumbnailParseState;
import java.io.FileDescriptor;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: InputArgumentsVM.kt */
@SourceDebugExtension({"SMAP\nInputArgumentsVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputArgumentsVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/inputarguments/InputArgumentsVM\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 Uri.kt\nandroidx/core/net/UriKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1530:1\n29#2:1531\n29#2:1535\n81#3:1532\n81#3:1536\n29#4:1533\n1#5:1534\n*S KotlinDebug\n*F\n+ 1 InputArgumentsVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/inputarguments/InputArgumentsVM\n*L\n530#1:1531\n1252#1:1535\n530#1:1532\n1252#1:1536\n740#1:1533\n*E\n"})
/* loaded from: classes10.dex */
public final class f2b extends s96 {
    public final k8i<Map<String, Object>> A;
    public final k8i<Boolean> B;
    public final k8i<OriginThumbnailParseState> C;
    public boolean D;
    public boolean E;
    public boolean F;
    public c9a G;
    public com.oplus.gallery.framework.abilities.editing.sink.b H;
    public gmd<Unit> O;
    public Rect Q;
    public boolean R;
    public final Lazy S;
    public final e f;
    public final k8i<String> g;
    public final k8i<w5f> h;
    public final k8i<ko9> i;
    public final k8i<InputsEditFrom> j;
    public final k8i<Bitmap> k;
    public final k8i<Bitmap> l;
    public final k8i<rba> m;
    public final k8i<rba> n;
    public final k8i<a> o;
    public ITransitionBoundsProvider p;
    public final k8i<b65> q;
    public final k8i<opd> r;
    public final k8i<qlc> s;
    public final k8i<Boolean> t;
    public final k8i<Boolean> u;
    public final k8i<Boolean> v;
    public final k8i<Integer> w;
    public final k8i<jsn> x;
    public final k8i<jsn> y;
    public final k8i<jsn> z;
    public boolean P = true;
    public final j T = new j(this);
    public final i U = new i(this);

    /* compiled from: InputArgumentsVM.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f3934a;
        public final w9a b;

        public a(boolean z, je7 je7) {
            Intrinsics.checkNotNullParameter(je7, "rule");
            this.f3934a = z;
            this.b = je7;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f3934a == (aVar = (a) obj).f3934a && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (Boolean.hashCode(this.f3934a) * 31);
        }

        public final String toString() {
            return "Exit(isDeleteOriginPictureAfterEdited=" + this.f3934a + ", rule=" + this.b + ')';
        }
    }

    /* compiled from: InputArgumentsVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.inputarguments.InputArgumentsVM$collect$3", f = "InputArgumentsVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ f2b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(f2b f2b, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = f2b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                pyn.d dVar = pyn.b;
                Application application = this.this$0.d;
                dVar.getClass();
                Intrinsics.checkNotNullParameter(application, "context");
                if (bq4.e("feature_is_support_photo_editor_watermark", false, 6)) {
                    kg8.e("WatermarkExtendUntil", "[initCameraAddressResolver]", null);
                    gzb.e(application);
                    gq1.p(application, !bq4.e("is_region_cn", false, 6), bq4.e("feature_is_camera_config_new_project", false, 6));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: InputArgumentsVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends n67<String> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f2b f3935a;

        public c(f2b f2b) {
            this.f3935a = f2b;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final String b() {
            String str;
            b65 b65;
            f2b f2b = this.f3935a;
            xpa xpa = f2b.c;
            if (xpa == null || (b65 = (b65) han.b(xpa, "InputArgumentsVM/DataSource")) == null) {
                str = null;
            } else {
                str = b65.d;
            }
            if (!f2b.D && f2b.F) {
                return (String) y11.a.s.getValue();
            }
            if (l22.d(str)) {
                return "com.android.camera.action.REVIEW";
            }
            return "android.intent.action.VIEW";
        }
    }

    /* compiled from: InputArgumentsVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isFromCamera;
        final /* synthetic */ boolean $isUseP3ColorGamut;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z, boolean z2) {
            super(0);
            this.$isFromCamera = z;
            this.$isUseP3ColorGamut = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[collectPhotoUseP3ColorGamut] isFromCamera " + this.$isFromCamera + ", isUseP3ColorGamut " + this.$isUseP3ColorGamut;
        }
    }

    /* compiled from: InputArgumentsVM.kt */
    /* loaded from: classes10.dex */
    public static final class e implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f2b f3936a;

        public e(f2b f2b) {
            this.f3936a = f2b;
        }

        @Override // com.oplus.aiunit.vision.kui
        public final Object a(Object[] objArr) {
            BaseActivity baseActivity;
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            if (objArr.length >= 2) {
                Object obj = objArr[0];
                Intent intent = null;
                if (obj instanceof BaseActivity) {
                    baseActivity = (BaseActivity) obj;
                } else {
                    baseActivity = null;
                }
                if (baseActivity != null) {
                    Object obj2 = objArr[1];
                    if (obj2 instanceof Intent) {
                        intent = (Intent) obj2;
                    }
                    if (intent != null) {
                        this.f3936a.o(baseActivity, intent);
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: InputArgumentsVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[collectForPreviewBitmap] get thumbnail failed, error: " + this.$it;
        }
    }

    /* compiled from: InputArgumentsVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ long $tagFlagFromExif;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(long j) {
            super(0);
            this.$tagFlagFromExif = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getMediaItem],tagFlagFromExif is：" + this.$tagFlagFromExif;
        }
    }

    /* compiled from: InputArgumentsVM.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ b65 $dataSource;
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(b65 b65, Throwable th) {
            super(0);
            this.$dataSource = b65;
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[getMediaItem], openFileDescriptor error，uri:");
            sb.append(this.$dataSource.f2226a);
            sb.append(", exception:");
            return hb5.b(this.$it, sb);
        }
    }

    /* compiled from: InputArgumentsVM.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function1<ioa, Unit> {
        final /* synthetic */ f2b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(f2b f2b) {
            super(1);
            this.this$0 = f2b;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ioa ioa) {
            invoke(ioa);
            return Unit.INSTANCE;
        }

        public final void invoke(ioa ioa) {
            b65 b65;
            Intrinsics.checkNotNullParameter(ioa, "it");
            kg8.e("InputArgumentsVM", "mainTextureObserver " + ioa, null);
            f2b f2b = this.this$0;
            xpa xpa = f2b.c;
            if (xpa != null) {
                xpa.h("Pipeline/MainTexture", f2b.U);
            }
            if (xpa != null && (b65 = (b65) han.b(xpa, "InputArgumentsVM/DataSource")) != null) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(f2b, null, null, new t2b(b65, f2b, ioa, null), 3, null);
            }
        }
    }

    /* compiled from: InputArgumentsVM.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function1<up9, Unit> {
        final /* synthetic */ f2b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(f2b f2b) {
            super(1);
            this.this$0 = f2b;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(up9 up9) {
            invoke(up9);
            return Unit.INSTANCE;
        }

        public final void invoke(up9 up9) {
            k8i<rba> k8i;
            f2b f2b = this.this$0;
            xpa xpa = f2b.c;
            if (xpa != null) {
                xpa.h("Pipeline/HdrDrawable", f2b.T);
            }
            if (xpa == null || ((rba) han.b(xpa, "InputArgumentsVM/HdrDrawable")) == null) {
                kg8.e("InputArgumentsVM", "pipelineHdrObserver " + up9, null);
                if (!(up9 == null || (k8i = f2b.m) == null)) {
                    k8i.a(up9);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* compiled from: InputArgumentsVM.kt */
    @SourceDebugExtension({"SMAP\nInputArgumentsVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputArgumentsVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/inputarguments/InputArgumentsVM$resourcingAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1530:1\n29#2:1531\n81#3:1532\n*S KotlinDebug\n*F\n+ 1 InputArgumentsVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/inputarguments/InputArgumentsVM$resourcingAbility$2\n*L\n367#1:1531\n367#1:1532\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<dka> {
        final /* synthetic */ EditingVM $editingVM;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(EditingVM editingVM) {
            super(0);
            this.$editingVM = editingVM;
        }

        @Override // kotlin.jvm.functions.Function0
        public final dka invoke() {
            Context applicationContext = this.$editingVM.getApplication().getApplicationContext();
            AutoCloseable autoCloseable = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(dka.class);
            }
            return (dka) autoCloseable;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f2b(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        e eVar = new e(this);
        this.f = eVar;
        c cVar = new c(this);
        this.S = LazyKt.lazy(new k(editingVM));
        xpa xpa = this.c;
        if (xpa != null) {
            this.g = xpa.j(null, "InputArgumentsVM/EditType");
            this.j = xpa.j(null, "InputArgumentsVM/EditFrom");
            this.h = xpa.j(null, "InputArgumentsVM/PhoneInfo");
            this.i = xpa.j(null, "InputArgumentsVM/HasselWatermarkStatus");
            this.k = xpa.j(null, "InputArgumentsVM/Thumbnail");
            this.l = xpa.j(null, "InputArgumentsVM/OriginThumbnail");
            this.m = xpa.j(null, "InputArgumentsVM/HdrDrawable");
            this.n = xpa.j(null, "InputArgumentsVM/OriginHdrDrawable");
            this.q = xpa.j(null, "InputArgumentsVM/DataSource");
            this.r = xpa.j(null, "InputArgumentsVM/OLivePhotoDataSource");
            this.s = xpa.j(null, "InputArgumentsVM/MediaItem");
            this.t = xpa.j(null, "InputArgumentsVM/VideoOliveFile");
            this.x = xpa.j(null, "OperatingVM/RecoverWatermarkEffect");
            this.y = xpa.j(null, "OperatingVM/UpdateWatermarkEffect");
            this.u = xpa.j(null, "InputArgumentsVM/IsSupportLossless");
            this.v = xpa.j(null, "InputArgumentsVM/IsSupportHdrEdit");
            this.A = xpa.j(null, "InputArgumentsVM/CameraWatermarkSetting");
            this.o = xpa.j(null, "InputArgumentsVM/Exit");
            this.w = xpa.j(null, "InputArgumentsVM/MenuAutoSelect");
            this.z = xpa.j(null, "InputArgumentsVM/OriginWatermarkInfo");
            this.C = xpa.j(null, "InputArgumentsVM/OriginFileParseState");
            xpa.o("InputArgumentsVM/Collect", eVar);
            xpa.o("InputArgumentsVM/CollectPhotoPageAction", cVar);
            this.B = xpa.j(null, "InputArgumentsVM/UseP3ColorGamut");
        }
    }

    public static Bitmap q(Bundle bundle, String str) {
        Object obj;
        Bitmap bitmap;
        Bitmap bitmap2 = null;
        try {
            Result.Companion companion = Result.Companion;
            IBinder binder = bundle.getBinder(str);
            if (binder != null) {
                bitmap = ITransBitmap.Stub.asInterface(binder).getBitmap();
            } else {
                bitmap = null;
            }
            obj = Result.m99constructorimpl(bitmap);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.u("InputArgumentsVM", null, new f(r4), 2);
        }
        if (!Result.m105isFailureimpl(obj)) {
            bitmap2 = obj;
        }
        return bitmap2;
    }

    public static qlc r(b65 b65) {
        boolean z;
        Object obj;
        Object obj2;
        Unit unit;
        Object obj3;
        String str = b65.c;
        boolean z2 = true;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            obj = fwb.i(fue.b(b65.c), false, false);
        } else {
            obj = null;
        }
        Uri uri = b65.f2226a;
        if (obj == null) {
            fue c2 = j45.c(uri, null);
            if (c2 != null) {
                obj3 = j45.g(c2);
            } else {
                obj3 = null;
            }
            if (obj3 instanceof qlc) {
                obj = obj3;
            }
        }
        qlc qlc = (qlc) obj;
        if (qlc == null || qlc.Y()) {
            z2 = false;
        }
        if (z2) {
            try {
                Result.Companion companion = Result.Companion;
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
                if (openFileDescriptor != null) {
                    ExifInterface exifInterface = new ExifInterface(openFileDescriptor.getFileDescriptor());
                    FileDescriptor fileDescriptor = openFileDescriptor.getFileDescriptor();
                    Context context2 = zt4.f13129a;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context2 = null;
                    }
                    String[] stringArray = context2.getResources().getStringArray(R$array.base_tagflags_prefixes);
                    Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
                    long b2 = ae7.b(exifInterface, fileDescriptor, stringArray);
                    ((qlc) obj).e0(b2);
                    kg8.c("InputArgumentsVM", 3, new g(b2));
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(openFileDescriptor, null);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                obj2 = Result.m99constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj2);
            if (r1 != null) {
                kg8.s("InputArgumentsVM", 3, null, new h(b65, r1), 4);
            }
        }
        return qlc;
    }

    /* JADX WARNING: Removed duplicated region for block: B:129:0x032b  */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x036f  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x0378  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x03a8  */
    /* JADX WARNING: Removed duplicated region for block: B:192:0x049f  */
    /* JADX WARNING: Removed duplicated region for block: B:195:0x04a9  */
    /* JADX WARNING: Removed duplicated region for block: B:198:0x04ba  */
    /* JADX WARNING: Removed duplicated region for block: B:199:0x04cd  */
    /* JADX WARNING: Removed duplicated region for block: B:209:0x04f7  */
    /* JADX WARNING: Removed duplicated region for block: B:210:0x0500  */
    /* JADX WARNING: Removed duplicated region for block: B:213:0x0523  */
    /* JADX WARNING: Removed duplicated region for block: B:215:0x053e  */
    /* JADX WARNING: Removed duplicated region for block: B:216:0x0547  */
    /* JADX WARNING: Removed duplicated region for block: B:230:0x056f  */
    /* JADX WARNING: Removed duplicated region for block: B:233:0x0580  */
    /* JADX WARNING: Removed duplicated region for block: B:234:0x0583  */
    /* JADX WARNING: Removed duplicated region for block: B:236:0x0586  */
    /* JADX WARNING: Removed duplicated region for block: B:237:0x058d  */
    /* JADX WARNING: Removed duplicated region for block: B:279:0x062d  */
    /* JADX WARNING: Removed duplicated region for block: B:284:0x0592 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o(com.oplus.gallery.basebiz.uikit.activity.BaseActivity r38, android.content.Intent r39) {
        /*
        // Method dump skipped, instructions count: 1648
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f2b.o(com.oplus.gallery.basebiz.uikit.activity.BaseActivity, android.content.Intent):void");
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        xpa xpa = this.c;
        if (xpa != null) {
            han.l(xpa, "Pipeline/HdrDrawable", this.T);
            han.l(xpa, "Pipeline/MainTexture", this.U);
            this.O = han.k(xpa, "TransitionVM/EnterTransitionCollect");
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        zg1 X;
        ai1 ai1;
        super.onDestroy();
        xpa xpa = this.c;
        if (xpa != null) {
            com.oplus.gallery.framework.abilities.editing.sink.b bVar = this.H;
            if (bVar != null) {
                c9a c9a = this.G;
                if (!(c9a == null || (X = c9a.X()) == null || (ai1 = X.f12982a) == null)) {
                    ai1.d(IAvSink.AvSinkType.OUTPUT, bVar);
                }
                this.H = null;
            }
            c9a c9a2 = this.G;
            if (c9a2 != null) {
                int intValue = Integer.valueOf(c9a2.m()).intValue();
                Context applicationContext = this.d.getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = null;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(z8a.class);
                } else {
                    autoCloseable = null;
                }
                z8a z8a = (z8a) autoCloseable;
                if (z8a != null) {
                    z8a.r2(intValue);
                }
                this.G = null;
            }
            xpa.h("Pipeline/MainTexture", this.U);
            xpa.h("Pipeline/HdrDrawable", this.T);
            han.p(xpa, "InputArgumentsVM/HasselWatermarkStatus", this.i);
            han.p(xpa, "InputArgumentsVM/PhoneInfo", this.h);
            han.p(xpa, "InputArgumentsVM/EditType", this.g);
            han.p(xpa, "InputArgumentsVM/EditFrom", this.j);
            han.p(xpa, "InputArgumentsVM/Thumbnail", this.k);
            han.p(xpa, "InputArgumentsVM/OriginThumbnail", this.l);
            han.p(xpa, "InputArgumentsVM/HdrDrawable", this.m);
            han.p(xpa, "InputArgumentsVM/OriginHdrDrawable", this.n);
            han.p(xpa, "InputArgumentsVM/DataSource", this.q);
            han.p(xpa, "InputArgumentsVM/OLivePhotoDataSource", this.r);
            han.p(xpa, "InputArgumentsVM/MediaItem", this.s);
            han.p(xpa, "InputArgumentsVM/VideoOliveFile", this.t);
            han.p(xpa, "InputArgumentsVM/IsSupportLossless", this.u);
            han.p(xpa, "InputArgumentsVM/IsSupportHdrEdit", this.v);
            han.p(xpa, "InputArgumentsVM/Exit", this.o);
            han.p(xpa, "OperatingVM/RecoverWatermarkEffect", this.x);
            han.p(xpa, "OperatingVM/UpdateWatermarkEffect", this.y);
            han.p(xpa, "InputArgumentsVM/CameraWatermarkSetting", this.A);
            han.p(xpa, "InputArgumentsVM/OriginWatermarkInfo", this.z);
            han.p(xpa, "InputArgumentsVM/OriginFileParseState", this.C);
            han.s(xpa, "TransitionVM/EnterTransitionCollect", this.O);
            xpa.b("InputArgumentsVM/Collect", this.f);
            han.p(xpa, "InputArgumentsVM/UseP3ColorGamut", this.B);
        }
    }

    public final void p(boolean z) {
        boolean z2;
        Object obj;
        Map map;
        ColorSpace colorSpace = null;
        Boolean bool = null;
        if (z) {
            xpa xpa = this.c;
            if (xpa == null || (map = (Map) han.b(xpa, "InputArgumentsVM/CameraWatermarkSetting")) == null) {
                obj = null;
            } else {
                obj = map.getOrDefault("ai_master_watermark_p3_enable", Boolean.FALSE);
            }
            if (obj instanceof Boolean) {
                bool = (Boolean) obj;
            }
            if (bool != null) {
                z2 = bool.booleanValue();
            } else {
                z2 = false;
            }
        } else {
            Object t = this.f9810a.b.t(MetadataType.EXTENDED, "color.space");
            if (t instanceof ColorSpace) {
                colorSpace = (ColorSpace) t;
            }
            z2 = Intrinsics.areEqual(colorSpace, ColorSpace.get(ColorSpace.Named.DISPLAY_P3));
        }
        kg8.c("InputArgumentsVM", 3, new d(z, z2));
        k8i<Boolean> k8i = this.B;
        if (k8i != null) {
            k8i.a(Boolean.valueOf(z2));
        }
    }

    public final void t(qlc qlc) {
        k8i<qlc> k8i = this.s;
        if (k8i != null) {
            k8i.a(qlc);
        }
        k8i<Boolean> k8i2 = this.t;
        if (k8i2 != null) {
            boolean z = false;
            if (bq4.e("feature_is_support_olive", false, 6) && (vlc.r(qlc) || this.f9810a.b.B(NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS))) {
                z = true;
            }
            k8i2.a(Boolean.valueOf(z));
        }
    }
}
