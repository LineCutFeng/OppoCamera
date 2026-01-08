package com.oplus.vfxsdk.naive.parse;

import android.content.Context;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.Keep;
import com.oplus.aiunit.vision.b5a;
import com.oplus.aiunit.vision.i7l;
import com.oplus.aiunit.vision.rnb;
import com.oplus.vfxsdk.common.COEData;
import com.oplus.vfxsdk.common.COEParse;
import com.oplus.vfxsdk.common.perf.Stat;
import com.oplus.vfxsdk.naive.coe.BaseTextureView;
import com.oplus.vfxsdk.naive.coe.engine.BaseRenderer;
import com.oplus.vfxsdk.naive.coe.engine.NativeEngine;
import com.oplus.vfxsdk.naive.parse.COEView;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: COEView.kt */
@Keep
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 22\u00020\u00012\u00020\u0002:\u00013B\u0011\b\u0016\u0012\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*B\u001b\b\u0016\u0012\u0006\u0010(\u001a\u00020'\u0012\b\b\u0002\u0010+\u001a\u00020\u0010¢\u0006\u0004\b)\u0010,B\u001b\b\u0016\u0012\u0006\u0010(\u001a\u00020'\u0012\b\u0010.\u001a\u0004\u0018\u00010-¢\u0006\u0004\b)\u0010/B#\b\u0016\u0012\u0006\u0010(\u001a\u00020'\u0012\b\u0010.\u001a\u0004\u0018\u00010-\u0012\u0006\u00100\u001a\u00020\u0010¢\u0006\u0004\b)\u00101J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0018\u0010\t\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007J \u0010\t\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007J\u0018\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007J\u0018\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007J(\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010H\u0014J\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u0010R$\u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eRA\u0010%\u001a/\u0012\u0004\u0012\u00020\u0005\u0012%\u0012#\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00030!0 0\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u00064"}, d2 = {"Lcom/oplus/vfxsdk/naive/parse/COEView;", "Lcom/oplus/vfxsdk/naive/coe/BaseTextureView;", "Landroid/view/TextureView$SurfaceTextureListener;", "", "initRenderer", "", "assetsFile", "", "isStart", "load", "Ljava/io/InputStream;", "ins", "isZip", "filePath", "loadFromStorageAsync", "loadAsync", "", "w", "h", "oldw", "oldh", "onSizeChanged", "Lcom/oplus/vfxsdk/naive/parse/COERenderer;", "getRenderer", "index", "fileName", "Ljava/lang/String;", "getFileName", "()Ljava/lang/String;", "setFileName", "(Ljava/lang/String;)V", "", "", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "custom", "notifiers", "Ljava/util/Map;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "caps", "(Landroid/content/Context;I)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Companion", com.baidu.mapauto.auth.net.a.b, "naiveEngine.1.2.2_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCOEView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COEView.kt\ncom/oplus/vfxsdk/naive/parse/COEView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,137:1\n1855#2,2:138\n1855#2,2:140\n*S KotlinDebug\n*F\n+ 1 COEView.kt\ncom/oplus/vfxsdk/naive/parse/COEView\n*L\n71#1:138,2\n121#1:140,2\n*E\n"})
/* loaded from: classes4.dex */
public class COEView extends BaseTextureView {
    public static final a Companion = new a();
    public static final String TAG = "COEView";
    private String fileName;
    private final Map<String, List<Function1<String, Unit>>> notifiers;

    /* compiled from: COEView.kt */
    /* loaded from: classes4.dex */
    public static final class a {
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public COEView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.notifiers = new LinkedHashMap();
    }

    public static /* synthetic */ COEView load$default(COEView cOEView, String str, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = true;
            }
            return cOEView.load(str, z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
    }

    public static /* synthetic */ COEView loadAsync$default(COEView cOEView, String str, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = true;
            }
            return cOEView.loadAsync(str, z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadAsync");
    }

    /* access modifiers changed from: private */
    public static final void loadAsync$lambda$13$lambda$12(COEView cOEView, String str, boolean z) {
        Intrinsics.checkNotNullParameter(cOEView, "this$0");
        Intrinsics.checkNotNullParameter(str, "$assetsFile");
        cOEView.load(str, z);
    }

    public static /* synthetic */ COEView loadFromStorageAsync$default(COEView cOEView, String str, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = true;
            }
            return cOEView.loadFromStorageAsync(str, z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadFromStorageAsync");
    }

    /* access modifiers changed from: private */
    public static final void loadFromStorageAsync$lambda$11$lambda$10(String str, COEView cOEView, boolean z) {
        Intrinsics.checkNotNullParameter(str, "$filePath");
        Intrinsics.checkNotNullParameter(cOEView, "this$0");
        System.currentTimeMillis();
        File file = new File(str);
        System.currentTimeMillis();
        cOEView.load(new FileInputStream(file), StringsKt__StringsJVMKt.endsWith$default(str, ".coz", false, 2, null), z);
        String str2 = cOEView.fileName;
        if (str2 != null) {
            Stat stat = i7l.f5379a;
            if (i7l.a.a(str2) != null) {
                System.currentTimeMillis();
            }
        }
    }

