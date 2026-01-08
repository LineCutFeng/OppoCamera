package com.oplus.vfxsdk.naive.coe.engine;

import androidx.annotation.Keep;
import androidx.exifinterface.media.ExifInterface;
import com.arcsoft.livebroadcast.ArcSpotlightOffscreen;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.al;
import com.oplus.aiunit.vision.bl;
import com.oplus.aiunit.vision.cl;
import com.oplus.aiunit.vision.dl;
import com.oplus.aiunit.vision.el;
import com.oplus.aiunit.vision.v93;
import com.oplus.aiunit.vision.vk;
import com.oplus.aiunit.vision.wk;
import com.oplus.aiunit.vision.xk;
import com.oplus.aiunit.vision.yk;
import com.oplus.aiunit.vision.zk;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoFx;
import com.oplus.vfxsdk.common.Animator;
import com.oplus.vfxsdk.common.Layer;
import com.oplus.vfxsdk.common.PassParams;
import com.oplus.vfxsdk.common.b;
import com.oplus.vfxsdk.common.e;
import com.oplus.vfxsdk.naive.coe.api.IUpdate;
import com.oplus.vfxsdk.naive.coe.engine.Event.Event;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseRenderer.kt */
@Keep
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0017\u0018\u0000 \u00012\u00020\u00012\u00020\u0002:\u0002\u0001B\u0019\u0012\u0006\u0010S\u001a\u00020R\u0012\u0006\u0010W\u001a\u00020\u0014¢\u0006\u0006\b\u0001\u0010\u0001J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0016J$\u0010\u0012\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\n\u0010\u0011\u001a\u00020\u000f\"\u00020\u0010H\u0016J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J(\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0014H\u0016J\b\u0010\u001b\u001a\u00020\u0003H\u0016J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001c\u001a\u00020\u0014H\u0016J\u000e\u0010 \u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001dJ\u000e\u0010#\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020!J\u000e\u0010$\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020!J\u0010\u0010&\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010%H\u0016J?\u0010-\u001a\u00020\u0003\"\u0004\b\u0000\u0010'2\u0006\u0010(\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\f2\u0006\u0010+\u001a\u00020*2\u0012\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000,\"\u00028\u0000¢\u0006\u0004\b-\u0010.JG\u0010-\u001a\u00020\u0003\"\u0004\b\u0000\u0010'2\u0006\u0010(\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\f2\u0006\u0010+\u001a\u00020*2\u0006\u0010/\u001a\u00020\u00142\u0012\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000,\"\u00028\u0000¢\u0006\u0004\b-\u00100J7\u0010-\u001a\u00020\u0003\"\u0004\b\u0000\u0010'2\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\f2\u0012\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000,\"\u00028\u0000¢\u0006\u0004\b-\u00101J?\u00102\u001a\u00020\u0003\"\u0004\b\u0000\u0010'2\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\f2\u0006\u0010+\u001a\u00020*2\u0012\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000,\"\u00028\u0000¢\u0006\u0004\b2\u0010.JG\u00102\u001a\u00020\u0003\"\u0004\b\u0000\u0010'2\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\f2\u0006\u0010+\u001a\u00020*2\u0006\u0010/\u001a\u00020\u00142\u0012\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000,\"\u00028\u0000¢\u0006\u0004\b2\u00100J\u0016\u00103\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\fJ\u0006\u00104\u001a\u00020\u0003J\u000e\u00107\u001a\u00020\u00032\u0006\u00106\u001a\u000205J\u000e\u0010:\u001a\u00020\u00032\u0006\u00109\u001a\u000208J\b\u0010;\u001a\u0004\u0018\u000108J\u000e\u0010>\u001a\u00020\u00032\u0006\u0010=\u001a\u00020<J\b\u0010?\u001a\u0004\u0018\u00010<J\u000e\u0010B\u001a\u00020\u00032\u0006\u0010A\u001a\u00020@J\b\u0010C\u001a\u0004\u0018\u00010@J\u000e\u0010F\u001a\u00020\u00032\u0006\u0010E\u001a\u00020DJ\b\u0010G\u001a\u0004\u0018\u00010DJ\u000e\u0010J\u001a\u00020\u00032\u0006\u0010I\u001a\u00020HJ\u000e\u0010K\u001a\u00020\u00032\u0006\u0010I\u001a\u00020HJ\b\u0010L\u001a\u00020\u0003H\u0016J\u0018\u0010O\u001a\u00020\u00032\u0006\u0010M\u001a\u00020\u00102\u0006\u0010N\u001a\u00020\u0010H\u0016J\u001a\u0010Q\u001a\u0004\u0018\u00010P2\u0006\u0010(\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\fH\u0002R\u0017\u0010S\u001a\u00020R8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\"\u0010W\u001a\u00020\u00148\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R$\u0010_\u001a\u0012\u0012\u0004\u0012\u00020!0]j\b\u0012\u0004\u0012\u00020!`^8\u0002X\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\"\u0010b\u001a\u00020a8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR8\u0010i\u001a\u0012\u0012\u0004\u0012\u00020h0]j\b\u0012\u0004\u0012\u00020h`^8\u0004@\u0004X\u000e¢\u0006\u0018\n\u0004\bi\u0010`\u0012\u0004\bn\u0010o\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR$\u0010q\u001a\u0004\u0018\u00010p8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010x\u001a\u00020w8\u0006@\u0006X.¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R/\u0010\u001a\u00020*2\u0006\u0010~\u001a\u00020*8F@FX\u000e¢\u0006\u0017\n\u0005\b\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R.\u0010\u0001\u001a\u00020\u00142\u0006\u0010~\u001a\u00020\u00148F@FX\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010X\u001a\u0005\b\u0001\u0010Z\"\u0005\b\u0001\u0010\\R1\u0010\u0001\u001a\u00020*2\u0006\u0010~\u001a\u00020*8F@FX\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R.\u0010\u0001\u001a\u00020\u00142\u0006\u0010~\u001a\u00020\u00148F@FX\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010X\u001a\u0005\b\u0001\u0010Z\"\u0005\b\u0001\u0010\\R.\u0010\u0001\u001a\u00020\u00142\u0006\u0010~\u001a\u00020\u00148F@FX\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010X\u001a\u0005\b\u0001\u0010Z\"\u0005\b\u0001\u0010\\¨\u0006\u0001"}, d2 = {"Lcom/oplus/vfxsdk/naive/coe/engine/BaseRenderer;", "Lcom/oplus/vfxsdk/naive/coe/engine/NativeCallback;", "Lcom/oplus/vfxsdk/common/e;", "", "onStart", "Lcom/oplus/vfxsdk/naive/coe/engine/Event/Event;", "evt", "onEvent", "", "time", "onUpdate", "postUpdate", "", "key", "onAnimStart", "", "", "values", "onAnimUpdate", "onAnimEnd", "", "getID", "w", "h", "oldw", "oldh", "onSizeChanged", "onDestroy", "index", "Lcom/oplus/vfxsdk/naive/coe/engine/Pass;", "getPass", BaseVideoFx.SHADER_PASS_DIR, "addPass", "Lcom/oplus/vfxsdk/naive/coe/api/IUpdate;", "updateListener", "addUpdateListener", "removeUpdateListener", "", "getAllTrigerState", ExifInterface.GPS_DIRECTION_TRUE, "passIndex", "paraName", "", "fromAnimator", "", "setParameter", "(ILjava/lang/String;Z[Ljava/lang/Object;)V", "layerIndex", "(ILjava/lang/String;ZI[Ljava/lang/Object;)V", "(ILjava/lang/String;[Ljava/lang/Object;)V", "setParameterCache", "getFloatParameter", "flush", "Ljava/nio/ByteBuffer;", MapBundleKey.MapObjKey.OBJ_SL_OBJ, "updateMesh", "Lcom/oplus/vfxsdk/naive/coe/engine/Material;", "material", "setMaterial", "getMaterial", "Lcom/oplus/vfxsdk/naive/coe/engine/Transform;", "transform", "setTransform", "getTransform", "Lcom/oplus/vfxsdk/naive/coe/engine/Mesh;", "mesh", "setMesh", "getMesh", "Lcom/oplus/vfxsdk/naive/coe/engine/PostProcessor;", "postProcessor", "setPostProcessor", "getPostProcessor", "Lcom/oplus/vfxsdk/naive/coe/engine/NativeObject;", "component", "addComponent", "removeComponent", "onLayoutChange", "width", "height", "onSurfaceChange", "Lcom/oplus/aiunit/vision/v93;", "getChannelData", "Lcom/oplus/vfxsdk/naive/coe/engine/NativeEngine;", "engine", "Lcom/oplus/vfxsdk/naive/coe/engine/NativeEngine;", "getEngine", "()Lcom/oplus/vfxsdk/naive/coe/engine/NativeEngine;", "sortingOrder", "I", "getSortingOrder", "()I", "setSortingOrder", "(I)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "updateListenerArray", "Ljava/util/ArrayList;", "Lcom/oplus/vfxsdk/naive/coe/engine/NativeRenderer;", "nativeRenderer", "Lcom/oplus/vfxsdk/naive/coe/engine/NativeRenderer;", "getNativeRenderer", "()Lcom/oplus/vfxsdk/naive/coe/engine/NativeRenderer;", "setNativeRenderer", "(Lcom/oplus/vfxsdk/naive/coe/engine/NativeRenderer;)V", "Lcom/oplus/vfxsdk/naive/coe/engine/RenderPass;", "passList", "getPassList", "()Ljava/util/ArrayList;", "setPassList", "(Ljava/util/ArrayList;)V", "getPassList$annotations", "()V", "Lcom/oplus/vfxsdk/common/a;", "animator", "Lcom/oplus/vfxsdk/common/a;", "getAnimator", "()Lcom/oplus/vfxsdk/common/a;", "setAnimator", "(Lcom/oplus/vfxsdk/common/a;)V", "Lcom/oplus/vfxsdk/common/Layer;", "layer", "Lcom/oplus/vfxsdk/common/Layer;", "getLayer", "()Lcom/oplus/vfxsdk/common/Layer;", "setLayer", "(Lcom/oplus/vfxsdk/common/Layer;)V", "value", "enable", "Z", "getEnable", "()Z", "setEnable", "(Z)V", "layerOrder", "getLayerOrder", "setLayerOrder", "blendEnable", "getBlendEnable", "setBlendEnable", "blendSrcFactor", "getBlendSrcFactor", "setBlendSrcFactor", "blendDstFactor", "getBlendDstFactor", "setBlendDstFactor", "<init>", "(Lcom/oplus/vfxsdk/naive/coe/engine/NativeEngine;I)V", "Companion", com.baidu.mapauto.auth.net.a.b, "naiveEngine.1.2.2_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public class BaseRenderer implements NativeCallback, e {
    public static final a Companion = new a();
    public static final String TAG = "VFX:BaseRenderer";
    private com.oplus.vfxsdk.common.a animator;
    private boolean blendEnable;
    private final NativeEngine engine;
    public Layer layer;
    private int layerOrder;
    private NativeRenderer nativeRenderer;
    private int sortingOrder;
    private final ArrayList<IUpdate> updateListenerArray = new ArrayList<>();
    private ArrayList<RenderPass> passList = new ArrayList<>();
    private boolean enable = true;
    private int blendSrcFactor = ArcSpotlightOffscreen.ASVL_PAF_RGB32_B8G8R8A8;
    private int blendDstFactor = 771;

    /* compiled from: BaseRenderer.kt */
    /* loaded from: classes4.dex */
    public static final class a {
    }

    public BaseRenderer(NativeEngine nativeEngine, int i) {
        Intrinsics.checkNotNullParameter(nativeEngine, "engine");
        this.engine = nativeEngine;
        this.sortingOrder = i;
        this.nativeRenderer = new NativeRenderer(nativeEngine, this.sortingOrder);
    }

    private final v93 getChannelData(int i, String str) {
        v93 v93;
        com.oplus.vfxsdk.common.a animator = getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(str, "uniformName");
            HashMap<String, v93> hashMap = animator.d.get(Integer.valueOf(i));
            if (hashMap != null) {
                v93 = hashMap.get(str);
            } else {
                v93 = null;
            }
            if (v93 != null) {
                return v93;
            }
        }
        return null;
    }

    public final void addComponent(NativeObject nativeObject) {
        Intrinsics.checkNotNullParameter(nativeObject, "component");
        this.nativeRenderer.a(nativeObject);
    }

    public final int addPass(Pass pass) {
        int i;
        Intrinsics.checkNotNullParameter(pass, BaseVideoFx.SHADER_PASS_DIR);
        Material material = this.nativeRenderer.f16226a;
        if (material == null) {
            return 0;
        }
        material.getClass();
        Intrinsics.checkNotNullParameter(pass, BaseVideoFx.SHADER_PASS_DIR);
        Object obj = material.mLock;
        Intrinsics.checkNotNullExpressionValue(obj, "mLock");
        synchronized (obj) {
            long j = material.mNativeHandle;
            i = -1;
            if (j != 0) {
                long j2 = pass.mNativeHandle;
                if (j2 != 0) {
                    Material.a(j, j2);
                    material.f16224a.add(pass);
                    pass.b = new WeakReference<>(material);
                    i = -1 + material.f16224a.size();
                }
            }
        }
        return i;
    }

    public final void addUpdateListener(IUpdate iUpdate) {
        Intrinsics.checkNotNullParameter(iUpdate, "updateListener");
        if (!this.updateListenerArray.contains(iUpdate)) {
            this.updateListenerArray.add(iUpdate);
        }
    }

    public final void flush() {
        Material material = this.nativeRenderer.f16226a;
        if (material != null) {
            Object obj = material.mLock;
            Intrinsics.checkNotNullExpressionValue(obj, "mLock");
            synchronized (obj) {
                if (material.mNativeHandle != 0 && material.CheckEngine() && !material.b.isEmpty()) {
                    ArrayList arrayList = new ArrayList(material.b);
                    material.b.clear();
                    Material.c(material.mNativeHandle, arrayList, material.mEngine.mNativeHandle);
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
    }

    public List<String> getAllTrigerState() {
        return null;
    }

    @Override // com.oplus.vfxsdk.common.e
    public HashMap<String, PassParams[]> getAllTrigers() {
        com.oplus.vfxsdk.common.a animator = getAnimator();
        if (animator != null) {
            return animator.getAllTrigers();
        }
        return null;
    }

    @Override // com.oplus.vfxsdk.common.e
    public com.oplus.vfxsdk.common.a getAnimator() {
        return this.animator;
    }

    public HashMap<String, Animator> getAnimators() {
        com.oplus.vfxsdk.common.a animator = getAnimator();
        if (animator != null) {
            return animator.c;
        }
        return null;
    }

    public final int getBlendDstFactor() {
        return this.blendDstFactor;
    }

    public final boolean getBlendEnable() {
        return this.blendEnable;
    }

    public final int getBlendSrcFactor() {
        return this.blendSrcFactor;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final NativeEngine getEngine() {
        return this.engine;
    }

    public final float getFloatParameter(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "paraName");
        Material material = this.nativeRenderer.f16226a;
        material.getClass();
        Intrinsics.checkNotNullParameter(str, "paraName");
        Object obj = material.mLock;
        Intrinsics.checkNotNullExpressionValue(obj, "mLock");
        synchronized (obj) {
            if (material.mNativeHandle != 0 && material.CheckEngine()) {
                return Material.b(material.mNativeHandle, material.mEngine.mNativeHandle, str);
            }
            return 0.0f;
        }
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public int getID() {
        return 0;
    }

    public final Layer getLayer() {
        Layer layer = this.layer;
        if (layer != null) {
            return layer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layer");
        return null;
    }

    public final int getLayerOrder() {
        return this.layerOrder;
    }

    public final Material getMaterial() {
        return this.nativeRenderer.f16226a;
    }

    public final Mesh getMesh() {
        return this.nativeRenderer.b;
    }

    public final NativeRenderer getNativeRenderer() {
        return this.nativeRenderer;
    }

    public Pass getPass(int i) {
        Material material = this.nativeRenderer.f16226a;
        if (material == null) {
            return null;
        }
        return material.d(i);
    }

    public final ArrayList<RenderPass> getPassList() {
        return this.passList;
    }

    public final PostProcessor getPostProcessor() {
        return this.nativeRenderer.d;
    }

    public final int getSortingOrder() {
        return this.sortingOrder;
    }

    public final Transform getTransform() {
        return this.nativeRenderer.c;
    }

    @Override // com.oplus.vfxsdk.common.e
    public PassParams[] getTriger(String str) {
        Intrinsics.checkNotNullParameter(str, "stateKey");
        com.oplus.vfxsdk.common.a animator = getAnimator();
        if (animator != null) {
            return animator.getTriger(str);
        }
        return null;
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public void onAnimEnd(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public void onAnimStart(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public void onAnimUpdate(String str, double d, float... fArr) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(fArr, "values");
    }

    @Override // com.oplus.vfxsdk.common.e
    public void onTriger(String str, boolean z, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(str, "stateKey");
        com.oplus.vfxsdk.common.a animator = getAnimator();
        if (animator != null) {
            animator.onTriger(str, z, function0);
        }
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public void onUpdate(double d) {
        Iterator<IUpdate> it = this.updateListenerArray.iterator();
        while (it.hasNext()) {
            it.next().onUpdate(d);
        }
        flush();
    }

    public void pauseAnim(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        com.oplus.vfxsdk.common.a animator = getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(str, "key");
            animator.b(str, vk.INSTANCE);
        }
    }

    public void playAnim(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        com.oplus.vfxsdk.common.a animator = getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(str, "key");
            animator.b(str, wk.INSTANCE);
        }
    }

    public void playAnimTo(String str, float f) {
        Intrinsics.checkNotNullParameter(str, "key");
        com.oplus.vfxsdk.common.a animator = getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(str, "key");
            animator.b(str, new xk(f));
        }
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public void postUpdate(double d) {
        Iterator<IUpdate> it = this.updateListenerArray.iterator();
        while (it.hasNext()) {
            it.next().postUpdate(d);
        }
    }

    public final void removeComponent(NativeObject nativeObject) {
        Intrinsics.checkNotNullParameter(nativeObject, "component");
        this.nativeRenderer.c(nativeObject);
    }

    public final void removeUpdateListener(IUpdate iUpdate) {
        Intrinsics.checkNotNullParameter(iUpdate, "updateListener");
        if (this.updateListenerArray.contains(iUpdate)) {
            this.updateListenerArray.remove(iUpdate);
        }
    }

    public void restartAnim(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        com.oplus.vfxsdk.common.a animator = getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(str, "key");
            animator.b(str, yk.INSTANCE);
        }
    }

    public void seekAnimNext(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        com.oplus.vfxsdk.common.a animator = getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(str, "key");
            animator.b(str, zk.INSTANCE);
        }
    }

    public void seekAnimTo(String str, float f) {
        Intrinsics.checkNotNullParameter(str, "key");
        com.oplus.vfxsdk.common.a animator = getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(str, "key");
            animator.b(str, new al(f));
        }
    }

    public void seekAnimToEnd(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        com.oplus.vfxsdk.common.a animator = getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(str, "key");
            animator.b(str, bl.INSTANCE);
        }
    }

    public void setAnimEndListener(String str, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(function0, "cb");
        com.oplus.vfxsdk.common.a animator = getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(function0, "cb");
            animator.b(str, new cl(function0));
        }
    }

    public void setAnimMode(String str, Animator.AnimMode animMode) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(animMode, RequestParamConstant.RSP_KEY_MODE);
        com.oplus.vfxsdk.common.a animator = getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(animMode, RequestParamConstant.RSP_KEY_MODE);
            animator.b(str, new b(animMode));
        }
    }

    public void setAnimUpdateListener(String str, Function1<? super Float, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(function1, "cb");
        com.oplus.vfxsdk.common.a animator = getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(function1, "cb");
            animator.b(str, new dl(function1));
        }
    }

    public void setAnimator(com.oplus.vfxsdk.common.a aVar) {
        this.animator = aVar;
    }

    public void setAnimatorEndCb(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "cb");
        com.oplus.vfxsdk.common.a animator = getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(function0, "cb");
            animator.i = function0;
        }
    }

    public void setAnimatorStartCb(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "cb");
        com.oplus.vfxsdk.common.a animator = getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(function0, "cb");
            animator.h = function0;
        }
    }

    public final void setBlendDstFactor(int i) {
        this.blendDstFactor = i;
        NativeRenderer nativeRenderer = this.nativeRenderer;
        int size = nativeRenderer.f16226a.f16224a.size() - 1;
        synchronized (nativeRenderer.mLock) {
            Pass d = nativeRenderer.f16226a.d(size);
            if (d != null) {
                d.setBlendDstFactor(i);
            }
        }
    }

    public final void setBlendEnable(boolean z) {
        this.blendEnable = z;
        NativeRenderer nativeRenderer = this.nativeRenderer;
        int size = nativeRenderer.f16226a.f16224a.size() - 1;
        synchronized (nativeRenderer.mLock) {
            Pass d = nativeRenderer.f16226a.d(size);
            if (d != null) {
                d.c(z);
            }
        }
    }

    public final void setBlendSrcFactor(int i) {
        this.blendSrcFactor = i;
        NativeRenderer nativeRenderer = this.nativeRenderer;
        int size = nativeRenderer.f16226a.f16224a.size() - 1;
        synchronized (nativeRenderer.mLock) {
            Pass d = nativeRenderer.f16226a.d(size);
            if (d != null) {
                d.setBlendSrcFactor(i);
            }
        }
    }

    public final void setEnable(boolean z) {
        this.enable = z;
        this.nativeRenderer.d(z);
    }

    public final void setLayer(Layer layer) {
        Intrinsics.checkNotNullParameter(layer, "<set-?>");
        this.layer = layer;
    }

    public final void setLayerOrder(int i) {
        this.layerOrder = i;
        this.nativeRenderer.setSortingOrder(i);
    }

    public final void setMaterial(Material material) {
        Intrinsics.checkNotNullParameter(material, "material");
        this.nativeRenderer.e(material);
    }

    public final void setMesh(Mesh mesh) {
        Intrinsics.checkNotNullParameter(mesh, "mesh");
        this.nativeRenderer.f(mesh);
    }

    public final void setNativeRenderer(NativeRenderer nativeRenderer) {
        Intrinsics.checkNotNullParameter(nativeRenderer, "<set-?>");
        this.nativeRenderer = nativeRenderer;
    }

    public final <T> void setParameter(int i, String str, boolean z, T... tArr) {
        Intrinsics.checkNotNullParameter(str, "paraName");
        Intrinsics.checkNotNullParameter(tArr, "values");
        synchronized (this) {
            Material material = this.nativeRenderer.f16226a;
            if (material != null) {
                material.f(str, Arrays.copyOf(tArr, tArr.length));
                v93 channelData = getChannelData(i, str);
                if (channelData != null) {
                    int i2 = 0;
                    if (tArr.length == 1) {
                        T t = tArr[0];
                        if (t instanceof Number) {
                            Intrinsics.checkNotNull(t, "null cannot be cast to non-null type kotlin.Any");
                            channelData.c(t);
                        }
                    } else {
                        T t2 = tArr[0];
                        if (t2 instanceof Integer) {
                            int[] iArr = new int[tArr.length];
                            int length = tArr.length;
                            while (i2 < length) {
                                T t3 = tArr[i2];
                                Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type kotlin.Int");
                                iArr[i2] = ((Integer) t3).intValue();
                                i2++;
                            }
                            Intrinsics.checkNotNullParameter(iArr, "values");
                            channelData.c = iArr;
                        } else if (t2 instanceof Float) {
                            float[] fArr = new float[tArr.length];
                            int length2 = tArr.length;
                            while (i2 < length2) {
                                T t4 = tArr[i2];
                                Intrinsics.checkNotNull(t4, "null cannot be cast to non-null type kotlin.Float");
                                fArr[i2] = ((Float) t4).floatValue();
                                i2++;
                            }
                            Intrinsics.checkNotNullParameter(fArr, "values");
                            channelData.c = fArr;
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v4, resolved type: com.oplus.vfxsdk.naive.coe.engine.Material */
    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void setParameterCache(int i, String str, boolean z, T... tArr) {
        Intrinsics.checkNotNullParameter(str, "paraName");
        Intrinsics.checkNotNullParameter(tArr, "values");
        synchronized (this) {
            this.nativeRenderer.f16226a.h(i, str, Arrays.copyOf(tArr, tArr.length));
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void setPassList(ArrayList<RenderPass> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.passList = arrayList;
    }

    public final void setPostProcessor(PostProcessor postProcessor) {
        Intrinsics.checkNotNullParameter(postProcessor, "postProcessor");
        this.nativeRenderer.h(postProcessor);
    }

    public final void setSortingOrder(int i) {
        this.sortingOrder = i;
    }

    public final void setTransform(Transform transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        this.nativeRenderer.i(transform);
    }

    public void stopAnim(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        com.oplus.vfxsdk.common.a animator = getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(str, "key");
            animator.b(str, el.INSTANCE);
        }
    }

    public final void updateMesh(ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        synchronized (this) {
            Mesh mesh = this.nativeRenderer.b;
            if (mesh != null) {
                mesh.updateMesh(byteBuffer);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.vfxsdk.naive.coe.engine.Material */
    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void setParameterCache(int i, String str, boolean z, int i2, T... tArr) {
        Intrinsics.checkNotNullParameter(str, "paraName");
        Intrinsics.checkNotNullParameter(tArr, "values");
        synchronized (this) {
            this.nativeRenderer.f16226a.g(i, str, z, i2, Arrays.copyOf(tArr, tArr.length));
            Unit unit = Unit.INSTANCE;
        }
    }

    public final <T> void setParameter(int i, String str, boolean z, int i2, T... tArr) {
        Intrinsics.checkNotNullParameter(str, "paraName");
        Intrinsics.checkNotNullParameter(tArr, "values");
        synchronized (this) {
            Material material = this.nativeRenderer.f16226a;
            if (material != null) {
                material.e(str, z, i2, Arrays.copyOf(tArr, tArr.length));
                v93 channelData = getChannelData(i, str);
                if (channelData != null) {
                    int i3 = 0;
                    if (tArr.length == 1) {
                        T t = tArr[0];
                        if (t instanceof Number) {
                            Intrinsics.checkNotNull(t, "null cannot be cast to non-null type kotlin.Any");
                            channelData.c(t);
                        }
                    } else {
                        T t2 = tArr[0];
                        if (t2 instanceof Integer) {
                            int[] iArr = new int[tArr.length];
                            int length = tArr.length;
                            while (i3 < length) {
                                T t3 = tArr[i3];
                                Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type kotlin.Int");
                                iArr[i3] = ((Integer) t3).intValue();
                                i3++;
                            }
                            Intrinsics.checkNotNullParameter(iArr, "values");
                            channelData.c = iArr;
                        } else if (t2 instanceof Float) {
                            float[] fArr = new float[tArr.length];
                            int length2 = tArr.length;
                            while (i3 < length2) {
                                T t4 = tArr[i3];
                                Intrinsics.checkNotNull(t4, "null cannot be cast to non-null type kotlin.Float");
                                fArr[i3] = ((Float) t4).floatValue();
                                i3++;
                            }
                            Intrinsics.checkNotNullParameter(fArr, "values");
                            channelData.c = fArr;
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Deprecated(message = "RenderPass is deprecated, use Pass instead")
    public static /* synthetic */ void getPassList$annotations() {
    }

    public void onDestroy() {
    }

    public void onLayoutChange() {
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public void onStart() {
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.vfxsdk.naive.coe.engine.BaseRenderer */
    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void setParameter(int i, String str, T... tArr) {
        Intrinsics.checkNotNullParameter(str, "paraName");
        Intrinsics.checkNotNullParameter(tArr, "values");
        synchronized (this) {
            setParameter(i, str, false, Arrays.copyOf(tArr, tArr.length));
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public void onEvent(Event event) {
    }

    public void onSurfaceChange(float f, float f2) {
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
    }
}
