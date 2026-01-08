package com.oplus.aiunit.vision;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import com.client.platform.opensdk.pay.PayResponse;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoBestFace;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoFeature;
import com.oplus.aiunit.vision.bd9;
import com.oplus.aiunit.vision.ebi;
import com.oplus.appability.impl.AppAbilityBrokerImpl;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.gallery.framework.abilities.groupphoto.GPVersion;
import com.oplus.gallery.framework.abilities.groupphoto.engine.GroupPhotoStatus;
import com.oplus.gallery.framework.datatmp.R$array;
import java.io.FileDescriptor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.Job;
import org.apache.commons.io.FilenameUtils;

/* compiled from: GroupPhotoAbilityImpl.kt */
@SourceDebugExtension({"SMAP\nGroupPhotoAbilityImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/groupphoto/GroupPhotoAbilityImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1254:1\n1864#2,3:1255\n1#3:1258\n*S KotlinDebug\n*F\n+ 1 GroupPhotoAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/groupphoto/GroupPhotoAbilityImpl\n*L\n325#1:1255,3\n*E\n"})
/* loaded from: classes9.dex */
public final class q99 extends fl implements lba {
    public final Context b;
    public h7a c;
    public g5a d;
    public aqa e;
    public boolean f;
    public final q99 g = this;
    public final Lazy h = LazyKt.lazy(j.INSTANCE);
    public final Lazy i = LazyKt.lazy(e.INSTANCE);
    public final Lazy j = LazyKt.lazy(g0.INSTANCE);

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f8876a;