    public final String getFileName() {
        return this.fileName;
    }

    @Override // com.oplus.vfxsdk.naive.coe.BaseTextureView
    public final COERenderer getRenderer() {
        CopyOnWriteArrayList<BaseRenderer> layers = getLayers();
        return (COERenderer) (layers != null ? (BaseRenderer) CollectionsKt.getOrNull(layers, 0) : null);
    }

    public final COEView load(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "assetsFile");
        synchronized (this) {
            System.currentTimeMillis();
            InputStream open = getContext().getAssets().open(str);
            System.currentTimeMillis();
            Log.i("VFX:COE_LOGGER", "COEView=>load assetFile:" + str);
            Intrinsics.checkNotNull(open);
            load(open, StringsKt__StringsJVMKt.endsWith$default(str, ".coz", false, 2, null), z);
            String str2 = this.fileName;
            if (str2 != null) {
                Stat stat = i7l.f5379a;
                if (i7l.a.a(str2) != null) {
                    System.currentTimeMillis();
                }
            }
            CloseableKt.closeFinally(open, null);
        }
        return this;
    }

    public final COEView loadAsync(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "assetsFile");
        synchronized (this) {
            new Thread(new Runnable(str, z) { // from class: com.oplus.aiunit.vision.dj2
                public final /* synthetic */ String b;
                public final /* synthetic */ boolean c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    COEView.loadAsync$lambda$13$lambda$12(COEView.this, this.b, this.c);
                }
            }).start();
        }
        return this;
    }

    public final COEView loadFromStorageAsync(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        synchronized (this) {
            new Thread(new Runnable(this, str, z) { // from class: com.oplus.aiunit.vision.ej2

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ String f3707a;
                public final /* synthetic */ COEView b;
                public final /* synthetic */ boolean c;

                {
                    this.f3707a = r2;
                    this.b = r1;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    COEView.loadFromStorageAsync$lambda$11$lambda$10(this.f3707a, this.b, this.c);
                }
            }).start();
        }
        return this;
    }

    @Override // android.view.TextureView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        CopyOnWriteArrayList<BaseRenderer> layers = getLayers();
        if (layers != null) {
            for (BaseRenderer baseRenderer : layers) {
                baseRenderer.onSizeChanged(i, i2, i3, i4);
            }
        }
    }

    public final void setFileName(String str) {
        this.fileName = str;
    }

    public static /* synthetic */ void load$default(COEView cOEView, InputStream inputStream, boolean z, boolean z2, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                z2 = true;
            }
            cOEView.load(inputStream, z, z2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
    }

    public final COERenderer getRenderer(int i) {
        CopyOnWriteArrayList<BaseRenderer> layers = getLayers();
        return (COERenderer) (layers != null ? (BaseRenderer) CollectionsKt.getOrNull(layers, i) : null);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public COEView(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.notifiers = new LinkedHashMap();
    }

    public /* synthetic */ COEView(Context context, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? 0 : i);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public COEView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.notifiers = new LinkedHashMap();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public COEView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.notifiers = new LinkedHashMap();
    }

    public final void load(InputStream inputStream, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(inputStream, "ins");
        if (getEngine() != null) {
            Trace.beginSection("COERenderer");
            System.currentTimeMillis();
            NativeEngine engine = getEngine();
            if (engine != null) {
                engine.resetScene();
            }
            for (BaseRenderer baseRenderer : getLayers()) {
                baseRenderer.onDestroy();
            }
            getLayers().clear();
            System.currentTimeMillis();
            COEData parse = new COEParse().parse(ByteStreamsKt.readBytes(inputStream), z);
            this.fileName = parse.getName();
            setLayers(new CopyOnWriteArrayList<>());
            int length = parse.getLayers().length;
            for (int i = 0; i < length; i++) {
                NativeEngine engine2 = getEngine();
                Intrinsics.checkNotNull(engine2);
                COERenderer cOERenderer = new COERenderer(engine2, (float) getWidth(), (float) getHeight(), getCoeEngineListener(), parse, i, true, new rnb(getLayers(), new HashMap(), this.notifiers));
                getLayers().add(cOERenderer);
                NativeEngine engine3 = getEngine();
                if (engine3 != null) {
                    engine3.addCallback(cOERenderer);
                }
            }
            if (z2) {
                start();
            }
            b5a coeEngineListener = getCoeEngineListener();
            if (coeEngineListener != null) {
                coeEngineListener.a();
            }
            Stat stat = i7l.f5379a;
            String str = this.fileName;
            Intrinsics.checkNotNull(str);
            i7l.a.a(str);
            Trace.endSection();
        }
    }

    @Override // com.oplus.vfxsdk.naive.coe.BaseTextureView
    public void initRenderer() {
    }
}
