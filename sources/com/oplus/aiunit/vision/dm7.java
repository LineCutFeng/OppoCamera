package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.codec.extend.BitmapStruct;
import com.oplus.gallery.foundation.codec.extend.ExtendStruct;
import com.oplus.gallery.foundation.codec.extend.LocalHdrInfoStruct;
import com.oplus.gallery.foundation.codec.extend.portraitblur.CropRegionStruct;
import com.oplus.gallery.foundation.codec.extend.portraitblur.FaceCoordStruct;
import com.oplus.gallery.foundation.codec.extend.portraitblur.FrontDepthStruct;
import com.oplus.gallery.foundation.codec.extend.portraitblur.RearDepthStruct;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.Constant;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;

/* compiled from: ExtendKey.kt */
/* loaded from: classes9.dex */
public final class dm7 {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<String, Class<? extends ExtendStruct<? extends Object>>> f3331a = MapsKt.mapOf(TuplesKt.to(Constant.KEY_PORTRAIT_BLUR_CAMERA_FRONT_CONFIG, FrontDepthStruct.class), TuplesKt.to(Constant.KEY_PORTRAIT_BLUR_CAMERA_REAR_CONFIG, RearDepthStruct.class), TuplesKt.to(Constant.KEY_PORTRAIT_BLUR_CAMERA_CROP_REGION, CropRegionStruct.class), TuplesKt.to(Constant.KEY_PORTRAIT_BLUR_CAMERA_MESH_COORD_CONFIG, FaceCoordStruct.class), TuplesKt.to(Constant.KEY_PORTRAIT_BLUR_CAMERA_SRC_IMAGE, BitmapStruct.class), TuplesKt.to(Constant.KEY_PORTRAIT_BLUR_CAMERA_REAR_DEPTH, BitmapStruct.class), TuplesKt.to(Constant.KEY_PORTRAIT_BLUR_CAMERA_REAR_SPOTLIGHT, BitmapStruct.class), TuplesKt.to(Constant.KEY_PORTRAIT_BLUR_CAMERA_FRONT_DEPTH, BitmapStruct.class), TuplesKt.to(Constant.KEY_PORTRAIT_BLUR_CAMERA_FRONT_SEGMENT, BitmapStruct.class), TuplesKt.to(Constant.KEY_PORTRAIT_BLUR_CAMERA_FRONT_HAIR_MASK, BitmapStruct.class), TuplesKt.to(Constant.KEY_PORTRAIT_BLUR_CAMERA_FRONT_MATTER_INFO, BitmapStruct.class), TuplesKt.to("front.negevimg", BitmapStruct.class), TuplesKt.to("src.local.hdr.linear.mask", BitmapStruct.class), TuplesKt.to("local.hdr.meta.data", LocalHdrInfoStruct.class));
}
