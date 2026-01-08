package com.oplus.vfxsdk.naive.coe;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import com.meicam.sdk.NvsStreamingContext;
import com.oplus.aiunit.vision.b5a;
import com.oplus.aiunit.vision.dnj;
import com.oplus.aiunit.vision.i7l;
import com.oplus.aiunit.vision.r87;
import com.oplus.aiunit.vision.zr2;
import com.oplus.channel.client.data.Action;
import com.oplus.vfxsdk.common.perf.Stat;
import com.oplus.vfxsdk.naive.R$attr;
import com.oplus.vfxsdk.naive.coe.engine.BaseRenderer;
import com.oplus.vfxsdk.naive.coe.engine.NativeEngine;
import com.oplus.vfxsdk.naive.coe.engine.RenderPass;
import com.oplus.vfxsdk.naive.coe.engine.TexCreateInfo;
import com.oplus.vfxsdk.naive.coe.engine.Texture;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseTextureView.kt */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u001c\b&\u0018\u0000 ¥\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002¦\u0001B\u0013\b\u0016\u0012\u0006\u0010J\u001a\u00020I¢\u0006\u0006\b\u0001\u0010 \u0001B\u001e\b\u0016\u0012\u0006\u0010J\u001a\u00020I\u0012\t\b\u0002\u0010\u0001\u001a\u00020\u0010¢\u0006\u0006\b\u0001\u0010¡\u0001B\u001d\b\u0016\u0012\u0006\u0010J\u001a\u00020I\u0012\b\u0010G\u001a\u0004\u0018\u00010F¢\u0006\u0006\b\u0001\u0010¢\u0001B&\b\u0016\u0012\u0006\u0010J\u001a\u00020I\u0012\b\u0010G\u001a\u0004\u0018\u00010F\u0012\u0007\u0010£\u0001\u001a\u00020\u0010¢\u0006\u0006\b\u0001\u0010¤\u0001J\u0010\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0017\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\u0006H&J\b\u0010\r\u001a\u00020\u0006H\u0016J \u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J \u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u000eH\u0016J\u0010\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u000eH\u0016J\b\u0010\u0019\u001a\u00020\u0006H\u0014J\b\u0010\u001a\u001a\u00020\u0006H\u0016J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0006\u0010\u001d\u001a\u00020\u0016J\u000f\u0010\u001e\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b \u0010\u001fJ,\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u00102\b\b\u0002\u0010$\u001a\u00020\u0016H\u0007J4\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010(\u001a\u00020'2\u0006\u0010#\u001a\u00020\u00102\b\b\u0002\u0010$\u001a\u00020\u0016H\u0007J0\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010)\u001a\u00020\t2\b\b\u0002\u0010*\u001a\u00020\u00162\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020-H\u0007J\u0010\u00100\u001a\u0004\u0018\u00010/2\u0006\u00102\u001a\u000201J\u0017\u00104\u001a\u0004\u0018\u00010\u00062\u0006\u00103\u001a\u00020\u0010¢\u0006\u0004\b4\u00105J\u000e\u00108\u001a\u00020\u00062\u0006\u00107\u001a\u000206J\u0006\u00109\u001a\u00020\u0006J\u001a\u0010>\u001a\u00020\u00062\u0006\u0010;\u001a\u00020:2\b\u0010=\u001a\u0004\u0018\u00010<H\u0016J\u0010\u0010?\u001a\u00020\u00062\u0006\u0010;\u001a\u00020:H\u0016J\u0010\u0010@\u001a\u00020\u00062\u0006\u0010;\u001a\u00020:H\u0016J\u0010\u0010A\u001a\u00020\u00062\u0006\u0010;\u001a\u00020:H\u0016J\u0010\u0010B\u001a\u00020\u00062\u0006\u0010;\u001a\u00020:H\u0016J\u0018\u0010D\u001a\u00020\u00062\u0006\u0010;\u001a\u00020:2\u0006\u0010C\u001a\u00020<H\u0016J\u0010\u0010E\u001a\u00020\u00062\u0006\u0010;\u001a\u00020:H\u0016J\u0012\u0010H\u001a\u00020\u00062\b\u0010G\u001a\u0004\u0018\u00010FH\u0002J\u0010\u0010K\u001a\u00020\u00062\u0006\u0010J\u001a\u00020IH\u0002R$\u0010M\u001a\u0004\u0018\u00010L8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u001a\u0010T\u001a\u00020S8\u0004X\u0004¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u0018\u0010Y\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR(\u0010\\\u001a\b\u0012\u0004\u0012\u00020X0[8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u0018\u0010\u0015\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010cR\"\u0010d\u001a\u00020\u00108\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\"\u0010j\u001a\u00020\u00108\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bj\u0010e\u001a\u0004\bk\u0010g\"\u0004\bl\u0010iR\"\u0010m\u001a\u0002068\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\"\u0010s\u001a\u00020\u00108\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bs\u0010e\u001a\u0004\bt\u0010g\"\u0004\bu\u0010iR\"\u0010v\u001a\u00020\u00108\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bv\u0010e\u001a\u0004\bw\u0010g\"\u0004\bx\u0010iR\u0018\u0010y\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\by\u0010zR%\u0010{\u001a\u0004\u0018\u00010\u00048\u0004@\u0004X\u000e¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u0010\u0001R\u0017\u0010\u001d\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u001d\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010eR\u0019\u0010\u0001\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u00030\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R.\u0010\u0001\u001a\u0004\u0018\u00010X2\t\u0010\u0001\u001a\u0004\u0018\u00010X8D@DX\u000e¢\u0006\u0010\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R*\u0010\u0001\u001a\u00020\u00162\u0007\u0010\u0001\u001a\u00020\u00168F@FX\u000e¢\u0006\u0010\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R(\u0010\u0001\u001a\u00020\u00102\u0007\u0010\u0001\u001a\u00020\u00108F@FX\u000e¢\u0006\u000e\u001a\u0005\b\u0001\u0010g\"\u0005\b\u0001\u0010iR*\u0010\u0001\u001a\u00020\u00162\u0007\u0010\u0001\u001a\u00020\u00168F@FX\u000e¢\u0006\u0010\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001¨\u0006§\u0001"}, d2 = {"Lcom/oplus/vfxsdk/naive/coe/BaseTextureView;", "Landroid/view/TextureView;", "Landroid/view/TextureView$SurfaceTextureListener;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Lcom/oplus/aiunit/vision/b5a;", "listener", "", "setEngineListener", "", "", "getFeatures", "()[Ljava/lang/String;", "initRenderer", "initEngine", "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "", "width", "height", "onSurfaceTextureAvailable", "onSurfaceTextureSizeChanged", "surface", "", "onSurfaceTextureDestroyed", "onSurfaceTextureUpdated", "onDetachedFromWindow", "onDestroy", "releaseEngine", "()Ljava/lang/Integer;", "isPlaying", "start", "()Lkotlin/Unit;", Action.LIFE_CIRCLE_VALUE_STOP, "vertexFilePath", "fragmentFilePath", "sort", "rawData", "Lcom/oplus/vfxsdk/naive/coe/engine/RenderPass;", "createRenderPass", "Ljava/nio/ByteBuffer;", "mesh", "fileName", "flipY", "Lcom/oplus/vfxsdk/naive/coe/engine/TexCreateInfo$WrapMode;", "wrapMode", "Lcom/oplus/vfxsdk/naive/coe/engine/TexCreateInfo$FilterMode;", "filterMode", "Lcom/oplus/vfxsdk/naive/coe/engine/Texture;", "createTexture", "Lcom/oplus/vfxsdk/naive/coe/engine/TexCreateInfo;", "createInfo", NvsStreamingContext.COMPILE_FPS, "setFPS", "(I)Lkotlin/Unit;", "", "radio", "setSurfaceRatio", "refreshSurface", "Landroid/app/Activity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "onActivityStarted", "onActivityResumed", "onActivityPaused", "onActivityStopped", "outState", "onActivitySaveInstanceState", "onActivityDestroyed", "Landroid/util/AttributeSet;", "attrs", "setAttrsValues", "Landroid/content/Context;", "context", "init", "Lcom/oplus/vfxsdk/naive/coe/engine/NativeEngine;", "engine", "Lcom/oplus/vfxsdk/naive/coe/engine/NativeEngine;", "getEngine", "()Lcom/oplus/vfxsdk/naive/coe/engine/NativeEngine;", "setEngine", "(Lcom/oplus/vfxsdk/naive/coe/engine/NativeEngine;)V", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "getMainHandler", "()Landroid/os/Handler;", "Lcom/oplus/vfxsdk/naive/coe/engine/BaseRenderer;", "_renderer", "Lcom/oplus/vfxsdk/naive/coe/engine/BaseRenderer;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "layers", "Ljava/util/concurrent/CopyOnWriteArrayList;", "getLayers", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "setLayers", "(Ljava/util/concurrent/CopyOnWriteArrayList;)V", "Landroid/view/Surface;", "Landroid/view/Surface;", "surfaceWidthLimit", "I", "getSurfaceWidthLimit", "()I", "setSurfaceWidthLimit", "(I)V", "surfaceHeightLimit", "getSurfaceHeightLimit", "setSurfaceHeightLimit", "surfaceSizeRadio", "D", "getSurfaceSizeRadio", "()D", "setSurfaceSizeRadio", "(D)V", "surfaceWidth", "getSurfaceWidth", "setSurfaceWidth", "surfaceHeight", "getSurfaceHeight", "setSurfaceHeight", "surfaceTex", "Landroid/graphics/SurfaceTexture;", "coeEngineListener", "Lcom/oplus/aiunit/vision/b5a;", "getCoeEngineListener", "()Lcom/oplus/aiunit/vision/b5a;", "setCoeEngineListener", "(Lcom/oplus/aiunit/vision/b5a;)V", "Z", "Landroid/os/PowerManager;", "powerManager", "Landroid/os/PowerManager;", "Landroid/content/BroadcastReceiver;", "screenStateReceiver", "Landroid/content/BroadcastReceiver;", "_autoGC", "_caps", "_autoStopWhenLock", "", "textureViewInitTime", "J", "value", "getRenderer", "()Lcom/oplus/vfxsdk/naive/coe/engine/BaseRenderer;", "setRenderer", "(Lcom/oplus/vfxsdk/naive/coe/engine/BaseRenderer;)V", "renderer", "getAutoGC", "()Z", "setAutoGC", "(Z)V", "autoGC", "getCaps", "setCaps", "caps", "getAutoStopWhenLock", "setAutoStopWhenLock", "autoStopWhenLock", "<init>", "(Landroid/content/Context;)V", "(Landroid/content/Context;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Companion", com.baidu.mapauto.auth.net.a.b, "naiveEngine.1.2.2_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseTextureView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseTextureView.kt\ncom/oplus/vfxsdk/naive/coe/BaseTextureView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,460:1\n1855#2,2:461\n1855#2,2:463\n1855#2,2:465\n1855#2,2:467\n1855#2,2:469\n*S KotlinDebug\n*F\n+ 1 BaseTextureView.kt\ncom/oplus/vfxsdk/naive/coe/BaseTextureView\n*L\n226#1:461,2\n254#1:463,2\n270#1:465,2\n323#1:467,2\n427#1:469,2\n*E\n"})
/* loaded from: classes4.dex */
public abstract class BaseTextureView extends TextureView implements TextureView.SurfaceTextureListener, Application.ActivityLifecycleCallbacks {
    public static final a Companion = new a();
    public static final String TAG = "VFX:BaseTextureView";
    private boolean _autoGC;
    private boolean _autoStopWhenLock;
    private int _caps;
    private BaseRenderer _renderer;
    private b5a coeEngineListener;
    private NativeEngine engine;
    private boolean isPlaying;
    private CopyOnWriteArrayList<BaseRenderer> layers;
    private final Handler mainHandler;
    private PowerManager powerManager;
    private BroadcastReceiver screenStateReceiver;
    private Surface surface;
    private int surfaceHeight;
    private int surfaceHeightLimit;
    private double surfaceSizeRadio;
    private SurfaceTexture surfaceTex;
    private int surfaceWidth;
    private int surfaceWidthLimit;
    private long textureViewInitTime;

    /* compiled from: BaseTextureView.kt */
    /* loaded from: classes4.dex */
    public static final class a {
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTextureView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.layers = new CopyOnWriteArrayList<>();
        this.surfaceSizeRadio = 1.0d;
        this._autoGC = true;
        this._autoStopWhenLock = true;
        init(context);
    }

    public static /* synthetic */ RenderPass createRenderPass$default(BaseTextureView baseTextureView, String str, String str2, int i, boolean z, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 8) != 0) {
                z = false;
            }
            return baseTextureView.createRenderPass(str, str2, i, z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createRenderPass");
    }

    public static /* synthetic */ Texture createTexture$default(BaseTextureView baseTextureView, String str, boolean z, TexCreateInfo.WrapMode wrapMode, TexCreateInfo.FilterMode filterMode, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                wrapMode = TexCreateInfo.WrapMode.REPEAT;
            }
            if ((i & 8) != 0) {
                filterMode = TexCreateInfo.FilterMode.NEAREST;
            }
            return baseTextureView.createTexture(str, z, wrapMode, filterMode);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createTexture");
    }

    private final void init(Context context) {
        r87 r87;
        this.textureViewInitTime = System.currentTimeMillis();
        Trace.beginSection("init");
        Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>init");
        setSurfaceTextureListener(this);
        setOpaque(false);
        initEngine();
        this.powerManager = (PowerManager) context.getSystemService("power");
        this.screenStateReceiver = new BroadcastReceiver(this) { // from class: com.oplus.vfxsdk.naive.coe.BaseTextureView$init$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ BaseTextureView f16223a;

            {
                this.f16223a = r1;
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                String str;
                if (intent != null) {
                    str = intent.getAction();
                } else {
                    str = null;
                }
                if (str != null) {
                    int hashCode = str.hashCode();
                    BaseTextureView baseTextureView = this.f16223a;
                    if (hashCode != -2128145023) {
                        if (hashCode != -1454123155) {
                            if (hashCode != 823795052 || !str.equals("android.intent.action.USER_PRESENT")) {
                                return;
                            }
                        } else if (!str.equals("android.intent.action.SCREEN_ON")) {
                            return;
                        }
                        Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>screen is on");
                        if (baseTextureView.getAutoStopWhenLock()) {
                            Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=> auto restart");
                            baseTextureView.start();
                            baseTextureView.refreshSurface();
                        }
                    } else if (str.equals("android.intent.action.SCREEN_OFF")) {
                        Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>screen is off");
                        if (baseTextureView.getAutoStopWhenLock()) {
                            Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=> auto stop");
                            baseTextureView.stop();
                        }
                    }
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        context.registerReceiver(this.screenStateReceiver, intentFilter);
        if (context instanceof Activity) {
            Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>registerActivityLifecycleCallbacks");
            ((Activity) context).registerActivityLifecycleCallbacks(this);
        }
        Trace.endSection();
        NativeEngine nativeEngine = this.engine;
        Intrinsics.checkNotNull(nativeEngine);
        long nativeHandle = nativeEngine.getNativeHandle();
        Stat stat = i7l.f5379a;
        Stat stat2 = i7l.f5379a;
        r87 r872 = stat2.b.get(Long.valueOf(nativeHandle));
        HashMap<Long, r87> hashMap = stat2.b;
        if (r872 != null) {
            r87 r873 = hashMap.get(Long.valueOf(nativeHandle));
            Intrinsics.checkNotNull(r873);
            r87 = r873;
        } else {
            r87 r874 = new r87();
            hashMap.put(Long.valueOf(nativeHandle), r874);
            r87 = r874;
        }
        if (r87 != null) {
            System.currentTimeMillis();
        }
    }

    /* access modifiers changed from: private */
    public static final void onActivityResumed$lambda$25(BaseTextureView baseTextureView) {
        Intrinsics.checkNotNullParameter(baseTextureView, "this$0");
        baseTextureView.refreshSurface();
    }

    private final void setAttrsValues(AttributeSet attributeSet) {
        if (attributeSet == null) {
            Log.d(TAG, "Don't set custom attribute");
            return;
        }
        int attributeCount = attributeSet.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (attributeSet.getAttributeNameResource(i) == R$attr.caps) {
                setCaps(attributeSet.getAttributeIntValue(i, 0));
            }
        }
        zr2.c("config: caps: ", getCaps(), TAG);
    }

    @Deprecated(message = "CreateRenderPass is deprecated, use NativeEngine.createPass instead", replaceWith = @ReplaceWith(expression = "NativeEngine.createPass()", imports = {""}))
    public final RenderPass createRenderPass(String str, String str2, int i, boolean z) {
        Intrinsics.checkNotNullParameter(str, "vertexFilePath");
        Intrinsics.checkNotNullParameter(str2, "fragmentFilePath");
        NativeEngine nativeEngine = this.engine;
        if (nativeEngine != null) {
            return new RenderPass(nativeEngine.getNativeHandle(), str, str2, i, z);
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0094, code lost:
        if (r5.equals(".png") != false) goto L_0x00a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x009d, code lost:
        if (r5.equals(".jpg") == false) goto L_0x00c7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x00a0, code lost:
        r5 = getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, "getContext(...)");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, "fileName");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x00ad, code lost:
        r4 = r5.getAssets().open(r4);
        r5 = android.graphics.BitmapFactory.decodeStream(r4);
        r4.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x00bc, code lost:
        r1.setBitmap(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x00c0, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00c6, code lost:
        throw new java.io.IOException(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0042, code lost:
        if (r5.equals(".webp") == false) goto L_0x00c7;
     */
    @kotlin.Deprecated(message = "createTexture is deprecated, use NativeEngine.createTexture instead", replaceWith = @kotlin.ReplaceWith(expression = "NativeEngine.createTexture()", imports = {""}))
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.vfxsdk.naive.coe.engine.Texture createTexture(java.lang.String r4, boolean r5, com.oplus.vfxsdk.naive.coe.engine.TexCreateInfo.WrapMode r6, com.oplus.vfxsdk.naive.coe.engine.TexCreateInfo.FilterMode r7) {
        /*
            r3 = this;
            java.lang.String r0 = "fileName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r1 = "wrapMode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            java.lang.String r1 = "filterMode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            com.oplus.vfxsdk.naive.coe.engine.TexCreateInfo r1 = new com.oplus.vfxsdk.naive.coe.engine.TexCreateInfo
            r1.<init>()
            r1.setTexturePath(r4)
            r1.setFlipY(r5)
            r1.setWrapMode(r6)
            r1.setFilterMode(r7)
            java.lang.String r5 = "."
            int r5 = kotlin.text.StringsKt.q(r4, r5)
            java.lang.String r5 = r4.substring(r5)
            java.lang.String r6 = "this as java.lang.String).substring(startIndex)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            int r6 = r5.hashCode()
            java.lang.String r7 = "context"
            java.lang.String r2 = "getContext(...)"
            switch(r6) {
                case 1475827: goto L_0x0097;
                case 1481531: goto L_0x008e;
                case 45485903: goto L_0x0046;
                case 46127306: goto L_0x003c;
                default: goto L_0x003a;
            }
        L_0x003a:
            goto L_0x00c7
        L_0x003c:
            java.lang.String r6 = ".webp"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x00a0
            goto L_0x00c7
        L_0x0046:
            java.lang.String r6 = ".astc"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x0050
            goto L_0x00c7
        L_0x0050:
            com.oplus.vfxsdk.naive.coe.engine.TexCreateInfo$PixelFormat r5 = com.oplus.vfxsdk.naive.coe.engine.TexCreateInfo.PixelFormat.ASTC_6x6_LDR
            r1.setPixelFormat(r5)
            android.content.Context r5 = r3.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r7)
            java.lang.String r6 = "assetFileName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r6)
            android.content.res.AssetManager r5 = r5.getAssets()
            java.io.InputStream r4 = r5.open(r4)     // Catch: Exception -> 0x0085
            java.nio.channels.ReadableByteChannel r5 = java.nio.channels.Channels.newChannel(r4)     // Catch: Exception -> 0x0085
            int r6 = r4.available()     // Catch: Exception -> 0x0085
            java.nio.ByteBuffer r6 = java.nio.ByteBuffer.allocateDirect(r6)     // Catch: Exception -> 0x0085
            r5.read(r6)     // Catch: Exception -> 0x0085
            r6.flip()     // Catch: Exception -> 0x0085
            r5.close()     // Catch: Exception -> 0x0085
            r4.close()     // Catch: Exception -> 0x0085
            goto L_0x008a
        L_0x0085:
            r4 = move-exception
            r4.printStackTrace()
            r6 = 0
        L_0x008a:
            r1.setRawBuffer(r6)
            goto L_0x00c7
        L_0x008e:
            java.lang.String r6 = ".png"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x00c7
            goto L_0x00a0
        L_0x0097:
            java.lang.String r6 = ".jpg"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x00a0
            goto L_0x00c7
        L_0x00a0:
            android.content.Context r5 = r3.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            android.content.res.AssetManager r5 = r5.getAssets()     // Catch: IOException -> 0x00c0
            java.io.InputStream r4 = r5.open(r4)     // Catch: IOException -> 0x00c0
            android.graphics.Bitmap r5 = android.graphics.BitmapFactory.decodeStream(r4)     // Catch: IOException -> 0x00c0
            r4.close()     // Catch: IOException -> 0x00c0
            r1.setBitmap(r5)
            goto L_0x00c7
        L_0x00c0:
            r3 = move-exception
            java.io.IOException r4 = new java.io.IOException
            r4.<init>(r3)
            throw r4
        L_0x00c7:
            com.oplus.vfxsdk.naive.coe.engine.Texture r3 = r3.createTexture(r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.vfxsdk.naive.coe.BaseTextureView.createTexture(java.lang.String, boolean, com.oplus.vfxsdk.naive.coe.engine.TexCreateInfo$WrapMode, com.oplus.vfxsdk.naive.coe.engine.TexCreateInfo$FilterMode):com.oplus.vfxsdk.naive.coe.engine.Texture");
    }

    public final boolean getAutoGC() {
        return this._autoGC;
    }

    public final boolean getAutoStopWhenLock() {
        return this._autoStopWhenLock;
    }

    public final int getCaps() {
        return this._caps;
    }

    public final b5a getCoeEngineListener() {
        return this.coeEngineListener;
    }

    public final NativeEngine getEngine() {
        return this.engine;
    }

    public String[] getFeatures() {
        return null;
    }

    public final CopyOnWriteArrayList<BaseRenderer> getLayers() {
        return this.layers;
    }

    public final Handler getMainHandler() {
        return this.mainHandler;
    }

    public final BaseRenderer getRenderer() {
        return this._renderer;
    }

    public final int getSurfaceHeight() {
        return this.surfaceHeight;
    }

    public final int getSurfaceHeightLimit() {
        return this.surfaceHeightLimit;
    }

    public final double getSurfaceSizeRadio() {
        return this.surfaceSizeRadio;
    }

    public final int getSurfaceWidth() {
        return this.surfaceWidth;
    }

    public final int getSurfaceWidthLimit() {
        return this.surfaceWidthLimit;
    }

    public void initEngine() {
        r87 r87;
        synchronized (this) {
            if (this.engine == null) {
                Trace.beginSection("initEngine");
                System.currentTimeMillis();
                NativeEngine nativeEngine = new NativeEngine(getCaps());
                this.engine = nativeEngine;
                nativeEngine.attachAssetManager(getContext().getAssets());
                NativeEngine nativeEngine2 = this.engine;
                if (nativeEngine2 != null) {
                    nativeEngine2.attachClassLoader(getContext().getClassLoader());
                }
                String[] features = getFeatures();
                if (features != null) {
                    NativeEngine nativeEngine3 = this.engine;
                    if (nativeEngine3 != null) {
                        nativeEngine3.initEngine(features);
                    }
                } else {
                    NativeEngine nativeEngine4 = this.engine;
                    if (nativeEngine4 != null) {
                        nativeEngine4.initEngine();
                    }
                }
                initRenderer();
                b5a b5a = this.coeEngineListener;
                if (b5a != null) {
                    b5a.onInit();
                }
                Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>engine init");
                if (this.surface != null) {
                    NativeEngine nativeEngine5 = this.engine;
                    if (nativeEngine5 != null) {
                        nativeEngine5.setViewport(this.surfaceWidth, this.surfaceHeight);
                    }
                    NativeEngine nativeEngine6 = this.engine;
                    if (nativeEngine6 != null) {
                        nativeEngine6.setSurface(this.surface);
                    }
                    for (BaseRenderer baseRenderer : this.layers) {
                        baseRenderer.onSizeChanged(this.surfaceWidth, this.surfaceHeight, getWidth(), getHeight());
                    }
                }
                System.currentTimeMillis();
                NativeEngine nativeEngine7 = this.engine;
                Intrinsics.checkNotNull(nativeEngine7);
                long nativeHandle = nativeEngine7.getNativeHandle();
                Stat stat = i7l.f5379a;
                Stat stat2 = i7l.f5379a;
                r87 r872 = stat2.b.get(Long.valueOf(nativeHandle));
                HashMap<Long, r87> hashMap = stat2.b;
                if (r872 != null) {
                    r87 r873 = hashMap.get(Long.valueOf(nativeHandle));
                    Intrinsics.checkNotNull(r873);
                    r87 = r873;
                } else {
                    r87 r874 = new r87();
                    hashMap.put(Long.valueOf(nativeHandle), r874);
                    r87 = r874;
                }
                if (r87 != null) {
                    NativeEngine nativeEngine8 = this.engine;
                    Intrinsics.checkNotNull(nativeEngine8);
                    nativeEngine8.getNativeHandle();
                }
                Trace.endSection();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public abstract void initRenderer();

    public final boolean isPlaying() {
        if (this.engine == null || !this.isPlaying) {
            return false;
        }
        return true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.mainHandler.postDelayed(new dnj(this, 9), 16);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public void onDestroy() {
        Activity activity;
        releaseEngine();
        try {
            getContext().unregisterReceiver(this.screenStateReceiver);
        } catch (Exception e) {
            Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>unregisterReceiver error: " + e);
        }
        try {
            if (getContext() instanceof Activity) {
                Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>unregisterActivityLifecycleCallbacks");
                Context context = getContext();
                if (context instanceof Activity) {
                    activity = (Activity) context;
                } else {
                    activity = null;
                }
                if (activity != null) {
                    activity.unregisterActivityLifecycleCallbacks(this);
                }
            }
        } catch (Exception e2) {
            Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>unregisterActivityLifecycleCallbacks error: " + e2);
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>onDetachedFromWindow");
        super.onDetachedFromWindow();
        if (getAutoGC()) {
            Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>onDetachedFromWindow, do auto destroy");
            onDestroy();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        r87 r87;
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>onSurfaceTextureAvailable");
        this.surfaceWidthLimit = i;
        this.surfaceHeightLimit = i2;
        this.surfaceTex = surfaceTexture;
        double d = this.surfaceSizeRadio;
        int i3 = (int) (((double) i) * d);
        this.surfaceWidth = i3;
        int i4 = (int) (((double) i2) * d);
        this.surfaceHeight = i4;
        surfaceTexture.setDefaultBufferSize(i3, i4);
        this.surface = new Surface(surfaceTexture);
        NativeEngine nativeEngine = this.engine;
        if (nativeEngine != null) {
            nativeEngine.setViewport(this.surfaceWidth, this.surfaceHeight);
        }
        NativeEngine nativeEngine2 = this.engine;
        if (nativeEngine2 != null) {
            nativeEngine2.setSurface(this.surface);
        }
        NativeEngine nativeEngine3 = this.engine;
        if (nativeEngine3 != null) {
            nativeEngine3.setScreenSize(i, i2);
        }
        NativeEngine nativeEngine4 = this.engine;
        if (nativeEngine4 != null) {
            Intrinsics.checkNotNull(nativeEngine4);
            long nativeHandle = nativeEngine4.getNativeHandle();
            Stat stat = i7l.f5379a;
            Stat stat2 = i7l.f5379a;
            r87 r872 = stat2.b.get(Long.valueOf(nativeHandle));
            HashMap<Long, r87> hashMap = stat2.b;
            if (r872 != null) {
                r87 r873 = hashMap.get(Long.valueOf(nativeHandle));
                Intrinsics.checkNotNull(r873);
                r87 = r873;
            } else {
                r87 r874 = new r87();
                hashMap.put(Long.valueOf(nativeHandle), r874);
                r87 = r874;
            }
            if (r87 != null) {
                System.currentTimeMillis();
            }
        }
        for (BaseRenderer baseRenderer : this.layers) {
            baseRenderer.onSizeChanged(this.surfaceWidth, this.surfaceHeight, getWidth(), getHeight());
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surface");
        Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>onSurfaceTextureDestroyed");
        NativeEngine nativeEngine = this.engine;
        if (nativeEngine != null) {
            nativeEngine.setSurface(null);
        }
        Surface surface = this.surface;
        if (surface != null) {
            surface.release();
        }
        this.surface = null;
        SurfaceTexture surfaceTexture2 = this.surfaceTex;
        if (surfaceTexture2 != null) {
            surfaceTexture2.release();
        }
        this.surfaceTex = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>onSurfaceTextureSizeChanged");
        if (!(this.surfaceWidthLimit == i && this.surfaceHeightLimit == i2)) {
            this.surfaceWidthLimit = i;
            this.surfaceHeightLimit = i2;
            double d = this.surfaceSizeRadio;
            int i3 = (int) (((double) i) * d);
            this.surfaceWidth = i3;
            int i4 = (int) (((double) i2) * d);
            this.surfaceHeight = i4;
            surfaceTexture.setDefaultBufferSize(i3, i4);
            this.surface = new Surface(surfaceTexture);
            NativeEngine nativeEngine = this.engine;
            if (nativeEngine != null) {
                nativeEngine.setViewport(this.surfaceWidth, this.surfaceHeight);
            }
            NativeEngine nativeEngine2 = this.engine;
            if (nativeEngine2 != null) {
                nativeEngine2.setSurface(this.surface);
            }
            NativeEngine nativeEngine3 = this.engine;
            if (nativeEngine3 != null) {
                nativeEngine3.setScreenSize(i, i2);
            }
            b5a b5a = this.coeEngineListener;
            if (b5a != null) {
                b5a.c();
            }
            for (BaseRenderer baseRenderer : this.layers) {
                baseRenderer.onSizeChanged(this.surfaceWidth, this.surfaceHeight, getWidth(), getHeight());
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surface");
    }

    public final void refreshSurface() {
        SurfaceTexture surfaceTexture = this.surfaceTex;
        if (surfaceTexture != null && surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(this.surfaceWidth, this.surfaceHeight);
        }
    }

    public Integer releaseEngine() {
        Integer num;
        r87 r87;
        synchronized (this) {
            num = null;
            if (this.engine != null) {
                System.currentTimeMillis();
                for (BaseRenderer baseRenderer : this.layers) {
                    baseRenderer.onDestroy();
                }
                this.layers.clear();
                NativeEngine nativeEngine = this.engine;
                if (nativeEngine != null) {
                    nativeEngine.destroyEngine();
                }
                NativeEngine nativeEngine2 = this.engine;
                Intrinsics.checkNotNull(nativeEngine2);
                long nativeHandle = nativeEngine2.getNativeHandle();
                Stat stat = i7l.f5379a;
                Stat stat2 = i7l.f5379a;
                r87 r872 = stat2.b.get(Long.valueOf(nativeHandle));
                HashMap<Long, r87> hashMap = stat2.b;
                if (r872 != null) {
                    r87 r873 = hashMap.get(Long.valueOf(nativeHandle));
                    Intrinsics.checkNotNull(r873);
                    r87 = r873;
                } else {
                    r87 r874 = new r87();
                    hashMap.put(Long.valueOf(nativeHandle), r874);
                    r87 = r874;
                }
                if (r87 != null) {
                    System.currentTimeMillis();
                }
                this.engine = null;
                b5a b5a = this.coeEngineListener;
                if (b5a != null) {
                    b5a.b();
                }
                this.coeEngineListener = null;
                num = Integer.valueOf(Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>engine destroyed"));
            }
        }
        return num;
    }

    public final void setAutoGC(boolean z) {
        this._autoGC = z;
    }

    public final void setAutoStopWhenLock(boolean z) {
        this._autoStopWhenLock = z;
    }

    public final void setCaps(int i) {
        this._caps = i;
    }

    public final void setCoeEngineListener(b5a b5a) {
        this.coeEngineListener = b5a;
    }

    public final void setEngine(NativeEngine nativeEngine) {
        this.engine = nativeEngine;
    }

    public final void setEngineListener(b5a b5a) {
        this.coeEngineListener = b5a;
        if (this.engine != null && b5a != null) {
            b5a.onInit();
        }
    }

    public final Unit setFPS(int i) {
        Unit unit;
        synchronized (this) {
            NativeEngine nativeEngine = this.engine;
            if (nativeEngine != null) {
                nativeEngine.setFPS(i);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
        }
        return unit;
    }

    public final void setLayers(CopyOnWriteArrayList<BaseRenderer> copyOnWriteArrayList) {
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "<set-?>");
        this.layers = copyOnWriteArrayList;
    }

    public final void setRenderer(BaseRenderer baseRenderer) {
        NativeEngine nativeEngine;
        this._renderer = baseRenderer;
        if (baseRenderer != null && (nativeEngine = this.engine) != null) {
            nativeEngine.addCallback(baseRenderer);
        }
    }

    public final void setSurfaceHeight(int i) {
        this.surfaceHeight = i;
    }

    public final void setSurfaceHeightLimit(int i) {
        this.surfaceHeightLimit = i;
    }

    public final void setSurfaceRatio(double d) {
        this.surfaceSizeRadio = d;
        SurfaceTexture surfaceTexture = this.surfaceTex;
        if (surfaceTexture != null) {
            int i = (int) (((double) this.surfaceWidthLimit) * d);
            this.surfaceWidth = i;
            int i2 = (int) (((double) this.surfaceHeightLimit) * d);
            this.surfaceHeight = i2;
            if (surfaceTexture != null) {
                surfaceTexture.setDefaultBufferSize(i, i2);
            }
            this.surface = new Surface(this.surfaceTex);
            NativeEngine nativeEngine = this.engine;
            if (nativeEngine != null) {
                nativeEngine.setViewport(this.surfaceWidth, this.surfaceHeight);
            }
            NativeEngine nativeEngine2 = this.engine;
            if (nativeEngine2 != null) {
                nativeEngine2.setSurface(this.surface);
            }
            for (BaseRenderer baseRenderer : this.layers) {
                baseRenderer.onSizeChanged(this.surfaceWidth, this.surfaceHeight, getWidth(), getHeight());
            }
        }
    }

    public final void setSurfaceSizeRadio(double d) {
        this.surfaceSizeRadio = d;
    }

    public final void setSurfaceWidth(int i) {
        this.surfaceWidth = i;
    }

    public final void setSurfaceWidthLimit(int i) {
        this.surfaceWidthLimit = i;
    }

    public final Unit start() {
        Unit unit;
        r87 r87;
        synchronized (this) {
            System.currentTimeMillis();
            NativeEngine nativeEngine = this.engine;
            unit = null;
            if (nativeEngine != null) {
                nativeEngine.startEngine();
                this.isPlaying = true;
                long nativeHandle = nativeEngine.getNativeHandle();
                Stat stat = i7l.f5379a;
                Stat stat2 = i7l.f5379a;
                r87 r872 = stat2.b.get(Long.valueOf(nativeHandle));
                HashMap<Long, r87> hashMap = stat2.b;
                if (r872 != null) {
                    r87 r873 = hashMap.get(Long.valueOf(nativeHandle));
                    Intrinsics.checkNotNull(r873);
                    r87 = r873;
                } else {
                    r87 r874 = new r87();
                    hashMap.put(Long.valueOf(nativeHandle), r874);
                    r87 = r874;
                }
                if (r87 != null) {
                    System.currentTimeMillis();
                    unit = Unit.INSTANCE;
                }
            }
        }
        return unit;
    }

    public final Unit stop() {
        Unit unit;
        r87 r87;
        synchronized (this) {
            System.currentTimeMillis();
            NativeEngine nativeEngine = this.engine;
            unit = null;
            if (nativeEngine != null) {
                nativeEngine.stopEngine();
                this.isPlaying = false;
                long nativeHandle = nativeEngine.getNativeHandle();
                Stat stat = i7l.f5379a;
                Stat stat2 = i7l.f5379a;
                r87 r872 = stat2.b.get(Long.valueOf(nativeHandle));
                HashMap<Long, r87> hashMap = stat2.b;
                if (r872 != null) {
                    r87 r873 = hashMap.get(Long.valueOf(nativeHandle));
                    Intrinsics.checkNotNull(r873);
                    r87 = r873;
                } else {
                    r87 r874 = new r87();
                    hashMap.put(Long.valueOf(nativeHandle), r874);
                    r87 = r874;
                }
                if (r87 != null) {
                    System.currentTimeMillis();
                    unit = Unit.INSTANCE;
                }
            }
        }
        return unit;
    }

    public static /* synthetic */ RenderPass createRenderPass$default(BaseTextureView baseTextureView, String str, String str2, ByteBuffer byteBuffer, int i, boolean z, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 16) != 0) {
                z = false;
            }
            return baseTextureView.createRenderPass(str, str2, byteBuffer, i, z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createRenderPass");
    }

    @Deprecated(message = "CreateRenderPass is deprecated, use NativeEngine.createPass instead", replaceWith = @ReplaceWith(expression = "NativeEngine.createPass()", imports = {""}))
    public final RenderPass createRenderPass(String str, String str2, ByteBuffer byteBuffer, int i, boolean z) {
        Intrinsics.checkNotNullParameter(str, "vertexFilePath");
        Intrinsics.checkNotNullParameter(str2, "fragmentFilePath");
        Intrinsics.checkNotNullParameter(byteBuffer, "mesh");
        NativeEngine nativeEngine = this.engine;
        if (nativeEngine != null) {
            return new RenderPass(nativeEngine.getNativeHandle(), str, str2, i, z, byteBuffer);
        }
        return null;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTextureView(Context context, int i) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.layers = new CopyOnWriteArrayList<>();
        this.surfaceSizeRadio = 1.0d;
        this._autoGC = true;
        this._autoStopWhenLock = true;
        setCaps(i);
        init(context);
    }

    public /* synthetic */ BaseTextureView(Context context, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? 0 : i);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.layers = new CopyOnWriteArrayList<>();
        this.surfaceSizeRadio = 1.0d;
        this._autoGC = true;
        this._autoStopWhenLock = true;
        setAttrsValues(attributeSet);
        init(context);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTextureView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.layers = new CopyOnWriteArrayList<>();
        this.surfaceSizeRadio = 1.0d;
        this._autoGC = true;
        this._autoStopWhenLock = true;
        setAttrsValues(attributeSet);
        init(context);
    }

    public final Texture createTexture(TexCreateInfo texCreateInfo) {
        Intrinsics.checkNotNullParameter(texCreateInfo, "createInfo");
        synchronized (this) {
            NativeEngine nativeEngine = this.engine;
            if (nativeEngine == null) {
                return null;
            }
            return new Texture(nativeEngine, texCreateInfo);
        }
    }
}
