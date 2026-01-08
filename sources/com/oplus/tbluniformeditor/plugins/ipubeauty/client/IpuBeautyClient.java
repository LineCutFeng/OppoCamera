package com.oplus.tbluniformeditor.plugins.ipubeauty.client;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bo7;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.jb5;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.lo7;
import com.oplus.aiunit.vision.mo7;
import com.oplus.aiunit.vision.vp1;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.ocs.camera.ipuapi.IPUClient;
import com.oplus.ocs.camera.ipuapi.process.ProcessConfig;
import com.oplus.ocs.camera.ipuapi.process.face.FaceBeautyItemsManager;
import com.oplus.ocs.camera.ipuapi.process.face.a;
import com.oplus.tbluniformeditor.common.gl.OpenGlUtil;
import com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const;
import com.oplus.tbluniformeditor.plugins.ipubeauty.data.IpuBeautyExtendData;
import com.oplus.tbluniformeditor.plugins.ipubeauty.data.IpuBeautySourceInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IpuBeautyClient.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 92\u00020\u0001:\u00019B\u000f\u0012\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b7\u00108J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0014\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002J \u0010\u0014\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J@\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00160\n2\u0006\u0010\u0015\u001a\u00020\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0002J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0012H\u0002J+\u0010\u001f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\u001c\u001a\u00020\u00122\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u0012H\u0002J\"\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u001e\u0010%\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012J\u0006\u0010&\u001a\u00020\"R\u0014\u0010(\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001b\u00101\u001a\u00020,8BX\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0016\u00102\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00103R\u0018\u00105\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u0006:"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/ipubeauty/client/IpuBeautyClient;", "", "Lcom/oplus/ocs/camera/ipuapi/process/face/a;", "createFaceProcessUnit", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/oplus/tbluniformeditor/plugins/ipubeauty/data/IpuBeautyExtendData;", "data", "", "initFaceProcess", "Lkotlin/Pair;", "", "doFaceDetect", "Lcom/oplus/tbluniformeditor/plugins/ipubeauty/data/IpuBeautySourceInfo;", "sourceInfo", "preprocessIfNeed", "", "effectParam", "", "type", "addEffect", "cmd", "Lcom/oplus/aiunit/vision/mo7;", "doProcessImage", "name", "Lcom/oplus/ocs/camera/ipuapi/process/face/FaceBeautyItemsManager$FaceBeautyItem$FaceBeautyType;", "getBeautyType", ExifInterface.GPS_DIRECTION_TRUE, "funcString", "Lkotlin/Function0;", "func", "checkGLEnv", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", NotificationCompat.CATEGORY_MESSAGE, "", "checkGLError", "faceDetect", "effectRender", "release", "Landroid/content/Context;", "context", "Landroid/content/Context;", "faceProcessUnit", "Lcom/oplus/ocs/camera/ipuapi/process/face/a;", "Lcom/oplus/ocs/camera/ipuapi/process/ProcessConfig;", "config$delegate", "Lkotlin/Lazy;", IndexProtocol.METHOD_GET_CONFIG, "()Lcom/oplus/ocs/camera/ipuapi/process/ProcessConfig;", "config", "hasPreprocess", "Z", "hasInit", "localBitmap", "Landroid/graphics/Bitmap;", "<init>", "(Landroid/content/Context;)V", "Companion", "libipubeautyplugin_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nIpuBeautyClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IpuBeautyClient.kt\ncom/oplus/tbluniformeditor/plugins/ipubeauty/client/IpuBeautyClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,352:1\n1#2:353\n*E\n"})
/* loaded from: classes3.dex */
public final class IpuBeautyClient {
    public static final Companion Companion = new Companion(null);
    private static final int DEFAULT_INDEX = 0;
    private static final float DEFAULT_SCALE = 1.0f;
    private static final int SINGLE_ITEM_SIZE = 2;
    private static final String TAG = "IpuBeautyClient";
    private final Context context;
    private boolean hasInit;
    private boolean hasPreprocess;
    private Bitmap localBitmap;
    private a faceProcessUnit = createFaceProcessUnit();
    private final Lazy config$delegate = LazyKt.lazy(IpuBeautyClient$config$2.INSTANCE);

