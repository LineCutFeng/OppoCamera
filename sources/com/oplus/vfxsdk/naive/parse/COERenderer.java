package com.oplus.vfxsdk.naive.parse;

import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.util.Base64;
import android.util.Log;
import android.view.animation.PathInterpolator;
import androidx.annotation.Keep;
import com.oplus.aiunit.vision.b5a;
import com.oplus.aiunit.vision.bo6;
import com.oplus.aiunit.vision.dse;
import com.oplus.aiunit.vision.ese;
import com.oplus.aiunit.vision.gw7;
import com.oplus.aiunit.vision.h5a;
import com.oplus.aiunit.vision.i7l;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.j5a;
import com.oplus.aiunit.vision.mv0;
import com.oplus.aiunit.vision.nj3;
import com.oplus.aiunit.vision.uca;
import com.oplus.aiunit.vision.v61;
import com.oplus.aiunit.vision.v93;
import com.oplus.aiunit.vision.vre;
import com.oplus.aiunit.vision.yya;
import com.oplus.aiunit.vision.zha;
import com.oplus.aiunit.vision.zoa;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import com.oplus.vfxsdk.common.Anim;
import com.oplus.vfxsdk.common.AnimLine;
import com.oplus.vfxsdk.common.Animator;
import com.oplus.vfxsdk.common.AnimatorValue;
import com.oplus.vfxsdk.common.COEData;
import com.oplus.vfxsdk.common.Effect;
import com.oplus.vfxsdk.common.PassParams;
import com.oplus.vfxsdk.common.RendPass;
import com.oplus.vfxsdk.common.StatusAnim;
import com.oplus.vfxsdk.common.Uniform;
import com.oplus.vfxsdk.common.UniformType;
import com.oplus.vfxsdk.common.UniformValue;
import com.oplus.vfxsdk.common.perf.Stat;
import com.oplus.vfxsdk.naive.coe.engine.BaseRenderer;
import com.oplus.vfxsdk.naive.coe.engine.Material;
import com.oplus.vfxsdk.naive.coe.engine.NativeEngine;
import com.oplus.vfxsdk.naive.coe.engine.NativeRenderer;
import com.oplus.vfxsdk.naive.coe.engine.ParticleEffect;
import com.oplus.vfxsdk.naive.coe.engine.ParticleEmitter;
import com.oplus.vfxsdk.naive.coe.engine.Pass;
import com.oplus.vfxsdk.naive.coe.engine.RenderTexture;
import com.oplus.vfxsdk.naive.coe.engine.TexCreateInfo;
import com.oplus.vfxsdk.naive.coe.engine.Texture;
import com.oplus.vfxsdk.naive.coe.engine.Transform;
import com.oplus.vfxsdk.naive.parse.COERenderer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: COERenderer.kt */
@Keep
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0014\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0004\u0001\u0001BS\u0012\b\u0010\u0001\u001a\u00030\u0001\u0012\u0006\u00105\u001a\u00020\u0011\u0012\u0006\u00106\u001a\u00020\u0011\u0012\n\b\u0002\u0010I\u001a\u0004\u0018\u00010H\u0012\u0006\u0010P\u001a\u00020O\u0012\u0006\u0010T\u001a\u00020+\u0012\b\b\u0002\u0010X\u001a\u00020\u0017\u0012\b\u0010\u0001\u001a\u00030\u0001¢\u0006\u0006\b\u0001\u0010\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u001b\u0010\n\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\bH\u0016J$\u0010\u0013\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\n\u0010\u0012\u001a\u00020\u0010\"\u00020\u0011H\u0016J\u0010\u0010\u0014\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\bH\u0016J\u000e\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\bJ*\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0010\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0019H\u0016J\u0010\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001cH\u0016J6\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\u00172\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020$J@\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010)\u001a\u00020(2\u0006\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\u00172\b\b\u0002\u0010*\u001a\u00020\b2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020$J(\u00100\u001a\u00020\u00022\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020+2\u0006\u0010/\u001a\u00020+H\u0016J\b\u00101\u001a\u00020\u0002H\u0016J\b\u00102\u001a\u00020\u0002H\u0016J\b\u00103\u001a\u00020+H\u0016J\b\u00104\u001a\u00020\u0002H\u0016J\u0018\u00107\u001a\u00020\u00022\u0006\u00105\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u0011H\u0016J\b\u00108\u001a\u00020\u0002H\u0002J\u0018\u0010<\u001a\u00020\u00022\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020+H\u0002J\u0018\u0010?\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\b2\u0006\u0010>\u001a\u00020\u0011H\u0002J\b\u0010@\u001a\u00020\u0002H\u0002J\b\u0010A\u001a\u00020\u0002H\u0002J\b\u0010B\u001a\u00020\u0002H\u0002J\b\u0010C\u001a\u00020\u0002H\u0002R\u0017\u00105\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b5\u0010D\u001a\u0004\bE\u0010FR\u0017\u00106\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b6\u0010D\u001a\u0004\bG\u0010FR$\u0010I\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0017\u0010P\u001a\u00020O8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u0017\u0010T\u001a\u00020+8\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u0017\u0010X\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u001a\u0010\\\u001a\u00020\b8\u0006XD¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R?\u0010c\u001a*\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020a0\u00070`j\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020a0\u0007`b8\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR3\u0010h\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020g0`j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020g`b8\u0006¢\u0006\f\n\u0004\bh\u0010d\u001a\u0004\bi\u0010fR'\u0010m\u001a\u0012\u0012\u0004\u0012\u00020k0jj\b\u0012\u0004\u0012\u00020k`l8\u0006¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR\u0016\u0010q\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bq\u0010DR\u0016\u0010r\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\br\u0010DR\u0014\u0010s\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010u\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\bu\u0010tR\u0014\u0010v\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\bv\u0010tR$\u0010x\u001a\u0004\u0018\u00010w8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R\u001a\u0010\u001a\u00020~8\u0006¢\u0006\u000f\n\u0005\b\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R!\u0010\u0001\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R>\u0010\u0001\u001a(\u0012\u0004\u0012\u00020\b\u0012\t\u0012\u00070\u0001R\u00020\u00000`j\u0013\u0012\u0004\u0012\u00020\b\u0012\t\u0012\u00070\u0001R\u00020\u0000`b8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010d¨\u0006\u0001"}, d2 = {"Lcom/oplus/vfxsdk/naive/parse/COERenderer;", "Lcom/oplus/vfxsdk/naive/coe/engine/BaseRenderer;", "", "onRenderStart", "Lcom/oplus/vfxsdk/naive/parse/COERenderer$d;", "listener", "setAnimListener", "", "", "list", "setAnimListenedList", "([Ljava/lang/String;)V", "key", "onAnimStart", "", "time", "", "", "values", "onAnimUpdate", "onAnimEnd", "stateKey", "forceReset", "", "isSeekMode", "Lkotlin/Function0;", "endCb", "onTriger", "", "getAllTrigerState", "base64", "Lcom/oplus/vfxsdk/naive/coe/engine/TexCreateInfo$WrapMode;", "wrapMode", "flip", "Lcom/oplus/vfxsdk/naive/coe/engine/TexCreateInfo$FilterMode;", "filterMode", "Lcom/oplus/vfxsdk/naive/coe/engine/TexCreateInfo$PixelFormat;", "colorMode", "Lcom/oplus/vfxsdk/naive/coe/engine/Texture;", "createTexture", "Ljava/nio/ByteBuffer;", "bytes", "mediaType", "", "w", "h", "oldw", "oldh", "onSizeChanged", "onRenderQuit", "onDestroy", "getID", "onLayoutChange", "width", "height", "onSurfaceChange", "initRenderPass", "Lcom/oplus/vfxsdk/common/Uniform;", "uniform", "passIndex", "updateUniformValue", "expr", IndexProtocol.CONFIG_DFT_VAL, "layoutExpr", "initTransform", "updateTransform", "initPostProcessor", "initParticle", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getWidth", "()F", "getHeight", "Lcom/oplus/aiunit/vision/b5a;", "renderListener", "Lcom/oplus/aiunit/vision/b5a;", "getRenderListener", "()Lcom/oplus/aiunit/vision/b5a;", "setRenderListener", "(Lcom/oplus/aiunit/vision/b5a;)V", "Lcom/oplus/vfxsdk/common/COEData;", "coeData", "Lcom/oplus/vfxsdk/common/COEData;", "getCoeData", "()Lcom/oplus/vfxsdk/common/COEData;", "layerIndex", "I", "getLayerIndex", "()I", "cacheData", "Z", "getCacheData", "()Z", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "Ljava/util/HashMap;", "Lcom/oplus/vfxsdk/naive/parse/StatusData;", "Lkotlin/collections/HashMap;", "statusAnim", "Ljava/util/HashMap;", "getStatusAnim", "()Ljava/util/HashMap;", "Lcom/oplus/vfxsdk/naive/coe/engine/RenderTexture;", "rt", "getRt", "Ljava/util/ArrayList;", "Lcom/oplus/vfxsdk/naive/parse/SystemUniform;", "Lkotlin/collections/ArrayList;", "iResolution", "Ljava/util/ArrayList;", "getIResolution", "()Ljava/util/ArrayList;", "layoutWidth", "layoutHeight", "layout", "[F", "scale", "rotation", "Lcom/oplus/vfxsdk/common/a;", "animator", "Lcom/oplus/vfxsdk/common/a;", "getAnimator", "()Lcom/oplus/vfxsdk/common/a;", "setAnimator", "(Lcom/oplus/vfxsdk/common/a;)V", "Lcom/oplus/aiunit/vision/zoa;", "builtinUpdate", "Lcom/oplus/aiunit/vision/zoa;", "getBuiltinUpdate", "()Lcom/oplus/aiunit/vision/zoa;", "animListener", "Lcom/oplus/vfxsdk/naive/parse/COERenderer$d;", "animListenedList", "[Ljava/lang/String;", "Lcom/oplus/vfxsdk/naive/parse/COERenderer$c;", "animTracker", "Lcom/oplus/vfxsdk/naive/coe/engine/NativeEngine;", "engine", "Lcom/oplus/aiunit/vision/uca;", "linkProxy", "<init>", "(Lcom/oplus/vfxsdk/naive/coe/engine/NativeEngine;FFLcom/oplus/aiunit/vision/b5a;Lcom/oplus/vfxsdk/common/COEData;IZLcom/oplus/aiunit/vision/uca;)V", "c", "d", "naiveEngine.1.2.2_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCOERenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COERenderer.kt\ncom/oplus/vfxsdk/naive/parse/COERenderer\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,772:1\n215#2:773\n215#2,2:774\n216#2:776\n215#2,2:806\n215#2,2:809\n215#2,2:812\n215#2,2:815\n1#3:777\n1855#4:778\n1856#4:785\n731#4,9:786\n1855#4,2:797\n1855#4,2:801\n13309#5:779\n11065#5:780\n11400#5,3:781\n13310#5:784\n13374#5,2:799\n13309#5,2:803\n13376#5:805\n13309#5:808\n13310#5:811\n13309#5:814\n13310#5:817\n37#6,2:795\n*S KotlinDebug\n*F\n+ 1 COERenderer.kt\ncom/oplus/vfxsdk/naive/parse/COERenderer\n*L\n151#1:773\n152#1:774,2\n151#1:776\n687#1:806,2\n741#1:809,2\n758#1:812,2\n765#1:815,2\n313#1:778\n313#1:785\n418#1:786,9\n465#1:797,2\n520#1:801,2\n314#1:779\n325#1:780\n325#1:781,3\n314#1:784\n506#1:799,2\n532#1:803,2\n506#1:805\n737#1:808\n737#1:811\n762#1:814\n762#1:817\n418#1:795,2\n*E\n"})
/* loaded from: classes4.dex */
public final class COERenderer extends BaseRenderer {
    private final String TAG;
    private String[] animListenedList;
    private d animListener;
    private HashMap<String, c> animTracker;
    private com.oplus.vfxsdk.common.a animator;
    private final zoa builtinUpdate;
    private final boolean cacheData;
    private final COEData coeData;
    private final float height;
    private final ArrayList<SystemUniform> iResolution;
    private final int layerIndex;
    private final float[] layout;
    private float layoutHeight;
    private float layoutWidth;
    private b5a renderListener;
    private final float[] rotation;
    private final HashMap<String, RenderTexture> rt;
    private final float[] scale;
    private final HashMap<String, StatusData[]> statusAnim;
    private final float width;

    /* compiled from: COERenderer.kt */
    @SourceDebugExtension({"SMAP\nCOERenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COERenderer.kt\ncom/oplus/vfxsdk/naive/parse/COERenderer$1$1$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,772:1\n11115#2:773\n11450#2,3:774\n37#3,2:777\n*S KotlinDebug\n*F\n+ 1 COERenderer.kt\ncom/oplus/vfxsdk/naive/parse/COERenderer$1$1$1\n*L\n158#1:773\n158#1:774,3\n158#1:777,2\n*E\n"})
    /* loaded from: classes4.dex */
    public static final class a implements zoa {

        /* renamed from: a */
        public final /* synthetic */ v93 f16228a;
        public final /* synthetic */ COERenderer b;
        public final /* synthetic */ int c;

        /* compiled from: COERenderer.kt */
        /* renamed from: com.oplus.vfxsdk.naive.parse.COERenderer$a$a */
        /* loaded from: classes4.dex */
        public /* synthetic */ class C1064a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f16229a;

            static {
                int[] iArr = new int[UniformType.values().length];
                try {
                    iArr[UniformType.Vec2.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[UniformType.Vec3.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[UniformType.Vec4.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[UniformType.Color.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[UniformType.Int.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[UniformType.Range.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[UniformType.Float.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f16229a = iArr;
            }
        }

        public a(v93 v93, COERenderer cOERenderer, int i) {
            this.f16228a = v93;
            this.b = cOERenderer;
            this.c = i;
        }

        @Override // com.oplus.aiunit.vision.zoa
        public final void a(Object obj, String str) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(obj, "value");
            switch (C1064a.f16229a[this.f16228a.b.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    COERenderer cOERenderer = this.b;
                    int i = this.c;
                    int layerIndex = cOERenderer.getLayerIndex();
                    float[] fArr = (float[]) obj;
                    ArrayList arrayList = new ArrayList(fArr.length);
                    for (float f : fArr) {
                        Intrinsics.checkNotNull(Float.valueOf(f), "null cannot be cast to non-null type kotlin.Any");
                        arrayList.add(Float.valueOf(f));
                    }
                    Object[] array = arrayList.toArray(new Object[0]);
                    cOERenderer.setParameterCache(i, str, true, layerIndex, Arrays.copyOf(array, array.length));
                    return;
                case 5:
                case 6:
                case 7:
                    COERenderer cOERenderer2 = this.b;
                    cOERenderer2.setParameterCache(this.c, str, true, cOERenderer2.getLayerIndex(), obj);
                    return;
                default:
                    return;
            }
        }

        @Override // com.oplus.aiunit.vision.zoa
        public final void b(v93 v93, String str, Float f, int i) {
            zoa.a.a(this, str, f);
        }
    }

    /* compiled from: COERenderer.kt */
    /* loaded from: classes4.dex */
    public static final class b extends Lambda implements Function2<String, Animator, Unit> {
        final /* synthetic */ NativeEngine $engine;
        final /* synthetic */ COERenderer this$0;

        /* compiled from: COERenderer.kt */
        /* loaded from: classes4.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ NativeEngine $engine;
            final /* synthetic */ String $key;
            final /* synthetic */ COERenderer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(COERenderer cOERenderer, String str, NativeEngine nativeEngine) {
                super(0);
                this.this$0 = cOERenderer;
                this.$key = str;
                this.$engine = nativeEngine;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                String tag = this.this$0.getTAG();
                String str = this.$key;
                Log.i("VFX:COE_LOGGER", tag + "=>onAnimStart: java animator " + str);
                this.$engine.onAnimStart(this.this$0.getLayerIndex(), this.$key);
            }
        }

        /* compiled from: COERenderer.kt */
        /* renamed from: com.oplus.vfxsdk.naive.parse.COERenderer$b$b */
        /* loaded from: classes4.dex */
        public static final class C1065b extends Lambda implements Function0<Unit> {
            final /* synthetic */ NativeEngine $engine;
            final /* synthetic */ String $key;
            final /* synthetic */ COERenderer this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C1065b(COERenderer cOERenderer, String str, NativeEngine nativeEngine) {
                super(0);
                this.this$0 = cOERenderer;
                this.$key = str;
                this.$engine = nativeEngine;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                String tag = this.this$0.getTAG();
                String str = this.$key;
                Log.i("VFX:COE_LOGGER", tag + "=>onAnimEnd: java animator " + str);
                this.$engine.onAnimEnd(this.this$0.getLayerIndex(), this.$key);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(COERenderer cOERenderer, NativeEngine nativeEngine) {
            super(2);
            this.this$0 = cOERenderer;
            this.$engine = nativeEngine;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, Animator animator) {
            invoke(str, animator);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, Animator animator) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(animator, "anim");
            animator.setAnimStartListener(new a(this.this$0, str, this.$engine));
            animator.setAnimEndListener(new C1065b(this.this$0, str, this.$engine));
        }
    }

    /* compiled from: COERenderer.kt */
    /* loaded from: classes4.dex */
    public final class c {

        /* renamed from: a */
        public long f16230a;
        public long b;
        public long c;
    }

    /* compiled from: COERenderer.kt */
    /* loaded from: classes4.dex */
    public interface d {
        void a(String str, float... fArr);

        void onAnimEnd(String str);

        void onAnimStart(String str);
    }

    /* compiled from: COERenderer.kt */
    /* loaded from: classes4.dex */
    public static final class e implements zoa {

        /* renamed from: a */
        public final /* synthetic */ COERenderer f16231a;

        public e(COERenderer cOERenderer) {
            this.f16231a = cOERenderer;
        }

        @Override // com.oplus.aiunit.vision.zoa
        public final void a(Object obj, String str) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(obj, "value");
            float[] fArr = (float[]) obj;
            int hashCode = str.hashCode();
            COERenderer cOERenderer = this.f16231a;
            switch (hashCode) {
                case -192516410:
                    if (str.equals("builtin_layout")) {
                        cOERenderer.layout[2] = fArr[0];
                        cOERenderer.layout[3] = fArr[1];
                        break;
                    }
                    break;
                case -7974665:
                    if (str.equals("builtin_rotate")) {
                        cOERenderer.rotation[0] = fArr[0];
                        cOERenderer.rotation[1] = fArr[1];
                        break;
                    }
                    break;
                case 554480174:
                    if (str.equals("builtin_scale")) {
                        cOERenderer.scale[0] = fArr[0];
                        cOERenderer.scale[1] = fArr[1];
                        break;
                    }
                    break;
                case 952338482:
                    if (str.equals("builtin_translate")) {
                        cOERenderer.layout[0] = fArr[0];
                        cOERenderer.layout[1] = fArr[1];
                        break;
                    }
                    break;
            }
            cOERenderer.updateTransform();
        }

        @Override // com.oplus.aiunit.vision.zoa
        public final void b(v93 v93, String str, Float f, int i) {
            zoa.a.a(this, str, f);
        }
    }

    /* compiled from: COERenderer.kt */
    /* loaded from: classes4.dex */
    public static final class f implements h5a {

        /* renamed from: a */
        public final /* synthetic */ COERenderer f16232a;

        public f(COERenderer cOERenderer) {
            this.f16232a = cOERenderer;
        }

        @Override // com.oplus.aiunit.vision.h5a
        public final void a(Object... objArr) {
            Intrinsics.checkNotNullParameter(objArr, "value");
            Object obj = objArr[2];
            boolean z = obj instanceof Float;
            COERenderer cOERenderer = this.f16232a;
            if (z || (obj instanceof Integer)) {
                Object obj2 = objArr[0];
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) obj2).intValue();
                Object obj3 = objArr[1];
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                cOERenderer.setParameter(intValue, (String) obj3, true, cOERenderer.getLayerIndex(), objArr[2]);
            } else if (obj instanceof float[]) {
                Object obj4 = objArr[0];
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
                int intValue2 = ((Integer) obj4).intValue();
                Object obj5 = objArr[1];
                Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
                int layerIndex = cOERenderer.getLayerIndex();
                Object obj6 = objArr[2];
                Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.FloatArray");
                Float[] typedArray = ArraysKt.toTypedArray((float[]) obj6);
                cOERenderer.setParameter(intValue2, (String) obj5, true, layerIndex, Arrays.copyOf(typedArray, typedArray.length));
            }
        }
    }

    /* compiled from: COERenderer.kt */
    /* loaded from: classes4.dex */
    public static final class g implements zoa {

        /* renamed from: a */
        public final /* synthetic */ Pass f16233a;

        public g(Pass pass) {
            this.f16233a = pass;
        }

        @Override // com.oplus.aiunit.vision.zoa
        public final void a(Object obj, String str) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(obj, "value");
            this.f16233a.setParameter(str, obj);
        }

        @Override // com.oplus.aiunit.vision.zoa
        public final void b(v93 v93, String str, Float f, int i) {
            zoa.a.a(this, str, f);
        }
    }

    /* compiled from: COERenderer.kt */
    /* loaded from: classes4.dex */
    public static final class h extends Lambda implements Function0<Unit> {
        final /* synthetic */ String $stateKey;
        final /* synthetic */ COERenderer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(COERenderer cOERenderer, String str) {
            super(0);
            this.this$0 = cOERenderer;
            this.$stateKey = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.getEngine().onAnimStart(this.this$0.getLayerIndex(), this.$stateKey);
        }
    }

    /* compiled from: COERenderer.kt */
    /* loaded from: classes4.dex */
    public static final class i extends Lambda implements Function0<Unit> {
        final /* synthetic */ String $stateKey;
        final /* synthetic */ COERenderer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(COERenderer cOERenderer, String str) {
            super(0);
            this.this$0 = cOERenderer;
            this.$stateKey = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.getEngine().onAnimEnd(this.this$0.getLayerIndex(), this.$stateKey);
        }
    }

    public /* synthetic */ COERenderer(NativeEngine nativeEngine, float f2, float f3, b5a b5a, COEData cOEData, int i2, boolean z, uca uca, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(nativeEngine, f2, f3, (i3 & 8) != 0 ? null : b5a, cOEData, i2, (i3 & 64) != 0 ? false : z, uca);
    }

    public static final void _init_$lambda$2(Function2 function2, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(function2, "$tmp0");
        function2.invoke(obj, obj2);
    }

    public static /* synthetic */ Texture createTexture$default(COERenderer cOERenderer, String str, TexCreateInfo.WrapMode wrapMode, boolean z, TexCreateInfo.FilterMode filterMode, TexCreateInfo.PixelFormat pixelFormat, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        if ((i2 & 8) != 0) {
            filterMode = TexCreateInfo.FilterMode.NEAREST;
        }
        if ((i2 & 16) != 0) {
            pixelFormat = TexCreateInfo.PixelFormat.RGBA8Unorm;
        }
        return cOERenderer.createTexture(str, wrapMode, z, filterMode, pixelFormat);
    }

    private final void initParticle() {
        if (Intrinsics.areEqual(getLayer().getType(), "Particle")) {
            ParticleEmitter particleEmitter = new ParticleEmitter(getEngine(), getLayer().getRender()[0].getCs());
            NativeRenderer nativeRenderer = getNativeRenderer();
            if (nativeRenderer != null) {
                nativeRenderer.g(particleEmitter);
            }
            getLayer().getRender()[0].getUniforms();
            for (Map.Entry<String, Uniform> entry : getLayer().getRender()[0].getUniforms().entrySet()) {
                entry.getKey();
                updateUniformValue(entry.getValue(), 0);
            }
            Effect[] effects = getLayer().getRender()[0].getEffects();
            if (effects != null) {
                for (Effect effect : effects) {
                    ParticleEffect particleEffect = new ParticleEffect(getEngine(), effect.getCs());
                    NativeRenderer nativeRenderer2 = getNativeRenderer();
                    if (nativeRenderer2 != null) {
                        nativeRenderer2.b(particleEffect);
                    }
                    for (Map.Entry<String, Uniform> entry2 : effect.getUniforms().entrySet()) {
                        updateUniformValue(entry2.getValue(), 0);
                    }
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void initPostProcessor() {
        /*
        // Method dump skipped, instructions count: 251
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.vfxsdk.naive.parse.COERenderer.initPostProcessor():void");
    }

    private final void initRenderPass() {
        StatusData statusData;
        Trace.beginSection("loadGLResources");
        System.currentTimeMillis();
        getNativeRenderer().d(getLayer().getEnable());
        RendPass[] render = getLayer().getRender();
        int length = render.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            RendPass rendPass = render[i3];
            int i5 = i4 + 1;
            Pass pass = new Pass(getEngine(), rendPass.getVs(), rendPass.getFs(), Boolean.TRUE, rendPass.getOrder());
            boolean z = true;
            if (i4 == getLayer().getRender().length - 1) {
                pass.c(getLayer().getEnableBlend());
                pass.setBlendSrcFactor(getLayer().getBlendSfactor());
                pass.setBlendDstFactor(getLayer().getBlendDfactor());
                pass.b(getLayer().getBlendSfactorAlpha());
                pass.a(getLayer().getBlendDfactorAlpha());
            }
            int addPass = addPass(pass);
            Set<String> keySet = rendPass.getUniforms().keySet();
            Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
            for (String str : keySet) {
                Uniform uniform = rendPass.getUniforms().get(str);
                if (uniform != null) {
                    Intrinsics.checkNotNull(uniform);
                    updateUniformValue(uniform, addPass);
                }
            }
            g gVar = new g(pass);
            StatusAnim[] status = rendPass.getStatus();
            if (status != null) {
                int length2 = status.length;
                int i6 = i2;
                while (i6 < length2) {
                    StatusAnim statusAnim = status[i6];
                    int length3 = statusAnim.getAnims().length;
                    StatusData[] statusDataArr = new StatusData[length3];
                    int i7 = i2;
                    while (i7 < length3) {
                        Anim anim = statusAnim.getAnims()[i7];
                        PathInterpolator pathInterpolator = new PathInterpolator(anim.getBezier()[i2].floatValue(), anim.getBezier()[1].floatValue(), anim.getBezier()[2].floatValue(), anim.getBezier()[3].floatValue());
                        if (Intrinsics.areEqual(anim.getType(), "Int")) {
                            String uniformName = anim.getUniformName();
                            Object value = anim.getValue();
                            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Int");
                            statusData = new StatusData(anim.getValue(), new ise(new vre(uniformName, (Integer) value, pathInterpolator, anim.getDuration()), gVar));
                        } else {
                            String uniformName2 = anim.getUniformName();
                            Object value2 = anim.getValue();
                            Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.Float");
                            statusData = new StatusData(anim.getValue(), new dse(new vre(uniformName2, (Float) value2, pathInterpolator, anim.getDuration()), gVar));
                        }
                        statusDataArr[i7] = statusData;
                        i7++;
                        z = true;
                        render = render;
                        length = length;
                        status = status;
                        i2 = 0;
                    }
                    this.statusAnim.put(statusAnim.getName(), statusDataArr);
                    i6++;
                    render = render;
                    length = length;
                    i2 = 0;
                }
            }
            i3++;
            i4 = i5;
            render = render;
            length = length;
            i2 = 0;
        }
        Stat stat = i7l.f5379a;
        if (i7l.a.a(this.coeData.getName()) != null) {
            System.currentTimeMillis();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0022  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0151  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void initTransform() {
        /*
        // Method dump skipped, instructions count: 510
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.vfxsdk.naive.parse.COERenderer.initTransform():void");
    }

    private final float layoutExpr(String str, float f2) {
        boolean z;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return this.coeData.getExpressions().a(str, f2).floatValue();
        }
        return f2;
    }

    public static final void onAnimEnd$lambda$10(COERenderer cOERenderer, String str) {
        Intrinsics.checkNotNullParameter(cOERenderer, "this$0");
        Intrinsics.checkNotNullParameter(str, "$key");
        d dVar = cOERenderer.animListener;
        if (dVar != null) {
            dVar.onAnimEnd(str);
        }
    }

    public static final void onAnimStart$lambda$6(COERenderer cOERenderer, String str) {
        Intrinsics.checkNotNullParameter(cOERenderer, "this$0");
        Intrinsics.checkNotNullParameter(str, "$key");
        d dVar = cOERenderer.animListener;
        if (dVar != null) {
            dVar.onAnimStart(str);
        }
    }

    public static final void onAnimUpdate$lambda$7(COERenderer cOERenderer, String str, double d2, float[] fArr) {
        Intrinsics.checkNotNullParameter(cOERenderer, "this$0");
        Intrinsics.checkNotNullParameter(str, "$key");
        Intrinsics.checkNotNullParameter(fArr, "$values");
        d dVar = cOERenderer.animListener;
        if (dVar != null) {
            dVar.a(str, Arrays.copyOf(fArr, fArr.length));
        }
    }

    public final void updateTransform() {
        float[] fArr = this.layout;
        float f2 = fArr[2];
        float[] fArr2 = this.scale;
        float f3 = this.layoutWidth;
        float f4 = (fArr2[0] * f2) / f3;
        float f5 = fArr[3];
        float f6 = this.layoutHeight;
        float f7 = (fArr2[1] * f5) / f6;
        float[] fArr3 = this.rotation;
        float f8 = fArr3[0];
        float f9 = fArr3[1];
        float f10 = fArr3[2];
        float f11 = ((((f2 * 0.5f) + fArr[0]) * 2.0f) / f3) - 1.0f;
        float f12 = ((((f6 - fArr[1]) - (f5 * 0.5f)) * 2.0f) / f6) - 1.0f;
        Transform transform = getNativeRenderer().c;
        if (transform != null) {
            transform.c(f4, f7);
        }
        Transform transform2 = getNativeRenderer().c;
        if (transform2 != null) {
            transform2.a(f8, f9, f10);
        }
        Transform transform3 = getNativeRenderer().c;
        if (transform3 != null) {
            transform3.b(f11, f12);
        }
    }

    private final void updateUniformValue(Uniform uniform, int i2) {
        TexCreateInfo.WrapMode wrapMode;
        TexCreateInfo.FilterMode filterMode;
        TexCreateInfo.PixelFormat pixelFormat;
        Texture texture;
        ArrayList<yya> arrayList;
        ArrayList<yya> arrayList2;
        Material material = getMaterial();
        if (material != null) {
            if (Intrinsics.areEqual(uniform.getName(), "iResolution")) {
                material.f(uniform.getName(), Float.valueOf(this.width), Float.valueOf(this.height));
                this.iResolution.add(new SystemUniform(i2, uniform));
            } else if (uniform.getType() == UniformType.UseFBO) {
                RenderTexture renderTexture = this.rt.get(uniform.getName());
                if (renderTexture != null) {
                    material.f(uniform.getName(), renderTexture);
                }
            } else if (uniform.getType() == UniformType.FBO) {
                RenderTexture renderTexture2 = new RenderTexture(getEngine(), uniform.getWidth(), uniform.getHeight());
                Intrinsics.checkNotNullParameter(renderTexture2, "renderTexture");
                Pass d2 = material.d(i2);
                if (d2 != null) {
                    d2.d(renderTexture2);
                }
                this.rt.put(uniform.getName(), renderTexture2);
            } else if (uniform.getType() == UniformType.Texture) {
                if (uniform.getValue() != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    Integer wrapMode2 = uniform.getWrapMode();
                    if (wrapMode2 != null && wrapMode2.intValue() == 10497) {
                        wrapMode = TexCreateInfo.WrapMode.REPEAT;
                    } else if (wrapMode2 != null && wrapMode2.intValue() == 33648) {
                        wrapMode = TexCreateInfo.WrapMode.MIRROR;
                    } else if (wrapMode2 != null && wrapMode2.intValue() == 33071) {
                        wrapMode = TexCreateInfo.WrapMode.CLAMP;
                    } else if (wrapMode2 != null && wrapMode2.intValue() == 33069) {
                        wrapMode = TexCreateInfo.WrapMode.BORDER;
                    } else {
                        wrapMode = TexCreateInfo.WrapMode.REPEAT;
                    }
                    Integer filterMode2 = uniform.getFilterMode();
                    if (filterMode2 != null && filterMode2.intValue() == 9728) {
                        filterMode = TexCreateInfo.FilterMode.NEAREST;
                    } else if (filterMode2 != null && filterMode2.intValue() == 9729) {
                        filterMode = TexCreateInfo.FilterMode.LINEAR;
                    } else {
                        filterMode = TexCreateInfo.FilterMode.NEAREST;
                    }
                    Integer colorMode = uniform.getColorMode();
                    if (colorMode != null && colorMode.intValue() == 32856) {
                        pixelFormat = TexCreateInfo.PixelFormat.RGBA8Unorm;
                    } else if (colorMode != null && colorMode.intValue() == 34842) {
                        pixelFormat = TexCreateInfo.PixelFormat.RGBA16SFloat;
                    } else if (colorMode != null && colorMode.intValue() == 34836) {
                        pixelFormat = TexCreateInfo.PixelFormat.RGBA32SFloat;
                    } else {
                        pixelFormat = TexCreateInfo.PixelFormat.RGBA8Unorm;
                    }
                    String str = this.TAG;
                    Log.i(str, "colorMode " + pixelFormat);
                    if (uniform.getValue() instanceof String) {
                        String name = uniform.getName();
                        Object value = uniform.getValue();
                        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                        material.f(name, createTexture((String) value, wrapMode, uniform.getFlip(), filterMode, pixelFormat));
                        Stat stat = i7l.f5379a;
                        gw7 a2 = i7l.a.a(this.coeData.getName());
                        if (a2 != null && (arrayList2 = a2.f4815a) != null) {
                            arrayList2.add(new yya(uniform.getName(), -1, uniform.getMediaType(), (int) (System.currentTimeMillis() - currentTimeMillis)));
                        }
                    } else if (uniform.getValue() instanceof ByteBuffer) {
                        if (this.coeData.getCV() == 1) {
                            Object value2 = uniform.getValue();
                            Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type java.nio.ByteBuffer");
                            byte[] array = ((ByteBuffer) value2).array();
                            Intrinsics.checkNotNullExpressionValue(array, "array(...)");
                            texture = createTexture(new String(array, Charsets.UTF_8), wrapMode, uniform.getFlip(), filterMode, pixelFormat);
                        } else {
                            Object value3 = uniform.getValue();
                            Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type java.nio.ByteBuffer");
                            texture = createTexture((ByteBuffer) value3, wrapMode, uniform.getFlip(), uniform.getMediaType(), filterMode, pixelFormat);
                        }
                        Stat stat2 = i7l.f5379a;
                        gw7 a3 = i7l.a.a(this.coeData.getName());
                        if (!(a3 == null || (arrayList = a3.f4815a) == null)) {
                            String name2 = uniform.getName();
                            Object value4 = uniform.getValue();
                            Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type java.nio.ByteBuffer");
                            arrayList.add(new yya(name2, ((ByteBuffer) value4).capacity(), uniform.getMediaType(), (int) (System.currentTimeMillis() - currentTimeMillis)));
                        }
                        material.f(uniform.getName(), texture);
                    } else {
                        String str2 = this.TAG;
                        String name3 = uniform.getName();
                        Log.e(str2, "texture parse error uniformName:" + name3);
                    }
                }
            } else if (uniform.getType() == UniformType.Color || uniform.getType() == UniformType.Vec4) {
                material.f(uniform.getName(), Float.valueOf(uniform.getX()), Float.valueOf(uniform.getY()), Float.valueOf(uniform.getZ()), Float.valueOf(uniform.getW()));
            } else if (uniform.getType() == UniformType.Vec3) {
                material.f(uniform.getName(), Float.valueOf(uniform.getX()), Float.valueOf(uniform.getY()), Float.valueOf(uniform.getZ()));
            } else if (uniform.getType() == UniformType.Vec2) {
                material.f(uniform.getName(), Float.valueOf(uniform.getX()), Float.valueOf(uniform.getY()));
            } else if (uniform.getType() == UniformType.Range) {
                material.f(uniform.getName(), uniform.getValue());
            } else if (uniform.getType() == UniformType.Float) {
                material.f(uniform.getName(), uniform.getValue());
            } else if (uniform.getType() == UniformType.Int) {
                material.f(uniform.getName(), uniform.getValue());
            } else if (uniform.getType() == UniformType.fv) {
                material.f(uniform.getName(), uniform.getValue());
            }
        }
    }

    public final Texture createTexture(String str, TexCreateInfo.WrapMode wrapMode, boolean z, TexCreateInfo.FilterMode filterMode, TexCreateInfo.PixelFormat pixelFormat) {
        List list;
        boolean z2;
        Intrinsics.checkNotNullParameter(str, "base64");
        Intrinsics.checkNotNullParameter(wrapMode, "wrapMode");
        Intrinsics.checkNotNullParameter(filterMode, "filterMode");
        Intrinsics.checkNotNullParameter(pixelFormat, "colorMode");
        List<String> split = new Regex(",").split(str, 0);
        if (!split.isEmpty()) {
            ListIterator<String> listIterator = split.listIterator(split.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() == 0) {
                    z2 = true;
                    continue;
                } else {
                    z2 = false;
                    continue;
                }
                if (!z2) {
                    list = CollectionsKt.take(split, listIterator.nextIndex() + 1);
                    break;
                }
            }
        }
        list = CollectionsKt.emptyList();
        byte[] decode = Base64.decode(((String[]) list.toArray(new String[0]))[1], 0);
        Intrinsics.checkNotNullExpressionValue(decode, "decode(...)");
        int length = decode.length;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPremultiplied = false;
        Unit unit = Unit.INSTANCE;
        TexCreateInfo texCreateInfo = new TexCreateInfo(BitmapFactory.decodeByteArray(decode, 0, length, options));
        texCreateInfo.setWrapMode(wrapMode);
        texCreateInfo.setFilterMode(filterMode);
        texCreateInfo.setFlipY(z);
        texCreateInfo.setPixelFormat(pixelFormat);
        return new Texture(getEngine(), texCreateInfo);
    }

    public final void forceReset(String str) {
        ArrayList<Map<String, zha<?>>> arrayList;
        HashMap<String, PassParams[]> params;
        PassParams[] passParamsArr;
        ArrayList<Map<String, zha<?>>> arrayList2;
        float f2;
        Intrinsics.checkNotNullParameter(str, "stateKey");
        com.oplus.vfxsdk.common.a animator = getAnimator();
        if (animator != null) {
            arrayList = animator.f;
        } else {
            arrayList = null;
        }
        if (!(arrayList == null || (params = getLayer().getParams()) == null || (passParamsArr = params.get(str)) == null)) {
            for (IndexedValue indexedValue : ArraysKt.withIndex(passParamsArr)) {
                int component1 = indexedValue.component1();
                UniformValue[] uniformPrams = ((PassParams) indexedValue.component2()).getUniformPrams();
                for (UniformValue uniformValue : uniformPrams) {
                    com.oplus.vfxsdk.common.a animator2 = getAnimator();
                    if (animator2 != null) {
                        arrayList2 = animator2.f;
                    } else {
                        arrayList2 = null;
                    }
                    Intrinsics.checkNotNull(arrayList2);
                    zha<?> zha = arrayList2.get(component1).get(uniformValue.getName());
                    if (zha instanceof dse) {
                        Object obj = uniformValue.getValues()[0];
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
                        ((dse) zha).b((Float) obj);
                    } else if (zha instanceof ise) {
                        Object obj2 = uniformValue.getValues()[0];
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                        ((ise) zha).b((Integer) obj2);
                    } else if (zha instanceof ese) {
                        ese ese = (ese) zha;
                        Object[] values = uniformValue.getValues();
                        ArrayList arrayList3 = new ArrayList(values.length);
                        for (Object obj3 : values) {
                            if (obj3 instanceof Integer) {
                                f2 = (float) ((Number) obj3).intValue();
                            } else if (obj3 instanceof Float) {
                                f2 = ((Number) obj3).floatValue();
                            } else {
                                throw new IllegalArgumentException("cannot convert");
                            }
                            arrayList3.add(Float.valueOf(f2));
                        }
                        ese.b(CollectionsKt.toFloatArray(arrayList3));
                    }
                }
            }
        }
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.BaseRenderer
    public List<String> getAllTrigerState() {
        Set<String> keySet;
        HashMap<String, PassParams[]> params = getLayer().getParams();
        if (params == null || (keySet = params.keySet()) == null) {
            return null;
        }
        return CollectionsKt.toList(keySet);
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.BaseRenderer, com.oplus.vfxsdk.common.e
    public com.oplus.vfxsdk.common.a getAnimator() {
        return this.animator;
    }

    public final zoa getBuiltinUpdate() {
        return this.builtinUpdate;
    }

    public final boolean getCacheData() {
        return this.cacheData;
    }

    public final COEData getCoeData() {
        return this.coeData;
    }

    public final float getHeight() {
        return this.height;
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.BaseRenderer, com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public int getID() {
        return this.layerIndex;
    }

    public final ArrayList<SystemUniform> getIResolution() {
        return this.iResolution;
    }

    public final int getLayerIndex() {
        return this.layerIndex;
    }

    public final b5a getRenderListener() {
        return this.renderListener;
    }

    public final HashMap<String, RenderTexture> getRt() {
        return this.rt;
    }

    public final HashMap<String, StatusData[]> getStatusAnim() {
        return this.statusAnim;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final float getWidth() {
        return this.width;
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.BaseRenderer, com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public void onAnimEnd(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        c cVar = this.animTracker.get(str);
        if (cVar != null) {
            long currentTimeMillis = System.currentTimeMillis();
            cVar.b = currentTimeMillis;
            cVar.c = currentTimeMillis - cVar.f16230a;
            Stat stat = i7l.f5379a;
            gw7 a2 = i7l.a.a(this.coeData.getName());
            if (a2 != null) {
                c cVar2 = this.animTracker.get(str);
                Intrinsics.checkNotNull(cVar2);
                long j = cVar2.f16230a;
                c cVar3 = this.animTracker.get(str);
                Intrinsics.checkNotNull(cVar3);
                long j2 = cVar3.b;
                c cVar4 = this.animTracker.get(str);
                Intrinsics.checkNotNull(cVar4);
                a2.b.add(new mv0(j, j2, cVar4.c, str));
            }
        }
        new Handler(Looper.getMainLooper()).post(new nj3(2, this, str));
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.BaseRenderer, com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public void onAnimStart(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        HashMap<String, c> hashMap = this.animTracker;
        c cVar = new c();
        cVar.f16230a = System.currentTimeMillis();
        hashMap.put(str, cVar);
        new Handler(Looper.getMainLooper()).post(new bo6(1, this, str));
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.BaseRenderer, com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public void onAnimUpdate(String str, double d2, float... fArr) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(fArr, "values");
        super.onAnimUpdate(str, d2, Arrays.copyOf(fArr, fArr.length));
        new Handler(Looper.getMainLooper()).post(new Runnable(str, d2, fArr) { // from class: com.oplus.aiunit.vision.zi2
            public final /* synthetic */ String b;
            public final /* synthetic */ double c;
            public final /* synthetic */ float[] d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r5;
            }

            @Override // java.lang.Runnable
            public final void run() {
                COERenderer.onAnimUpdate$lambda$7(COERenderer.this, this.b, this.c, this.d);
            }
        });
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.BaseRenderer
    public void onDestroy() {
        synchronized (this) {
            String str = this.TAG;
            Log.d("VFX:COE_LOGGER", str + "=>coeRenderer onDestroy");
            super.onDestroy();
            com.oplus.vfxsdk.common.a animator = getAnimator();
            if (animator != null) {
                animator.f.clear();
                animator.c.clear();
                animator.d.clear();
            }
            if (!this.cacheData) {
                getLayer().setParams(null);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.BaseRenderer
    public void onLayoutChange() {
        initTransform();
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public void onRenderQuit() {
        super.onRenderQuit();
        String str = this.TAG;
        Log.d("VFX:COE_LOGGER", str + "=>onRenderQuit");
        b5a b5a = this.renderListener;
        if (b5a != null) {
            b5a.onRenderQuit();
        }
        this.renderListener = null;
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public void onRenderStart() {
        super.onRenderStart();
        String str = this.TAG;
        Log.d("VFX:COE_LOGGER", str + "=>onRenderStart");
        b5a b5a = this.renderListener;
        if (b5a != null) {
            b5a.onRenderStart();
        }
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.BaseRenderer
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        for (SystemUniform systemUniform : this.iResolution) {
            Material material = getMaterial();
            if (material != null) {
                systemUniform.getPassIndex();
                material.f(systemUniform.getUniform().getName(), Float.valueOf((float) i2), Float.valueOf((float) i3));
            }
        }
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.BaseRenderer
    public void onSurfaceChange(float f2, float f3) {
        if (f2 > 0.0f && f3 > 0.0f) {
            this.layoutWidth = f2;
            this.layoutHeight = f3;
        }
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.BaseRenderer, com.oplus.vfxsdk.common.e
    public void onTriger(String str, boolean z, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(str, "stateKey");
        synchronized (this) {
            super.setAnimatorStartCb(new h(this, str));
            super.setAnimatorEndCb(new i(this, str));
            super.onTriger(str, z, function0);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void setAnimListenedList(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "list");
        this.animListenedList = strArr;
        getEngine().setAnimListenedList(strArr);
    }

    public final void setAnimListener(d dVar) {
        this.animListener = dVar;
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.BaseRenderer
    public void setAnimator(com.oplus.vfxsdk.common.a aVar) {
        this.animator = aVar;
    }

    public final void setRenderListener(b5a b5a) {
        this.renderListener = b5a;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public COERenderer(NativeEngine nativeEngine, float f2, float f3, b5a b5a, COEData cOEData, int i2, boolean z, uca uca) {
        super(nativeEngine, i2);
        Animator animator;
        HashMap<String, Animator> hashMap;
        HashMap<Integer, HashMap<String, v93>> hashMap2;
        Intrinsics.checkNotNullParameter(nativeEngine, "engine");
        Intrinsics.checkNotNullParameter(cOEData, "coeData");
        Intrinsics.checkNotNullParameter(uca, "linkProxy");
        this.width = f2;
        this.height = f3;
        this.renderListener = b5a;
        this.coeData = cOEData;
        this.layerIndex = i2;
        this.cacheData = z;
        this.TAG = "VFX:COERenderer";
        this.statusAnim = new HashMap<>();
        this.rt = new HashMap<>();
        this.iResolution = new ArrayList<>();
        this.layoutWidth = 1080.0f;
        this.layoutHeight = 2400.0f;
        this.layout = new float[]{0.0f, 0.0f, 1080.0f, 2400.0f};
        float[] fArr = new float[3];
        for (int i3 = 0; i3 < 3; i3++) {
            fArr[i3] = 1.0f;
        }
        this.scale = fArr;
        float[] fArr2 = new float[3];
        for (int i4 = 0; i4 < 3; i4++) {
            fArr2[i4] = 0.0f;
        }
        this.rotation = fArr2;
        this.animator = new com.oplus.vfxsdk.common.d(this.coeData, this.layerIndex);
        this.builtinUpdate = new e(this);
        setLayer(this.coeData.getLayers()[this.layerIndex]);
        initRenderPass();
        long currentTimeMillis = System.currentTimeMillis();
        com.oplus.vfxsdk.common.a animator2 = getAnimator();
        if (animator2 != null) {
            animator2.f();
        }
        com.oplus.vfxsdk.common.a animator3 = getAnimator();
        if (!(animator3 == null || (hashMap2 = animator3.d) == null)) {
            for (Map.Entry<Integer, HashMap<String, v93>> entry : hashMap2.entrySet()) {
                int intValue = entry.getKey().intValue();
                for (Map.Entry<String, v93> entry2 : entry.getValue().entrySet()) {
                    entry2.getKey();
                    v93 value = entry2.getValue();
                    value.e = new a(value, this, intValue);
                }
            }
        }
        f fVar = new f(this);
        com.oplus.vfxsdk.common.a animator4 = getAnimator();
        if (animator4 != null) {
            com.oplus.vfxsdk.common.a.e(animator4, fVar);
        }
        com.oplus.vfxsdk.common.a animator5 = getAnimator();
        if (animator5 != null) {
            Intrinsics.checkNotNullParameter(uca, "iLinkProxy");
            animator5.e = uca;
        }
        com.oplus.vfxsdk.common.a animator6 = getAnimator();
        if (animator6 != null) {
            animator6.d(null, null);
        }
        com.oplus.vfxsdk.common.a animator7 = getAnimator();
        if (!(animator7 == null || (hashMap = animator7.c) == null)) {
            hashMap.forEach(new j5a(new b(this, nativeEngine), 1));
        }
        HashMap<String, AnimatorValue> animParams = getLayer().getAnimParams();
        if (animParams != null) {
            com.oplus.vfxsdk.common.a animator8 = getAnimator();
            Intrinsics.checkNotNull(animator8, "null cannot be cast to non-null type com.oplus.vfxsdk.common.AnimatorNative");
            com.oplus.vfxsdk.common.d dVar = (com.oplus.vfxsdk.common.d) animator8;
            zoa zoa = this.builtinUpdate;
            dVar.getClass();
            Intrinsics.checkNotNullParameter(animParams, "animParams");
            Intrinsics.checkNotNullParameter(zoa, IndexProtocol.METHOD_UPDATE);
            for (Map.Entry<String, AnimatorValue> entry3 : animParams.entrySet()) {
                HashMap<String, Animator> hashMap3 = dVar.c;
                if (hashMap3 == null || (animator = hashMap3.get(entry3.getKey())) == null) {
                    break;
                }
                Intrinsics.checkNotNull(animator);
                for (AnimLine animLine : entry3.getValue().getAnimLines()) {
                    dVar.i(animator, animLine, zoa);
                }
            }
        }
        initTransform();
        initParticle();
        initPostProcessor();
        Trace.endSection();
        Trace.beginSection("onStart");
        b5a b5a2 = this.renderListener;
        if (b5a2 != null) {
            b5a2.onStart();
        }
        Trace.endSection();
        Stat stat = i7l.f5379a;
        if (i7l.a.a(this.coeData.getName()) != null) {
            System.currentTimeMillis();
        }
        Log.i("VFX:COE_LOGGER", this.TAG + "=>onStart time: " + (System.currentTimeMillis() - currentTimeMillis));
        this.animTracker = new HashMap<>();
    }

    public static /* synthetic */ Texture createTexture$default(COERenderer cOERenderer, ByteBuffer byteBuffer, TexCreateInfo.WrapMode wrapMode, boolean z, String str, TexCreateInfo.FilterMode filterMode, TexCreateInfo.PixelFormat pixelFormat, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        if ((i2 & 8) != 0) {
            str = "";
        }
        if ((i2 & 16) != 0) {
            filterMode = TexCreateInfo.FilterMode.NEAREST;
        }
        if ((i2 & 32) != 0) {
            pixelFormat = TexCreateInfo.PixelFormat.RGBA8Unorm;
        }
        return cOERenderer.createTexture(byteBuffer, wrapMode, z, str, filterMode, pixelFormat);
    }

    public final Texture createTexture(ByteBuffer byteBuffer, TexCreateInfo.WrapMode wrapMode, boolean z, String str, TexCreateInfo.FilterMode filterMode, TexCreateInfo.PixelFormat pixelFormat) {
        TexCreateInfo texCreateInfo;
        Intrinsics.checkNotNullParameter(byteBuffer, "bytes");
        Intrinsics.checkNotNullParameter(wrapMode, "wrapMode");
        Intrinsics.checkNotNullParameter(str, "mediaType");
        Intrinsics.checkNotNullParameter(filterMode, "filterMode");
        Intrinsics.checkNotNullParameter(pixelFormat, "colorMode");
        long currentTimeMillis = System.currentTimeMillis();
        String str2 = this.TAG;
        Log.i("VFX:COE_LOGGER", str2 + "=>createTexture mediaType:" + str);
        if (StringsKt__StringsKt.contains$default(str, "astc", false, 2, (Object) null)) {
            texCreateInfo = new TexCreateInfo(byteBuffer);
            texCreateInfo.setPixelFormat(TexCreateInfo.PixelFormat.ASTC_6x6_LDR);
        } else {
            byte[] array = byteBuffer.array();
            int arrayOffset = byteBuffer.arrayOffset();
            int capacity = byteBuffer.capacity();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPremultiplied = false;
            Unit unit = Unit.INSTANCE;
            texCreateInfo = new TexCreateInfo(BitmapFactory.decodeByteArray(array, arrayOffset, capacity, options));
        }
        texCreateInfo.setWrapMode(wrapMode);
        texCreateInfo.setFilterMode(filterMode);
        texCreateInfo.setFlipY(z);
        texCreateInfo.setPixelFormat(pixelFormat);
        Texture texture = new Texture(getEngine(), texCreateInfo);
        if (texCreateInfo.getRawBuffer() != null) {
            texCreateInfo.getRawBuffer().clear();
        }
        String str3 = this.TAG;
        StringBuilder sb = new StringBuilder();
        sb.append(str3);
        sb.append("=>createTexture mediaType:");
        sb.append(str);
        sb.append(" time:");
        v61.c(sb, System.currentTimeMillis() - currentTimeMillis, "VFX:COE_LOGGER");
        return texture;
    }
}
