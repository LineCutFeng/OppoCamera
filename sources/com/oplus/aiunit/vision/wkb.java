package com.oplus.aiunit.vision;

import android.graphics.Color;
import android.view.animation.Interpolator;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.opmerge.OpMergeEffect;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import okhttp3.httpdns.IpInfo;

/* compiled from: LayerParser.java */
/* loaded from: classes.dex */
public final class wkb {

    /* renamed from: a  reason: collision with root package name */
    public static final JsonReader.a f11727a = JsonReader.a.a("nm", "ind", "refId", MapBundleKey.MapObjKey.OBJ_TYPE, "parent", "sw", "sh", "sc", "ks", TtmlNode.TAG_TT, "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", IpInfo.COLUMN_IP, OpMergeEffect.EFFECT_NAME, "tm", "cl", "hd");
    public static final JsonReader.a b = JsonReader.a.a("d", com.baidu.mapauto.auth.net.a.b);
    public static final JsonReader.a c = JsonReader.a.a("nm");

    /* compiled from: LayerParser.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11728a;

        static {
            int[] iArr = new int[Layer.MatteType.values().length];
            f11728a = iArr;
            try {
                iArr[Layer.MatteType.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11728a[Layer.MatteType.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:211:0x031c */
    /* JADX DEBUG: Multi-variable search result rejected for r6v10, resolved type: com.oplus.aiunit.vision.hw0 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v11, resolved type: com.oplus.aiunit.vision.hw0 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v29, resolved type: com.airbnb.lottie.model.content.Mask$MaskMode */
    /* JADX DEBUG: Multi-variable search result rejected for r6v12, resolved type: com.oplus.aiunit.vision.hw0 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v13, resolved type: com.oplus.aiunit.vision.hw0 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v31, resolved type: com.airbnb.lottie.model.content.Mask$MaskMode */
    /* JADX DEBUG: Multi-variable search result rejected for r4v46, resolved type: com.airbnb.lottie.model.content.Mask$MaskMode */
    /* JADX DEBUG: Multi-variable search result rejected for r4v47, resolved type: com.airbnb.lottie.model.content.Mask$MaskMode */
    /* JADX DEBUG: Multi-variable search result rejected for r4v54, resolved type: com.airbnb.lottie.model.content.Mask$MaskMode */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    public static Layer a(com.airbnb.lottie.parser.moshi.a aVar, y0c y0c) {
        String str;
        ArrayList arrayList;
        Layer.LayerType layerType;
        boolean z;
        String str2;
        String str3;
        Layer.LayerType layerType2;
        boolean z2;
        char c2;
        Layer.LayerType layerType3;
        String str4;
        uv0 uv0;
        y0c y0c2 = y0c;
        Layer.MatteType matteType = Layer.MatteType.NONE;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        aVar.c();
        Float valueOf = Float.valueOf(1.0f);
        Float valueOf2 = Float.valueOf(0.0f);
        boolean z3 = false;
        Layer.MatteType matteType2 = matteType;
        float f = 1.0f;
        long j = 0;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        boolean z4 = false;
        float f2 = 0.0f;
        float f3 = 0.0f;
        long j2 = -1;
        String str5 = null;
        Layer.LayerType layerType4 = null;
        String str6 = null;
        rw0 rw0 = null;
        lw0 lw0 = null;
        nw0 nw0 = null;
        uv0 uv02 = null;
        com.airbnb.lottie.parser.moshi.a aVar2 = aVar;
        String str7 = "UNSET";
        float f4 = 0.0f;
        while (aVar.n()) {
            int i6 = 1;
            switch (aVar2.U0(f11727a)) {
                case 0:
                    str2 = str5;
                    layerType = layerType4;
                    z = z3;
                    str7 = aVar.n0();
                    aVar2 = aVar;
                    str5 = str2;
                    z3 = z;
                    layerType4 = layerType;
                case 1:
                    str2 = str5;
                    layerType = layerType4;
                    z = z3;
                    j = (long) aVar.X();
                    aVar2 = aVar;
                    str5 = str2;
                    z3 = z;
                    layerType4 = layerType;
                case 2:
                    str2 = str5;
                    layerType = layerType4;
                    z = z3;
                    str6 = aVar.n0();
                    aVar2 = aVar;
                    str5 = str2;
                    z3 = z;
                    layerType4 = layerType;
                case 3:
                    str2 = str5;
                    z = z3;
                    int X = aVar.X();
                    Layer.LayerType layerType5 = Layer.LayerType.UNKNOWN;
                    layerType = X < layerType5.ordinal() ? Layer.LayerType.values()[X] : layerType5;
                    aVar2 = aVar;
                    str5 = str2;
                    z3 = z;
                    layerType4 = layerType;
                case 4:
                    layerType = layerType4;
                    z = z3;
                    j2 = (long) aVar.X();
                    str5 = str5;
                    aVar2 = aVar;
                    z3 = z;
                    layerType4 = layerType;
                case 5:
                    str3 = str5;
                    layerType2 = layerType4;
                    z2 = z3;
                    i = (int) (q9n.c() * ((float) aVar.X()));
                    aVar2 = aVar;
                    z3 = z2;
                    layerType4 = layerType2;
                    str5 = str3;
                case 6:
                    str3 = str5;
                    layerType2 = layerType4;
                    z2 = z3;
                    i2 = (int) (q9n.c() * ((float) aVar.X()));
                    aVar2 = aVar;
                    z3 = z2;
                    layerType4 = layerType2;
                    str5 = str3;
                case 7:
                    str2 = str5;
                    layerType = layerType4;
                    z = z3;
                    i3 = Color.parseColor(aVar.n0());
                    aVar2 = aVar;
                    str5 = str2;
                    z3 = z;
                    layerType4 = layerType;
                case 8:
                    str2 = str5;
                    layerType = layerType4;
                    z = z3;
                    rw0 = tw0.a(aVar, y0c);
                    aVar2 = aVar;
                    str5 = str2;
                    z3 = z;
                    layerType4 = layerType;
                case 9:
                    str2 = str5;
                    layerType = layerType4;
                    z = z3;
                    int X2 = aVar.X();
                    if (X2 >= Layer.MatteType.values().length) {
                        y0c2.a("Unsupported matte type: " + X2);
                    } else {
                        matteType2 = Layer.MatteType.values()[X2];
                        int i7 = a.f11728a[matteType2.ordinal()];
                        if (i7 == 1) {
                            y0c2.a("Unsupported matte type: Luma");
                        } else if (i7 == 2) {
                            y0c2.a("Unsupported matte type: Luma Inverted");
                        }
                        y0c2.o++;
                    }
                    aVar2 = aVar;
                    str5 = str2;
                    z3 = z;
                    layerType4 = layerType;
                case 10:
                    str2 = str5;
                    yv0 yv0 = null;
                    aVar.a();
                    while (aVar.n()) {
                        aVar.c();
                        yv0 yv02 = yv0;
                        hw0 hw0 = yv02;
                        boolean z5 = false;
                        Mask.MaskMode maskMode = yv02;
                        while (aVar.n()) {
                            String e3 = aVar.e3();
                            e3.getClass();
                            char c3 = 65535;
                            switch (e3.hashCode()) {
                                case 111:
                                    if (e3.equals("o")) {
                                        c2 = 0;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case 3588:
                                    if (e3.equals("pt")) {
                                        c2 = 1;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case 104433:
                                    if (e3.equals("inv")) {
                                        c2 = 2;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case 3357091:
                                    if (e3.equals(RequestParamConstant.RSP_KEY_MODE)) {
                                        c2 = 3;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                default:
                                    c2 = 65535;
                                    break;
                            }
                            switch (c2) {
                                case 0:
                                    layerType3 = layerType4;
                                    yv0 = s58.J(aVar, y0c);
                                    break;
                                case 1:
                                    layerType3 = layerType4;
                                    hw0 = new hw0(lfb.a(aVar, y0c2, q9n.c(), f5k.f4000a, false));
                                    break;
                                case 2:
                                    z5 = aVar.s();
                                    maskMode = maskMode;
                                    layerType3 = layerType4;
                                    break;
                                case 3:
                                    String n0 = aVar.n0();
                                    n0.getClass();
                                    switch (n0.hashCode()) {
                                        case 97:
                                            if (n0.equals(com.baidu.mapauto.auth.net.a.b)) {
                                                c3 = 0;
                                                break;
                                            }
                                            break;
                                        case 105:
                                            if (n0.equals("i")) {
                                                c3 = 1;
                                                break;
                                            }
                                            break;
                                        case 110:
                                            if (n0.equals("n")) {
                                                c3 = 2;
                                                break;
                                            }
                                            break;
                                        case 115:
                                            if (n0.equals("s")) {
                                                c3 = 3;
                                                break;
                                            }
                                            break;
                                    }
                                    switch (c3) {
                                        case 0:
                                            maskMode = Mask.MaskMode.MASK_MODE_ADD;
                                            break;
                                        case 1:
                                            y0c2.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                            maskMode = Mask.MaskMode.MASK_MODE_INTERSECT;
                                            break;
                                        case 2:
                                            maskMode = Mask.MaskMode.MASK_MODE_NONE;
                                            break;
                                        case 3:
                                            maskMode = Mask.MaskMode.MASK_MODE_SUBTRACT;
                                            break;
                                        default:
                                            p0c.b("Unknown mask mode " + e3 + ". Defaulting to Add.");
                                            maskMode = Mask.MaskMode.MASK_MODE_ADD;
                                            break;
                                    }
                                    layerType3 = layerType4;
                                    break;
                                default:
                                    aVar.a1();
                                    maskMode = maskMode;
                                    layerType3 = layerType4;
                                    break;
                            }
                            layerType4 = layerType3;
                            maskMode = maskMode;
                        }
                        aVar.m();
                        arrayList2.add(new Mask(maskMode, hw0, yv0, z5));
                        layerType4 = layerType4;
                        yv0 = null;
                    }
                    layerType = layerType4;
                    z = false;
                    y0c2.o += arrayList2.size();
                    aVar.k();
                    aVar2 = aVar;
                    str5 = str2;
                    z3 = z;
                    layerType4 = layerType;
                case 11:
                    str2 = str5;
                    aVar.a();
                    while (aVar.n()) {
                        ys4 a2 = at4.a(aVar, y0c);
                        if (a2 != null) {
                            arrayList3.add(a2);
                        }
                    }
                    aVar.k();
                    layerType = layerType4;
                    z = false;
                    aVar2 = aVar;
                    str5 = str2;
                    z3 = z;
                    layerType4 = layerType;
                case 12:
                    aVar.c();
                    while (aVar.n()) {
                        int U0 = aVar2.U0(b);
                        if (U0 == 0) {
                            str4 = str5;
                            lw0 = new lw0(lfb.a(aVar2, y0c2, 1.0f, oq5.f8165a, false));
                        } else if (U0 != i6) {
                            aVar.Y0();
                            aVar.a1();
                        } else {
                            aVar.a();
                            if (aVar.n()) {
                                JsonReader.a aVar3 = pw0.f8714a;
                                aVar.c();
                                nw0 nw02 = null;
                                while (aVar.n()) {
                                    if (aVar2.U0(pw0.f8714a) != 0) {
                                        aVar.Y0();
                                        aVar.a1();
                                    } else {
                                        aVar.c();
                                        uv0 uv03 = null;
                                        uv0 uv04 = null;
                                        rv0 rv0 = null;
                                        rv0 rv02 = null;
                                        while (aVar.n()) {
                                            int U02 = aVar2.U0(pw0.b);
                                            sk4 sk4 = sk4.f9964a;
                                            if (U02 == 0) {
                                                uv0 = uv04;
                                                rv0 = new rv0(lfb.a(aVar, y0c2, 1.0f, sk4, false));
                                            } else if (U02 != i6) {
                                                if (U02 == 2) {
                                                    uv03 = s58.I(aVar2, y0c2, true);
                                                } else if (U02 != 3) {
                                                    aVar.Y0();
                                                    aVar.a1();
                                                    uv0 = uv04;
                                                } else {
                                                    uv04 = s58.I(aVar2, y0c2, true);
                                                }
                                                str5 = str5;
                                                i6 = 1;
                                            } else {
                                                rv02 = new rv0(lfb.a(aVar, y0c2, 1.0f, sk4, false));
                                                uv0 = uv04;
                                            }
                                            uv04 = uv0;
                                            str5 = str5;
                                            i6 = 1;
                                        }
                                        aVar.m();
                                        nw02 = new nw0(rv0, rv02, uv03, uv04);
                                        str5 = str5;
                                        i6 = 1;
                                    }
                                }
                                str4 = str5;
                                aVar.m();
                                if (nw02 == null) {
                                    nw0 = new nw0(null, null, null, null);
                                } else {
                                    nw0 = nw02;
                                }
                            } else {
                                str4 = str5;
                            }
                            while (aVar.n()) {
                                aVar.a1();
                            }
                            aVar.k();
                        }
                        str5 = str4;
                        i6 = 1;
                    }
                    aVar.m();
                    layerType = layerType4;
                    str5 = str5;
                    z = false;
                    z3 = z;
                    layerType4 = layerType;
                case 13:
                    aVar.a();
                    ArrayList arrayList4 = new ArrayList();
                    while (aVar.n()) {
                        aVar.c();
                        while (aVar.n()) {
                            if (aVar2.U0(c) != 0) {
                                aVar.Y0();
                                aVar.a1();
                            } else {
                                arrayList4.add(aVar.n0());
                            }
                        }
                        aVar.m();
                    }
                    aVar.k();
                    y0c2 = y0c;
                    y0c2.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList4);
                    str2 = str5;
                    layerType = layerType4;
                    z = false;
                    aVar2 = aVar;
                    str5 = str2;
                    z3 = z;
                    layerType4 = layerType;
                case 14:
                    y0c2 = y0c;
                    f = (float) aVar.Q();
                    layerType = layerType4;
                    z = false;
                    z3 = z;
                    layerType4 = layerType;
                case 15:
                    y0c2 = y0c;
                    f3 = (float) aVar.Q();
                    layerType = layerType4;
                    z = false;
                    z3 = z;
                    layerType4 = layerType;
                case 16:
                    i4 = (int) (q9n.c() * ((float) aVar.X()));
                    layerType = layerType4;
                    z = z3;
                    z3 = z;
                    layerType4 = layerType;
                case 17:
                    i5 = (int) (q9n.c() * ((float) aVar.X()));
                    layerType = layerType4;
                    z = z3;
                    z3 = z;
                    layerType4 = layerType;
                case 18:
                    f2 = (float) aVar.Q();
                    layerType = layerType4;
                    z = z3;
                    z3 = z;
                    layerType4 = layerType;
                case 19:
                    f4 = (float) aVar.Q();
                    layerType = layerType4;
                    z = z3;
                    z3 = z;
                    layerType4 = layerType;
                case 20:
                    uv02 = s58.I(aVar2, y0c2, z3);
                    layerType = layerType4;
                    z = z3;
                    z3 = z;
                    layerType4 = layerType;
                case 21:
                    str5 = aVar.n0();
                    layerType = layerType4;
                    z = z3;
                    z3 = z;
                    layerType4 = layerType;
                case 22:
                    z4 = aVar.s();
                    layerType = layerType4;
                    z = z3;
                    z3 = z;
                    layerType4 = layerType;
                default:
                    str2 = str5;
                    layerType = layerType4;
                    z = z3;
                    aVar.Y0();
                    aVar.a1();
                    aVar2 = aVar;
                    str5 = str2;
                    z3 = z;
                    layerType4 = layerType;
            }
        }
        aVar.m();
        float f5 = f2 / f;
        float f6 = f4 / f;
        ArrayList arrayList5 = new ArrayList();
        if (f5 > 0.0f) {
            str = str5;
            arrayList = arrayList2;
            arrayList5.add(new ffb(y0c, valueOf2, valueOf2, (Interpolator) null, 0.0f, Float.valueOf(f5)));
        } else {
            arrayList = arrayList2;
            str = str5;
        }
        if (f6 <= 0.0f) {
            f6 = y0c2.l;
        }
        arrayList5.add(new ffb(y0c, valueOf, valueOf, (Interpolator) null, f5, Float.valueOf(f6)));
        arrayList5.add(new ffb(y0c, valueOf2, valueOf2, (Interpolator) null, f6, Float.valueOf(Float.MAX_VALUE)));
        if (str7.endsWith(".ai") || "ai".equals(str)) {
            y0c2.a("Convert your Illustrator layers to shape layers.");
        }
        return new Layer(arrayList3, y0c, str7, j, layerType4, j2, str6, arrayList, rw0, i, i2, i3, f, f3, i4, i5, lw0, nw0, arrayList5, matteType2, uv02, z4);
    }
}
