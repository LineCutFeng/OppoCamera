package com.oplus.aiunit.vision;

import com.coe.expr.ExpressionException;
import com.coe.expr.internal.TokenType;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Evaluator.kt */
@SourceDebugExtension({"SMAP\nEvaluator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Evaluator.kt\ncom/coe/expr/internal/Evaluator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,157:1\n1549#2:158\n1620#2,3:159\n*S KotlinDebug\n*F\n+ 1 Evaluator.kt\ncom/coe/expr/internal/Evaluator\n*L\n96#1:158\n96#1:159,3\n*E\n"})
/* loaded from: classes5.dex */
public final class hc7 implements dl7<BigDecimal> {

    /* renamed from: a  reason: collision with root package name */
    public final MathContext f5016a;
    public final LinkedHashMap<String, BigDecimal> b = new LinkedHashMap<>();
    public final LinkedHashMap c = new LinkedHashMap();

    /* compiled from: Evaluator.kt */
    /* loaded from: classes5.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5017a;

        static {
            int[] iArr = new int[TokenType.values().length];
            try {
                iArr[TokenType.BAR_BAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TokenType.AMP_AMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TokenType.PLUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TokenType.MINUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TokenType.STAR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TokenType.SLASH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[TokenType.MODULO.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[TokenType.EXPONENT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[TokenType.EQUAL_EQUAL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[TokenType.NOT_EQUAL.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[TokenType.GREATER.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[TokenType.GREATER_EQUAL.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[TokenType.LESS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[TokenType.LESS_EQUAL.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[TokenType.SQUARE_ROOT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            f5017a = iArr;
        }
    }

    public hc7() {
        MathContext mathContext = MathContext.DECIMAL64;
        Intrinsics.checkNotNullExpressionValue(mathContext, "DECIMAL64");
        this.f5016a = mathContext;
    }

    public static BigDecimal l(boolean z) {
        BigDecimal bigDecimal;
        String str;
        if (z) {
            bigDecimal = BigDecimal.ONE;
            str = "ONE";
        } else {
            bigDecimal = BigDecimal.ZERO;
            str = "ZERO";
        }
        Intrinsics.checkNotNullExpressionValue(bigDecimal, str);
        return bigDecimal;
    }

    @Override // com.oplus.aiunit.vision.dl7
    public final BigDecimal a(p91 p91) {
        Intrinsics.checkNotNullParameter(p91, "expr");
        BigDecimal j = j(p91.b);
        String str = p91.f8389a.b;
        AbstractMap abstractMap = this.b;
        Pair pair = TuplesKt.to(str, j);
        abstractMap.put(pair.getFirst(), pair.getSecond());
        return j;
    }

    @Override // com.oplus.aiunit.vision.dl7
    public final BigDecimal b(dg9 dg9) {
        Intrinsics.checkNotNullParameter(dg9, "expr");
        return j(dg9.f3259a);
    }

    @Override // com.oplus.aiunit.vision.dl7
    public final BigDecimal c(san san) {
        Intrinsics.checkNotNullParameter(san, "expr");
        String str = san.f9829a.b;
        LinkedHashMap<String, BigDecimal> linkedHashMap = this.b;
        String lowerCase = str.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
        BigDecimal bigDecimal = linkedHashMap.get(lowerCase);
        if (bigDecimal != null) {
            return bigDecimal;
        }
        throw new ExpressionException(gc7.a("Undefined variable '", str, '\''));
    }

    @Override // com.oplus.aiunit.vision.dl7
    public final BigDecimal d(iob iob) {
        Intrinsics.checkNotNullParameter(iob, "expr");
        return iob.f5574a;
    }

    @Override // com.oplus.aiunit.vision.dl7
    public final BigDecimal e(pw2 pw2) {
        Intrinsics.checkNotNullParameter(pw2, "expr");
        String str = pw2.f8716a;
        LinkedHashMap linkedHashMap = this.c;
        String lowerCase = str.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
        yc8 yc8 = (yc8) linkedHashMap.get(lowerCase);
        if (yc8 != null) {
            List<cl7> list = pw2.b;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (cl7 cl7 : list) {
                arrayList.add(j(cl7));
            }
            return yc8.a(arrayList);
        }
        throw new ExpressionException(gc7.a("Undefined function '", str, '\''));
    }

    @Override // com.oplus.aiunit.vision.dl7
    public final BigDecimal f(r0c r0c) {
        Intrinsics.checkNotNullParameter(r0c, "expr");
        cl7 cl7 = r0c.f9225a;
        pim pim = r0c.b;
        int i = a.f5017a[pim.f8520a.ordinal()];
        cl7 cl72 = r0c.c;
        if (i != 1) {
            if (i != 2) {
                throw new ExpressionException(q15.a(new StringBuilder("Invalid logical operator '"), pim.b, '\''));
            } else if (!Intrinsics.areEqual(j(cl7), BigDecimal.ZERO)) {
                return l(!Intrinsics.areEqual(j(cl72), BigDecimal.ZERO));
            } else {
                BigDecimal bigDecimal = BigDecimal.ZERO;
                Intrinsics.checkNotNullExpressionValue(bigDecimal, "ZERO");
                return bigDecimal;
            }
        } else if (!(!Intrinsics.areEqual(j(cl7), BigDecimal.ZERO))) {
            return l(!Intrinsics.areEqual(j(cl72), BigDecimal.ZERO));
        } else {
            BigDecimal bigDecimal2 = BigDecimal.ONE;
            Intrinsics.checkNotNullExpressionValue(bigDecimal2, "ONE");
            return bigDecimal2;
        }
    }

    @Override // com.oplus.aiunit.vision.dl7
    public final BigDecimal g(s22 s22) {
        Intrinsics.checkNotNullParameter(s22, "expr");
        BigDecimal j = j(s22.f9730a);
        BigDecimal j2 = j(s22.c);
        pim pim = s22.b;
        int i = a.f5017a[pim.f8520a.ordinal()];
        MathContext mathContext = this.f5016a;
        boolean z = false;
        switch (i) {
            case 3:
                BigDecimal add = j.add(j2);
                Intrinsics.checkNotNullExpressionValue(add, "this.add(other)");
                return add;
            case 4:
                BigDecimal subtract = j.subtract(j2);
                Intrinsics.checkNotNullExpressionValue(subtract, "this.subtract(other)");
                return subtract;
            case 5:
                BigDecimal multiply = j.multiply(j2);
                Intrinsics.checkNotNullExpressionValue(multiply, "this.multiply(other)");
                return multiply;
            case 6:
                BigDecimal divide = j.divide(j2, mathContext);
                Intrinsics.checkNotNullExpressionValue(divide, "divide(...)");
                return divide;
            case 7:
                BigDecimal remainder = j.remainder(j2, mathContext);
                Intrinsics.checkNotNullExpressionValue(remainder, "remainder(...)");
                return remainder;
            case 8:
                return k(j, j2);
            case 9:
                return l(Intrinsics.areEqual(j, j2));
            case 10:
                return l(!Intrinsics.areEqual(j, j2));
            case 11:
                if (j.compareTo(j2) > 0) {
                    z = true;
                }
                return l(z);
            case 12:
                if (j.compareTo(j2) >= 0) {
                    z = true;
                }
                return l(z);
            case 13:
                if (j.compareTo(j2) < 0) {
                    z = true;
                }
                return l(z);
            case 14:
                if (j.compareTo(j2) <= 0) {
                    z = true;
                }
                return l(z);
            default:
                throw new ExpressionException(q15.a(new StringBuilder("Invalid binary operator '"), pim.b, '\''));
        }
    }

    @Override // com.oplus.aiunit.vision.dl7
    public final BigDecimal h(a4n a4n) {
        Intrinsics.checkNotNullParameter(a4n, "expr");
        BigDecimal j = j(a4n.b);
        int i = a.f5017a[a4n.f1784a.f8520a.ordinal()];
        if (i == 4) {
            BigDecimal negate = j.negate();
            Intrinsics.checkNotNull(negate);
            return negate;
        } else if (i == 15) {
            return k(j, new BigDecimal(0.5d));
        } else {
            throw new ExpressionException("Invalid unary operator");
        }
    }

    public final void i(String str, yc8 yc8) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(yc8, "function");
        LinkedHashMap linkedHashMap = this.c;
        String lowerCase = str.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
        Pair pair = TuplesKt.to(lowerCase, yc8);
        linkedHashMap.put(pair.getFirst(), pair.getSecond());
    }

    public final BigDecimal j(cl7 cl7) {
        Intrinsics.checkNotNullParameter(cl7, "expr");
        return (BigDecimal) cl7.a(this);
    }

    public final BigDecimal k(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        int signum = bigDecimal2.signum();
        BigDecimal valueOf = BigDecimal.valueOf((long) signum);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(this.toLong())");
        BigDecimal multiply = bigDecimal2.multiply(valueOf);
        Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
        BigDecimal remainder = multiply.remainder(BigDecimal.ONE);
        int intValueExact = multiply.subtract(remainder).intValueExact();
        MathContext mathContext = this.f5016a;
        BigDecimal multiply2 = bigDecimal.pow(intValueExact, mathContext).multiply(new BigDecimal(Math.pow(bigDecimal.doubleValue(), remainder.doubleValue())), mathContext);
        if (signum == -1) {
            multiply2 = BigDecimal.ONE.divide(multiply2, mathContext.getPrecision(), RoundingMode.HALF_UP);
        }
        Intrinsics.checkNotNull(multiply2);
        return multiply2;
    }
}
