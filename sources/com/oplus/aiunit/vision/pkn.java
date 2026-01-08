package com.oplus.aiunit.vision;

import android.util.Size;
import com.meicam.sdk.NvsStreamingContext;
import com.oplus.aiunit.vision.cln;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.base.SizeChangeFrom;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: VideoWatermarkEditorImpl.kt */
@SourceDebugExtension({"SMAP\nVideoWatermarkEditorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoWatermarkEditorImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/watermark/VideoWatermarkEditorImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 Rect.kt\nandroidx/core/graphics/RectKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,555:1\n1#2:556\n1#2:574\n1#2:576\n1855#3,2:557\n1855#3:581\n1856#3:588\n372#4,7:559\n372#4,7:566\n364#5:573\n364#5:575\n257#5,6:582\n215#6,2:577\n215#6,2:579\n*S KotlinDebug\n*F\n+ 1 VideoWatermarkEditorImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/watermark/VideoWatermarkEditorImpl\n*L\n298#1:574\n331#1:576\n186#1:557,2\n473#1:581\n473#1:588\n204#1:559,7\n207#1:566,7\n298#1:573\n331#1:575\n482#1:582,6\n380#1:577,2\n384#1:579,2\n*E\n"})
/* loaded from: classes10.dex */
public final class pkn {

    /* renamed from: a  reason: collision with root package name */
    public final wam f8546a;
    public final Size b;
    public final String c;
    public final float d;
    public cln.a g;
    public jbe h;
    public final LinkedHashMap e = new LinkedHashMap();
    public final LinkedHashMap f = new LinkedHashMap();
    public final LinkedHashMap i = new LinkedHashMap();

    /* compiled from: VideoWatermarkEditorImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final double f8547a;
        public final double b;

        public a() {
            this(1.0d, 1.0d);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Double.compare(this.f8547a, aVar.f8547a) == 0 && Double.compare(this.b, aVar.b) == 0) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Double.hashCode(this.b) + (Double.hashCode(this.f8547a) * 31);
        }

        public final String toString() {
            return "SizeScale(scaleX=" + this.f8547a + ", scaleY=" + this.b + ')';
        }

        public a(double d, double d2) {
            this.f8547a = d;
            this.b = d2;
        }
    }

    /* compiled from: VideoWatermarkEditorImpl.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ SizeChangeFrom $from;
        final /* synthetic */ int $height;
        final /* synthetic */ int $newHeight;
        final /* synthetic */ int $newWidth;
        final /* synthetic */ int $width;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SizeChangeFrom sizeChangeFrom, int i, int i2, int i3, int i4) {
            super(0);
            this.$from = sizeChangeFrom;
            this.$width = i;
            this.$height = i2;
            this.$newWidth = i3;
            this.$newHeight = i4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "changeVideoSize, from=" + this.$from + " old=" + this.$width + " x " + this.$height + " new=" + this.$newWidth + " x " + this.$newHeight;
        }
    }

    /* compiled from: VideoWatermarkEditorImpl.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ cln.a $addEffect;
        final /* synthetic */ cln.a $newEffect;
        final /* synthetic */ a $sizeScale;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(cln.a aVar, cln.a aVar2, a aVar3) {
            super(0);
            this.$addEffect = aVar;
            this.$newEffect = aVar2;
            this.$sizeScale = aVar3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateVideoTrackPosition, addEffect=" + this.$addEffect + ", newEffect=" + this.$newEffect + ", sizeScale=" + this.$sizeScale;
        }
    }

    public pkn(NvsStreamingContext nvsStreamingContext, wam wam, Size size, String str, float f) {
        Intrinsics.checkNotNullParameter(nvsStreamingContext, "nvsContext");
        Intrinsics.checkNotNullParameter(wam, "timeline");
        Intrinsics.checkNotNullParameter(size, "originVideoSize");
        Intrinsics.checkNotNullParameter(str, "mimeType");
        this.f8546a = wam;
        this.b = size;
        this.c = str;
        this.d = f;
    }

    public final void a(SizeChangeFrom sizeChangeFrom, int i, int i2) {
        int i3 = ((int) (((float) i) / 4.0f)) * 4;
        int i4 = ((int) (((float) i2) / 2.0f)) * 2;
        this.f8546a.f11623a.changeVideoSize(i3, i4);
        jbe jbe = this.h;
        if (jbe != null) {
            jbe.f(sizeChangeFrom, i3, i4);
        }
        kg8.c("VideoWatermarkEditorImpl", 3, new b(sizeChangeFrom, i, i2, i3, i4));
    }

    /* JADX WARNING: Removed duplicated region for block: B:54:0x010b  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0112  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0120 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(com.oplus.aiunit.vision.cln.a r21, com.oplus.aiunit.vision.cln.a r22, com.oplus.aiunit.vision.pkn.a r23) {
        /*
        // Method dump skipped, instructions count: 298
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pkn.b(com.oplus.aiunit.vision.cln$a, com.oplus.aiunit.vision.cln$a, com.oplus.aiunit.vision.pkn$a):void");
    }
}
