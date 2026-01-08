package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.tbluniformeditor.plugins.watermark.data.Const;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkRecord.kt */
@SourceDebugExtension({"SMAP\nWatermarkRecord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/WatermarkRecord\n+ 2 ArrayMap.kt\nandroidx/collection/ArrayMapKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,531:1\n22#2:532\n1#3:533\n*S KotlinDebug\n*F\n+ 1 WatermarkRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/WatermarkRecord\n*L\n63#1:532\n*E\n"})
/* loaded from: classes10.dex */
public final class syn extends xse {
    public static final cwc<Bitmap> n = new cwc<>(2);
    public final String j;
    public final jsn k;
    public final w5f l;
    public final String m;

    /* compiled from: WatermarkRecord.kt */
    @SourceDebugExtension({"SMAP\nWatermarkRecord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/WatermarkRecord$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,531:1\n1#2:532\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a {
        public static syn a(jsn jsn, w5f w5f, boolean z) {
            Intrinsics.checkNotNullParameter(w5f, "phoneInfo");
            return new syn(Const.CMD_WATERMARK_ADD, jsn, w5f, null, z, 24);
        }

        public static syn b(jsn jsn, w5f w5f, Bitmap bitmap) {
            String str;
            Intrinsics.checkNotNullParameter(w5f, "phoneInfo");
            if (bitmap != null) {
                Intrinsics.checkNotNullParameter(bitmap, "<this>");
                Intrinsics.checkNotNullParameter("key_capture_key", "cacheKey");
                syn.n.b(bitmap, "key_capture_key");
                str = "key_capture_key";
            } else {
                str = null;
            }
            return new syn(Const.CMD_WATERMARK_REMOVE, jsn, w5f, str, false, 48);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:169:0x0374, code lost:
        if (com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle.Companion.isRestrictStyle(r7) != false) goto L_0x0376;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x0376, code lost:
        r7 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:176:0x0382, code lost:
        if (r7 != null) goto L_0x0376;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0231, code lost:
        if (com.oplus.aiunit.vision.gzb.e == false) goto L_0x0233;
     */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public syn(java.lang.String r7, com.oplus.aiunit.vision.jsn r8, com.oplus.aiunit.vision.w5f r9, java.lang.String r10, boolean r11, int r12) {
        /*
        // Method dump skipped, instructions count: 979
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.syn.<init>(java.lang.String, com.oplus.aiunit.vision.jsn, com.oplus.aiunit.vision.w5f, java.lang.String, boolean, int):void");
    }

    @Override // com.oplus.aiunit.vision.yde
    public final Map<String, Object> a(List<AvEffect.n> list) {
        Bitmap bitmap;
        String str = this.m;
        if (str != null) {
            bitmap = n.a(str);
        } else {
            bitmap = null;
        }
        if (bitmap != null) {
            d().put(Const.KEY_WATERMARK_CAPTURE, bitmap);
        }
        return d();
    }

    @Override // com.oplus.aiunit.vision.yde
    public final boolean i() {
        return o();
    }

    @Override // com.oplus.aiunit.vision.xse, com.oplus.aiunit.vision.yde
    public final boolean j() {
        WatermarkPattern watermarkPattern;
        nwn nwn;
        jsn jsn = this.k;
        if (jsn == null || (nwn = jsn.b) == null) {
            watermarkPattern = null;
        } else {
            watermarkPattern = nwn.f7819a;
        }
        if (watermarkPattern != WatermarkPattern.PATTERN_PRIVACY) {
            return true;
        }
        return false;
    }

    public final boolean o() {
        return !Intrinsics.areEqual(this.j, Const.CMD_WATERMARK_REMOVE);
    }
}
