package com.oplus.aiunit.vision;

import com.coe.expr.internal.TokenType;
import java.math.BigDecimal;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Token.kt */
/* loaded from: classes5.dex */
public final class pim {

    /* renamed from: a  reason: collision with root package name */
    public final TokenType f8520a;
    public final String b;
    public final Object c;

    public pim(TokenType tokenType, String str, BigDecimal bigDecimal) {
        Intrinsics.checkNotNullParameter(tokenType, "type");
        Intrinsics.checkNotNullParameter(str, "lexeme");
        this.f8520a = tokenType;
        this.b = str;
        this.c = bigDecimal;
    }

    public final String toString() {
        return this.f8520a + ' ' + this.b + ' ' + this.c;
    }
}
