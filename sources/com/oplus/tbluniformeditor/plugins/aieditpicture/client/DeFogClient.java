package com.oplus.tbluniformeditor.plugins.aieditpicture.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.a10;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.w00;
import com.oplus.aiunit.vision.x00;
import com.oplus.ocs.camera.ipuapi.IPUClient;
import com.oplus.ocs.camera.ipuapi.process.ProcessConfig;
import com.oplus.ocs.camera.ipuapi.process.a;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeFogClient.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aieditpicture/client/DeFogClient;", "", "Landroid/graphics/Bitmap;", "bitmap", "onRenderEffects", "Lcom/oplus/aiunit/vision/a10;", "createDehazeProcessUnit", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "accessor", "image", "Lcom/oplus/tbluniformeditor/plugins/aieditpicture/client/DeFogResult;", "deFogImage", "Landroid/content/Context;", "mContext", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Companion", "libaieditpictureplugin_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes12.dex */
public final class DeFogClient {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DeFogClient";
    private final Context mContext;

    /* compiled from: DeFogClient.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aieditpicture/client/DeFogClient$Companion;", "", "()V", "TAG", "", "libaieditpictureplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes12.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public DeFogClient(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mContext = context;
    }

    private final a10 createDehazeProcessUnit() {
        a a2 = IPUClient.a(this.mContext, a10.class);
        Intrinsics.checkNotNullExpressionValue(a2, "createFeature(\n         …nit::class.java\n        )");
        return (a10) a2;
    }

    private final Bitmap onRenderEffects(Bitmap bitmap) {
        ProcessConfig processConfig = new ProcessConfig();
        processConfig.c = ProcessConfig.RenderMode.SAVE;
        processConfig.b = ProcessConfig.Format.BITMAP;
        processConfig.f15984a = 1.0f;
        a10 createDehazeProcessUnit = createDehazeProcessUnit();
        if (createDehazeProcessUnit != null) {
            createDehazeProcessUnit.b(new w00(), bitmap);
        }
        if (createDehazeProcessUnit != null) {
            return createDehazeProcessUnit.a(new x00(), processConfig).f12338a;
        }
        return null;
    }

    public final DeFogResult deFogImage(IPluginArgumentsAccessor iPluginArgumentsAccessor, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        if (iyl.a((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null)) || bitmap == null) {
            return new DeFogResult();
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, "blackandwhite.cube.rgb.bin");
        Bitmap onRenderEffects = onRenderEffects(bitmap);
        DeFogResult deFogResult = new DeFogResult();
        deFogResult.setImg(onRenderEffects);
        return deFogResult;
    }
}
