package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pel;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur.CameraRearConfig;
import java.nio.ByteOrder;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: APSSnapFaceKeyPoint.kt */
/* loaded from: classes9.dex */
public final class fj extends pel {

    /* renamed from: a  reason: collision with root package name */
    public final pel.g[] f4159a;
    public final pel.g[] b;
    public final pel.b[] c;

    public fj() {
        pel.e[] array = array(new pel.g[CameraRearConfig.MAX_APS_SNAP_FACE_POINT_NUM]);
        Intrinsics.checkNotNullExpressionValue(array, "array(...)");
        this.f4159a = (pel.g[]) array;
        pel.e[] array2 = array(new pel.g[CameraRearConfig.MAX_APS_SNAP_FACE_POINT_NUM]);
        Intrinsics.checkNotNullExpressionValue(array2, "array(...)");
        this.b = (pel.g[]) array2;
        pel.e[] array3 = array(new pel.b[CameraRearConfig.MAX_APS_SNAP_FACE_POINT_NUM]);
        Intrinsics.checkNotNullExpressionValue(array3, "array(...)");
        this.c = (pel.b[]) array3;
    }

    @Override // com.oplus.aiunit.vision.pel
    public final ByteOrder byteOrder() {
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        Intrinsics.checkNotNullExpressionValue(byteOrder, "LITTLE_ENDIAN");
        return byteOrder;
    }
}
