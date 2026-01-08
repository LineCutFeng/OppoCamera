package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.watermarkCamera.WatermarkCameraSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkCameraSection.kt */
/* loaded from: classes10.dex */
public final class von extends Lambda implements Function0<String> {
    final /* synthetic */ Object $cameraAutoTestPath;
    final /* synthetic */ String $cameraPhotoStyleId;
    final /* synthetic */ String $cameraVideoStyleId;
    final /* synthetic */ Object $commonWatermarkOpen;
    final /* synthetic */ Object $frameWatermarkOpen;
    final /* synthetic */ Object $isCapturePhoto;
    final /* synthetic */ String $textScope;
    final /* synthetic */ WatermarkCameraSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public von(Object obj, Object obj2, Object obj3, WatermarkCameraSection watermarkCameraSection, String str, String str2, String str3, Object obj4) {
        super(0);
        this.$commonWatermarkOpen = obj;
        this.$frameWatermarkOpen = obj2;
        this.$isCapturePhoto = obj3;
        this.this$0 = watermarkCameraSection;
        this.$textScope = str;
        this.$cameraPhotoStyleId = str2;
        this.$cameraVideoStyleId = str3;
        this.$cameraAutoTestPath = obj4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[initCameraWatermarkSetting] cameraSetting: (");
        sb.append(this.$commonWatermarkOpen);
        sb.append(", ");
        sb.append(this.$frameWatermarkOpen);
        sb.append(",isCapturePhoto:");
        sb.append(this.$isCapturePhoto);
        sb.append(", cameraIpuWatermarkMasterVersion:");
        WatermarkCameraSection watermarkCameraSection = this.this$0;
        int i = WatermarkCameraSection.a1;
        x63.a((Number) watermarkCameraSection.V0.getValue(), sb, ", isSupportRestrict:");
        sb.append(this.this$0.q0);
        sb.append(", textScope:");
        sb.append(this.$textScope);
        sb.append(", cameraPhotoStyleId:");
        sb.append(this.$cameraPhotoStyleId);
        sb.append(", cameraVideoStyleId:");
        sb.append(this.$cameraVideoStyleId);
        sb.append(", cameraAutoTestPath:");
        return hsd.a(sb, this.$cameraAutoTestPath, ')');
    }
}