        static {
            int[] iArr = new int[GroupPhotoStatus.values().length];
            try {
                iArr[GroupPhotoStatus.FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GroupPhotoStatus.CANCELED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GroupPhotoStatus.COMPLETED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f8876a = iArr;
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a0 extends Lambda implements Function0<String> {
        final /* synthetic */ List<byte[]> $extraFrameList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a0(List<byte[]> list) {
            super(0);
            this.$extraFrameList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return dic.a(this.$extraFrameList, new StringBuilder("[startPreHandle] getExtraFrameByteArr done, extraFrame size="));
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<checkEnoughSpace> some wrong! return false";
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b0 extends Lambda implements Function0<String> {
        public static final b0 INSTANCE = new b0();

        public b0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startPreHandle] failed get extraFrame, preHandle skip..";
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<decodeExtraBitmap> decode from byteArray error! return null!";
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c0 extends Lambda implements Function0<String> {
        public static final c0 INSTANCE = new c0();

        public c0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<startResolutionOptimized> current device is not support groupPhoto! Callback failed!";
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<decodeExtraBitmap> force open flipBitmapHorizontally!";
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d0 extends Lambda implements Function0<String> {
        public static final d0 INSTANCE = new d0();

        public d0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<startResolutionOptimized> current device is not enough disk space ! Callback failed!";
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<dh8> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final dh8 invoke() {
            return new dh8();
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class e0 extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e0(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<startResolutionOptimized> parseOriginalFileFaceInfo cost time =");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return i3c.a(j, sb, " ms.");
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<getImageDeviceInfo> not support return null!";
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class f0 extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f0(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<startResolutionOptimized> prepare data cost time =");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<getExpOptimizedFaceList> open file failed, null will be returned.";
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class g0 extends Lambda implements Function0<String[]> {
        public static final g0 INSTANCE = new g0();

        public g0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String[] invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return context.getResources().getStringArray(R$array.base_tagflags_prefixes);
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<getOriginFaceList> open file failed, null will be returned.";
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.a(System.currentTimeMillis(), this.$startTime, new StringBuilder("[getOriginFaceList] cost time = "));
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<hb9> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final hb9 invoke() {
            return new hb9();
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<isGroupPhoto>, not found. e=" + this.$it + " return false!";
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ String $mimeType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str) {
            super(0);
            this.$mimeType = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("<isItemSupportGroupPhoto> mimeType("), this.$mimeType, ") is not support, return false!");
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<isItemSupportGroupPhoto> not GroupPhoto image, return false!";
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<isItemSupportGroupPhoto> isBestTakeSupport, return false!";
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<Boolean> $hasFaceInfoInFile;
        final /* synthetic */ boolean $isGroupPhoto;
        final /* synthetic */ boolean $isHeifOrHeic;
        final /* synthetic */ boolean $isJpeg;
        final /* synthetic */ boolean $isSupportFormat;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(boolean z, boolean z2, boolean z3, boolean z4, Ref.ObjectRef<Boolean> objectRef) {
            super(0);
            this.$isJpeg = z;
            this.$isSupportFormat = z2;
            this.$isHeifOrHeic = z3;
            this.$isGroupPhoto = z4;
            this.$hasFaceInfoInFile = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isItemSupportGroupPhoto] isJpeg=" + this.$isJpeg + ", isSupportFormat=" + this.$isSupportFormat + " isHeifOrHeic=" + this.$isHeifOrHeic + ", isGroupPhoto=" + this.$isGroupPhoto + " hasFaceInfoInFile=" + this.$hasFaceInfoInFile.element;
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isConfigSupportGroupPhoto;
        final /* synthetic */ boolean $isEngineSupport;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(boolean z, boolean z2) {
            super(0);
            this.$isConfigSupportGroupPhoto = z;
            this.$isEngineSupport = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<isSupportGroupPhoto> isConfigSupportGroupPhoto=" + this.$isConfigSupportGroupPhoto + ", isEngineSupport=" + this.$isEngineSupport;
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ List<byte[]> $extraFrameList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(List<byte[]> list) {
            super(0);
            this.$extraFrameList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return dic.a(this.$extraFrameList, new StringBuilder("parseExtraFrame，getExtraFrameByteArr done, extraFrame size="));
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class r extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(int i) {
            super(0);
            this.$index = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("parseExtraFrame，extraFrame decode failed!, frameIndex="), this.$index, ". faceCluster will fail!");
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class s extends Lambda implements Function0<String> {
        public static final s INSTANCE = new s();

        public s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "parseExtraFrame，failed get extraFrame, preHandle skip..";
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.groupphoto.GroupPhotoAbilityImpl$releaseExpressionResource$1", f = "GroupPhotoAbilityImpl.kt", i = {}, l = {PayResponse.ERROR_PAY_FAIL}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class t extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ q99 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(q99 q99, Continuation<? super t> continuation) {
            super(2, continuation);
            this.this$0 = q99;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new t(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                aba e3 = this.this$0.e3();
                this.label = 1;
                if (e3.release() == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((t) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class u extends Lambda implements Function0<String> {
        final /* synthetic */ long $releaseStartTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(long j) {
            super(0);
            this.$releaseStartTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<releaseResource> cost time=");
            long j = this.$releaseStartTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    @SourceDebugExtension({"SMAP\nGroupPhotoAbilityImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/groupphoto/GroupPhotoAbilityImpl$saveFile$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1254:1\n1#2:1255\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class v extends Lambda implements Function2<tb9, FileExtendedContainer.Editor, Boolean> {
        final /* synthetic */ own $watermarkParams;
        final /* synthetic */ q99 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(own own, q99 q99) {
            super(2);
            this.$watermarkParams = own;
            this.this$0 = q99;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable] */
        public final Boolean invoke(tb9 tb9, FileExtendedContainer.Editor editor) {
            boolean z;
            Intrinsics.checkNotNullParameter(tb9, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(editor, "editor");
            qi8.d("handle-WaterMark");
            own own = this.$watermarkParams;
            if (own != null) {
                aqa aqa = this.this$0.e;
                th = 0;
                orn h1 = aqa != null ? aqa.h1() : th;
                if (h1 != null) {
                    try {
                        h1.s(own.b, editor);
                        h1.Q(own.f8260a, editor);
                        kg8.b("GroupPhotoAbilityImpl", 5, "<exchangePresentContent> save watermarkInfo and capture success");
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                } else {
                    kg8.G(3, "GroupPhotoAbilityImpl", "<exchangePresentContent> watermarkFileOperator is null");
                    z = false;
                    return Boolean.valueOf(z);
                }
            } else {
                kg8.b("GroupPhotoAbilityImpl", 3, "<exchangePresentContent> without watermark no operation required");
                qi8.g();
            }
            z = true;
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class w extends Lambda implements Function0<String> {
        final /* synthetic */ GPVersion $extensionVersion;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(GPVersion gPVersion) {
            super(0);
            this.$extensionVersion = gPVersion;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startPreHandle] extensionVersion=" + this.$extensionVersion + FilenameUtils.EXTENSION_SEPARATOR;
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class x extends Lambda implements Function0<String> {
        final /* synthetic */ GPVersion $extensionVersion;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x(GPVersion gPVersion) {
            super(0);
            this.$extensionVersion = gPVersion;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startPreHandle] failed get extraFrame, preHandle skip.. extensionVersion=" + this.$extensionVersion;
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class y extends Lambda implements Function0<String> {
        public static final y INSTANCE = new y();

        public y() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startPreHandle] what happened? preHandler is null! check your code!";
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class z extends Lambda implements Function0<String> {
        public static final z INSTANCE = new z();

        public z() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startPreHandle] failed get main bitmap, preHandle skip.. ";
        }
    }

    public q99(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    public static int F2(ykh ykh) {
        int i2 = 0;
        for (GroupPhotoFeature groupPhotoFeature : ykh.f12589a) {
            if (groupPhotoFeature.isEyeOpen() == 0) {
                i2++;
            }
        }
        return i2;
    }

    public static boolean L1(Uri uri, Bitmap bitmap) {
        String b2 = wnc.b(uri);
        try {
            Result.Companion companion = Result.Companion;
            return StorageLimitHelper.f(OplusEnvironment.StorageType.PHONE_STORAGE, (new tt7(b2).t() + ((long) bitmap.getAllocationByteCount())) * ((long) 10));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            if (vp1.c(th) == null) {
                return true;
            }
            kg8.H("GroupPhotoAbilityImpl", 3, b.INSTANCE);
            return false;
        }
    }

    public static uu8 M3(ArrayList arrayList) {
        if (arrayList == null) {
            kg8.H("GroupPhotoAbilityImpl", 3, ia9.INSTANCE);
            return null;
        }
        uu8 uu8 = new uu8(new ArrayList());
        Intrinsics.checkNotNullParameter(arrayList, "faceDataList");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            in7 in7 = (in7) it.next();
            Rect rect = in7.f5560a;
            byte[] bArr = in7.b;
            uu8.f10985a.add(new GroupPhotoBestFace(0, rect, BitmapFactory.decodeByteArray(bArr, 0, bArr.length), 0));
        }
        return uu8;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00d1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object Y0(com.oplus.aiunit.vision.q99 r21, java.util.List r22, int r23, com.oplus.aiunit.vision.xkh r24, kotlin.coroutines.Continuation r25) {
        /*
        // Method dump skipped, instructions count: 254
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.q99.Y0(com.oplus.aiunit.vision.q99, java.util.List, int, com.oplus.aiunit.vision.xkh, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x008e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a1(com.oplus.aiunit.vision.q99 r20, android.graphics.Bitmap r21, int r22, com.oplus.aiunit.vision.xkh r23, kotlin.coroutines.Continuation r24) {
        /*
            r0 = r24
            boolean r1 = r0 instanceof com.oplus.aiunit.vision.ea9
            if (r1 == 0) goto L_0x0015
            r1 = r0
            com.oplus.aiunit.vision.ea9 r1 = (com.oplus.aiunit.vision.ea9) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0015
            int r2 = r2 - r3
            r1.label = r2
            goto L_0x001a
        L_0x0015:
            com.oplus.aiunit.vision.ea9 r1 = new com.oplus.aiunit.vision.ea9
            r1.<init>(r0)
        L_0x001a:
            r7 = r1
            java.lang.Object r0 = r7.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r7.label
            r8 = 5
            r3 = 1
            java.lang.String r9 = "GroupPhotoAbilityImpl"
            if (r2 == 0) goto L_0x004a
            if (r2 != r3) goto L_0x0042
            long r1 = r7.J$0
            java.lang.Object r3 = r7.L$2
            com.oplus.aiunit.vision.xkh r3 = (com.oplus.aiunit.vision.xkh) r3
            java.lang.Object r4 = r7.L$1
            android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4
            java.lang.Object r5 = r7.L$0
            com.oplus.aiunit.vision.q99 r5 = (com.oplus.aiunit.vision.q99) r5
            kotlin.ResultKt.throwOnFailure(r0)
            r10 = r1
            r13 = r3
            r12 = r4
            r2 = r0
            r0 = r5
            goto L_0x0079
        L_0x0042:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x004a:
            kotlin.ResultKt.throwOnFailure(r0)
            long r10 = java.lang.System.currentTimeMillis()
            com.oplus.aiunit.vision.fa9 r0 = new com.oplus.aiunit.vision.fa9
            r6 = r22
            r0.<init>(r6)
            com.oplus.aiunit.vision.kg8.c(r9, r8, r0)
            r4 = 1
            java.lang.String r5 = "0"
            r0 = r20
            r7.L$0 = r0
            r12 = r21
            r7.L$1 = r12
            r13 = r23
            r7.L$2 = r13
            r7.J$0 = r10
            r7.label = r3
            r2 = r20
            r3 = r21
            java.lang.Object r2 = r2.u2(r3, r4, r5, r6, r7)
            if (r2 != r1) goto L_0x0079
            goto L_0x00bd
        L_0x0079:
            r1 = r2
            com.oplus.aiunit.vision.ykh r1 = (com.oplus.aiunit.vision.ykh) r1
            r2 = 0
            r3 = 0
            if (r1 != 0) goto L_0x008e
            r0 = 3
            com.oplus.aiunit.vision.ha9 r1 = com.oplus.aiunit.vision.ha9.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r9, r0, r1)
            r0 = 0
            r4 = -1
            r13.c(r4, r3, r0)
            r1 = r2
            goto L_0x00bd
        L_0x008e:
            com.oplus.aiunit.vision.ga9 r4 = new com.oplus.aiunit.vision.ga9
            r4.<init>(r1)
            com.oplus.aiunit.vision.kg8.c(r9, r8, r4)
            r0.getClass()
            com.oplus.aiunit.vision.y41 r14 = com.oplus.aiunit.vision.y41.f12395a
            r15 = 0
            r16 = 0
            com.oplus.aiunit.vision.s99 r0 = new com.oplus.aiunit.vision.s99
            java.lang.String r4 = "main-detect"
            r0.<init>(r1, r4, r2)
            r18 = 3
            r19 = 0
            r17 = r0
            kotlinx.coroutines.BuildersKt.launch$default(r14, r15, r16, r17, r18, r19)
            int r0 = F2(r1)
            long r4 = java.lang.System.currentTimeMillis()
            long r4 = r4 - r10
            r13.c(r3, r0, r4)
            r12.recycle()
        L_0x00bd:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.q99.a1(com.oplus.aiunit.vision.q99, android.graphics.Bitmap, int, com.oplus.aiunit.vision.xkh, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Bitmap m2(byte[] bArr) {
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        if (decodeByteArray == null || decodeByteArray.isRecycled()) {
            kg8.s("GroupPhotoAbilityImpl", 3, null, c.INSTANCE, 4);
            return null;
        } else if (!fo7.h("debug.group.photo.decode.flip", false)) {
            return decodeByteArray;
        } else {
            kg8.H("GroupPhotoAbilityImpl", 3, d.INSTANCE);
            long currentTimeMillis = System.currentTimeMillis();
            int width = decodeByteArray.getWidth();
            int height = decodeByteArray.getHeight();
            if (width <= 0 || height <= 0) {
                kg8.K("BitmapUtils", "<flipBitmapHorizontally> srcBitmap size is wrong! return origin!", null);
                return decodeByteArray;
            }
            Matrix matrix = new Matrix();
            matrix.setScale(-1.0f, 1.0f, ((float) width) / 2.0f, ((float) height) / 2.0f);
            Bitmap createBitmap = Bitmap.createBitmap(decodeByteArray, 0, 0, width, height, matrix, true);
            decodeByteArray.recycle();
            xn.c(currentTimeMillis, new StringBuilder("<flipBitmapHorizontally> costTime="), "BitmapUtils", null);
            return createBitmap;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00f4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object q1(kotlin.jvm.functions.Function1 r21, com.oplus.aiunit.vision.xkh r22, com.oplus.aiunit.vision.q99 r23, int r24, int r25, kotlin.coroutines.Continuation r26) {
        /*
        // Method dump skipped, instructions count: 302
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.q99.q1(kotlin.jvm.functions.Function1, com.oplus.aiunit.vision.xkh, com.oplus.aiunit.vision.q99, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.lba
    public final byte[] B(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "originFaceData");
        return q3().B(bArr);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.wu7] */
    @Override // com.oplus.aiunit.vision.lba
    public final wu7 E1(Uri uri) {
        wu7 wu7;
        Intrinsics.checkNotNullParameter(uri, "uri");
        long currentTimeMillis = System.currentTimeMillis();
        tb9 tb9 = new tb9();
        try {
            th = 0;
            if (!bba.b(tb9, this.b, uri)) {
                kg8.H("GroupPhotoAbilityImpl", 3, h.INSTANCE);
                return th;
            }
            byte[] a1 = tb9.a1();
            if (a1 != null) {
                wu7 = tb9.Q(a1);
            } else {
                wu7 = th;
            }
            kg8.c("GroupPhotoAbilityImpl", 5, new i(currentTimeMillis));
            return wu7;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Override // com.oplus.aiunit.vision.lba
    public final boolean E2(boolean z2) {
        this.f = z2;
        return q3().cancelProcess();
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARN: Type inference failed for: r9v5, types: [T, java.lang.Boolean, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0089  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.lba
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean F0(java.lang.String r10, boolean r11, java.lang.String r12, boolean r13) {
        /*
            r9 = this;
            java.lang.String r0 = "mimeType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "filePath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            boolean r2 = com.oplus.aiunit.vision.t0d.k(r10)
            boolean r4 = com.oplus.aiunit.vision.t0d.i(r10)
            r1 = 1
            r3 = 0
            if (r2 != 0) goto L_0x001b
            if (r4 == 0) goto L_0x0019
            goto L_0x001b
        L_0x0019:
            r5 = r3
            goto L_0x001c
        L_0x001b:
            r5 = r1
        L_0x001c:
            r7 = 5
            java.lang.String r8 = "GroupPhotoAbilityImpl"
            if (r5 != 0) goto L_0x002a
            com.oplus.aiunit.vision.q99$l r9 = new com.oplus.aiunit.vision.q99$l
            r9.<init>(r10)
            com.oplus.aiunit.vision.kg8.c(r8, r7, r9)
            return r3
        L_0x002a:
            if (r11 != 0) goto L_0x0032
            com.oplus.aiunit.vision.q99$m r9 = com.oplus.aiunit.vision.q99.m.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r8, r7, r9)
            return r3
        L_0x0032:
            if (r13 == 0) goto L_0x003a
            com.oplus.aiunit.vision.q99$n r9 = com.oplus.aiunit.vision.q99.n.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r8, r7, r9)
            return r3
        L_0x003a:
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            com.oplus.aiunit.vision.tb9 r10 = new com.oplus.aiunit.vision.tb9
            r10.<init>()
            android.content.Context r9 = r9.b     // Catch: all -> 0x0095
            com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode r13 = com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode.MODE_READ     // Catch: all -> 0x0095
            boolean r9 = r10.s(r9, r12, r13)     // Catch: all -> 0x0095
            r12 = 0
            if (r9 != 0) goto L_0x005c
            com.oplus.aiunit.vision.aa9 r9 = com.oplus.aiunit.vision.aa9.INSTANCE     // Catch: all -> 0x0095
            r13 = 3
            com.oplus.aiunit.vision.kg8.H(r8, r13, r9)     // Catch: all -> 0x0095
            kotlin.io.CloseableKt.closeFinally(r10, r12)
            goto L_0x0064
        L_0x005c:
            byte[] r9 = r10.a1()     // Catch: all -> 0x0095
            kotlin.io.CloseableKt.closeFinally(r10, r12)
            r12 = r9
        L_0x0064:
            if (r12 == 0) goto L_0x0071
            int r9 = r12.length
            if (r9 != 0) goto L_0x006b
            r9 = r1
            goto L_0x006c
        L_0x006b:
            r9 = r3
        L_0x006c:
            r9 = r9 ^ r1
            if (r9 != r1) goto L_0x0071
            r9 = r1
            goto L_0x0072
        L_0x0071:
            r9 = r3
        L_0x0072:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            r6.element = r9
            if (r5 == 0) goto L_0x0086
            if (r11 == 0) goto L_0x0086
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r10)
            if (r9 == 0) goto L_0x0086
            r9 = r1
            goto L_0x0087
        L_0x0086:
            r9 = r3
        L_0x0087:
            if (r9 != 0) goto L_0x0094
            com.oplus.aiunit.vision.q99$o r10 = new com.oplus.aiunit.vision.q99$o
            r1 = r10
            r3 = r5
            r5 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            com.oplus.aiunit.vision.kg8.c(r8, r7, r10)
        L_0x0094:
            return r9
        L_0x0095:
            r9 = move-exception
            throw r9     // Catch: all -> 0x0097
        L_0x0097:
            r11 = move-exception
            kotlin.io.CloseableKt.closeFinally(r10, r9)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.q99.F0(java.lang.String, boolean, java.lang.String, boolean):boolean");
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void G0(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.G0(z1a, a2a);
        AppAbilityBrokerImpl appAbilityBrokerImpl = (AppAbilityBrokerImpl) z1a;
        this.c = (h7a) appAbilityBrokerImpl.c(h7a.class);
        this.d = (g5a) appAbilityBrokerImpl.c(g5a.class);
        this.e = (aqa) appAbilityBrokerImpl.c(aqa.class);
    }

    @Override // com.oplus.aiunit.vision.lba
    public final int H1(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        tb9 tb9 = new tb9();
        try {
            bba.b(tb9, this.b, uri);
            th = null;
            return tb9.m();
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Override // com.oplus.aiunit.vision.lba
    public final Bitmap H4(Uri uri) {
        Object obj;
        Bitmap bitmap;
        boolean z2;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Bitmap bitmap2 = null;
        try {
            Result.Companion companion = Result.Companion;
            long currentTimeMillis = System.currentTimeMillis();
            ParcelFileDescriptor openFileDescriptor = this.b.getContentResolver().openFileDescriptor(uri, "r");
            if (openFileDescriptor != null) {
                bitmap = BitmapFactory.decodeFileDescriptor(openFileDescriptor.getFileDescriptor());
                StringBuilder sb = new StringBuilder("<getMainImage> bitmap is null = ");
                if (bitmap == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb.append(z2);
                sb.append(", total cost time = ");
                kg8 kg8 = kg8.f6299a;
                sb.append(System.currentTimeMillis() - currentTimeMillis);
                kg8.b("GroupPhotoAbilityImpl", 3, sb.toString());
                CloseableKt.closeFinally(openFileDescriptor, null);
            } else {
                bitmap = null;
            }
            obj = Result.m99constructorimpl(bitmap);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r10 = Result.m102exceptionOrNullimpl(obj);
        if (r10 != null) {
            kg8.l("GroupPhotoAbilityImpl", 3, "<getMainImage> = ", r10);
        }
        if (!Result.m105isFailureimpl(obj)) {
            bitmap2 = obj;
        }
        return bitmap2;
    }

    @Override // com.oplus.aiunit.vision.lba
    public final void I4(int i2, int i3, mf9 mf9, nba nba, xkh xkh) {
        Intrinsics.checkNotNullParameter(mf9, "task");
        Intrinsics.checkNotNullParameter(xkh, "preHandleCallback");
        if (nba != null) {
            nba.a(false, new FunctionReferenceImpl(mf9, xkh, this, i3, i2) { // from class: com.oplus.aiunit.vision.ka9
                final /* synthetic */ int $imageTag;
                final /* synthetic */ xkh $preHandleCallback;
                final /* synthetic */ int $rotation;
                final /* synthetic */ Function1<Continuation<? super Bitmap>, Object> $task;
                final /* synthetic */ q99 this$0;

                /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super android.graphics.Bitmap>, ? extends java.lang.Object> */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.$task = r1;
                    this.$preHandleCallback = r2;
                    this.this$0 = r3;
                    this.$imageTag = r4;
                    this.$rotation = r5;
                }

                public final Object invoke(Continuation<? super ykh> continuation) {
                    return q99.q1(this.$task, this.$preHandleCallback, this.this$0, this.$imageTag, this.$rotation, continuation);
                }
            }, null);
        }
    }

    public final void O3() {
        long currentTimeMillis = System.currentTimeMillis();
        q3().releaseMemory();
        q3().C7();
        q3().E6();
        kg8.c("GroupPhotoAbilityImpl", 5, new u(currentTimeMillis));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r28v0, resolved type: com.oplus.aiunit.vision.s3j */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Throwable, java.lang.Integer] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x006e A[Catch: all -> 0x01a8, TRY_LEAVE, TryCatch #0 {all -> 0x01a8, blocks: (B:11:0x0049, B:13:0x004f, B:16:0x005b, B:18:0x0061, B:26:0x006e), top: B:74:0x0049 }] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0165 A[Catch: all -> 0x014d, TryCatch #2 {all -> 0x014d, blocks: (B:50:0x0142, B:52:0x0148, B:56:0x0150, B:58:0x015b, B:62:0x0165, B:63:0x016c), top: B:77:0x0142 }] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x016c A[Catch: all -> 0x014d, TRY_LEAVE, TryCatch #2 {all -> 0x014d, blocks: (B:50:0x0142, B:52:0x0148, B:56:0x0150, B:58:0x015b, B:62:0x0165, B:63:0x016c), top: B:77:0x0142 }] */
    @Override // com.oplus.aiunit.vision.lba
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void P3(android.net.Uri r25, android.graphics.Bitmap r26, boolean r27, com.oplus.aiunit.vision.s3j r28) {
        /*
        // Method dump skipped, instructions count: 433
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.q99.P3(android.net.Uri, android.graphics.Bitmap, boolean, com.oplus.aiunit.vision.s3j):void");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.fb9] */
    @Override // com.oplus.aiunit.vision.lba
    public final fb9 Q7(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        th = 0;
        if (!T6()) {
            kg8.s("GroupPhotoAbilityImpl", 3, th, f.INSTANCE, 4);
            return th;
        }
        tb9 tb9 = new tb9();
        try {
            bba.b(tb9, this.b, uri);
            return tb9.n0();
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r0v12, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.lba
    public final List<qlc> S2(Uri uri, long j2, int i2) {
        long j3;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(uri, "uri");
        long currentTimeMillis = System.currentTimeMillis();
        qlc h2 = fwb.h(j45.c(uri, null));
        if (h2 != null) {
            j3 = h2.q();
        } else {
            j3 = 0;
        }
        ArrayList arrayList2 = new ArrayList();
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = new String[]{"_id", "_data", "datetaken"};
            aVar.g = "( tagflags & 4194304 = 4194304 ) AND ( datetaken BETWEEN " + (j3 - j2) + " AND " + (j3 + j2) + " ) AND (ABS(datetaken - " + j3 + ") != 0)";
            StringBuilder sb = new StringBuilder("ABS(datetaken - ");
            sb.append(j3);
            sb.append(')');
            aVar.k = sb.toString();
            aVar.l = String.valueOf(i2);
            aVar.m = new e93();
            Cursor cursor = (Cursor) aVar.b().a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                int columnIndex = cursor3.getColumnIndex("_id");
                while (cursor3.moveToNext()) {
                    qlc h3 = fwb.h(uvb.q0.d((long) cursor3.getInt(columnIndex)));
                    Intrinsics.checkNotNull(h3, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.item.MediaItem");
                    arrayList2.add(h3);
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
            }
            arrayList = Result.m99constructorimpl(arrayList2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            arrayList = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(arrayList);
        if (r1 != null) {
            kg8.l("GroupPhotoAbilityImpl", 3, "<getShortestIntervalImageList>: ", r1);
        }
        if (Result.m106isSuccessimpl(arrayList)) {
            kg8.b("GroupPhotoAbilityImpl", 5, "[getShortestIntervalImageList] total :" + (System.currentTimeMillis() - currentTimeMillis) + "ms size:" + arrayList2.size());
        }
        if (!Result.m105isFailureimpl(arrayList)) {
            arrayList2 = arrayList;
        }
        return arrayList2;
    }

    @Override // com.oplus.aiunit.vision.lba
    public final Unit S3(Uri uri, Bitmap bitmap, boolean z2, ConcurrentHashMap concurrentHashMap, ykh ykh, s3j s3j, og8 og8) {
        long currentTimeMillis = System.currentTimeMillis();
        if (!L1(uri, bitmap)) {
            kg8.H("GroupPhotoAbilityImpl", 3, qa9.INSTANCE);
            s3j.b(null);
            return Unit.INSTANCE;
        }
        s3j.d();
        ua9 ua9 = new ua9(bitmap, z2, this, uri, s3j);
        t1(this.b);
        uu8 t8 = t8(uri);
        if (t8 != null) {
            kg8.c("GroupPhotoAbilityImpl", 5, ra9.INSTANCE);
            ua9.a(t8);
            ua9.onCompleted(qb9.b(bitmap, t8));
            kg8.c("GroupPhotoAbilityImpl", 5, new sa9(currentTimeMillis));
        } else {
            yd9 yd9 = new yd9();
            Dispatchers dispatchers = Dispatchers.INSTANCE;
            Lazy lazy = oba.f7967a;
            Intrinsics.checkNotNullParameter(dispatchers, "<this>");
            Job unused = BuildersKt__Builders_commonKt.launch$default(yd9, (ExecutorCoroutineDispatcher) oba.f7967a.getValue(), null, new ta9(this, bitmap, concurrentHashMap, ykh, ua9, og8, currentTimeMillis, null), 2, null);
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.lba
    public final boolean T6() {
        boolean z2;
        Boolean l6;
        h7a h7a = this.c;
        if (h7a == null || (l6 = h7a.l6("feature_is_support_group_photo", false)) == null) {
            z2 = false;
        } else {
            z2 = l6.booleanValue();
        }
        boolean M4 = q3().M4();
        kg8.c("GroupPhotoAbilityImpl", 5, new p(z2, M4));
        if (!z2 || !M4) {
            return false;
        }
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r12v0, resolved type: com.oplus.aiunit.vision.nba */
    /* JADX DEBUG: Multi-variable search result rejected for r13v0, resolved type: com.oplus.aiunit.vision.xkh */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable, com.oplus.aiunit.vision.ykh, kotlin.jvm.functions.Function1] */
    @Override // com.oplus.aiunit.vision.lba
    public final void X0(Uri uri, boolean z2, Bitmap bitmap, int i2, nba nba, xkh xkh) {
        Unit unit;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(xkh, "preHandleCallback");
        Context context = this.b;
        t1(context);
        tb9 tb9 = new tb9();
        try {
            boolean b2 = bba.b(tb9, context, uri);
            th = 0;
            if (!b2) {
                kg8.G(3, "GroupPhotoAbilityImpl", "[startPreHandle] open file failed");
                xkh.a(-1, th, "fileOperator open failed");
                return;
            }
            GPVersion k2 = tb9.k();
            int i3 = 1;
            if (bi8.A() != 1 && k2.compareTo(GPVersion.GP_VERSION_1_5) < 0) {
                kg8.H("GroupPhotoAbilityImpl", 3, new w(k2));
            }
            if (tb9.Y0().b != -1) {
                kg8.H("GroupPhotoAbilityImpl", 3, new x(k2));
                xkh.a(-1, th, "image has already optimized");
            } else if (nba == 0) {
                kg8.H("GroupPhotoAbilityImpl", 3, y.INSTANCE);
                xkh.a(-1, th, "preHandler is null");
            } else if (z2) {
                if (bitmap != null) {
                    Bitmap copy = bitmap.copy(a42.f(bitmap), false);
                    Intrinsics.checkNotNullExpressionValue(copy, "copy(...)");
                    nba.a(true, new FunctionReferenceImpl(copy, i2, xkh) { // from class: com.oplus.aiunit.vision.ca9
                        final /* synthetic */ Bitmap $mainBitmap;
                        final /* synthetic */ xkh $preHandleCallback;
                        final /* synthetic */ int $rotation;

                        {
                            this.$mainBitmap = r8;
                            this.$rotation = r9;
                            this.$preHandleCallback = r10;
                        }

                        public final Object invoke(Continuation<? super ykh> continuation) {
                            return q99.a1(q99.this, this.$mainBitmap, this.$rotation, this.$preHandleCallback, continuation);
                        }
                    }, new da9(xkh, this));
                    unit = Unit.INSTANCE;
                } else {
                    unit = th;
                }
                if (unit == null) {
                    kg8.H("GroupPhotoAbilityImpl", 3, z.INSTANCE);
                    xkh.a(-1, th, "mainBitmap is null");
                }
            } else {
                ArrayList t0 = tb9.t0();
                if (t0 == null) {
                    kg8.H("GroupPhotoAbilityImpl", 3, b0.INSTANCE);
                    xkh.a(-1, th, "extraFrameData is null");
                    return;
                }
                kg8.c("GroupPhotoAbilityImpl", 5, new a0(t0));
                int size = t0.size();
                if (1 <= size) {
                    while (true) {
                        nba.a(false, new FunctionReferenceImpl(t0, i3, xkh) { // from class: com.oplus.aiunit.vision.t99
                            final /* synthetic */ List<byte[]> $extraFrameList;
                            final /* synthetic */ int $i;
                            final /* synthetic */ xkh $preHandleCallback;

                            {
                                this.$extraFrameList = r8;
                                this.$i = r9;
                                this.$preHandleCallback = r10;
                            }

                            public final Object invoke(Continuation<? super ykh> continuation) {
                                return q99.Y0(q99.this, this.$extraFrameList, this.$i, this.$preHandleCallback, continuation);
                            }
                        }, th);
                        if (i3 == size) {
                            break;
                        }
                        i3++;
                    }
                }
                Unit unit2 = Unit.INSTANCE;
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Override // com.oplus.aiunit.vision.lba
    public final Map<Integer, Bitmap> a0(long j2) {
        tb9 tb9 = new tb9();
        try {
            Uri withAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j2);
            Intrinsics.checkNotNullExpressionValue(withAppendedId, "withAppendedId(...)");
            th = null;
            if (!bba.b(tb9, this.b, withAppendedId)) {
                kg8.G(3, "GroupPhotoAbilityImpl", "parseExtraFrame，open file failed");
                return MapsKt.emptyMap();
            }
            ArrayList t0 = tb9.t0();
            if (t0 == null) {
                kg8.H("GroupPhotoAbilityImpl", 3, s.INSTANCE);
                return MapsKt.emptyMap();
            }
            kg8.c("GroupPhotoAbilityImpl", 5, new q(t0));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = t0.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Bitmap m2 = m2((byte[]) next);
                if (m2 == null) {
                    kg8.H("GroupPhotoAbilityImpl", 3, new r(i2));
                    return MapsKt.emptyMap();
                }
                linkedHashMap.put(Integer.valueOf(i2), m2);
                i2 = i3;
            }
            return linkedHashMap;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        q3().close();
    }

    public final aba e3() {
        return (aba) this.i.getValue();
    }

    @Override // com.oplus.aiunit.vision.lba
    public final Bitmap f0(Uri uri) {
        Object obj;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Bitmap bitmap2 = null;
        try {
            Result.Companion companion = Result.Companion;
            long currentTimeMillis = System.currentTimeMillis();
            Intrinsics.checkNotNullParameter(uri, "uri");
            tb9 tb9 = new tb9();
            bba.b(tb9, this.b, uri);
            byte[] X = tb9.X();
            CloseableKt.closeFinally(tb9, null);
            if (X != null) {
                boolean z2 = false;
                bitmap = BitmapFactory.decodeByteArray(X, 0, X.length);
                StringBuilder sb = new StringBuilder("<getMainImage> bitmap is null = ");
                if (bitmap == null) {
                    z2 = true;
                }
                sb.append(z2);
                sb.append(", total cost time = ");
                kg8 kg8 = kg8.f6299a;
                sb.append(System.currentTimeMillis() - currentTimeMillis);
                kg8.b("GroupPhotoAbilityImpl", 5, sb.toString());
            } else {
                bitmap = null;
            }
            obj = Result.m99constructorimpl(bitmap);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(obj);
        if (r7 != null) {
            kg8.l("GroupPhotoAbilityImpl", 3, "<getCompatSubImage> reason = ", r7);
        }
        if (!Result.m105isFailureimpl(obj)) {
            bitmap2 = obj;
        }
        return bitmap2;
    }

    @Override // com.oplus.aiunit.vision.lba
    public final nc9 f3(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (!T6()) {
            return new nc9(-1, -1);
        }
        tb9 tb9 = new tb9();
        try {
            bba.b(tb9, this.b, uri);
            th = null;
            return tb9.Y0();
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Override // com.oplus.aiunit.vision.lba
    public final nc9 i5(String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        if (!T6()) {
            return new nc9(-1, -1);
        }
        tb9 tb9 = new tb9();
        try {
            tb9.s(this.b, str, OpenFileMode.MODE_READ);
            th = null;
            return tb9.Y0();
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.lba
    public final Bitmap o4(Uri uri) {
        Object obj;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Bitmap bitmap2 = null;
        try {
            Result.Companion companion = Result.Companion;
            long currentTimeMillis = System.currentTimeMillis();
            byte[] r3 = r3(uri);
            if (r3 != null) {
                boolean z2 = false;
                bitmap = BitmapFactory.decodeByteArray(r3, 0, r3.length);
                StringBuilder sb = new StringBuilder("<getMainImage> bitmap is null = ");
                if (bitmap == null) {
                    z2 = true;
                }
                sb.append(z2);
                sb.append(", total cost time = ");
                kg8 kg8 = kg8.f6299a;
                sb.append(System.currentTimeMillis() - currentTimeMillis);
                kg8.b("GroupPhotoAbilityImpl", 5, sb.toString());
            } else {
                bitmap = null;
            }
            obj = Result.m99constructorimpl(bitmap);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r8 = Result.m102exceptionOrNullimpl(obj);
        if (r8 != null) {
            kg8.l("GroupPhotoAbilityImpl", 3, "<getLegacySubImage> reason = ", r8);
        }
        if (!Result.m105isFailureimpl(obj)) {
            bitmap2 = obj;
        }
        return bitmap2;
    }

    public final mba q3() {
        return (mba) this.h.getValue();
    }

    @Override // com.oplus.aiunit.vision.lba
    public final void r0() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(new yd9(), null, null, new r99(this, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    public final byte[] r3(Uri uri) {
        byte[] bArr;
        Intrinsics.checkNotNullParameter(uri, "uri");
        tb9 tb9 = new tb9();
        try {
            bba.b(tb9, this.b, uri);
            FileExtendedContainer fileExtendedContainer = tb9.f10276a;
            th = 0;
            if (fileExtendedContainer == null) {
                kg8.G(3, "GroupPhotoFileOperator", "[parseLegacySubImageData], fileExtendedContainer is null, return null ");
            } else {
                bArr = fileExtendedContainer.getExtensionData("group.photo.secondaryimg");
                if (bArr == null) {
                    kg8.G(3, "GroupPhotoFileOperator", "[parseLegacySubImageData], EXTENSION_KEY_GROUP_PHOTO_SECONDARY_IMG does not exist, return null ");
                }
                return bArr;
            }
            bArr = th;
            return bArr;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void s(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.s(z1a, a2a);
        h7a h7a = this.c;
        if (h7a != null) {
            h7a.close();
        }
        g5a g5a = this.d;
        if (g5a != null) {
            g5a.close();
        }
        aqa aqa = this.e;
        if (aqa != null) {
            aqa.close();
        }
        this.c = null;
    }

    @Override // com.oplus.aiunit.vision.lba
    public final void t1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        aba e3 = e3();
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        e3.b(applicationContext);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Throwable, com.oplus.aiunit.vision.uu8] */
    @Override // com.oplus.aiunit.vision.lba
    public final uu8 t8(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        tb9 tb9 = new tb9();
        try {
            boolean b2 = bba.b(tb9, this.b, uri);
            th = 0;
            if (b2) {
                return M3(tb9.G0());
            }
            kg8.H("GroupPhotoAbilityImpl", 3, g.INSTANCE);
            return th;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public final Object u2(Bitmap bitmap, boolean z2, String str, int i2, ContinuationImpl continuationImpl) {
        String str2;
        aba e3 = e3();
        if (z2) {
            str2 = "1";
        } else {
            str2 = "0";
        }
        return e3.c(bitmap, str2, str, i2);
    }

    @Override // com.oplus.aiunit.vision.lba
    public final Object v1(cua cua, pbj pbj, mn7 mn7, own own, long j2, Function1<? super xc9, Unit> function1, Continuation<? super Unit> continuation) {
        Object e2 = new bd9().e(this.b, new bd9.b(pbj.f8421a, pbj.b, pbj.c, mn7, new tt7(cua.f2995a), cua.b, cua.c, cua.d, cua.e, j2, cua.f, cua.g), new v(own, this), function1, continuation);
        if (e2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return e2;
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.lba
    public final boolean w1(long j2, long j3, boolean z2) {
        Object obj;
        Unit unit;
        if (!z2) {
            return false;
        }
        if (j3 != -1 && (j3 & 4194304) == 4194304) {
            return true;
        }
        Uri withAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j2);
        Intrinsics.checkNotNullExpressionValue(withAppendedId, "withAppendedId(...)");
        try {
            Result.Companion companion = Result.Companion;
            ParcelFileDescriptor openFileDescriptor = this.b.getContentResolver().openFileDescriptor(withAppendedId, "r");
            if (openFileDescriptor != null) {
                ExifInterface exifInterface = new ExifInterface(openFileDescriptor.getFileDescriptor());
                FileDescriptor fileDescriptor = openFileDescriptor.getFileDescriptor();
                String[] strArr = (String[]) this.j.getValue();
                Intrinsics.checkNotNullExpressionValue(strArr, "<get-tagflagsPrefixes>(...)");
                long b2 = ae7.b(exifInterface, fileDescriptor, strArr);
                if (b2 == -1 || (b2 & 4194304) != 4194304) {
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(openFileDescriptor, null);
                    unit = Unit.INSTANCE;
                } else {
                    CloseableKt.closeFinally(openFileDescriptor, null);
                    return true;
                }
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            kg8.s("GroupPhotoAbilityImpl", 3, null, new k(r6), 4);
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.lba
    public final void y8() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new t(this, null), 3, null);
    }
}
