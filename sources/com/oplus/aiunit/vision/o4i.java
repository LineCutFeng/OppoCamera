package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.oplus.aiunit.vision.p4i;
import com.oplus.aiunit.vision.tui;
import com.oplus.camera.livephoto.inversetmc.GainmapInfo;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ProXDRInputParamsConverter.kt */
@SourceDebugExtension({"SMAP\nProXDRInputParamsConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProXDRInputParamsConverter.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/request/input/converters/ProXDRInputParamsConverter\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,110:1\n76#2,2:111\n*S KotlinDebug\n*F\n+ 1 ProXDRInputParamsConverter.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/request/input/converters/ProXDRInputParamsConverter\n*L\n76#1:111,2\n*E\n"})
/* loaded from: classes10.dex */
public final class o4i implements gca {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f7887a;

    /* compiled from: ProXDRInputParamsConverter.kt */
    /* loaded from: classes10.dex */
    public static final class a {
        public static GainmapInfo a(UHdrMetadataPack uHdrMetadataPack) {
            Intrinsics.checkNotNullParameter(uHdrMetadataPack, "dataPack");
            GainmapInfo gainmapInfo = new GainmapInfo();
            gainmapInfo.mBaseImageType = uHdrMetadataPack.getMetadata().getBaseImageType();
            gainmapInfo.mDisplayRatioHdr = uHdrMetadataPack.getMetadata().getDisplayRatioHdr();
            gainmapInfo.mDisplayRatioSdr = uHdrMetadataPack.getMetadata().getDisplayRatioSdr();
            gainmapInfo.mEpsilonHdr = uHdrMetadataPack.getMetadata().getEpsilonHdr();
            gainmapInfo.mEpsilonSdr = uHdrMetadataPack.getMetadata().getEpsilonSdr();
            gainmapInfo.mGainmapGamma = uHdrMetadataPack.getMetadata().getGamma();
            gainmapInfo.mGainmapRatioMax = uHdrMetadataPack.getMetadata().getRatioMax();
            gainmapInfo.mGainmapRatioMin = uHdrMetadataPack.getMetadata().getRatioMin();
            gainmapInfo.mHdrScale = uHdrMetadataPack.getMetadata().getScale();
            gainmapInfo.mType = uHdrMetadataPack.getMetadata().getType();
            gainmapInfo.mIsJpegR = true;
            gainmapInfo.mGainmap = null;
            return gainmapInfo;
        }
    }

    /* compiled from: ProXDRInputParamsConverter.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[convert] check your code, srcData convert fail. return null";
        }
    }

    /* compiled from: ProXDRInputParamsConverter.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[convert] gainMap is null, unsupported. return null";
        }
    }

    /* compiled from: ProXDRInputParamsConverter.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[convert] metadataPack is null, unsupported. return null";
        }
    }

    public o4i(Bitmap bitmap) {
        this.f7887a = bitmap;
    }

    @Override // com.oplus.aiunit.vision.gca
    public final IProcessor.a convert(Object obj) {
        tui tui;
        Bitmap bitmap;
        Bitmap bitmap2;
        Intrinsics.checkNotNullParameter(obj, "srcData");
        if (obj instanceof tui) {
            tui = (tui) obj;
        } else {
            tui = null;
        }
        if (tui == null) {
            kg8.s("ProXDRParamsConverter", 3, null, b.INSTANCE, 4);
            return null;
        }
        tui.a aVar = tui.d;
        UHdrMetadataPack uHdrMetadataPack = aVar.c;
        if (uHdrMetadataPack == null) {
            kg8.c("ProXDRParamsConverter", 3, d.INSTANCE);
            return null;
        }
        Bitmap bitmap3 = aVar.b;
        if (bitmap3 == null) {
            kg8.c("ProXDRParamsConverter", 3, c.INSTANCE);
            return null;
        }
        long j = tui.f10527a;
        Bitmap bitmap4 = aVar.f10528a;
        int width = bitmap4.getWidth() / 2;
        int height = bitmap4.getHeight() / 2;
        if (width == bitmap3.getWidth() && height == bitmap3.getHeight()) {
            bitmap = bitmap3;
        } else {
            bitmap = Bitmap.createScaledBitmap(bitmap3, width, height, true);
        }
        GainmapInfo a2 = a.a(uHdrMetadataPack);
        Bitmap bitmap5 = tui.e;
        Bitmap bitmap6 = this.f7887a;
        if (bitmap6 == null) {
            bitmap2 = bitmap5;
        } else {
            bitmap2 = bitmap6;
        }
        if (bitmap6 != null) {
            bitmap5 = bitmap6;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap5.getWidth() / 2, bitmap5.getHeight() / 2, a42.f(bitmap3));
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        return new p4i.a(j, bitmap4, bitmap, a2, bitmap2, createBitmap, a.a(uHdrMetadataPack), new Bundle());
    }
}
