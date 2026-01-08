package com.oplus.aiunit.vision;

import com.coe.expr.ExpressionException;
import com.coe.expr.internal.TokenType;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.NearFieldEvent;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import com.oplus.tbluniformeditor.plugins.pool.meta.profile.PluginConfig;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Typography;

/* compiled from: Expressions.kt */
/* loaded from: classes5.dex */
public final class gl7 {

    /* renamed from: a  reason: collision with root package name */
    public final hc7 f4625a;
    public final HashMap<String, cl7> b = new HashMap<>();

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class a extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() == 1) {
                return new BigDecimal(Math.cos(((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).doubleValue()));
            }
            throw new ExpressionException("cos requires one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class a0 extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() == 1) {
                return new BigDecimal(Math.asin(((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).doubleValue()));
            }
            throw new ExpressionException("asin requires one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class b extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() == 1) {
                return new BigDecimal(Math.cosh(((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).doubleValue()));
            }
            throw new ExpressionException("cosh requires one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class b0 extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() == 1) {
                return new BigDecimal(Math.log(Math.sqrt(Math.pow(((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).doubleValue(), (double) 2) + ((double) 1)) + ((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).doubleValue()));
            }
            throw new ExpressionException("asinh requires one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class c extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() == 1) {
                return new BigDecimal(Math.exp(((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).doubleValue()));
            }
            throw new ExpressionException("exp requires one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class c0 extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() == 1) {
                return new BigDecimal(Math.atan(((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).doubleValue()));
            }
            throw new ExpressionException("atan requires one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class d extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() == 1) {
                return new BigDecimal(Math.expm1(((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).doubleValue()));
            }
            throw new ExpressionException("expm1 requires one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class d0 extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() == 1) {
                double d = (double) 1;
                return new BigDecimal(Math.log((((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).doubleValue() + d) / (d - ((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).doubleValue())) * 0.5d);
            }
            throw new ExpressionException("atanh requires one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class e extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() == 1) {
                BigDecimal scale = ((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).setScale(0, RoundingMode.FLOOR);
                Intrinsics.checkNotNullExpressionValue(scale, "setScale(...)");
                return scale;
            }
            throw new ExpressionException("floor requires one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class e0 extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() == 1) {
                return new BigDecimal(Math.cbrt(((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).doubleValue()));
            }
            throw new ExpressionException("cbrt requires one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class f extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() == 1) {
                return new BigDecimal(Math.log(((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).doubleValue()));
            }
            throw new ExpressionException("ln requires one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class f0 extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() == 1) {
                BigDecimal scale = ((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).setScale(0, RoundingMode.CEILING);
                Intrinsics.checkNotNullExpressionValue(scale, "setScale(...)");
                return scale;
            }
            throw new ExpressionException("ceil requires one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class g extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() == 1) {
                return new BigDecimal(Math.log10(((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).doubleValue()));
            }
            throw new ExpressionException("log10 requires one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class h extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() == 1) {
                return new BigDecimal(Math.log(((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).doubleValue()) / Math.log(2.0d));
            }
            throw new ExpressionException("log2 requires one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class i extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() == 1) {
                return new BigDecimal(Math.log1p(((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).doubleValue()));
            }
            throw new ExpressionException("log1p requires one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class j extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            String str;
            BigDecimal bigDecimal;
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() == 1) {
                if (Intrinsics.areEqual(CollectionsKt.first((List<? extends Object>) arrayList), BigDecimal.ZERO)) {
                    bigDecimal = BigDecimal.ONE;
                    str = "ONE";
                } else {
                    bigDecimal = BigDecimal.ZERO;
                    str = "ZERO";
                }
                Intrinsics.checkNotNullExpressionValue(bigDecimal, str);
                return bigDecimal;
            }
            throw new ExpressionException("not requires one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class k extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() == 1) {
                BigDecimal abs = ((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).abs();
                Intrinsics.checkNotNullExpressionValue(abs, "abs(...)");
                return abs;
            }
            throw new ExpressionException("abs requires one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class l extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            int i = 0;
            if (CollectionsKt.listOf((Object[]) new Integer[]{1, 2}).contains(Integer.valueOf(arrayList.size()))) {
                BigDecimal bigDecimal = (BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList);
                if (arrayList.size() == 2) {
                    i = ((BigDecimal) CollectionsKt.last((List<? extends Object>) arrayList)).intValue();
                }
                BigDecimal scale = bigDecimal.setScale(i, RoundingMode.HALF_UP);
                Intrinsics.checkNotNullExpressionValue(scale, "setScale(...)");
                return scale;
            }
            throw new ExpressionException("round requires either one or two arguments");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class m extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() != 1) {
                throw new ExpressionException("sign requires one argument");
            } else if (((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).compareTo(BigDecimal.ZERO) > 0) {
                BigDecimal bigDecimal = BigDecimal.ONE;
                Intrinsics.checkNotNullExpressionValue(bigDecimal, "ONE");
                return bigDecimal;
            } else if (((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).compareTo(BigDecimal.ZERO) < 0) {
                return new BigDecimal(-1);
            } else {
                BigDecimal bigDecimal2 = BigDecimal.ZERO;
                Intrinsics.checkNotNullExpressionValue(bigDecimal2, "ZERO");
                return bigDecimal2;
            }
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class n extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() == 1) {
                return new BigDecimal(Math.sin(((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).doubleValue()));
            }
            throw new ExpressionException("sin requires one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class o extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() == 1) {
                return new BigDecimal(Math.sinh(((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).doubleValue()));
            }
            throw new ExpressionException("sinh requires one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class p extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() == 1) {
                return new BigDecimal(Math.sqrt(((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).doubleValue()));
            }
            throw new ExpressionException("sqrt requires one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class q extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() == 1) {
                return new BigDecimal(Math.tan(((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).doubleValue()));
            }
            throw new ExpressionException("tan requires one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class r extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() == 1) {
                return new BigDecimal(Math.tanh(((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).doubleValue()));
            }
            throw new ExpressionException("tanh requires one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class s extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() == 1) {
                BigDecimal scale = ((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).setScale(0, RoundingMode.DOWN);
                Intrinsics.checkNotNullExpressionValue(scale, "setScale(...)");
                return scale;
            }
            throw new ExpressionException("trunc requires one argument");
        }
    }

    /* compiled from: Expressions.kt */
    @SourceDebugExtension({"SMAP\nExpressions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Expressions.kt\ncom/coe/expr/Expressions$28\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,382:1\n2661#2,7:383\n*S KotlinDebug\n*F\n+ 1 Expressions.kt\ncom/coe/expr/Expressions$28\n*L\n223#1:383,7\n*E\n"})
    /* loaded from: classes5.dex */
    public static final class t extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    while (it.hasNext()) {
                        next = ((BigDecimal) next).add((BigDecimal) it.next());
                        Intrinsics.checkNotNullExpressionValue(next, "add(...)");
                    }
                    return (BigDecimal) next;
                }
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            throw new ExpressionException("sum requires at least one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class u extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (!arrayList.isEmpty()) {
                Comparable comparable = CollectionsKt___CollectionsKt.minOrNull((Iterable<? extends Comparable>) arrayList);
                Intrinsics.checkNotNull(comparable);
                return (BigDecimal) comparable;
            }
            throw new ExpressionException("min requires at least one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class v extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() == 1) {
                return new BigDecimal(Math.acos(((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).doubleValue()));
            }
            throw new ExpressionException("acos requires one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class w extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (!arrayList.isEmpty()) {
                Comparable comparable = CollectionsKt___CollectionsKt.maxOrNull((Iterable<? extends Comparable>) arrayList);
                Intrinsics.checkNotNull(comparable);
                return (BigDecimal) comparable;
            }
            throw new ExpressionException("max requires at least one argument");
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class x extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            BigDecimal bigDecimal = (BigDecimal) arrayList.get(1);
            BigDecimal bigDecimal2 = (BigDecimal) arrayList.get(2);
            if (!Intrinsics.areEqual((BigDecimal) arrayList.get(0), BigDecimal.ZERO)) {
                return bigDecimal;
            }
            return bigDecimal2;
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class y extends yc8 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gl7 f4626a;

        public y(gl7 gl7) {
            this.f4626a = gl7;
        }

        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            BigDecimal bigDecimal;
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.isEmpty() || ((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).compareTo(BigDecimal.ZERO) == 0) {
                bigDecimal = BigDecimal.ONE;
            } else {
                bigDecimal = (BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList);
            }
            BigDecimal multiply = new BigDecimal(Math.random()).multiply(bigDecimal);
            gl7 gl7 = this.f4626a;
            BigDecimal scale = multiply.setScale(gl7.f4625a.f5016a.getPrecision(), gl7.f4625a.f5016a.getRoundingMode());
            Intrinsics.checkNotNullExpressionValue(scale, "setScale(...)");
            return scale;
        }
    }

    /* compiled from: Expressions.kt */
    /* loaded from: classes5.dex */
    public static final class z extends yc8 {
        @Override // com.oplus.aiunit.vision.yc8
        public final BigDecimal a(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arguments");
            if (arrayList.size() == 1) {
                return new BigDecimal(Math.log(Math.sqrt(Math.pow(((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).doubleValue(), (double) 2) - ((double) 1)) + ((BigDecimal) CollectionsKt.first((List<? extends Object>) arrayList)).doubleValue()));
            }
            throw new ExpressionException("acosh requires one argument");
        }
    }

    public gl7() {
        hc7 hc7 = new hc7();
        this.f4625a = hc7;
        Intrinsics.checkNotNullParameter("pi", "name");
        a("pi", String.valueOf(3.141592653589793d));
        Intrinsics.checkNotNullParameter("e", "name");
        a("e", String.valueOf(2.718281828459045d));
        hc7.i("abs", new k());
        hc7.i("acos", new v());
        hc7.i("acosh", new z());
        hc7.i("asin", new a0());
        hc7.i("asinh", new b0());
        hc7.i("atan", new c0());
        hc7.i("atanh", new d0());
        hc7.i("cbrt", new e0());
        hc7.i("ceil", new f0());
        hc7.i("cos", new a());
        hc7.i("cosh", new b());
        hc7.i("exp", new c());
        hc7.i("expm1", new d());
        hc7.i(NearFieldEvent.BUNDLE_KEY_FLOOR, new e());
        hc7.i("ln", new f());
        hc7.i("log10", new g());
        hc7.i("log2", new h());
        hc7.i("log1p", new i());
        hc7.i("not", new j());
        hc7.i("round", new l());
        hc7.i(BuildHeader.SIGN, new m());
        hc7.i("sin", new n());
        hc7.i("sinh", new o());
        hc7.i("sqrt", new p());
        hc7.i("tan", new q());
        hc7.i("tanh", new r());
        hc7.i("trunc", new s());
        hc7.i("sum", new t());
        hc7.i(PluginConfig.XML_ATTR_MIN, new u());
        hc7.i(PluginConfig.XML_ATTR_MAX, new w());
        hc7.i("if", new x());
        hc7.i("random", new y(this));
    }

    public final void a(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "expression");
        cl7 b2 = b(str2);
        hc7 hc7 = this.f4625a;
        hc7.getClass();
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(b2, "expr");
        String lowerCase = str.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
        BigDecimal j2 = hc7.j(b2);
        AbstractMap abstractMap = hc7.b;
        Pair pair = TuplesKt.to(lowerCase, j2);
        abstractMap.put(pair.getFirst(), pair.getSecond());
    }

    public final cl7 b(String str) {
        boolean z2;
        boolean z3;
        boolean z4;
        TokenType tokenType;
        TokenType tokenType2;
        TokenType tokenType3;
        char c2;
        char c3;
        char c4;
        char c5;
        boolean z5;
        zej zej = new zej(str, this.f4625a.f5016a);
        while (true) {
            int i2 = zej.e;
            String str2 = zej.f12966a;
            boolean z6 = true;
            if (i2 >= str2.length()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                zej.d = zej.e;
                char b2 = zej.b();
                if (b2 == ' ' || b2 == '\r') {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3 && b2 != '\t') {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (!z4) {
                    if (b2 == '+') {
                        zej.a(TokenType.PLUS, null);
                    } else if (b2 == '-') {
                        zej.a(TokenType.MINUS, null);
                    } else if (b2 == '*') {
                        zej.a(TokenType.STAR, null);
                    } else if (b2 == '/') {
                        zej.a(TokenType.SLASH, null);
                    } else if (b2 == '%') {
                        zej.a(TokenType.MODULO, null);
                    } else if (b2 == '^') {
                        zej.a(TokenType.EXPONENT, null);
                    } else if (b2 == 8730) {
                        zej.a(TokenType.SQUARE_ROOT, null);
                    } else if (b2 == '=') {
                        if (zej.f('=')) {
                            tokenType = TokenType.EQUAL_EQUAL;
                        } else {
                            tokenType = TokenType.ASSIGN;
                        }
                        zej.a(tokenType, null);
                    } else if (b2 == '!') {
                        if (zej.f('=')) {
                            zej.a(TokenType.NOT_EQUAL, null);
                        } else {
                            ave.a(b2);
                            throw null;
                        }
                    } else if (b2 == '>') {
                        if (zej.f('=')) {
                            tokenType2 = TokenType.GREATER_EQUAL;
                        } else {
                            tokenType2 = TokenType.GREATER;
                        }
                        zej.a(tokenType2, null);
                    } else if (b2 == '<') {
                        if (zej.f('=')) {
                            tokenType3 = TokenType.LESS_EQUAL;
                        } else {
                            tokenType3 = TokenType.LESS;
                        }
                        zej.a(tokenType3, null);
                    } else if (b2 == '|') {
                        if (zej.f('|')) {
                            zej.a(TokenType.BAR_BAR, null);
                        } else {
                            ave.a(b2);
                            throw null;
                        }
                    } else if (b2 == '&') {
                        if (zej.f(Typography.amp)) {
                            zej.a(TokenType.AMP_AMP, null);
                        } else {
                            ave.a(b2);
                            throw null;
                        }
                    } else if (b2 == ',') {
                        zej.a(TokenType.COMMA, null);
                    } else if (b2 == '(') {
                        zej.a(TokenType.LEFT_PAREN, null);
                    } else if (b2 == ')') {
                        zej.a(TokenType.RIGHT_PAREN, null);
                    } else if (zej.d(b2)) {
                        while (zej.d(zej.g())) {
                            zej.b();
                        }
                        char g2 = zej.g();
                        int i3 = zej.e;
                        if (i3 > 0) {
                            c2 = str2.charAt(i3 - 1);
                        } else {
                            c2 = 0;
                        }
                        if (zej.e + 1 >= str2.length()) {
                            c3 = 0;
                        } else {
                            c3 = str2.charAt(zej.e + 1);
                        }
                        if (zej.e(g2, c2, c3)) {
                            zej.b();
                            while (true) {
                                char g3 = zej.g();
                                int i4 = zej.e;
                                if (i4 > 0) {
                                    c4 = str2.charAt(i4 - 1);
                                } else {
                                    c4 = 0;
                                }
                                if (zej.e + 1 >= str2.length()) {
                                    c5 = 0;
                                } else {
                                    c5 = str2.charAt(zej.e + 1);
                                }
                                if (!zej.e(g3, c4, c5)) {
                                    break;
                                }
                                zej.b();
                            }
                        }
                        String substring = str2.substring(zej.d, zej.e);
                        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                        zej.a(TokenType.NUMBER, new BigDecimal(substring, zej.b));
                    } else if (zej.c(b2)) {
                        while (true) {
                            char g4 = zej.g();
                            if (zej.c(g4) || zej.d(g4)) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (!z5) {
                                break;
                            }
                            zej.b();
                        }
                        zej.a(TokenType.IDENTIFIER, null);
                    } else {
                        ave.a(b2);
                        throw null;
                    }
                }
            } else {
                ArrayList arrayList = zej.c;
                TokenType tokenType4 = TokenType.EOF;
                arrayList.add(new pim(tokenType4, "", null));
                ote ote = new ote(arrayList);
                cl7 c6 = ote.c();
                int i5 = ote.b;
                List<pim> list = ote.f8220a;
                if (list.get(i5).f8520a != tokenType4) {
                    z6 = false;
                }
                if (z6) {
                    return c6;
                }
                throw new ExpressionException(q15.a(new StringBuilder("Expected end of expression, found '"), list.get(ote.b).b, '\''));
            }
        }
    }
}
