package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import android.graphics.RectF;
import android.util.Rational;
import android.util.Size;
import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsVideoClip;
import com.meicam.sdk.NvsVideoFx;
import com.meicam.sdk.NvsVideoResolution;
import com.meicam.sdk.NvsVideoTrack;
import com.oplus.aiunit.vision.vjn;
import com.oplus.aiunit.vision.ycn;
import com.oplus.gallery.foundation.codec.extend.HdrTransformData;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.base.SizeChangeFrom;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline.PlayType;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline.track.TrackType;
import com.oplus.tbluniformeditor.plugins.adjustment.data.Const;
import java.io.Closeable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.LongRange;

/* compiled from: EditImpl.kt */
@SourceDebugExtension({"SMAP\nEditImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/impl/EditImpl\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,216:1\n46#2,3:217\n1#3:220\n*S KotlinDebug\n*F\n+ 1 EditImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/impl/EditImpl\n*L\n139#1:217,3\n*E\n"})
/* loaded from: classes10.dex */
public final class m16 implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final NvsStreamingContext f7000a;
    public final mpa b;
    public final wam c;
    public final gh1 d;
    public final Lazy e = LazyKt.lazy(new r16(this));
    public final Lazy f = LazyKt.lazy(new o16(this));
    public final Lazy g = LazyKt.lazy(new n16(this));
    public final Lazy h = LazyKt.lazy(new l16(this));
    public final Lazy i = LazyKt.lazy(new p16(this));
    public final Lazy j = LazyKt.lazy(new q16(this));
    public jbe k;

    /* compiled from: EditImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Float> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(1.0f);
        }
    }

    public m16(NvsStreamingContext nvsStreamingContext, ven ven, wam wam, gh1 gh1) {
        Intrinsics.checkNotNullParameter(nvsStreamingContext, "nvsContext");
        Intrinsics.checkNotNullParameter(ven, "engine");
        Intrinsics.checkNotNullParameter(wam, "timeline");
        Intrinsics.checkNotNullParameter(gh1, "avInfo");
        this.f7000a = nvsStreamingContext;
        this.b = ven;
        this.c = wam;
        this.d = gh1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v11, resolved type: android.graphics.Matrix */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.graphics.RectF, T] */
    /* JADX WARN: Type inference failed for: r13v8, types: [android.graphics.RectF, T] */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x0407, code lost:
        if (r9 == false) goto L_0x0409;
     */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x0341  */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x03c0  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x05e1  */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x05e9  */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x05ef  */
    /* JADX WARNING: Removed duplicated region for block: B:175:0x0650  */
    /* JADX WARNING: Removed duplicated region for block: B:183:0x021c A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0219  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0263  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0296  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x02c0  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x02fb  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.RectF G0(com.oplus.aiunit.vision.cln r46) {
        /*
        // Method dump skipped, instructions count: 1653
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.m16.G0(com.oplus.aiunit.vision.cln):android.graphics.RectF");
    }

    public final void Q(pbn pbn) {
        Intrinsics.checkNotNullParameter(pbn, "effect");
        obn obn = (obn) this.h.getValue();
        obn.getClass();
        HashMap<String, Object> hashMap = pbn.f8423a;
        if (hashMap != null) {
            obn.a(hashMap, Const.NVE_INDEX_FX_BASIC, nbn.INSTANCE);
        }
        HashMap<String, Object> hashMap2 = pbn.b;
        if (hashMap2 != null) {
            obn.a(hashMap2, "Tint", mbn.INSTANCE);
        }
        HashMap<String, Object> hashMap3 = pbn.c;
        if (hashMap3 != null) {
            obn.a(hashMap3, Const.NVE_INDEX_FX_SHARPEN, mbn.INSTANCE);
        }
        HashMap<String, Object> hashMap4 = pbn.d;
        if (hashMap4 != null) {
            obn.a(hashMap4, Const.NVE_KEY_ADJUSTMENT_DEFINITION, mbn.INSTANCE);
        }
        HashMap<String, Object> hashMap5 = pbn.e;
        if (hashMap5 != null) {
            obn.a(hashMap5, Const.NVE_INDEX_FX_VIGNETTE, mbn.INSTANCE);
        }
        HashMap<String, Object> hashMap6 = pbn.g;
        if (hashMap6 != null) {
            obn.a(hashMap6, Const.NVE_INDEX_FX_DENOISE, mbn.INSTANCE);
        }
    }

    public final void X(ycn ycn) {
        boolean z;
        Size size;
        boolean z2;
        String str;
        Size size2;
        Intrinsics.checkNotNullParameter(ycn, "effect");
        xcn xcn = (xcn) this.j.getValue();
        xcn.getClass();
        Intrinsics.checkNotNullParameter(ycn, "effect");
        if (Intrinsics.areEqual(ycn, ycn.c.f12501a)) {
            xcn.b();
            return;
        }
        boolean z3 = ycn instanceof ycn.b;
        LinkedHashMap linkedHashMap = xcn.c;
        wam wam = xcn.f12059a;
        if (z3) {
            float f = ((ycn.b) ycn).f12500a;
            if (f <= 0.0f) {
                kg8.s("VideoEdgeEditorImpl", 3, null, scn.INSTANCE, 4);
                return;
            }
            win a2 = xcn.a();
            if (a2 == null) {
                kg8.K("VideoEdgeEditorImpl", "getOrLog: [removeFuzzyEdge] videoTrack is null is null.", null);
                a2 = null;
            }
            if (a2 != null) {
                NvsVideoResolution videoRes = wam.f11623a.getVideoRes();
                if (videoRes != null) {
                    size2 = new Size(videoRes.imageWidth, videoRes.imageHeight);
                } else {
                    size2 = new Size(0, 0);
                }
                if (size2.getWidth() == 0 || size2.getHeight() == 0) {
                    kg8.s("VideoEdgeEditorImpl", 3, null, tcn.INSTANCE, 4);
                    return;
                }
                int b = tgc.b(Float.valueOf(((float) size2.getWidth()) * f));
                int a3 = tgc.a(Float.valueOf(((float) size2.getHeight()) * f));
                double d = ((double) (-b)) / 2.0d;
                double d2 = ((double) b) / 2.0d;
                double d3 = ((double) a3) / 2.0d;
                double d4 = ((double) (-a3)) / 2.0d;
                Object obj = linkedHashMap.get("Crop");
                if (obj == null) {
                    obj = new LinkedHashMap();
                    linkedHashMap.put("Crop", obj);
                }
                Map map = (Map) obj;
                Iterator<dcn> it = a2.iterator();
                while (it.hasNext()) {
                    dcn next = it.next();
                    ((NvsVideoClip) next.f6256a).setRawFilterProcessesMode(2);
                    NvsVideoClip nvsVideoClip = (NvsVideoClip) next.f6256a;
                    nvsVideoClip.enablePropertyVideoFx(true);
                    Object obj2 = map.get(next);
                    if (obj2 == null) {
                        obj2 = nvsVideoClip.appendBuiltinFx("Crop");
                        map.put(next, obj2);
                    }
                    NvsVideoFx nvsVideoFx = (NvsVideoFx) obj2;
                    if (nvsVideoFx != null) {
                        nvsVideoFx.setFloatVal("Bounding Left", d);
                    }
                    if (nvsVideoFx != null) {
                        nvsVideoFx.setFloatVal("Bounding Right", d2);
                    }
                    if (nvsVideoFx != null) {
                        nvsVideoFx.setFloatVal("Bounding Top", d3);
                    }
                    if (nvsVideoFx != null) {
                        nvsVideoFx.setFloatVal("Bounding Bottom", d4);
                    }
                    it = it;
                    xcn = xcn;
                    wam = wam;
                }
                e7c.f(a2, map);
                int i = ((int) (((float) b) / 4.0f)) * 4;
                int i2 = ((int) (((float) a3) / 2.0f)) * 2;
                wam.f11623a.changeVideoSize(i, i2);
                jbe jbe = xcn.b;
                if (jbe != null) {
                    jbe.f(SizeChangeFrom.FOV, i, i2);
                }
                kg8.b("VideoEdgeEditorImpl", 3, yge.a(bl2.a("[changeVideoSize] width * height = ", b, " *  ", a3, " newWidth * newHeight="), i, " * ", i2));
            }
        } else if (ycn instanceof ycn.d) {
            ycn.d dVar = (ycn.d) ycn;
            if (!xcn.d) {
                kg8.s("VideoEdgeEditorImpl", 3, null, ucn.INSTANCE, 4);
                return;
            }
            win a4 = xcn.a();
            if (a4 == null) {
                kg8.K("VideoEdgeEditorImpl", "getOrLog: [scaleVideoContent] videoTrack is null is null.", null);
                a4 = null;
            }
            if (a4 != null) {
                NvsVideoResolution videoRes2 = wam.f11623a.getVideoRes();
                if (videoRes2 != null) {
                    size = new Size(videoRes2.imageWidth, videoRes2.imageHeight);
                } else {
                    size = new Size(0, 0);
                }
                if (size.getWidth() == 0 || size.getHeight() == 0) {
                    kg8.s("VideoEdgeEditorImpl", 3, null, vcn.INSTANCE, 4);
                    return;
                }
                float f2 = dVar.b;
                if (Float.compare(f2, 1.0f) <= 0) {
                    kg8.s("VideoEdgeEditorImpl", 3, null, wcn.INSTANCE, 4);
                    return;
                }
                xcn.b();
                RectF rectF = dVar.f12502a;
                if (rectF == null || !(!rectF.isEmpty())) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    rectF = new RectF(0.0f, 0.0f, (float) size.getWidth(), (float) size.getHeight());
                }
                String str2 = "Transform 2D";
                Object obj3 = linkedHashMap.get(str2);
                if (obj3 == null) {
                    obj3 = new LinkedHashMap();
                    linkedHashMap.put(str2, obj3);
                }
                Map map2 = (Map) obj3;
                Iterator<dcn> it2 = a4.iterator();
                while (it2.hasNext()) {
                    dcn next2 = it2.next();
                    Object obj4 = map2.get(next2);
                    if (obj4 == null) {
                        obj4 = ((NvsVideoClip) next2.f6256a).appendBuiltinFx(str2);
                        map2.put(next2, obj4);
                    }
                    NvsVideoFx nvsVideoFx2 = (NvsVideoFx) obj4;
                    if (nvsVideoFx2 != null) {
                        nvsVideoFx2.setRegional(true);
                        float width = (float) (size.getWidth() / 2);
                        float f3 = (rectF.left - width) / width;
                        float f4 = (rectF.right - width) / width;
                        float height = (float) (size.getHeight() / 2);
                        float f5 = (height - rectF.top) / height;
                        float f6 = (height - rectF.bottom) / height;
                        str = str2;
                        nvsVideoFx2.setRegion(new float[]{f3, f5, f3, f6, f4, f6, f4, f5});
                        float centerX = rectF.centerX() - width;
                        float f7 = (float) 2;
                        nvsVideoFx2.setFloatVal("Anchor X", (double) (centerX / f7));
                        nvsVideoFx2.setFloatVal("Anchor Y", (double) ((rectF.centerY() - height) / f7));
                        double d5 = (double) f2;
                        nvsVideoFx2.setFloatVal("Scale X", d5);
                        nvsVideoFx2.setFloatVal("Scale Y", d5);
                        xcn.e = f2;
                    } else {
                        str = str2;
                    }
                    str2 = str;
                }
                e7c.f(a4, map2);
            }
        } else if ((ycn instanceof ycn.a) && xcn.d != (z = ((ycn.a) ycn).f12499a)) {
            xcn.d = z;
            if (!z) {
                xcn.b();
            }
        }
    }

    public final boolean a(Rational rational) {
        Intrinsics.checkNotNullParameter(rational, NvsStreamingContext.COMPILE_FPS);
        boolean changeVideoFps = this.c.f11623a.changeVideoFps(new NvsRational(rational.getNumerator(), rational.getDenominator()));
        kg8.b("EditImpl", 3, "[changeVideoFps] result:" + changeVideoFps + ", fps:" + rational);
        return changeVideoFps;
    }

    public final void c(NvsVideoClip nvsVideoClip, tjn tjn, ColorSpace colorSpace) {
        HdrTransformData hdrTransformData;
        Function0 function0;
        HdrTransformData hdrTransformData2;
        boolean z;
        Intrinsics.checkNotNullParameter(nvsVideoClip, "nvsClip");
        if (tjn != null) {
            hdrTransformData = tjn.f10387a;
        } else {
            hdrTransformData = null;
        }
        boolean z2 = false;
        if (hdrTransformData != null && ven.k.getValue().booleanValue()) {
            if (colorSpace == null || !yk4.l(colorSpace)) {
                z = false;
            } else {
                z = true;
            }
            if (z && tjn.b) {
                z2 = true;
            }
        }
        boolean areEqual = Intrinsics.areEqual(colorSpace, yk4.c());
        if (z2) {
            if (tjn == null || (function0 = tjn.c) == null) {
                function0 = a.INSTANCE;
            }
            upm upm = new upm(true, function0, 4);
            if (!(tjn == null || (hdrTransformData2 = tjn.f10387a) == null)) {
                nvsVideoClip.appendCustomFx(new f0e(hdrTransformData2, upm));
            }
            nvsVideoClip.disableHDRTonemappingToSDR(true);
        } else if (areEqual) {
            nvsVideoClip.disableClipColorPrimariesConvert(true);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Object obj;
        clm<?, ?> c = ((pkn) this.e.getValue()).f8546a.c(TrackType.WATERMARK);
        NvsVideoTrack nvsVideoTrack = null;
        if (c != null) {
            obj = c.f2887a;
        } else {
            obj = null;
        }
        if (obj instanceof NvsVideoTrack) {
            nvsVideoTrack = (NvsVideoTrack) obj;
        }
        if (nvsVideoTrack != null) {
            int clipCount = nvsVideoTrack.getClipCount();
            for (int i = 0; i < clipCount; i++) {
                NvsVideoClip clipByIndex = nvsVideoTrack.getClipByIndex(i);
                if (clipByIndex != null) {
                    clipByIndex.removeAllVideoFx();
                }
            }
        }
        LinkedHashMap linkedHashMap = ((dfn) this.g.getValue()).b;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            dcn dcn = (dcn) entry.getKey();
            NvsVideoFx nvsVideoFx = (NvsVideoFx) entry.getValue();
            if (nvsVideoFx != null) {
                ((NvsVideoClip) dcn.f6256a).removeFx(nvsVideoFx.getIndex());
            }
        }
        linkedHashMap.clear();
        for (Map map : ((obn) this.h.getValue()).b.values()) {
            for (Map.Entry entry2 : map.entrySet()) {
                dcn dcn2 = (dcn) entry2.getKey();
                NvsVideoFx nvsVideoFx2 = (NvsVideoFx) entry2.getValue();
                if (nvsVideoFx2 != null) {
                    ((NvsVideoClip) dcn2.f6256a).removeFx(nvsVideoFx2.getIndex());
                }
            }
        }
        for (knd knd : ((vjn) this.i.getValue()).b.values()) {
            knd.a("Transform 2D");
            knd.a("Crop");
        }
        m().getClass();
    }

    public final g16 k() {
        Lazy lazy = this.j;
        return new g16(((xcn) lazy.getValue()).e, ((xcn) lazy.getValue()).d);
    }

    public final tzd m() {
        return (tzd) this.f.getValue();
    }

    public final LongRange n() {
        return m().d;
    }

    /* JADX WARNING: Removed duplicated region for block: B:149:0x02b3  */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x02cc  */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x02e7  */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x02ea  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x02ed  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x02f7  */
    /* JADX WARNING: Removed duplicated region for block: B:166:0x02fd  */
    /* JADX WARNING: Removed duplicated region for block: B:322:0x02c7 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.pgn.a n0(com.oplus.aiunit.vision.pgn r36) {
        /*
        // Method dump skipped, instructions count: 1610
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.m16.n0(com.oplus.aiunit.vision.pgn):com.oplus.aiunit.vision.pgn$a");
    }

    public final LongRange s(PlayType playType) {
        long j;
        Intrinsics.checkNotNullParameter(playType, "playType");
        cbh Q = this.b.Q();
        if (Q == null) {
            kg8.K("EditImpl", "getOrLog: olive play is null.", null);
            Q = null;
        }
        if (Q == null) {
            return m().d;
        }
        if (playType.compareTo(PlayType.SOURCE) > 0) {
            j = TimeUnit.SECONDS.toMicros(1) / ((long) this.d.f4582a.d.intValue());
        } else {
            j = 0;
        }
        return new LongRange(Q.m(m().d.getFirst(), playType) + j, Q.m(m().d.getLast(), playType));
    }

    public final void t0(yin yin) {
        win win;
        vjn.a aVar;
        LinkedHashMap linkedHashMap;
        int i;
        int i2;
        char c;
        Intrinsics.checkNotNullParameter(yin, "effect");
        vjn vjn = (vjn) this.i.getValue();
        vjn.getClass();
        Intrinsics.checkNotNullParameter(yin, "effect");
        TrackType trackType = TrackType.VIDEO;
        wam wam = vjn.f11300a;
        clm<?, ?> c2 = wam.c(trackType);
        if (c2 instanceof win) {
            win = (win) c2;
        } else {
            win = null;
        }
        if (win == null) {
            kg8.b("VideoTransformEditorImpl", 3, "[setTransform] can't set because can't find video track");
            return;
        }
        Size size = yin.d;
        int width = size.getWidth();
        int height = size.getHeight();
        RectF c3 = f3b.c(yin.c);
        List<Float> list = yin.b;
        if (list.isEmpty() || list.size() < 4) {
            kg8.b("VideoTransformEditorImpl", 3, "calculateTransformPose clipRect.isEmpty so return");
            aVar = null;
        } else {
            RectF c4 = f3b.c(list);
            Matrix matrix = yin.f12570a;
            Size f = w07.f(c4, matrix);
            Float valueOf = Float.valueOf(((float) (f.getWidth() * width)) / c3.width());
            Intrinsics.checkNotNullParameter(valueOf, "<this>");
            Integer valueOf2 = Integer.valueOf(tgc.l(valueOf, 4));
            Float valueOf3 = Float.valueOf(((float) (f.getHeight() * height)) / c3.height());
            Intrinsics.checkNotNullParameter(valueOf3, "<this>");
            Pair pair = new Pair(valueOf2, Integer.valueOf(tgc.l(valueOf3, 4)));
            int intValue = ((Number) pair.component1()).intValue();
            int intValue2 = ((Number) pair.component2()).intValue();
            Matrix matrix2 = new Matrix();
            float f2 = (float) width;
            matrix2.scale(c3.width() / f2, (-c3.height()) / ((float) height), 1.0f);
            matrix2.translate(f2 / 2.0f, ((float) (-height)) / 2.0f, 0.0f);
            Matrix matrix3 = new Matrix();
            matrix3.scale(((float) intValue) / c4.width(), ((float) (-intValue2)) / c4.height(), 1.0f);
            matrix3.translate(-c4.centerX(), -c4.centerY(), 0.0f);
            Matrix matrix4 = new Matrix();
            matrix4.postConcat(matrix2);
            matrix4.postConcat(matrix);
            matrix4.postConcat(matrix3);
            float[] matrix5 = matrix4.getMatrix();
            Intrinsics.checkNotNull(matrix5);
            aVar = new vjn.a(matrix5, intValue, intValue2);
        }
        if (aVar != null) {
            Iterator<dcn> it = win.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                linkedHashMap = vjn.b;
                i = aVar.c;
                i2 = aVar.b;
                if (!hasNext) {
                    break;
                }
                dcn next = it.next();
                Size size2 = yin.e;
                float j = oya.j((float) next.e.getWidth(), (float) next.e.getHeight(), (float) size2.getWidth(), (float) size2.getHeight(), 1);
                kg8.c("VideoTransformEditorImpl", 3, new wjn(next, j));
                Matrix matrix6 = new Matrix(aVar.f11301a);
                matrix6.scale(j, j, j);
                float[] matrix7 = matrix6.getMatrix();
                Intrinsics.checkNotNullExpressionValue(matrix7, "getMatrix(...)");
                float[] floatArray = CollectionsKt.toFloatArray(ArraysKt.take(matrix7, 16));
                Object obj = linkedHashMap.get(next);
                if (obj == null) {
                    obj = new knd((NvsVideoClip) next.f6256a);
                    linkedHashMap.put(next, obj);
                }
                knd knd = (knd) obj;
                Size size3 = new Size(i2, i);
                NvsVideoClip nvsVideoClip = knd.f6393a;
                if (nvsVideoClip == null) {
                    kg8.l("NvsCropEditor", 3, "applyEffect mVideoClip is null ", null);
                } else if (floatArray != null) {
                    nvsVideoClip.setRawFilterProcessesMode(2);
                    nvsVideoClip.enablePropertyVideoFx(true);
                    NvsVideoFx propertyVideoFx = nvsVideoClip.getPropertyVideoFx();
                    if (propertyVideoFx != null) {
                        propertyVideoFx.setMenuVal("Fill Mode", "Fill");
                    }
                    if (knd.b == null) {
                        knd.b = nvsVideoClip.appendRawBuiltinFx("Transform 2D");
                    }
                    if (knd.c == null) {
                        knd.c = nvsVideoClip.appendRawBuiltinFx("Crop");
                    }
                    NvsVideoFx nvsVideoFx = knd.c;
                    if (nvsVideoFx != null) {
                        nvsVideoFx.setFloatVal("Bounding Left", ((double) (-size3.getWidth())) / 2.0d);
                        knd.c.setFloatVal("Bounding Right", ((double) size3.getWidth()) / 2.0d);
                        knd.c.setFloatVal("Bounding Top", ((double) size3.getHeight()) / 2.0d);
                        knd.c.setFloatVal("Bounding Bottom", ((double) (-size3.getHeight())) / 2.0d);
                    } else {
                        kg8.l("NvsCropEditor", 3, "applyEffect mCropFx is null", null);
                    }
                    String replace = Arrays.toString(floatArray).replace("[", "").replace("]", "");
                    c = 3;
                    kg8.b("NvsCropEditor", 3, "applyEffect, outputSize=" + size3.getWidth() + ", " + size3.getHeight() + ", matrixString=" + replace);
                    NvsVideoFx nvsVideoFx2 = knd.b;
                    if (nvsVideoFx2 != null) {
                        nvsVideoFx2.setStringVal("Custom Matrix", replace);
                    } else {
                        kg8.l("NvsCropEditor", 3, "applyEffect mTransform2D is null", null);
                    }
                }
                c = 3;
            }
            e7c.f(win, linkedHashMap);
            wam.f11623a.changeVideoSize(i2, i);
            jbe jbe = vjn.c;
            if (jbe != null) {
                jbe.f(SizeChangeFrom.TRANSFORM, i2, i);
            }
        }
    }
}
