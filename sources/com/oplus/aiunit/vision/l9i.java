package com.oplus.aiunit.vision;

import java.math.BigInteger;

/* compiled from: QuadraticResidue.java */
/* loaded from: classes.dex */
public final class l9i {

    /* renamed from: a  reason: collision with root package name */
    public BigInteger f6671a;
    public BigInteger b;
    public BigInteger c;

    /* compiled from: QuadraticResidue.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final BigInteger f6672a;
        public final BigInteger b;

        public a(BigInteger bigInteger, BigInteger bigInteger2) {
            this.f6672a = bigInteger;
            this.b = bigInteger2;
        }
    }

    public static BigInteger a(BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger mod = bigInteger.mod(bigInteger2).add(bigInteger2).mod(bigInteger2);
        BigInteger bigInteger3 = BigInteger.ONE;
        BigInteger divide = bigInteger2.subtract(bigInteger3).divide(BigInteger.valueOf(2));
        BigInteger mod2 = mod.mod(bigInteger2);
        while (true) {
            BigInteger bigInteger4 = BigInteger.ZERO;
            if (divide.compareTo(bigInteger4) == 0) {
                return bigInteger3;
            }
            if (divide.and(BigInteger.ONE).compareTo(bigInteger4) != 0) {
                bigInteger3 = bigInteger3.multiply(mod2).mod(bigInteger2);
            }
            mod2 = mod2.multiply(mod2).mod(bigInteger2);
            divide = divide.shiftRight(1);
        }
    }

    public final a b(a aVar, a aVar2) {
        BigInteger bigInteger = this.f6671a;
        BigInteger subtract = bigInteger.multiply(bigInteger).subtract(this.c);
        BigInteger multiply = aVar.f6672a.multiply(aVar2.f6672a);
        BigInteger bigInteger2 = aVar.b;
        BigInteger bigInteger3 = aVar2.b;
        return new a(multiply.add(bigInteger2.multiply(bigInteger3).mod(this.b).multiply(subtract)).mod(this.b), bigInteger2.multiply(aVar2.f6672a).add(aVar.f6672a.multiply(bigInteger3)).mod(this.b));
    }
}
