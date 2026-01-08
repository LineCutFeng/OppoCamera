package com.oplus.tbluniformeditor.plugins.ipubeauty.function;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.oplus.aiunit.vision.cj0;
import com.oplus.tbluniformeditor.common.gl.OpenGlUtil;
import com.oplus.tbluniformeditor.plugins.ipubeauty.client.IpuBeautyClient;
import com.oplus.tbluniformeditor.plugins.ipubeauty.data.IpuBeautyExtendData;
import com.oplus.tbluniformeditor.plugins.ipubeauty.data.IpuBeautySourceInfo;
import com.oplus.tbluniformeditor.plugins.ipubeauty.helper.IpuBeautyHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IpuBeautyEngine.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\"\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000e0\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\fJ,\u0010\u001a\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u001e2\u0006\u0010\u000f\u001a\u00020\u0010R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/ipubeauty/function/IpuBeautyEngine;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "client", "Lcom/oplus/tbluniformeditor/plugins/ipubeauty/client/IpuBeautyClient;", "getClient", "()Lcom/oplus/tbluniformeditor/plugins/ipubeauty/client/IpuBeautyClient;", "client$delegate", "Lkotlin/Lazy;", "dumpAfterAlgoIfNeed", "", "debug", "", "sourceInfo", "Lcom/oplus/tbluniformeditor/plugins/ipubeauty/data/IpuBeautySourceInfo;", "dumpBeforeAlgoIfNeed", "faceDetect", "Lkotlin/Pair;", "", "bitmap", "Landroid/graphics/Bitmap;", "extendData", "Lcom/oplus/tbluniformeditor/plugins/ipubeauty/data/IpuBeautyExtendData;", "release", "render", "type", "", "effectParam", "", "Companion", "libipubeautyplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class IpuBeautyEngine {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "IpuBeautyEngine";
    private static final int VIEW_PORT_INDEX_0 = 0;
    private static final int VIEW_PORT_INDEX_1 = 1;
    private static final int VIEW_PORT_INDEX_2 = 2;
    private static final int VIEW_PORT_INDEX_3 = 3;
    private static final int VIEW_PORT_SIZE = 4;
    private final Lazy client$delegate = LazyKt.lazy(new Function0<IpuBeautyClient>(this) { // from class: com.oplus.tbluniformeditor.plugins.ipubeauty.function.IpuBeautyEngine$client$2
        final /* synthetic */ IpuBeautyEngine this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final IpuBeautyClient invoke() {
            return new IpuBeautyClient(this.this$0.context);
        }
    });
    private final Context context;

    /* compiled from: IpuBeautyEngine.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/ipubeauty/function/IpuBeautyEngine$Companion;", "", "()V", "TAG", "", "VIEW_PORT_INDEX_0", "", "VIEW_PORT_INDEX_1", "VIEW_PORT_INDEX_2", "VIEW_PORT_INDEX_3", "VIEW_PORT_SIZE", "ipuBeautyBeanList", "", "Lcom/oplus/tbluniformeditor/plugins/ipubeauty/data/FaceBeautyBean;", "getIpuBeautyBeanList", "()Ljava/util/List;", "libipubeautyplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nIpuBeautyEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IpuBeautyEngine.kt\ncom/oplus/tbluniformeditor/plugins/ipubeauty/function/IpuBeautyEngine$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,185:1\n1549#2:186\n1620#2,3:187\n*S KotlinDebug\n*F\n+ 1 IpuBeautyEngine.kt\ncom/oplus/tbluniformeditor/plugins/ipubeauty/function/IpuBeautyEngine$Companion\n*L\n167#1:186\n167#1:187,3\n*E\n"})
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:11:0x002f */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX DEBUG: Type inference failed for r2v6. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List<com.oplus.tbluniformeditor.plugins.ipubeauty.data.FaceBeautyBean>] */
        /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.StringBuilder] */
        /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.util.List<com.oplus.tbluniformeditor.plugins.ipubeauty.data.FaceBeautyBean> getIpuBeautyBeanList() {
            /*
                r2 = this;
                com.oplus.tbluniformeditor.plugins.ipubeauty.client.IpuBeautyClient$Companion r2 = com.oplus.tbluniformeditor.plugins.ipubeauty.client.IpuBeautyClient.Companion
                java.util.List r2 = r2.getFaceBeautyItemList()
                if (r2 == 0) goto L_0x002b
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.ArrayList r0 = new java.util.ArrayList
                int r1 = kotlin.collections.CollectionsKt.h(r2)
                r0.<init>(r1)
                java.util.Iterator r2 = r2.iterator()
            L_0x0017:
                boolean r1 = r2.hasNext()
                if (r1 == 0) goto L_0x002f
                java.lang.Object r1 = r2.next()
                com.oplus.ocs.camera.ipuapi.process.face.FaceBeautyItemsManager$FaceBeautyItem r1 = (com.oplus.ocs.camera.ipuapi.process.face.FaceBeautyItemsManager.FaceBeautyItem) r1
                com.oplus.tbluniformeditor.plugins.ipubeauty.data.FaceBeautyBean r1 = com.oplus.tbluniformeditor.plugins.ipubeauty.function.IpuBeautyEngineKt.access$toFaceBeautyBean(r1)
                r0.add(r1)
                goto L_0x0017
            L_0x002b:
                java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            L_0x002f:
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r1 = "[ipuBeautyBeanList]: "
                r2.<init>(r1)
                r2.append(r0)
                java.lang.String r2 = r2.toString()
                java.lang.String r1 = "IpuBeautyEngine"
                com.oplus.aiunit.vision.cj0.c(r1, r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.ipubeauty.function.IpuBeautyEngine.Companion.getIpuBeautyBeanList():java.util.List");
        }

        private Companion() {
        }
    }

    public IpuBeautyEngine(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final void dumpAfterAlgoIfNeed(boolean z, IpuBeautySourceInfo ipuBeautySourceInfo) {
        if (z) {
            IpuBeautyHelper.dumpBitmapIfNeed(true, OpenGlUtil.e(ipuBeautySourceInfo.getInTextureId(), ipuBeautySourceInfo.getOutTextureWidth(), ipuBeautySourceInfo.getOutTextureHeight(), Bitmap.Config.ARGB_8888), "afterInBitmap");
            IpuBeautyHelper.dumpBitmapIfNeed(true, OpenGlUtil.e(ipuBeautySourceInfo.getOutTextureId(), ipuBeautySourceInfo.getOutTextureWidth(), ipuBeautySourceInfo.getOutTextureHeight(), Bitmap.Config.ARGB_8888), "outBitmap");
        }
    }

    private final void dumpBeforeAlgoIfNeed(boolean z, IpuBeautySourceInfo ipuBeautySourceInfo) {
        if (z) {
            IpuBeautyHelper.dumpBitmapIfNeed(true, OpenGlUtil.e(ipuBeautySourceInfo.getInTextureId(), ipuBeautySourceInfo.getOutTextureWidth(), ipuBeautySourceInfo.getOutTextureHeight(), Bitmap.Config.ARGB_8888), "beforeInBitmap");
        }
    }

    private final IpuBeautyClient getClient() {
        return (IpuBeautyClient) this.client$delegate.getValue();
    }

    public final Pair<Integer, Boolean> faceDetect(Bitmap bitmap, IpuBeautyExtendData ipuBeautyExtendData) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(ipuBeautyExtendData, "extendData");
        return getClient().faceDetect(bitmap, ipuBeautyExtendData);
    }

    public final void release() {
        getClient().release();
    }

    public final int render(boolean z, String str, List<Integer> list, IpuBeautySourceInfo ipuBeautySourceInfo) {
        int i;
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(list, "effectParam");
        Intrinsics.checkNotNullParameter(ipuBeautySourceInfo, "sourceInfo");
        dumpBeforeAlgoIfNeed(z, ipuBeautySourceInfo);
        boolean glIsEnabled = GLES20.glIsEnabled(3089);
        int[] iArr = new int[4];
        int[] iArr2 = new int[1];
        if (glIsEnabled) {
            try {
                try {
                    GLES20.glDisable(3089);
                    OpenGlUtil.b();
                } catch (Exception e) {
                    cj0.f(TAG, "[process] fail: " + e, null);
                    OpenGlUtil.b();
                    GLES20.glBindFramebuffer(36160, 0);
                    OpenGlUtil.b();
                    GLES20.glDeleteFramebuffers(1, iArr2, 0);
                    OpenGlUtil.b();
                    if (glIsEnabled) {
                        GLES20.glEnable(3089);
                        OpenGlUtil.b();
                    }
                    GLES20.glViewport(iArr[0], iArr[1], iArr[2], iArr[3]);
                    OpenGlUtil.b();
                    i = 801;
                }
            } catch (Throwable th) {
                OpenGlUtil.b();
                GLES20.glBindFramebuffer(36160, 0);
                OpenGlUtil.b();
                GLES20.glDeleteFramebuffers(1, iArr2, 0);
                OpenGlUtil.b();
                if (glIsEnabled) {
                    GLES20.glEnable(3089);
                    OpenGlUtil.b();
                }
                GLES20.glViewport(iArr[0], iArr[1], iArr[2], iArr[3]);
                OpenGlUtil.b();
                throw th;
            }
        }
        GLES20.glGetIntegerv(2978, iArr, 0);
        GLES20.glViewport(0, 0, ipuBeautySourceInfo.getOutTextureWidth(), ipuBeautySourceInfo.getOutTextureHeight());
        OpenGlUtil.b();
        GLES20.glGenFramebuffers(1, iArr2, 0);
        OpenGlUtil.b();
        GLES20.glBindFramebuffer(36160, iArr2[0]);
        OpenGlUtil.b();
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, ipuBeautySourceInfo.getOutTextureId(), 0);
        OpenGlUtil.b();
        i = getClient().effectRender(ipuBeautySourceInfo, CollectionsKt.toIntArray(list), str);
        OpenGlUtil.b();
        GLES20.glBindFramebuffer(36160, 0);
        OpenGlUtil.b();
        GLES20.glDeleteFramebuffers(1, iArr2, 0);
        OpenGlUtil.b();
        if (glIsEnabled) {
            GLES20.glEnable(3089);
            OpenGlUtil.b();
        }
        GLES20.glViewport(iArr[0], iArr[1], iArr[2], iArr[3]);
        OpenGlUtil.b();
        dumpAfterAlgoIfNeed(z, ipuBeautySourceInfo);
        return i;
    }
}
