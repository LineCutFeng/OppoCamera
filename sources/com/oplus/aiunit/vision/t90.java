package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.aiunit.vision.q90;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.MeicamBackgroundStoryboard;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiWatermarkFileExtendInfo.kt */
@SourceDebugExtension({"SMAP\nAiWatermarkFileExtendInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiWatermarkFileExtendInfo.kt\ncom/oplus/gallery/framework/abilities/watermark/masterextend/AiWatermarkFileExtendInfo\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,240:1\n1855#2,2:241\n1855#2,2:243\n1855#2,2:245\n1855#2,2:247\n*S KotlinDebug\n*F\n+ 1 AiWatermarkFileExtendInfo.kt\ncom/oplus/gallery/framework/abilities/watermark/masterextend/AiWatermarkFileExtendInfo\n*L\n89#1:241,2\n102#1:243,2\n116#1:245,2\n130#1:247,2\n*E\n"})
/* loaded from: classes9.dex */
public final class t90 {
    public static final a h = new a();

    /* renamed from: a  reason: collision with root package name */
    public final float f10256a;
    public final String b;
    public final p90 c;
    public short d;
    public final List<q90> e;
    public RectF f;
    public RectF g;

    /* compiled from: AiWatermarkFileExtendInfo.kt */
    @SourceDebugExtension({"SMAP\nAiWatermarkFileExtendInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiWatermarkFileExtendInfo.kt\ncom/oplus/gallery/framework/abilities/watermark/masterextend/AiWatermarkFileExtendInfo$Companion\n*L\n1#1,240:1\n194#1:241\n*S KotlinDebug\n*F\n+ 1 AiWatermarkFileExtendInfo.kt\ncom/oplus/gallery/framework/abilities/watermark/masterextend/AiWatermarkFileExtendInfo$Companion\n*L\n168#1:241\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a {

        /* compiled from: AiWatermarkFileExtendInfo.kt */
        /* renamed from: com.oplus.aiunit.vision.t90$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0471a extends Lambda implements Function0<String> {
            final /* synthetic */ Throwable $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0471a(Throwable th) {
                super(0);
                this.$it = th;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[buildFromByteBuffer] build fail, error: " + this.$it;
            }
        }

        public static t90 a(ByteBuffer byteBuffer) {
            Object obj;
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(byteBuffer, "byteBuffer");
            t90 t90 = null;
            try {
                Result.Companion companion = Result.Companion;
                Intrinsics.checkNotNullParameter("", "bgColor");
                Intrinsics.checkNotNullParameter("", MasterWatermarkJsonReader.Background.BACKGROUND_PATH);
                new RectF();
                float f = byteBuffer.getFloat();
                byte[] bArr = new byte[64];
                byteBuffer.get(bArr, 0, 64);
                String b = u90.b(bArr);
                Intrinsics.checkNotNullParameter(b, "<set-?>");
                Intrinsics.checkNotNullParameter(byteBuffer, "byteBuffer");
                p90 p90 = new p90();
                p90.f8388a = byteBuffer.getShort();
                byte[] bArr2 = new byte[16];
                byteBuffer.get(bArr2, 0, 16);
                String b2 = u90.b(bArr2);
                Intrinsics.checkNotNullParameter(b2, "<set-?>");
                p90.b = b2;
                byte[] bArr3 = new byte[128];
                byteBuffer.get(bArr3, 0, 128);
                String b3 = u90.b(bArr3);
                Intrinsics.checkNotNullParameter(b3, "<set-?>");
                p90.c = b3;
                Intrinsics.checkNotNullParameter(p90, "<set-?>");
                short s = byteBuffer.getShort();
                if (s > 0) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < s; i++) {
                        arrayList2.add(q90.b.a(byteBuffer));
                    }
                    arrayList = arrayList2;
                } else {
                    arrayList = null;
                }
                RectF rectF = new RectF(byteBuffer.getFloat(), byteBuffer.getFloat(), byteBuffer.getFloat(), byteBuffer.getFloat());
                Intrinsics.checkNotNullParameter(rectF, "<set-?>");
                Result.Companion companion2 = Result.Companion;
                Object r12 = Result.m99constructorimpl(new RectF(byteBuffer.getFloat(), byteBuffer.getFloat(), byteBuffer.getFloat(), byteBuffer.getFloat()));
                if (Result.m105isFailureimpl(r12)) {
                    r12 = null;
                }
                obj = Result.m99constructorimpl(new t90(f, b, p90, s, arrayList, rectF, (RectF) r12));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.c("AiWatermarkFileExtendInfo", 3, new C0471a(r0));
            }
            if (!Result.m105isFailureimpl(obj)) {
                t90 = obj;
            }
            return t90;
        }
    }

    public t90(float f, String str, p90 p90, short s, List<q90> list, RectF rectF, RectF rectF2) {
        Intrinsics.checkNotNullParameter(str, "styleId");
        Intrinsics.checkNotNullParameter(p90, MeicamBackgroundStoryboard.JSON_TYPE_NAME);
        Intrinsics.checkNotNullParameter(rectF, "imageDisplayRect");
        this.f10256a = f;
        this.b = str;
        this.c = p90;
        this.d = s;
        this.e = list;
        this.f = rectF;
        this.g = rectF2;
    }

    public static t90 a(t90 t90, RectF rectF, RectF rectF2, int i) {
        float f;
        String str;
        p90 p90;
        short s;
        List<q90> list;
        if ((i & 1) != 0) {
            f = t90.f10256a;
        } else {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            str = t90.b;
        } else {
            str = null;
        }
        if ((i & 4) != 0) {
            p90 = t90.c;
        } else {
            p90 = null;
        }
        if ((i & 8) != 0) {
            s = t90.d;
        } else {
            s = 0;
        }
        if ((i & 16) != 0) {
            list = t90.e;
        } else {
            list = null;
        }
        if ((i & 32) != 0) {
            rectF = t90.f;
        }
        if ((i & 64) != 0) {
            rectF2 = t90.g;
        }
        Intrinsics.checkNotNullParameter(str, "styleId");
        Intrinsics.checkNotNullParameter(p90, MeicamBackgroundStoryboard.JSON_TYPE_NAME);
        Intrinsics.checkNotNullParameter(rectF, "imageDisplayRect");
        return new t90(f, str, p90, s, list, rectF, rectF2);
    }

    public final List<q90> b() {
        return this.e;
    }

    public final boolean c() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        List<q90> list = this.e;
        if (list != null) {
            for (q90 q90 : list) {
                if (q90.g != null) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(Boolean.valueOf(z));
            }
        }
        Boolean bool = Boolean.TRUE;
        if (!arrayList.contains(bool) || Collections.frequency(arrayList, bool) == arrayList.size()) {
            return false;
        }
        return true;
    }

    public final boolean d() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        List<q90> list = this.e;
        if (list != null) {
            for (q90 q90 : list) {
                if (q90.g != null) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(Boolean.valueOf(z));
            }
        }
        return !arrayList.contains(Boolean.TRUE);
    }

    public final boolean e() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        List<q90> list = this.e;
        if (list != null) {
            for (q90 q90 : list) {
                if (q90.g != null) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(Boolean.valueOf(z));
            }
        }
        if (Collections.frequency(arrayList, Boolean.TRUE) == arrayList.size()) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t90)) {
            return false;
        }
        t90 t90 = (t90) obj;
        if (Float.compare(this.f10256a, t90.f10256a) == 0 && Intrinsics.areEqual(this.b, t90.b) && Intrinsics.areEqual(this.c, t90.c) && this.d == t90.d && Intrinsics.areEqual(this.e, t90.e) && Intrinsics.areEqual(this.f, t90.f) && Intrinsics.areEqual(this.g, t90.g)) {
            return true;
        }
        return false;
    }

    public final void f() {
        this.d = 1;
    }

    public final int hashCode() {
        int i;
        int hashCode = (Short.hashCode(this.d) + ((this.c.hashCode() + nl.b(this.b, Float.hashCode(this.f10256a) * 31, 31)) * 31)) * 31;
        int i2 = 0;
        List<q90> list = this.e;
        if (list == null) {
            i = 0;
        } else {
            i = list.hashCode();
        }
        int hashCode2 = (this.f.hashCode() + ((hashCode + i) * 31)) * 31;
        RectF rectF = this.g;
        if (rectF != null) {
            i2 = rectF.hashCode();
        }
        return hashCode2 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AiWatermarkFileExtendInfo(version=");
        sb.append(this.f10256a);
        sb.append(", styleId='");
        sb.append(this.b);
        sb.append("', background=");
        sb.append(this.c);
        sb.append(", bitmapNum=");
        sb.append((int) this.d);
        sb.append(", bitmaps=");
        sb.append(this.e);
        sb.append(", imageDisplayRect=");
        sb.append(this.f);
        sb.append(", videoDisplayRect=");
        return ou8.a(sb, this.g, ')');
    }
}
