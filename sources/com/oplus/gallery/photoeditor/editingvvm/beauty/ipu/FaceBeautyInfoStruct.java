package com.oplus.gallery.photoeditor.editingvvm.beauty.ipu;

import com.oplus.aiunit.vision.m9b;
import com.oplus.aiunit.vision.pel;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BeautyExtendDataFinder.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0006\u0010\u0005\u001a\u00020\u0004R\u001a\u0010\u0007\u001a\u00060\u0006R\u00020\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00060\tR\u00020\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00060\tR\u00020\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u001a\u0010\r\u001a\u00060\tR\u00020\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u001a\u0010\u000e\u001a\u00060\tR\u00020\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000f\u001a\u00060\tR\u00020\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0010\u001a\u00060\tR\u00020\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\u001a\u0010\u0011\u001a\u00060\tR\u00020\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0012\u001a\u00060\tR\u00020\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u000bR\u001a\u0010\u0013\u001a\u00060\tR\u00020\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u000bR\u001a\u0010\u0014\u001a\u00060\u0006R\u00020\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00060\u0006R\u00020\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\bR\u001a\u0010\u0016\u001a\u00060\tR\u00020\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u000bR\u001a\u0010\u0017\u001a\u00060\tR\u00020\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u000bR\u001a\u0010\u0019\u001a\u00060\u0018R\u00020\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/beauty/ipu/FaceBeautyInfoStruct;", "Lcom/oplus/aiunit/vision/pel;", "Ljava/nio/ByteOrder;", "byteOrder", "Lcom/oplus/aiunit/vision/m9b;", "asBeautyExtendData", "Lcom/oplus/aiunit/vision/pel$c;", "version", "Lcom/oplus/aiunit/vision/pel$c;", "Lcom/oplus/aiunit/vision/pel$g;", "fiLibVersion", "Lcom/oplus/aiunit/vision/pel$g;", "fbLibVersion", "capMode", "cameraId", "logicCameraId", "iso", "colorTemperature", "beautyType", "faceLuma", "zoomRatio", "faceLumaRatio", "orientation", "faceBeautyStrategy", "Lcom/oplus/aiunit/vision/pel$j;", "sensorName", "Lcom/oplus/aiunit/vision/pel$j;", "<init>", "()V", "Companion", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class FaceBeautyInfoStruct extends pel {
    public static final Companion Companion = new Companion(null);
    private static final int SENSOR_NAME_SIZE = 100;
    private pel.c version = new pel.c();
    private pel.g fiLibVersion = new pel.g();
    private pel.g fbLibVersion = new pel.g();
    private pel.g capMode = new pel.g();
    private pel.g cameraId = new pel.g();
    private pel.g logicCameraId = new pel.g();
    private pel.g iso = new pel.g();
    private pel.g colorTemperature = new pel.g();
    private pel.g beautyType = new pel.g();
    private pel.g faceLuma = new pel.g();
    private pel.c zoomRatio = new pel.c();
    private pel.c faceLumaRatio = new pel.c();
    private pel.g orientation = new pel.g();
    private pel.g faceBeautyStrategy = new pel.g();
    private pel.j sensorName = new pel.j(100);

    /* compiled from: BeautyExtendDataFinder.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/beauty/ipu/FaceBeautyInfoStruct$Companion;", "", "()V", "SENSOR_NAME_SIZE", "", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final m9b asBeautyExtendData() {
        m9b m9b = new m9b(0);
        m9b.c = this.version.c();
        m9b.d = this.fiLibVersion.c();
        m9b.e = this.fbLibVersion.c();
        m9b.f = this.capMode.c();
        m9b.g = this.cameraId.c();
        m9b.h = this.logicCameraId.c();
        m9b.i = this.iso.c();
        m9b.j = this.colorTemperature.c();
        m9b.k = this.beautyType.c();
        m9b.l = this.faceLuma.c();
        m9b.m = this.zoomRatio.c();
        m9b.n = this.faceLumaRatio.c();
        m9b.o = this.orientation.c();
        m9b.p = this.faceBeautyStrategy.c();
        String c = this.sensorName.c();
        Intrinsics.checkNotNullExpressionValue(c, "get(...)");
        Intrinsics.checkNotNullParameter(c, "<set-?>");
        m9b.q = c;
        return m9b;
    }

    @Override // com.oplus.aiunit.vision.pel
    public ByteOrder byteOrder() {
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        Intrinsics.checkNotNullExpressionValue(byteOrder, "LITTLE_ENDIAN");
        return byteOrder;
    }
}
