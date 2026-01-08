package com.oplusos.vfxsdk.doodleengine;

import android.util.Log;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: Paint.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b(\b\u0016\u0018\u0000 K2\u00020\u0001:\u0006LMNOPQB\u0007¢\u0006\u0004\bC\u0010DB9\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\u001c\u0012\u0006\u0010E\u001a\u00020\r\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\bC\u0010FBA\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\u001c\u0012\u0006\u0010E\u001a\u00020\r\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010G\u001a\u00020#¢\u0006\u0004\bC\u0010HB!\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\u001c\u0012\u0006\u0010I\u001a\u00020*\u0012\u0006\u0010E\u001a\u00020\r¢\u0006\u0004\bC\u0010JB\u0011\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\u001c¢\u0006\u0004\bC\u0010\"J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0000J.\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0007J\u000e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007J\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0007J\u000e\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\rH\u0002R\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00101\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00107\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b7\u00102\u001a\u0004\b8\u00104\"\u0004\b9\u00106R\"\u0010:\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b:\u00102\u001a\u0004\b;\u00104\"\u0004\b<\u00106R\"\u0010=\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b=\u00102\u001a\u0004\b>\u00104\"\u0004\b?\u00106R\"\u0010@\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b@\u00102\u001a\u0004\bA\u00104\"\u0004\bB\u00106¨\u0006R"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/Paint;", "", "", "toString", MasterWatermarkJsonReader.ElementChild.PAINT, "", "setValue", "", "size", Paint.M_RED, Paint.M_GREEN, Paint.M_BLUE, "alpha", "", "type", "setType", "setGeometryType", "setEraserType", "setSize", "setRed", "setGreen", "setBlue", "setAlpha", "Lcom/oplusos/vfxsdk/doodleengine/Paint$Stroke;", "stroke", "calculatePaintSizeByStroke", "level", "getSizeFormLevel", "Lcom/oplusos/vfxsdk/doodleengine/Paint$Type;", "mType", "Lcom/oplusos/vfxsdk/doodleengine/Paint$Type;", "getMType", "()Lcom/oplusos/vfxsdk/doodleengine/Paint$Type;", "setMType", "(Lcom/oplusos/vfxsdk/doodleengine/Paint$Type;)V", "Lcom/oplusos/vfxsdk/doodleengine/Paint$GeometryType;", "mGeometryType", "Lcom/oplusos/vfxsdk/doodleengine/Paint$GeometryType;", "getMGeometryType", "()Lcom/oplusos/vfxsdk/doodleengine/Paint$GeometryType;", "setMGeometryType", "(Lcom/oplusos/vfxsdk/doodleengine/Paint$GeometryType;)V", "Lcom/oplusos/vfxsdk/doodleengine/Paint$EraserType;", "mEraserType", "Lcom/oplusos/vfxsdk/doodleengine/Paint$EraserType;", "getMEraserType", "()Lcom/oplusos/vfxsdk/doodleengine/Paint$EraserType;", "setMEraserType", "(Lcom/oplusos/vfxsdk/doodleengine/Paint$EraserType;)V", "mSize", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getMSize", "()F", "setMSize", "(F)V", "mRed", "getMRed", "setMRed", "mGreen", "getMGreen", "setMGreen", "mBlue", "getMBlue", "setMBlue", "mAlpha", "getMAlpha", "setMAlpha", "<init>", "()V", "sizeLevel", "(Lcom/oplusos/vfxsdk/doodleengine/Paint$Type;IFFFF)V", "geometryType", "(Lcom/oplusos/vfxsdk/doodleengine/Paint$Type;IFFFFLcom/oplusos/vfxsdk/doodleengine/Paint$GeometryType;)V", "eraserType", "(Lcom/oplusos/vfxsdk/doodleengine/Paint$Type;Lcom/oplusos/vfxsdk/doodleengine/Paint$EraserType;I)V", "Companion", com.baidu.mapauto.auth.net.a.b, "EraserType", "GeometryType", "Stroke", "b", com.oplus.tbluniformeditor.plugins.adjustment.data.Const.NVE_KEY_DENOISE_TYPE, "paint_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public class Paint {
    public static final String M_ALPHA = "alpha";
    public static final String M_BLUE = "blue";
    public static final String M_ERASER_TYPE = "eraser_type";
    public static final String M_GEOMETRY_TYPE = "geometry_type";
    public static final String M_GREEN = "green";
    public static final String M_RED = "red";
    public static final String M_SIZE = "size";
    public static final String M_TYPE = "type";
    private float mAlpha;
    private float mBlue;
    private EraserType mEraserType;
    private GeometryType mGeometryType;
    private float mGreen;
    private float mRed;
    private float mSize;
    private Type mType;
    public static final a Companion = new a();
    private static final b strokeResCalculator = new b();

    /* compiled from: Paint.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/Paint$EraserType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", com.baidu.mapauto.auth.net.a.b, "POINT", "LINE", "paint_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes4.dex */
    public enum EraserType {
        POINT,
        LINE;
        
        public static final a Companion = new a();

        /* compiled from: Paint.kt */
        /* loaded from: classes4.dex */
        public static final class a {
        }
    }

    /* compiled from: Paint.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/Paint$GeometryType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", com.baidu.mapauto.auth.net.a.b, "LINE", "RECTANGLE", "ROUND", "ARROW", "paint_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes4.dex */
    public enum GeometryType {
        LINE,
        RECTANGLE,
        ROUND,
        ARROW;
        
        public static final a Companion = new a();

        /* compiled from: Paint.kt */
        /* loaded from: classes4.dex */
        public static final class a {
        }
    }

    /* compiled from: Paint.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/Paint$Stroke;", "", "(Ljava/lang/String;I)V", "TYPE1", "TYPE2", "TYPE3", "TYPE4", "TYPE5", "paint_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public enum Stroke {
        TYPE1,
        TYPE2,
        TYPE3,
        TYPE4,
        TYPE5
    }

    /* compiled from: Paint.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/Paint$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", com.baidu.mapauto.auth.net.a.b, "PENCIL", "MARK", "BALLPEN", "PEN", "CRAYON", "BRUSH", "GEOMETRY", "LASSO", "ERASER", "AILASSO", "NONE", "paint_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes4.dex */
    public enum Type {
        PENCIL,
        MARK,
        BALLPEN,
        PEN,
        CRAYON,
        BRUSH,
        GEOMETRY,
        LASSO,
        ERASER,
        AILASSO,
        NONE;
        
        public static final a Companion = new a();

        /* compiled from: Paint.kt */
        /* loaded from: classes4.dex */
        public static final class a {
        }
    }

    /* compiled from: Paint.kt */
    /* loaded from: classes4.dex */
    public static final class a {
    }

    /* compiled from: Paint.kt */
    @SourceDebugExtension({"SMAP\nPaint.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Paint.kt\ncom/oplusos/vfxsdk/doodleengine/Paint$StrokeResCalculator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,290:1\n1#2:291\n1549#3:292\n1620#3,3:293\n1549#3:296\n1620#3,3:297\n1549#3:300\n1620#3,3:301\n1549#3:304\n1620#3,3:305\n1549#3:308\n1620#3,3:309\n*S KotlinDebug\n*F\n+ 1 Paint.kt\ncom/oplusos/vfxsdk/doodleengine/Paint$StrokeResCalculator\n*L\n268#1:292\n268#1:293,3\n271#1:296\n271#1:297,3\n274#1:300\n274#1:301,3\n277#1:304\n277#1:305,3\n280#1:308\n280#1:309,3\n*E\n"})
    /* loaded from: classes4.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final List<Triple<Stroke, Float, Integer>> f16250a;
        public final List<Triple<Stroke, Float, Integer>> b;
        public final List<Triple<Stroke, Float, Integer>> c;
        public final List<Triple<Stroke, Float, Integer>> d;
        public final List<Triple<Stroke, Float, Integer>> e;

        /* compiled from: Paint.kt */
        /* loaded from: classes4.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f16251a;

            static {
                int[] iArr = new int[Type.values().length];
                try {
                    iArr[Type.PENCIL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Type.MARK.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Type.BALLPEN.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Type.PEN.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Type.ERASER.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[Type.GEOMETRY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f16251a = iArr;
            }
        }

        public b() {
            Stroke stroke = Stroke.TYPE1;
            Float valueOf = Float.valueOf(0.0f);
            Triple triple = new Triple(stroke, valueOf, Integer.valueOf(R$drawable.de_toolkit_ic_stroke_pencil_1));
            Stroke stroke2 = Stroke.TYPE2;
            Float valueOf2 = Float.valueOf(0.15f);
            Triple triple2 = new Triple(stroke2, valueOf2, Integer.valueOf(R$drawable.de_toolkit_ic_stroke_pencil_2));
            Stroke stroke3 = Stroke.TYPE3;
            Triple triple3 = new Triple(stroke3, Float.valueOf(0.25f), Integer.valueOf(R$drawable.de_toolkit_ic_stroke_pencil_3));
            Stroke stroke4 = Stroke.TYPE4;
            Triple triple4 = new Triple(stroke4, Float.valueOf(0.5f), Integer.valueOf(R$drawable.de_toolkit_ic_stroke_pencil_4));
            Stroke stroke5 = Stroke.TYPE5;
            this.f16250a = CollectionsKt.listOf((Object[]) new Triple[]{triple, triple2, triple3, triple4, new Triple(stroke5, Float.valueOf(0.7f), Integer.valueOf(R$drawable.de_toolkit_ic_stroke_pencil_5))});
            Triple triple5 = new Triple(stroke, valueOf, Integer.valueOf(R$drawable.de_toolkit_ic_stroke_marker_1));
            Float valueOf3 = Float.valueOf(0.16f);
            this.b = CollectionsKt.listOf((Object[]) new Triple[]{triple5, new Triple(stroke2, valueOf3, Integer.valueOf(R$drawable.de_toolkit_ic_stroke_marker_2)), new Triple(stroke3, Float.valueOf(0.32f), Integer.valueOf(R$drawable.de_toolkit_ic_stroke_marker_3)), new Triple(stroke4, Float.valueOf(0.56f), Integer.valueOf(R$drawable.de_toolkit_ic_stroke_marker_4)), new Triple(stroke5, Float.valueOf(0.8f), Integer.valueOf(R$drawable.de_toolkit_ic_stroke_marker_5))});
            Triple triple6 = new Triple(stroke, valueOf, Integer.valueOf(R$drawable.de_toolkit_ic_stroke_ballpen_1));
            Triple triple7 = new Triple(stroke2, valueOf2, Integer.valueOf(R$drawable.de_toolkit_ic_stroke_ballpen_2));
            Float valueOf4 = Float.valueOf(0.3f);
            this.c = CollectionsKt.listOf((Object[]) new Triple[]{triple6, triple7, new Triple(stroke3, valueOf4, Integer.valueOf(R$drawable.de_toolkit_ic_stroke_ballpen_3)), new Triple(stroke4, Float.valueOf(0.55f), Integer.valueOf(R$drawable.de_toolkit_ic_stroke_ballpen_4)), new Triple(stroke5, Float.valueOf(0.75f), Integer.valueOf(R$drawable.de_toolkit_ic_stroke_ballpen_5))});
            Triple triple8 = new Triple(stroke, valueOf2, Integer.valueOf(R$drawable.de_toolkit_ic_stroke_pen_1));
            Float valueOf5 = Float.valueOf(0.2f);
            this.d = CollectionsKt.listOf((Object[]) new Triple[]{triple8, new Triple(stroke2, valueOf5, Integer.valueOf(R$drawable.de_toolkit_ic_stroke_pen_2)), new Triple(stroke3, valueOf4, Integer.valueOf(R$drawable.de_toolkit_ic_stroke_pen_3)), new Triple(stroke4, Float.valueOf(0.45f), Integer.valueOf(R$drawable.de_toolkit_ic_stroke_pen_4)), new Triple(stroke5, Float.valueOf(0.6f), Integer.valueOf(R$drawable.de_toolkit_ic_stroke_pen_5))});
            this.e = CollectionsKt.listOf((Object[]) new Triple[]{new Triple(stroke, Float.valueOf(0.08f), Integer.valueOf(R$drawable.de_toolkit_ic_stroke_eraser_1)), new Triple(stroke2, Float.valueOf(0.1f), Integer.valueOf(R$drawable.de_toolkit_ic_stroke_eraser_2)), new Triple(stroke3, Float.valueOf(0.13f), Integer.valueOf(R$drawable.de_toolkit_ic_stroke_eraser_3)), new Triple(stroke4, valueOf3, Integer.valueOf(R$drawable.de_toolkit_ic_stroke_eraser_4)), new Triple(stroke5, valueOf5, Integer.valueOf(R$drawable.de_toolkit_ic_stroke_eraser_5))});
        }

        public final Stroke a(Paint paint) {
            Object obj;
            boolean z;
            Object obj2;
            boolean z2;
            Object obj3;
            boolean z3;
            Object obj4;
            boolean z4;
            Object obj5;
            boolean z5;
            Intrinsics.checkNotNullParameter(paint, MasterWatermarkJsonReader.ElementChild.PAINT);
            int i = a.f16251a[paint.getMType().ordinal()];
            Stroke stroke = null;
            if (i == 1) {
                Iterator<T> it = this.f16250a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (((Number) ((Triple) obj).getSecond()).floatValue() == paint.getMSize()) {
                        z = true;
                        continue;
                    } else {
                        z = false;
                        continue;
                    }
                    if (z) {
                        break;
                    }
                }
                Triple triple = (Triple) obj;
                if (triple != null) {
                    stroke = (Stroke) triple.getFirst();
                }
            } else if (i == 2) {
                Iterator<T> it2 = this.b.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it2.next();
                    if (((Number) ((Triple) obj2).getSecond()).floatValue() == paint.getMSize()) {
                        z2 = true;
                        continue;
                    } else {
                        z2 = false;
                        continue;
                    }
                    if (z2) {
                        break;
                    }
                }
                Triple triple2 = (Triple) obj2;
                if (triple2 != null) {
                    stroke = (Stroke) triple2.getFirst();
                }
            } else if (i == 3) {
                Iterator<T> it3 = this.c.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        obj3 = null;
                        break;
                    }
                    obj3 = it3.next();
                    if (((Number) ((Triple) obj3).getSecond()).floatValue() == paint.getMSize()) {
                        z3 = true;
                        continue;
                    } else {
                        z3 = false;
                        continue;
                    }
                    if (z3) {
                        break;
                    }
                }
                Triple triple3 = (Triple) obj3;
                if (triple3 != null) {
                    stroke = (Stroke) triple3.getFirst();
                }
            } else if (i == 4) {
                Iterator<T> it4 = this.d.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        obj4 = null;
                        break;
                    }
                    obj4 = it4.next();
                    if (((Number) ((Triple) obj4).getSecond()).floatValue() == paint.getMSize()) {
                        z4 = true;
                        continue;
                    } else {
                        z4 = false;
                        continue;
                    }
                    if (z4) {
                        break;
                    }
                }
                Triple triple4 = (Triple) obj4;
                if (triple4 != null) {
                    stroke = (Stroke) triple4.getFirst();
                }
            } else if (i == 5) {
                Iterator<T> it5 = this.e.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        obj5 = null;
                        break;
                    }
                    obj5 = it5.next();
                    if (((Number) ((Triple) obj5).getSecond()).floatValue() == paint.getMSize()) {
                        z5 = true;
                        continue;
                    } else {
                        z5 = false;
                        continue;
                    }
                    if (z5) {
                        break;
                    }
                }
                Triple triple5 = (Triple) obj5;
                if (triple5 != null) {
                    stroke = (Stroke) triple5.getFirst();
                }
            } else {
                Log.e("Paint.Toolkit", "findStroke, Unsupported Paint.Type: " + paint.getMType());
                throw new IllegalArgumentException(" Unsupported Paint.Type!");
            }
            if (stroke == null) {
                return Stroke.TYPE1;
            }
            return stroke;
        }
    }

    public Paint() {
        this.mType = Type.PENCIL;
        this.mGeometryType = GeometryType.LINE;
        this.mEraserType = EraserType.POINT;
    }

    private final void getSizeFormLevel(int i) {
        Stroke stroke;
        if (i == 0) {
            stroke = Stroke.TYPE1;
        } else if (i == 1) {
            stroke = Stroke.TYPE2;
        } else if (i == 2) {
            stroke = Stroke.TYPE3;
        } else if (i != 3) {
            stroke = Stroke.TYPE5;
        } else {
            stroke = Stroke.TYPE4;
        }
        this.mSize = calculatePaintSizeByStroke(stroke);
    }

    public final float calculatePaintSizeByStroke(Stroke stroke) {
        Object obj;
        boolean z;
        Object obj2;
        boolean z2;
        Object obj3;
        boolean z3;
        Object obj4;
        boolean z4;
        Object obj5;
        boolean z5;
        Object obj6;
        boolean z6;
        Intrinsics.checkNotNullParameter(stroke, "stroke");
        b bVar = strokeResCalculator;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(this, MasterWatermarkJsonReader.ElementChild.PAINT);
        Intrinsics.checkNotNullParameter(stroke, "stroke");
        int i = b.a.f16251a[getMType().ordinal()];
        List<Triple<Stroke, Float, Integer>> list = bVar.c;
        Float f = null;
        switch (i) {
            case 1:
                Iterator<T> it = bVar.f16250a.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj = it.next();
                        if (((Triple) obj).getFirst() == stroke) {
                            z = true;
                            continue;
                        } else {
                            z = false;
                            continue;
                        }
                        if (z) {
                        }
                    } else {
                        obj = null;
                    }
                }
                Triple triple = (Triple) obj;
                if (triple != null) {
                    f = (Float) triple.getSecond();
                    break;
                }
                break;
            case 2:
                Iterator<T> it2 = bVar.b.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        obj2 = it2.next();
                        if (((Triple) obj2).getFirst() == stroke) {
                            z2 = true;
                            continue;
                        } else {
                            z2 = false;
                            continue;
                        }
                        if (z2) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                Triple triple2 = (Triple) obj2;
                if (triple2 != null) {
                    f = (Float) triple2.getSecond();
                    break;
                }
                break;
            case 3:
                Iterator<T> it3 = list.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        obj3 = it3.next();
                        if (((Triple) obj3).getFirst() == stroke) {
                            z3 = true;
                            continue;
                        } else {
                            z3 = false;
                            continue;
                        }
                        if (z3) {
                        }
                    } else {
                        obj3 = null;
                    }
                }
                Triple triple3 = (Triple) obj3;
                if (triple3 != null) {
                    f = (Float) triple3.getSecond();
                    break;
                }
                break;
            case 4:
                Iterator<T> it4 = bVar.d.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        obj4 = it4.next();
                        if (((Triple) obj4).getFirst() == stroke) {
                            z4 = true;
                            continue;
                        } else {
                            z4 = false;
                            continue;
                        }
                        if (z4) {
                        }
                    } else {
                        obj4 = null;
                    }
                }
                Triple triple4 = (Triple) obj4;
                if (triple4 != null) {
                    f = (Float) triple4.getSecond();
                    break;
                }
                break;
            case 5:
                Iterator<T> it5 = bVar.e.iterator();
                while (true) {
                    if (it5.hasNext()) {
                        obj5 = it5.next();
                        if (((Triple) obj5).getFirst() == stroke) {
                            z5 = true;
                            continue;
                        } else {
                            z5 = false;
                            continue;
                        }
                        if (z5) {
                        }
                    } else {
                        obj5 = null;
                    }
                }
                Triple triple5 = (Triple) obj5;
                if (triple5 != null) {
                    f = (Float) triple5.getSecond();
                    break;
                }
                break;
            case 6:
                Iterator<T> it6 = list.iterator();
                while (true) {
                    if (it6.hasNext()) {
                        obj6 = it6.next();
                        if (((Triple) obj6).getFirst() == stroke) {
                            z6 = true;
                            continue;
                        } else {
                            z6 = false;
                            continue;
                        }
                        if (z6) {
                        }
                    } else {
                        obj6 = null;
                    }
                }
                Triple triple6 = (Triple) obj6;
                if (triple6 != null) {
                    f = (Float) triple6.getSecond();
                    break;
                }
                break;
            default:
                Log.e("Paint.Toolkit", "findStrokeSize, Unsupported Paint.Type: " + getMType());
                throw new IllegalArgumentException(" Unsupported Paint.Type!");
        }
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public final float getMAlpha() {
        return this.mAlpha;
    }

    public final float getMBlue() {
        return this.mBlue;
    }

    public final EraserType getMEraserType() {
        return this.mEraserType;
    }

    public final GeometryType getMGeometryType() {
        return this.mGeometryType;
    }

    public final float getMGreen() {
        return this.mGreen;
    }

    public final float getMRed() {
        return this.mRed;
    }

    public final float getMSize() {
        return this.mSize;
    }

    public final Type getMType() {
        return this.mType;
    }

    public final void setAlpha(float f) {
        this.mAlpha = f;
    }

    public final void setBlue(float f) {
        this.mBlue = f;
    }

    public final void setEraserType(int i) {
        EraserType.Companion.getClass();
        this.mEraserType = EraserType.values()[i];
    }

    public final void setGeometryType(int i) {
        GeometryType.Companion.getClass();
        this.mGeometryType = GeometryType.values()[i];
    }

    public final void setGreen(float f) {
        this.mGreen = f;
    }

    public final void setMAlpha(float f) {
        this.mAlpha = f;
    }

    public final void setMBlue(float f) {
        this.mBlue = f;
    }

    public final void setMEraserType(EraserType eraserType) {
        Intrinsics.checkNotNullParameter(eraserType, "<set-?>");
        this.mEraserType = eraserType;
    }

    public final void setMGeometryType(GeometryType geometryType) {
        Intrinsics.checkNotNullParameter(geometryType, "<set-?>");
        this.mGeometryType = geometryType;
    }

    public final void setMGreen(float f) {
        this.mGreen = f;
    }

    public final void setMRed(float f) {
        this.mRed = f;
    }

    public final void setMSize(float f) {
        this.mSize = f;
    }

    public final void setMType(Type type) {
        Intrinsics.checkNotNullParameter(type, "<set-?>");
        this.mType = type;
    }

    public final void setRed(float f) {
        this.mRed = f;
    }

    public final void setSize(float f) {
        this.mSize = f;
    }

    public final void setType(int i) {
        Type.Companion.getClass();
        this.mType = Type.values()[RangesKt.coerceAtMost(Type.ERASER.ordinal(), RangesKt.coerceAtLeast(i, 0))];
    }

    public final void setValue(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, MasterWatermarkJsonReader.ElementChild.PAINT);
        this.mType = paint.mType;
        this.mEraserType = paint.mEraserType;
        this.mGeometryType = paint.mGeometryType;
        setValue(paint.mSize, paint.mRed, paint.mGreen, paint.mBlue, paint.mAlpha);
    }

    public String toString() {
        return "type: " + this.mType + ", geometry type: " + this.mGeometryType + ", eraser type: " + this.mEraserType + ", size: " + this.mSize + ", color: " + this.mRed + ' ' + this.mGreen + ' ' + this.mBlue + ' ' + this.mAlpha;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public Paint(Type type, int i, float f, float f2, float f3, float f4) {
        this();
        Intrinsics.checkNotNullParameter(type, "type");
        this.mType = type;
        getSizeFormLevel(i);
        this.mRed = f;
        this.mGreen = f2;
        this.mBlue = f3;
        this.mAlpha = f4;
    }

    public final void setValue(float f, float f2, float f3, float f4, float f5) {
        this.mSize = RangesKt.coerceAtMost(1.0f, RangesKt.coerceAtLeast(f, 0.0f));
        this.mRed = RangesKt.coerceAtMost(1.0f, RangesKt.coerceAtLeast(f2, 0.0f));
        this.mGreen = RangesKt.coerceAtMost(1.0f, RangesKt.coerceAtLeast(f3, 0.0f));
        this.mBlue = RangesKt.coerceAtMost(1.0f, RangesKt.coerceAtLeast(f4, 0.0f));
        this.mAlpha = RangesKt.coerceAtMost(1.0f, RangesKt.coerceAtLeast(f5, 0.0f));
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public Paint(Type type, int i, float f, float f2, float f3, float f4, GeometryType geometryType) {
        this();
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(geometryType, "geometryType");
        this.mType = type;
        this.mGeometryType = geometryType;
        getSizeFormLevel(i);
        this.mRed = f;
        this.mGreen = f2;
        this.mBlue = f3;
        this.mAlpha = f4;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public Paint(Type type, EraserType eraserType, int i) {
        this();
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(eraserType, "eraserType");
        this.mType = type;
        getSizeFormLevel(i);
        this.mEraserType = eraserType;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public Paint(Type type) {
        this();
        Intrinsics.checkNotNullParameter(type, "type");
        this.mType = type;
    }
}
