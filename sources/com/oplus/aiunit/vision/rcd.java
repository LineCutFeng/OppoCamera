package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.RequiresApi;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.vfxsdk.common.AnimatorType;
import com.oplus.vfxsdk.common.COEData;
import com.oplus.vfxsdk.common.Layer;
import com.oplus.vfxsdk.common.RendPass;
import com.oplus.vfxsdk.common.Uniform;
import com.oplus.vfxsdk.common.UniformType;
import com.oplus.vfxsdk.common.a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: MultiPassShader.kt */
@RequiresApi(33)
@SourceDebugExtension({"SMAP\nMultiPassShader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiPassShader.kt\ncom/oplus/vfxsdk/rsview/MultiPassShader\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,108:1\n13374#2,3:109\n215#3,2:112\n215#3:114\n216#3:117\n288#4,2:115\n*S KotlinDebug\n*F\n+ 1 MultiPassShader.kt\ncom/oplus/vfxsdk/rsview/MultiPassShader\n*L\n31#1:109,3\n56#1:112,2\n66#1:114\n66#1:117\n69#1:115,2\n*E\n"})
/* loaded from: classes4.dex */
public final class rcd extends a8j {
    public final rcd m = this;
    public final HashMap<Integer, RuntimeShader> n = new HashMap<>();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rcd(COEData cOEData, e8j e8j) {
        super(cOEData, e8j);
        Intrinsics.checkNotNullParameter(cOEData, "coeData");
        Intrinsics.checkNotNullParameter(e8j, "options");
        HashMap<String, PorterDuff.Mode> hashMap = this.l;
        hashMap.put("770+771", PorterDuff.Mode.SRC_OVER);
        hashMap.put("1+1", PorterDuff.Mode.ADD);
        hashMap.put("1+769", PorterDuff.Mode.SCREEN);
        hashMap.put("774+0", PorterDuff.Mode.MULTIPLY);
        f();
        HashMap<Integer, HashMap<String, v93>> hashMap2 = this.d;
        for (Map.Entry<Integer, HashMap<String, v93>> entry : hashMap2.entrySet()) {
            entry.getKey().intValue();
            for (Map.Entry<String, v93> entry2 : entry.getValue().entrySet()) {
                entry2.getKey();
                v93 value = entry2.getValue();
                value.e = new b8j(value, this);
            }
        }
        l();
        Log.d(this.k, bic.a("initUniformMap passSize:", hashMap2.size()));
        a.e(this, new c8j(this));
        d(new d8j(this), null);
    }

    @Override // com.oplus.vfxsdk.common.e
    public final a getAnimator() {
        return this.m;
    }