    /* compiled from: IpuBeautyClient.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bJ\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tXT¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/ipubeauty/client/IpuBeautyClient$Companion;", "", "()V", "DEFAULT_INDEX", "", "DEFAULT_SCALE", "", "SINGLE_ITEM_SIZE", "TAG", "", "getFaceBeautyItemList", "", "Lcom/oplus/ocs/camera/ipuapi/process/face/FaceBeautyItemsManager$FaceBeautyItem;", "getMultiItemDefaultValues", "", "libipubeautyplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nIpuBeautyClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IpuBeautyClient.kt\ncom/oplus/tbluniformeditor/plugins/ipubeauty/client/IpuBeautyClient$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,352:1\n766#2:353\n857#2,2:354\n1549#2:356\n1620#2,3:357\n*S KotlinDebug\n*F\n+ 1 IpuBeautyClient.kt\ncom/oplus/tbluniformeditor/plugins/ipubeauty/client/IpuBeautyClient$Companion\n*L\n295#1:353\n295#1:354,2\n297#1:356\n297#1:357,3\n*E\n"})
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final List<Integer> getMultiItemDefaultValues() {
            List<FaceBeautyItemsManager.FaceBeautyItem> faceBeautyItemList = getFaceBeautyItemList();
            if (faceBeautyItemList == null) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = faceBeautyItemList.iterator();
            while (true) {
                boolean z = false;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((FaceBeautyItemsManager.FaceBeautyItem) next).e == null) {
                    z = true;
                }
                if (z) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                FaceBeautyItemsManager.FaceBeautyItem faceBeautyItem = (FaceBeautyItemsManager.FaceBeautyItem) it2.next();
                arrayList2.add(0);
            }
            return arrayList2;
        }

        public final List<FaceBeautyItemsManager.FaceBeautyItem> getFaceBeautyItemList() {
            try {
                Result.Companion companion = Result.Companion;
                ArrayList g = a.g();
                cj0.c(IpuBeautyClient.TAG, "getFaceBeautyItemList original size " + g.size());
                Intrinsics.checkNotNullExpressionValue(g, "result");
                return CollectionsKt.toMutableList((Collection) CollectionsKt.filterNotNull(g));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Throwable c = vp1.c(th);
                if (c != null) {
                    cj0.f(IpuBeautyClient.TAG, "getFaceBeautyItemList. " + c, null);
                }
                return null;
            }
        }

        private Companion() {
        }
    }

    public IpuBeautyClient(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final int addEffect(IpuBeautySourceInfo ipuBeautySourceInfo, int[] iArr, String str) {
        cj0.c(TAG, "addEffect. effectParam: $" + ArraysKt.toList(iArr));
        Pair<Integer, mo7> doProcessImage = doProcessImage(2, ipuBeautySourceInfo, iArr, str);
        return IpuBeautyClientKt.getCode(doProcessImage.getSecond(), 2, doProcessImage.getFirst().intValue());
    }

    private final <T> T checkGLEnv(String str, Function0<? extends T> function0) {
        try {
            checkGLError("before call " + str);
            return (T) function0.invoke();
        } finally {
            checkGLError(lda.b("after called ", str));
        }
    }

    private final void checkGLError(String str) {
        OpenGlUtil.c(str);
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        if (!(!eglGetDisplay.equals(EGL14.EGL_NO_DISPLAY))) {
            throw new OpenGlUtil.GlException("No EGL display.");
        } else if (EGL14.eglInitialize(eglGetDisplay, new int[1], 0, new int[1], 0)) {
            OpenGlUtil.b();
            EGLContext eglGetCurrentContext = EGL14.eglGetCurrentContext();
            if (Intrinsics.areEqual(eglGetDisplay, EGL14.EGL_NO_DISPLAY) || Intrinsics.areEqual(eglGetCurrentContext, EGL14.EGL_NO_CONTEXT)) {
                jb5.a("checkGLError. egl error ", str, TAG, null);
            }
        } else {
            throw new OpenGlUtil.GlException("Error in eglInitialize.");
        }
    }

    private final a createFaceProcessUnit() {
        com.oplus.ocs.camera.ipuapi.process.a a2 = IPUClient.a(this.context, a.class);
        Intrinsics.checkNotNullExpressionValue(a2, "createFeature(\n         …nit::class.java\n        )");
        return (a) a2;
    }

    private final Pair<Integer, Boolean> doFaceDetect() {
        Pair doProcessImage$default = doProcessImage$default(this, 0, null, null, null, 14, null);
        return new Pair<>(Integer.valueOf(IpuBeautyClientKt.getCode((mo7) doProcessImage$default.getSecond(), 0, ((Number) doProcessImage$default.getFirst()).intValue())), Boolean.valueOf(IpuBeautyClientKt.haveFace((mo7) doProcessImage$default.getSecond())));
    }

    private final Pair<Integer, mo7> doProcessImage(int i, IpuBeautySourceInfo ipuBeautySourceInfo, int[] iArr, String str) {
        Object obj;
        lo7 lo7 = new lo7();
        lo7.d = i;
        int i2 = 0;
        if (ipuBeautySourceInfo != null) {
            lo7.e = ipuBeautySourceInfo.getInTextureId();
            lo7.f = ipuBeautySourceInfo.getOutTextureId();
            lo7.g = ipuBeautySourceInfo.getTextureType();
            lo7.h = ipuBeautySourceInfo.getOutTextureWidth();
            lo7.i = ipuBeautySourceInfo.getOutTextureHeight();
            int i3 = lo7.a.f6853a[getBeautyType(str).ordinal()];
            if (i3 == 1) {
                lo7.j = 2;
            } else if (i3 != 2) {
                lo7.j = 0;
            } else {
                lo7.j = 1;
            }
            lo7.k = ipuBeautySourceInfo.getInputFunctionType();
        }
        if (iArr != null) {
            int[] plus = ArraysKt.plus(CollectionsKt.toIntArray(Companion.getMultiItemDefaultValues()), iArr);
            cj0.c(TAG, "doProcessImage. finalBeautyParam: " + ArraysKt.toList(plus));
            lo7.c = plus;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl((mo7) checkGLEnv("processImage-" + i, new Function0<mo7>(this, lo7) { // from class: com.oplus.tbluniformeditor.plugins.ipubeauty.client.IpuBeautyClient$doProcessImage$faceProcessResult$1$1
                final /* synthetic */ lo7 $processParameter;
                final /* synthetic */ IpuBeautyClient $this_runCatching;

