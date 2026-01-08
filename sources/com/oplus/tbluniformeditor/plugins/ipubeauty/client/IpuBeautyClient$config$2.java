package com.oplus.tbluniformeditor.plugins.ipubeauty.client;

import com.oplus.ocs.camera.ipuapi.process.ProcessConfig;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: IpuBeautyClient.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/oplus/ocs/camera/ipuapi/process/ProcessConfig;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class IpuBeautyClient$config$2 extends Lambda implements Function0<ProcessConfig> {
    public static final IpuBeautyClient$config$2 INSTANCE = new IpuBeautyClient$config$2();

    public IpuBeautyClient$config$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final ProcessConfig invoke() {
        ProcessConfig processConfig = new ProcessConfig();
        processConfig.b = ProcessConfig.Format.BITMAP;
        processConfig.c = ProcessConfig.RenderMode.PREVIEW;
        processConfig.f15984a = 1.0f;
        return processConfig;
    }
}