    @RequiresApi(33)
    public final void l() {
        RendPass[] render;
        int i;
        int i2;
        int i3;
        String str;
        int i4;
        String str2;
        RuntimeShader runtimeShader;
        String str3;
        String str4;
        Shader.TileMode tileMode;
        Bitmap bitmap;
        List list;
        boolean z;
        String str5;
        String str6;
        String str7;
        StringBuilder sb;
        String str8;
        int i5;
        Regex regex;
        RuntimeShader runtimeShader2;
        String str9;
        RendPass rendPass;
        int i6;
        int i7;
        int i8;
        rcd rcd = this;
        StringBuilder sb2 = new StringBuilder();
        String str10 = rcd.k;
        sb2.append(str10);
        sb2.append("=>load start");
        String str11 = "VFX:COE_LOGGER";
        Log.i(str11, sb2.toString());
        COEData cOEData = rcd.f16214a;
        Intrinsics.checkNotNull(cOEData);
        Layer[] layers = cOEData.getLayers();
        if (layers != null) {
            int i9 = 0;
            Layer layer = (Layer) ArraysKt.getOrNull(layers, 0);
            if (!(layer == null || (render = layer.getRender()) == null)) {
                int length = render.length;
                int i10 = 0;
                boolean z2 = false;
                while (i9 < length) {
                    RendPass rendPass2 = render[i9];
                    int i11 = i10 + 1;
                    Log.i(str11, str10 + "=>translate start");
                    Intrinsics.checkNotNullParameter(rendPass2, "passData");
                    e8j e8j = rcd.j;
                    Intrinsics.checkNotNullParameter(e8j, "options");
                    Log.i(str10, str10 + "=>translate start");
                    if (!e8j.d || a8j.i(this) == PorterDuff.Mode.SRC_OVER) {
                        z2 = e8j.f3583a;
                    }
                    String fs = rendPass2.getFs();
                    Intrinsics.checkNotNullParameter(fs, "glsl");
                    Matcher matcher = Pattern.compile("void\\s+main\\s*\\(.*\\)\\s*\\{").matcher(fs);
                    Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
                    String str12 = "toString(...)";
                    if (matcher.find()) {
                        int end = matcher.end();
                        int i12 = 1;
                        i3 = length;
                        int i13 = end;
                        while (true) {
                            if (i12 <= 0) {
                                i = i9;
                                i2 = i11;
                                break;
                            }
                            i2 = i11;
                            if (i13 >= fs.length()) {
                                i = i9;
                                break;
                            }
                            char charAt = fs.charAt(i13);
                            if (charAt == '{') {
                                i12++;
                            } else if (charAt == '}') {
                                i12--;
                            }
                            i13++;
                            i11 = i2;
                            i9 = i9;
                        }
                        String substring = fs.substring(end, i13 - 1);
                        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                        String obj = StringsKt.trim((CharSequence) substring).toString();
                        StringBuilder sb3 = new StringBuilder("    runtimeShader_uv = (u_matResolution * vec3(FragCoord, 1.0)).xy / u_resolution.xy;\n    runtimeShader_FragCoord = vec4((u_matResolution * vec3(FragCoord, 1.0)).xy, 0.0, 1.0);\n    runtimeShader_FragCoord.y = u_resolution.y - runtimeShader_FragCoord.y; \n");
                        sb3.append(StringsKt.trim((CharSequence) obj).toString());
                        if (z2) {
                            sb3.append("\n    runtimeShader_FragColor.xyz *= runtimeShader_FragColor.a;\n");
                        }
                        sb3.append("\n    return runtimeShader_FragColor;\n");
                        String sb4 = sb3.toString();
                        Intrinsics.checkNotNullExpressionValue(sb4, str12);
                        str = new Regex("void\\s+main\\s*\\(.*\\)\\s*\\{").replace(StringsKt__StringsJVMKt.replace$default(fs, obj, sb4, false, 4, (Object) null), "vec4 main(vec2 FragCoord) {");
                    } else {
                        i = i9;
                        i3 = length;
                        i2 = i11;
                        str = "";
                    }
                    List<String> mutableList = CollectionsKt.toMutableList((Collection) StringsKt__StringsKt.lines(str));
                    StringBuilder sb5 = new StringBuilder();
                    Regex regex2 = new Regex("uniform\\s+mat3\\s+u_matResolution\\s*;");
                    Regex regex3 = new Regex("uniform\\s+vec2\\s+u_resolution\\s*;");
                    Regex regex4 = new Regex("uniform\\s+float\\s+u_time\\s*;");
                    int i14 = -1;
                    int i15 = 0;
                    boolean z3 = false;
                    boolean z4 = false;
                    boolean z5 = false;
                    int i16 = -1;
                    for (Iterator it = mutableList.iterator(); it.hasNext(); it = it) {
                        int i17 = i15 + 1;
                        String str13 = (String) it.next();
                        if (StringsKt__StringsJVMKt.startsWith$default(str13, "#version", false, 2, null)) {
                            i14 = i15;
                        } else if (StringsKt__StringsJVMKt.startsWith$default(str13, "precision", false, 2, null)) {
                            i16 = i15;
                        }
                        if (regex3.containsMatchIn(str13)) {
                            z3 = true;
                        }
                        if (regex4.containsMatchIn(str13)) {
                            z4 = true;
                        }
                        if (regex2.containsMatchIn(str13)) {
                            z5 = true;
                        }
                        i15 = i17;
                    }
                    if (i14 != -1) {
                        mutableList.set(i14, "// " + mutableList.get(i14) + "  // version directive is not needed in AGSL");
                    }
                    if (i16 != -1) {
                        mutableList.set(i16, "// " + mutableList.get(i16) + "  // precision directive is not needed in AGSL");
                    }
                    Regex regex5 = new Regex("uniform\\s+sampler2D\\s+(\\w+);");
                    int size = mutableList.size();
                    int i18 = 0;
                    while (i18 < size) {
                        if (regex5.containsMatchIn((CharSequence) mutableList.get(i18))) {
                            i8 = size;
                            MatchResult find$default = Regex.find$default(regex5, (CharSequence) mutableList.get(i18), 0, 2, null);
                            Intrinsics.checkNotNull(find$default);
                            String str14 = find$default.getGroupValues().get(1);
                            i7 = i10;
                            mutableList.set(i18, regex5.replace((CharSequence) mutableList.get(i18), k73.b("uniform shader ", str14, ";\nuniform vec2 ", str14, "_size;")));
                        } else {
                            i7 = i10;
                            i8 = size;
                        }
                        i18++;
                        size = i8;
                        i10 = i7;
                    }
                    if (!z3) {
                        i4 = 0;
                        mutableList.add(0, "uniform vec2 u_resolution;");
                    } else {
                        i4 = 0;
                    }
                    if (!z4) {
                        mutableList.add(i4, "uniform float u_time;");
                    }
                    if (!z5) {
                        mutableList.add(i4, "uniform mat3 u_matResolution;");
                    }
                    mutableList.add(i4, "vec4 runtimeShader_FragCoord;");
                    mutableList.add(i4, "vec2 runtimeShader_uv;");
                    mutableList.add(i4, "vec4 runtimeShader_FragColor;");
                    int size2 = mutableList.size();
                    for (int i19 = 0; i19 < size2; i19++) {
                        mutableList.set(i19, new Regex("gl_FragCoord").replace((CharSequence) mutableList.get(i19), "runtimeShader_FragCoord"));
                    }
                    Regex regex6 = new Regex("varying\\s+(vec\\d+)\\s+(\\w+);");
                    Regex regex7 = new Regex("//\\s*RuntimeShader_uv");
                    int size3 = mutableList.size();
                    int i20 = 0;
                    while (true) {
                        if (i20 >= size3) {
                            str2 = null;
                            break;
                        }
                        String str15 = (String) CollectionsKt.getOrNull(mutableList, i20 - 1);
                        regex7.containsMatchIn(String.valueOf(str15 != null ? StringsKt.trim((CharSequence) str15).toString() : null));
                        MatchResult matchEntire = regex6.matchEntire(StringsKt.trim((CharSequence) ((String) mutableList.get(i20))).toString());
                        if (matchEntire != null) {
                            str2 = matchEntire.getGroupValues().get(2);
                            mutableList.set(i20, "// " + mutableList.get(i20));
                            break;
                        }
                        i20++;
                    }
                    Regex regex8 = new Regex("texture2D\\s*\\((\\w+),\\s*([^\\)]+)\\)");
                    int size4 = mutableList.size();
                    int i21 = 0;
                    while (i21 < size4) {
                        if (regex8.containsMatchIn((CharSequence) mutableList.get(i21))) {
                            i6 = size4;
                            rendPass = rendPass2;
                            str9 = str10;
                            MatchResult find$default2 = Regex.find$default(regex8, (CharSequence) mutableList.get(i21), 0, 2, null);
                            Intrinsics.checkNotNull(find$default2);
                            String str16 = find$default2.getGroupValues().get(1);
                            StringBuilder sb6 = new StringBuilder();
                            sb6.append(str16);
                            runtimeShader2 = runtimeShader;
                            sb6.append(".eval(");
                            sb6.append(find$default2.getGroupValues().get(2));
                            sb6.append(" * ");
                            sb6.append(str16);
                            sb6.append("_size)");
                            mutableList.set(i21, regex8.replace((CharSequence) mutableList.get(i21), sb6.toString()));
                        } else {
                            str9 = str10;
                            rendPass = rendPass2;
                            i6 = size4;
                            runtimeShader2 = runtimeShader;
                        }
                        i21++;
                        size4 = i6;
                        rendPass2 = rendPass;
                        str10 = str9;
                        runtimeShader = runtimeShader2;
                    }
                    String str17 = "runtimeShader_uv";
                    if (str2 != null) {
                        Regex regex9 = new Regex(if3.a("\\b", str2, "\\b"));
                        int size5 = mutableList.size();
                        for (int i22 = 0; i22 < size5; i22++) {
                            mutableList.set(i22, regex9.replace((CharSequence) mutableList.get(i22), str17));
                        }
                    }
                    Regex regex10 = new Regex("\\bgl_FragColor\\b");
                    int size6 = mutableList.size();
                    int i23 = 0;
                    while (true) {
                        str3 = "runtimeShader_FragColor";
                        if (i23 >= size6) {
                            break;
                        }
                        mutableList.set(i23, regex10.replace((CharSequence) mutableList.get(i23), str3));
                        i23++;
                    }
                    Regex regex11 = new Regex("in\\s+(vec\\d+)\\s+(\\w+);");
                    int size7 = mutableList.size();
                    int i24 = 0;
                    while (true) {
                        if (i24 >= size7) {
                            str4 = null;
                            break;
                        }
                        String str18 = (String) CollectionsKt.getOrNull(mutableList, i24 - 1);
                        regex7.containsMatchIn(String.valueOf(str18 != null ? StringsKt.trim((CharSequence) str18).toString() : null));
                        MatchResult matchEntire2 = regex11.matchEntire(StringsKt.trim((CharSequence) ((String) mutableList.get(i24))).toString());
                        if (matchEntire2 != null) {
                            str4 = matchEntire2.getGroupValues().get(2);
                            mutableList.set(i24, "// " + mutableList.get(i24));
                            break;
                        }
                        i24++;
                    }
                    Regex regex12 = new Regex("texture\\s*\\(\\s*(\\w+)\\s*,\\s*([^,)]+)");
                    int size8 = mutableList.size();
                    int i25 = 0;
                    while (i25 < size8) {
                        if (regex12.containsMatchIn((CharSequence) mutableList.get(i25))) {
                            String str19 = (String) mutableList.get(i25);
                            regex = regex12;
                            i5 = size8;
                            str8 = str12;
                            Sequence findAll$default = Regex.findAll$default(new Regex("texture\\s*\\(\\s*(\\w+)\\s*,\\s*"), str19, 0, 2, null);
                            ArrayList arrayList = new ArrayList();
                            Iterator it2 = findAll$default.iterator();
                            while (it2.hasNext()) {
                                MatchResult matchResult = (MatchResult) it2.next();
                                int i26 = 1;
                                String obj2 = StringsKt.trim((CharSequence) matchResult.getGroupValues().get(1)).toString();
                                int intValue = matchResult.getRange().getEndInclusive().intValue() + 1;
                                int i27 = intValue;
                                while (i27 < str19.length() && i26 > 0) {
                                    char charAt2 = str19.charAt(i27);
                                    if (charAt2 == '(') {
                                        i26++;
                                    } else if (charAt2 == ')') {
                                        i26--;
                                    }
                                    i27++;
                                    str17 = str17;
                                }
                                if (i26 == 0) {
                                    String substring2 = str19.substring(intValue, i27 - 1);
                                    Intrinsics.checkNotNullExpressionValue(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                    arrayList.add(TuplesKt.to(obj2, StringsKt.trim((CharSequence) substring2).toString()));
                                }
                                it2 = it2;
                                sb5 = sb5;
                                str3 = str3;
                                str17 = str17;
                            }
                            str6 = str17;
                            sb = sb5;
                            str7 = str3;
                            Iterator it3 = arrayList.iterator();
                            while (it3.hasNext()) {
                                Pair pair = (Pair) it3.next();
                                String str20 = (String) pair.component1();
                                String str21 = (String) pair.component2();
                                System.out.println((Object) k03.b("Texture variable: ", str20, ", TexCoord variable: ", str21));
                                Regex regex13 = new Regex(k73.b("texture\\s*\\(\\s*", str20, "\\s*,\\s*", Regex.Companion.escape(str21), "\\s*\\)"));
                                if (e8j.e) {
                                    mutableList.set(i25, regex13.replace((CharSequence) mutableList.get(i25), str20 + ".eval((vec2(0.0,1.0)-(" + str21 + "))*vec2(-1.0,1.0) * " + str20 + "_size)"));
                                } else {
                                    mutableList.set(i25, regex13.replace((CharSequence) mutableList.get(i25), str20 + ".eval((" + str21 + ") * " + str20 + "_size)"));
                                }
                            }
                        } else {
                            str8 = str12;
                            str6 = str17;
                            sb = sb5;
                            regex = regex12;
                            i5 = size8;
                            str7 = str3;
                        }
                        i25++;
                        regex12 = regex;
                        size8 = i5;
                        str12 = str8;
                        sb5 = sb;
                        str3 = str7;
                        str17 = str6;
                    }
                    Regex regex14 = new Regex("textureSize\\s*\\(\\s*([a-zA-Z_]\\w*)\\s*,\\s*\\d+\\s*\\)\\s*(?:\\.([xy]{1,2}))?");
                    int size9 = mutableList.size();
                    for (int i28 = 0; i28 < size9; i28++) {
                        if (regex14.containsMatchIn((CharSequence) mutableList.get(i28))) {
                            MatchResult find$default3 = Regex.find$default(regex14, (CharSequence) mutableList.get(i28), 0, 2, null);
                            Intrinsics.checkNotNull(find$default3);
                            String str22 = find$default3.getGroupValues().get(1);
                            String str23 = (String) CollectionsKt.getOrNull(find$default3.getGroupValues(), 2);
                            if (str23 == null) {
                                str23 = "";
                            }
                            CharSequence charSequence = (CharSequence) mutableList.get(i28);
                            if (str23.length() > 0) {
                                str5 = ".".concat(str23);
                            } else {
                                str5 = "";
                            }
                            mutableList.set(i28, regex14.replace(charSequence, str22 + GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE + str5));
                        }
                    }
                    Regex regex15 = new Regex("out\\s+(vec4)\\s+(\\w+);");
                    int size10 = mutableList.size();
                    String str24 = null;
                    for (int i29 = 0; i29 < size10; i29++) {
                        MatchResult matchEntire3 = regex15.matchEntire(StringsKt.trim((CharSequence) ((String) mutableList.get(i29))).toString());
                        if (matchEntire3 != null && Intrinsics.areEqual(matchEntire3.getGroupValues().get(1), "vec4")) {
                            mutableList.set(i29, "// " + mutableList.get(i29));
                            str24 = matchEntire3.getGroupValues().get(2);
                        }
                    }
                    if (str4 != null) {
                        Regex regex16 = new Regex(if3.a("\\b", str4, "\\b"));
                        int size11 = mutableList.size();
                        for (int i30 = 0; i30 < size11; i30++) {
                            mutableList.set(i30, regex16.replace((CharSequence) mutableList.get(i30), str17));
                        }
                    }
                    if (str24 != null) {
                        int size12 = mutableList.size();
                        for (int i31 = 0; i31 < size12; i31++) {
                            mutableList.set(i31, new Regex(if3.a("\\b", str24, "\\b")).replace((CharSequence) mutableList.get(i31), str3));
                        }
                    }
                    for (String str25 : mutableList) {
                        sb5.append(str25);
                        sb5.append("\n");
                    }
                    String sb7 = sb5.toString();
                    Intrinsics.checkNotNullExpressionValue(sb7, str12);
                    runtimeShader = new RuntimeShader(sb7);
                    Log.i(str10, str10 + "=>translate end");
                    Set<String> keySet = rendPass2.getUniforms().keySet();
                    Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
                    for (String str26 : keySet) {
                        Uniform uniform = rendPass2.getUniforms().get(str26);
                        if (uniform != null) {
                            Log.i(str10, "Uniform name:" + uniform.getName() + ", type:" + uniform.getType() + ", value:" + uniform.getValue() + ", x:" + uniform.getX() + ", y:" + uniform.getY());
                            if (!Intrinsics.areEqual(uniform.getName(), "u_resolution")) {
                                if (uniform.getType() == UniformType.Texture) {
                                    if (uniform.getValue() != null) {
                                        Integer wrapMode = uniform.getWrapMode();
                                        if (wrapMode != null && wrapMode.intValue() == 10497) {
                                            tileMode = Shader.TileMode.REPEAT;
                                        } else if (wrapMode != null && wrapMode.intValue() == 33648) {
                                            tileMode = Shader.TileMode.MIRROR;
                                        } else if (wrapMode != null && wrapMode.intValue() == 33071) {
                                            tileMode = Shader.TileMode.CLAMP;
                                        } else if (wrapMode != null && wrapMode.intValue() == 33069) {
                                            tileMode = Shader.TileMode.DECAL;
                                        } else {
                                            tileMode = Shader.TileMode.REPEAT;
                                        }
                                        BitmapFactory.Options options = new BitmapFactory.Options();
                                        if (e8j.c) {
                                            options.inPreferredConfig = Bitmap.Config.HARDWARE;
                                            Log.d(str10, "create HardwareBitmap");
                                        }
                                        if (uniform.getValue() instanceof String) {
                                            Object value = uniform.getValue();
                                            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                                            List b = yj3.b(",", (String) value, 0);
                                            if (!b.isEmpty()) {
                                                ListIterator listIterator = b.listIterator(b.size());
                                                while (listIterator.hasPrevious()) {
                                                    if (((String) listIterator.previous()).length() == 0) {
                                                        z = true;
                                                        continue;
                                                    } else {
                                                        z = false;
                                                        continue;
                                                    }
                                                    if (!z) {
                                                        list = CollectionsKt.take(b, listIterator.nextIndex() + 1);
                                                        break;
                                                    }
                                                }
                                            }
                                            list = CollectionsKt.emptyList();
                                            byte[] decode = Base64.decode(((String[]) list.toArray(new String[0]))[1], 0);
                                            Intrinsics.checkNotNullExpressionValue(decode, "decode(...)");
                                            bitmap = BitmapFactory.decodeByteArray(decode, 0, decode.length, options);
                                        } else if (uniform.getValue() instanceof ByteBuffer) {
                                            Object value2 = uniform.getValue();
                                            Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type java.nio.ByteBuffer");
                                            ByteBuffer byteBuffer = (ByteBuffer) value2;
                                            bitmap = BitmapFactory.decodeByteArray(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity(), options);
                                        } else {
                                            bitmap = null;
                                        }
                                        if (bitmap != null) {
                                            if (e8j.b && uniform.getFlip()) {
                                                Intrinsics.checkNotNullParameter(bitmap, "oldBm");
                                                Matrix matrix = new Matrix();
                                                matrix.setScale(1.0f, -1.0f);
                                                matrix.postTranslate(0.0f, (float) (-bitmap.getHeight()));
                                                Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                                                Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
                                                bitmap.recycle();
                                                bitmap = createBitmap;
                                            }
                                            runtimeShader.setInputShader(uniform.getName(), new BitmapShader(bitmap, tileMode, tileMode));
                                            runtimeShader.setFloatUniform(eq.a(uniform.getName(), GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE), (float) bitmap.getWidth(), (float) bitmap.getHeight());
                                        }
                                    }
                                } else if (uniform.getType() == UniformType.Color || uniform.getType() == UniformType.Vec4) {
                                    runtimeShader.setFloatUniform(uniform.getName(), uniform.getX(), uniform.getY(), uniform.getZ(), uniform.getW());
                                } else if (uniform.getType() == UniformType.Vec3) {
                                    runtimeShader.setFloatUniform(uniform.getName(), uniform.getX(), uniform.getY(), uniform.getZ());
                                } else if (uniform.getType() == UniformType.Vec2) {
                                    runtimeShader.setFloatUniform(uniform.getName(), uniform.getX(), uniform.getY());
                                } else if (uniform.getType() == UniformType.Range) {
                                    if (uniform.getValue() instanceof Float) {
                                        String name = uniform.getName();
                                        Object value3 = uniform.getValue();
                                        Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.Float");
                                        runtimeShader.setFloatUniform(name, ((Float) value3).floatValue());
                                    }
                                } else if (uniform.getType() == UniformType.Float) {
                                    String name2 = uniform.getName();
                                    Object value4 = uniform.getValue();
                                    Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type kotlin.Float");
                                    runtimeShader.setFloatUniform(name2, ((Float) value4).floatValue());
                                } else if (uniform.getType() == UniformType.Int) {
                                    String name3 = uniform.getName();
                                    Object value5 = uniform.getValue();
                                    Intrinsics.checkNotNull(value5, "null cannot be cast to non-null type kotlin.Int");
                                    runtimeShader.setIntUniform(name3, ((Integer) value5).intValue());
                                }
                            }
                        }
                    }
                    z2 = false;
                    runtimeShader.setFloatUniform("u_matResolution", new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f});
                    Log.i(str10, str10 + "=>setUniform end");
                    this.n.put(Integer.valueOf(i10), runtimeShader);
                    i9 = i + 1;
                    rcd = this;
                    str10 = str10;
                    render = render;
                    str11 = str11;
                    length = i3;
                    i10 = i2;
                }
            }
        }
    }

    @Override // com.oplus.vfxsdk.common.a, com.oplus.vfxsdk.common.e
    public final void onTriger(String str, boolean z, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(str, "stateKey");
        super.onTriger(str, z, function0);
        Intrinsics.checkNotNullParameter(AnimatorType.Slot, "<set-?>");
    }
}