                {
                    this.$this_runCatching = r1;
                    this.$processParameter = r2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final mo7 invoke() {
                    a access$getFaceProcessUnit$p = IpuBeautyClient.access$getFaceProcessUnit$p(this.$this_runCatching);
                    if (access$getFaceProcessUnit$p != null) {
                        return access$getFaceProcessUnit$p.a(this.$processParameter, IpuBeautyClient.access$getConfig(this.$this_runCatching));
                    }
                    return null;
                }
            }));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r8 = Result.m102exceptionOrNullimpl(obj);
        if (r8 != null) {
            cj0.f(TAG, "doProcessImage. code = 815, error msg = " + r8.getMessage(), null);
            i2 = Const.CODE_IPU_BEAUTY_PROCESS_IMAGE_ERROR;
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        mo7 mo7 = (mo7) obj;
        return new Pair<>(Integer.valueOf(IpuBeautyClientKt.getCode(mo7, i, i2)), mo7);
    }

    public static /* synthetic */ Pair doProcessImage$default(IpuBeautyClient ipuBeautyClient, int i, IpuBeautySourceInfo ipuBeautySourceInfo, int[] iArr, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            ipuBeautySourceInfo = null;
        }
        if ((i2 & 4) != 0) {
            iArr = null;
        }
        if ((i2 & 8) != 0) {
            str = "";
        }
        return ipuBeautyClient.doProcessImage(i, ipuBeautySourceInfo, iArr, str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x005c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.oplus.ocs.camera.ipuapi.process.face.FaceBeautyItemsManager.FaceBeautyItem.FaceBeautyType getBeautyType(java.lang.String r6) {
        /*
            r5 = this;
            com.oplus.ocs.camera.ipuapi.process.face.FaceBeautyItemsManager$FaceBeautyItem$FaceBeautyType r5 = com.oplus.ocs.camera.ipuapi.process.face.FaceBeautyItemsManager.FaceBeautyItem.FaceBeautyType.NONE
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x0048
            com.oplus.tbluniformeditor.plugins.ipubeauty.client.IpuBeautyClient$Companion r1 = com.oplus.tbluniformeditor.plugins.ipubeauty.client.IpuBeautyClient.Companion     // Catch: all -> 0x0048
            java.util.List r1 = r1.getFaceBeautyItemList()     // Catch: all -> 0x0048
            if (r1 == 0) goto L_0x003c
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: all -> 0x0048
            java.util.Iterator r1 = r1.iterator()     // Catch: all -> 0x0048
        L_0x0013:
            boolean r2 = r1.hasNext()     // Catch: all -> 0x0048
            if (r2 == 0) goto L_0x002d
            java.lang.Object r2 = r1.next()     // Catch: all -> 0x0048
            r3 = r2
            com.oplus.ocs.camera.ipuapi.process.face.FaceBeautyItemsManager$FaceBeautyItem r3 = (com.oplus.ocs.camera.ipuapi.process.face.FaceBeautyItemsManager.FaceBeautyItem) r3     // Catch: all -> 0x0048
            com.oplus.ocs.camera.ipuapi.process.face.FaceBeautyItemsManager$FaceBeautyItem$FaceBeautyType r3 = r3.f15987a     // Catch: all -> 0x0048
            java.lang.String r3 = r3.name()     // Catch: all -> 0x0048
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r6)     // Catch: all -> 0x0048
            if (r3 == 0) goto L_0x0013
            goto L_0x002e
        L_0x002d:
            r2 = r0
        L_0x002e:
            com.oplus.ocs.camera.ipuapi.process.face.FaceBeautyItemsManager$FaceBeautyItem r2 = (com.oplus.ocs.camera.ipuapi.process.face.FaceBeautyItemsManager.FaceBeautyItem) r2     // Catch: all -> 0x0048
            if (r2 == 0) goto L_0x003c
            com.oplus.ocs.camera.ipuapi.process.face.FaceBeautyItemsManager$FaceBeautyItem$FaceBeautyType r1 = r2.f15987a     // Catch: all -> 0x0048
            java.lang.String r2 = "it.resId"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)     // Catch: all -> 0x0048
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0043
            goto L_0x003e
        L_0x003c:
            r1 = r5
            r5 = r0
        L_0x003e:
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)     // Catch: all -> 0x0043
            goto L_0x0056
        L_0x0043:
            r5 = move-exception
            r4 = r1
            r1 = r5
            r5 = r4
            goto L_0x0049
        L_0x0048:
            r1 = move-exception
        L_0x0049:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r1)
            r4 = r1
            r1 = r5
            r5 = r4
        L_0x0056:
            java.lang.Throwable r5 = kotlin.Result.m102exceptionOrNullimpl(r5)
            if (r5 == 0) goto L_0x0074
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r2 = "getBeautyType. name: "
            r5.<init>(r2)
            r5.append(r6)
            r6 = 32
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "IpuBeautyClient"
            com.oplus.aiunit.vision.cj0.f(r6, r5, r0)
        L_0x0074:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.ipubeauty.client.IpuBeautyClient.getBeautyType(java.lang.String):com.oplus.ocs.camera.ipuapi.process.face.FaceBeautyItemsManager$FaceBeautyItem$FaceBeautyType");
    }

    /* access modifiers changed from: private */
    public final ProcessConfig getConfig() {
        return (ProcessConfig) this.config$delegate.getValue();
    }

    private final int initFaceProcess(Bitmap bitmap, IpuBeautyExtendData ipuBeautyExtendData) {
        Object obj;
        boolean z;
        cj0.c(TAG, "initFaceProcess. bitmap size: " + bitmap.getWidth() + ' ' + bitmap.getHeight() + ", data: " + ipuBeautyExtendData);
        bo7 bo7 = new bo7();
        bo7.f2452a = 1;
        bo7.c = ipuBeautyExtendData.getVersion();
        bo7.m = ipuBeautyExtendData.getFbLibVersion();
        bo7.d = ipuBeautyExtendData.getFiLibVersion();
        bo7.g = ipuBeautyExtendData.getCapMode();
        bo7.h = ipuBeautyExtendData.getCameraId();
        bo7.n = ipuBeautyExtendData.getLogicCameraId();
        bo7.i = ipuBeautyExtendData.getIso();
        bo7.j = ipuBeautyExtendData.getColorTemperature();
        bo7.k = ipuBeautyExtendData.getFaceLuma();
        bo7.e = ipuBeautyExtendData.getZoomRatio();
        bo7.f = ipuBeautyExtendData.getFaceLumaRatio();
        bo7.l = ipuBeautyExtendData.getOrientation();
        bo7.o = ipuBeautyExtendData.getFaceBeautyStrategy();
        bo7.p = ipuBeautyExtendData.getSensorName();
        String sensorName = ipuBeautyExtendData.getSensorName();
        boolean z2 = false;
        if (sensorName != null) {
            if (sensorName.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                z2 = true;
            }
        }
        bo7.b = z2;
        Ref.IntRef intRef = new Ref.IntRef();
        this.localBitmap = bitmap.copy(bitmap.getConfig(), true);
        try {
            Result.Companion companion = Result.Companion;
            a aVar = this.faceProcessUnit;
            if (aVar == null) {
                aVar = createFaceProcessUnit();
            }
            checkGLEnv("init", new Function0<Unit>(intRef, aVar, bo7, this) { // from class: com.oplus.tbluniformeditor.plugins.ipubeauty.client.IpuBeautyClient$initFaceProcess$1$1
                final /* synthetic */ Ref.IntRef $code;
                final /* synthetic */ bo7 $initParam;
                final /* synthetic */ IpuBeautyClient $this_runCatching;
                final /* synthetic */ a $unit;

                {
                    this.$code = r1;
                    this.$unit = r2;
                    this.$initParam = r3;
                    this.$this_runCatching = r4;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    Ref.IntRef intRef2 = this.$code;
                    int h = this.$unit.b(this.$initParam, IpuBeautyClient.access$getLocalBitmap$p(this.$this_runCatching));
                    IpuBeautyClient.access$setFaceProcessUnit$p(this.$this_runCatching, this.$unit);
                    intRef2.element = h;
                }
            });
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            intRef.element = Const.CODE_IPU_BEAUTY_INIT_ERROR;
            cj0.f(TAG, "initFaceProcess. code = " + intRef.element + ", error msg = " + r4.getMessage(), null);
        }
        return intRef.element;
    }

    private final int preprocessIfNeed(IpuBeautySourceInfo ipuBeautySourceInfo) {
        cj0.c(TAG, "preprocess. hasPreprocess: " + this.hasPreprocess);
        if (this.hasPreprocess) {
            return 0;
        }
        Pair doProcessImage$default = doProcessImage$default(this, 1, ipuBeautySourceInfo, null, null, 12, null);
        int i = IpuBeautyClientKt.getCode((mo7) doProcessImage$default.getSecond(), 1, ((Number) doProcessImage$default.getFirst()).intValue());
        this.hasPreprocess = true;
        return i;
    }

    public final int effectRender(IpuBeautySourceInfo ipuBeautySourceInfo, int[] iArr, String str) {
        Intrinsics.checkNotNullParameter(ipuBeautySourceInfo, "sourceInfo");
        Intrinsics.checkNotNullParameter(iArr, "effectParam");
        Intrinsics.checkNotNullParameter(str, "type");
        long currentTimeMillis = System.currentTimeMillis();
        int preprocessIfNeed = preprocessIfNeed(ipuBeautySourceInfo);
        StringBuilder a2 = be8.a("effectRender. call preprocess code: ", preprocessIfNeed, ", coat time = ");
        a2.append(System.currentTimeMillis() - currentTimeMillis);
        cj0.c(TAG, a2.toString());
        if (!(IpuBeautyClientKt.isSuccess(preprocessIfNeed))) {
            return preprocessIfNeed;
        }
        long currentTimeMillis2 = System.currentTimeMillis();
        int addEffect = addEffect(ipuBeautySourceInfo, iArr, str);
        StringBuilder a3 = be8.a("effectRender. call addEffect result ", addEffect, ", coat time = ");
        a3.append(System.currentTimeMillis() - currentTimeMillis2);
        cj0.c(TAG, a3.toString());
        return addEffect;
    }

    public final Pair<Integer, Boolean> faceDetect(Bitmap bitmap, IpuBeautyExtendData ipuBeautyExtendData) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(ipuBeautyExtendData, "data");
        long currentTimeMillis = System.currentTimeMillis();
        if (this.hasInit) {
            release();
        }
        int initFaceProcess = initFaceProcess(bitmap, ipuBeautyExtendData);
        this.hasInit = true;
        StringBuilder a2 = be8.a("faceDetect. call initFaceProcess code: ", initFaceProcess, " coat time = ");
        a2.append(System.currentTimeMillis() - currentTimeMillis);
        cj0.c(TAG, a2.toString());
        if (!(IpuBeautyClientKt.isSuccess(initFaceProcess))) {
            return new Pair<>(Integer.valueOf(initFaceProcess), Boolean.FALSE);
        }
        long currentTimeMillis2 = System.currentTimeMillis();
        Pair<Integer, Boolean> doFaceDetect = doFaceDetect();
        cj0.c(TAG, "faceDetect. call doFaceDetect  result: " + doFaceDetect + ", coat time = " + (System.currentTimeMillis() - currentTimeMillis2));
        return doFaceDetect;
    }

    public final void release() {
        cj0.c(TAG, "release. call unInit");
        checkGLEnv("uninit", new Function0<Unit>(this) { // from class: com.oplus.tbluniformeditor.plugins.ipubeauty.client.IpuBeautyClient$release$1
            final /* synthetic */ IpuBeautyClient this$0;

            {
                this.this$0 = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Unit invoke() {
                a access$getFaceProcessUnit$p = IpuBeautyClient.access$getFaceProcessUnit$p(this.this$0);
                if (access$getFaceProcessUnit$p == null) {
                    return null;
                }
                access$getFaceProcessUnit$p.f();
                return Unit.INSTANCE;
            }
        });
        this.faceProcessUnit = null;
        Bitmap bitmap = this.localBitmap;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.localBitmap = null;
        this.hasPreprocess = false;
        this.hasInit = false;
    }
}
