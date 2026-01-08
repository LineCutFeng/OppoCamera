package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.system.Os;
import android.system.OsConstants;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.oplus.cast.service.sdk.CastModeFlagInfo;
import com.oplus.gallery.foundation.codec.extend.BitmapStruct;
import com.oplus.gallery.foundation.codec.extend.portraitblur.CropRegionStruct;
import com.oplus.gallery.foundation.codec.extend.portraitblur.FaceCoordStruct;
import com.oplus.gallery.foundation.codec.extend.portraitblur.FrontDepthData;
import com.oplus.gallery.foundation.codec.extend.portraitblur.FrontDepthStruct;
import com.oplus.gallery.foundation.codec.extend.portraitblur.RearDepthData;
import com.oplus.gallery.foundation.codec.extend.portraitblur.RearDepthStruct;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.Constant;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SavePortraitBlurInfoTask.kt */
@SourceDebugExtension({"SMAP\nSavePortraitBlurInfoTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavePortraitBlurInfoTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/portraitblur/SavePortraitBlurInfoTask\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,265:1\n215#2:266\n216#2:268\n215#2,2:269\n1#3:267\n11115#4:271\n11450#4,3:272\n*S KotlinDebug\n*F\n+ 1 SavePortraitBlurInfoTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/portraitblur/SavePortraitBlurInfoTask\n*L\n108#1:266\n108#1:268\n153#1:269,2\n203#1:271\n203#1:272,3\n*E\n"})
/* loaded from: classes10.dex */
public final class kcj extends jv1 {
    public final String b = "SavePortraitBlurInfoTask";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kcj(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    public static void c(boolean z, float f, float f2, rjh rjh, up9 up9, FileExtendedContainer.Editor editor) {
        boolean z2;
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArr4;
        byte[] bArr5;
        byte[] bArr6;
        byte[] bArr7;
        byte[] bArr8;
        byte[] bArr9;
        byte[] bArr10;
        byte[] bArr11;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        ByteBuffer byteBuffer5;
        ByteBuffer byteBuffer6;
        ByteBuffer byteBuffer7;
        ByteBuffer byteBuffer8;
        ByteBuffer byteBuffer9;
        ByteBuffer byteBuffer10;
        Bitmap bitmap;
        RearDepthData rearDepthData;
        byte[] bytes;
        FrontDepthData frontDepthData;
        byte[] bytes2;
        float[] fArr;
        if (((double) f) >= 0.0d) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            kg8.s("SavePortraitBlurInfoTask", 3, null, new gcj(f), 4);
        }
        if (!z2) {
            kg8.P("SavePortraitBlurInfoTask", null, new hcj(f), 2);
        } else if (z) {
            FrontDepthStruct frontDepthStruct = rjh.r;
            if (frontDepthStruct != null) {
                FrontDepthData e = frontDepthStruct.a();
                if (e != null) {
                    float f3 = f / ((float) 100);
                    float[] blurValue = e.getBlurValue();
                    if (blurValue != null) {
                        ArrayList arrayList = new ArrayList(blurValue.length);
                        for (float f4 : blurValue) {
                            arrayList.add(Float.valueOf(f4 / ((float) 10000)));
                        }
                        fArr = CollectionsKt.toFloatArray(arrayList);
                    } else {
                        fArr = null;
                    }
                    frontDepthData = e.copy((r58 & 1) != 0 ? e.version : null, (r58 & 2) != 0 ? e.depthWidth : null, (r58 & 4) != 0 ? e.depthHeight : null, (r58 & 8) != 0 ? e.segmentWidth : null, (r58 & 16) != 0 ? e.segmentHeight : null, (r58 & 32) != 0 ? e.hairmaskWidth : null, (r58 & 64) != 0 ? e.hairmaskHeight : null, (r58 & 128) != 0 ? e.matteinfoWidth : null, (r58 & 256) != 0 ? e.matteinfoHeight : null, (r58 & 512) != 0 ? e.startXSrc : null, (r58 & 1024) != 0 ? e.startYSrc : null, (r58 & 2048) != 0 ? e.widthSrc : null, (r58 & 4096) != 0 ? e.heightSrc : null, (r58 & 8192) != 0 ? e.negevimgWidth : null, (r58 & 16384) != 0 ? e.negevimgHeight : null, (r58 & 32768) != 0 ? e.format : null, (r58 & 65536) != 0 ? e.width : null, (r58 & 131072) != 0 ? e.height : null, (r58 & 262144) != 0 ? e.widthPadding : null, (r58 & 524288) != 0 ? e.heightPadding : null, (r58 & 1048576) != 0 ? e.rotation : null, (r58 & 2097152) != 0 ? e.faceCount : null, (r58 & 4194304) != 0 ? e.faceLeft : null, (r58 & 8388608) != 0 ? e.faceTop : null, (r58 & 16777216) != 0 ? e.faceWidth : null, (r58 & CastModeFlagInfo.MODE_SINGLE_APP_CAST) != 0 ? e.faceHeight : null, (r58 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? e.blurStrength : Float.valueOf(f3), (r58 & 134217728) != 0 ? e.lightStrength : null, (r58 & 268435456) != 0 ? e.iso : null, (r58 & 536870912) != 0 ? e.lux : null, (r58 & 1073741824) != 0 ? e.refocusModeAps : null, (r58 & Integer.MIN_VALUE) != 0 ? e.isNegEVImgEnable : null, (r59 & 1) != 0 ? e.mRenderMode : null, (r59 & 2) != 0 ? e.getBlurApertures() : null, (r59 & 4) != 0 ? e.getBlurValue() : fArr, (r59 & 8) != 0 ? e.mirrorEnable : null, (r59 & 16) != 0 ? e.cameraRoll : null, (r59 & 32) != 0 ? e.getFNumber() : Float.valueOf(f2));
                } else {
                    frontDepthData = null;
                }
                if (!(frontDepthData == null || (bytes2 = frontDepthData.toBytes()) == null)) {
                    FileExtendedContainer.Editor.addExtensionData$default(editor, Constant.KEY_PORTRAIT_BLUR_CAMERA_FRONT_CONFIG, bytes2, 0, 4, null);
                }
            }
        } else {
            RearDepthStruct rearDepthStruct = rjh.s;
            if (rearDepthStruct != null) {
                RearDepthData e2 = rearDepthStruct.a();
                if (e2 != null) {
                    rearDepthData = RearDepthData.copy$default(e2, null, null, null, null, null, null, null, Integer.valueOf((int) f), null, null, null, Float.valueOf(f2), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -2177, 8191, null);
                } else {
                    rearDepthData = null;
                }
                if (!(rearDepthData == null || (bytes = rearDepthData.toBytes()) == null)) {
                    FileExtendedContainer.Editor.addExtensionData$default(editor, Constant.KEY_PORTRAIT_BLUR_CAMERA_REAR_CONFIG, bytes, 0, 4, null);
                }
            }
        }
        if (up9 == null || (bitmap = up9.f10921a) == null) {
            bArr = null;
        } else {
            ihe.f5501a.getClass();
            bArr = ihe.a(bitmap);
        }
        if (bArr != null) {
            kg8.i("SavePortraitBlurInfoTask", icj.INSTANCE, 2);
            FileExtendedContainer.Editor.addExtensionData$default(editor, "local.hdr.linear.mask", bArr, 0, 4, null);
        }
        Pair[] pairArr = new Pair[10];
        CropRegionStruct cropRegionStruct = rjh.h;
        if (cropRegionStruct == null || (byteBuffer10 = cropRegionStruct.getByteBuffer()) == null) {
            bArr2 = null;
        } else {
            bArr2 = byteBuffer10.array();
        }
        pairArr[0] = TuplesKt.to(Constant.KEY_PORTRAIT_BLUR_CAMERA_CROP_REGION, bArr2);
        FaceCoordStruct faceCoordStruct = rjh.j;
        if (faceCoordStruct == null || (byteBuffer9 = faceCoordStruct.getByteBuffer()) == null) {
            bArr3 = null;
        } else {
            bArr3 = byteBuffer9.array();
        }
        pairArr[1] = TuplesKt.to(Constant.KEY_PORTRAIT_BLUR_CAMERA_MESH_COORD_CONFIG, bArr3);
        BitmapStruct bitmapStruct = rjh.i;
        if (bitmapStruct == null || (byteBuffer8 = bitmapStruct.getByteBuffer()) == null) {
            bArr4 = null;
        } else {
            bArr4 = byteBuffer8.array();
        }
        pairArr[2] = TuplesKt.to(Constant.KEY_PORTRAIT_BLUR_CAMERA_SRC_IMAGE, bArr4);
        BitmapStruct bitmapStruct2 = rjh.k;
        if (bitmapStruct2 == null || (byteBuffer7 = bitmapStruct2.getByteBuffer()) == null) {
            bArr5 = null;
        } else {
            bArr5 = byteBuffer7.array();
        }
        pairArr[3] = TuplesKt.to(Constant.KEY_PORTRAIT_BLUR_CAMERA_FRONT_DEPTH, bArr5);
        BitmapStruct bitmapStruct3 = rjh.l;
        if (bitmapStruct3 == null || (byteBuffer6 = bitmapStruct3.getByteBuffer()) == null) {
            bArr6 = null;
        } else {
            bArr6 = byteBuffer6.array();
        }
        pairArr[4] = TuplesKt.to(Constant.KEY_PORTRAIT_BLUR_CAMERA_REAR_DEPTH, bArr6);
        BitmapStruct bitmapStruct4 = rjh.m;
        if (bitmapStruct4 == null || (byteBuffer5 = bitmapStruct4.getByteBuffer()) == null) {
            bArr7 = null;
        } else {
            bArr7 = byteBuffer5.array();
        }
        pairArr[5] = TuplesKt.to(Constant.KEY_PORTRAIT_BLUR_CAMERA_REAR_SPOTLIGHT, bArr7);
        BitmapStruct bitmapStruct5 = rjh.n;
        if (bitmapStruct5 == null || (byteBuffer4 = bitmapStruct5.getByteBuffer()) == null) {
            bArr8 = null;
        } else {
            bArr8 = byteBuffer4.array();
        }
        pairArr[6] = TuplesKt.to(Constant.KEY_PORTRAIT_BLUR_CAMERA_FRONT_SEGMENT, bArr8);
        BitmapStruct bitmapStruct6 = rjh.o;
        if (bitmapStruct6 == null || (byteBuffer3 = bitmapStruct6.getByteBuffer()) == null) {
            bArr9 = null;
        } else {
            bArr9 = byteBuffer3.array();
        }
        pairArr[7] = TuplesKt.to(Constant.KEY_PORTRAIT_BLUR_CAMERA_FRONT_HAIR_MASK, bArr9);
        BitmapStruct bitmapStruct7 = rjh.p;
        if (bitmapStruct7 == null || (byteBuffer2 = bitmapStruct7.getByteBuffer()) == null) {
            bArr10 = null;
        } else {
            bArr10 = byteBuffer2.array();
        }
        pairArr[8] = TuplesKt.to(Constant.KEY_PORTRAIT_BLUR_CAMERA_FRONT_MATTER_INFO, bArr10);
        BitmapStruct bitmapStruct8 = rjh.q;
        if (bitmapStruct8 == null || (byteBuffer = bitmapStruct8.getByteBuffer()) == null) {
            bArr11 = null;
        } else {
            bArr11 = byteBuffer.array();
        }
        pairArr[9] = TuplesKt.to("front.negevimg", bArr11);
        for (Map.Entry entry : MapsKt.mapOf(pairArr).entrySet()) {
            String str = (String) entry.getKey();
            byte[] bArr12 = (byte[]) entry.getValue();
            if (bArr12 != null) {
                FileExtendedContainer.Editor.addExtensionData$default(editor, str, bArr12, 0, 4, null);
            }
        }
        for (Map.Entry entry2 : MapsKt.mapOf(TuplesKt.to("filter", rjh.t), TuplesKt.to("filter.info", rjh.u)).entrySet()) {
            String str2 = (String) entry2.getKey();
            byte[] bArr13 = (byte[]) entry2.getValue();
            if (bArr13 != null) {
                FileExtendedContainer.Editor.addExtensionData$default(editor, str2, bArr13, 0, 4, null);
            }
        }
        editor.commit();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v1, resolved type: com.oplus.aiunit.vision.up9 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v2, resolved type: com.oplus.aiunit.vision.up9 */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        boolean z;
        Uri uri;
        Context context;
        rjh rjh;
        FileExtendedContainer fileExtendedContainer;
        up9 up9;
        Bitmap f;
        laj laj = this.f6060a;
        rjh rjh2 = (rjh) laj.a("key_portrait_blur_data", "SavePortraitBlurInfoTask");
        if (rjh2 == null || rjh2.c) {
            z = false;
        } else {
            z = true;
        }
        if (!z && (uri = (Uri) laj.a("KEY_TEMP_FILE_URI", "SavePortraitBlurInfoTask")) != null && (context = (Context) laj.a("KEY_CONTEXT", "SavePortraitBlurInfoTask")) != null && (rjh = (rjh) laj.a("key_portrait_blur_data", "SavePortraitBlurInfoTask")) != null) {
            ContentResolver contentResolver = context.getContentResolver();
            th = null;
            if (!(contentResolver == null || (fileExtendedContainer = contentResolver.openFileDescriptor(uri, "r")) == null)) {
                try {
                    Os.lseek(fileExtendedContainer.getFileDescriptor(), 0, OsConstants.SEEK_SET);
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            boolean z2 = rjh.d;
            Float f2 = rjh.f;
            if (f2 != null) {
                float floatValue = f2.floatValue();
                Float f3 = rjh.e;
                if (f3 != null) {
                    float floatValue2 = f3.floatValue();
                    rba rba = (rba) laj.a("KEY_HDR_IMAGE_CONTENT", "SavePortraitBlurInfoTask");
                    fileExtendedContainer = new FileExtendedContainer();
                    try {
                        fileExtendedContainer.setDataSource(context, uri, OpenFileMode.MODE_READ_AND_WRITE);
                        FileExtendedContainer.Editor editor = fileExtendedContainer.editor();
                        if (editor == null) {
                            kg8.P("SavePortraitBlurInfoTask", th, jcj.INSTANCE, 2);
                        } else {
                            if (rba == null || (f = rba.f()) == null) {
                                up9 = th;
                            } else {
                                up9 = new up9(f, rba.getMetadata());
                            }
                            c(z2, floatValue, floatValue2, rjh, up9, editor);
                        }
                        Unit unit = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
