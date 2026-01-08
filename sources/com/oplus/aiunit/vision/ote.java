package com.oplus.aiunit.vision;

import com.coe.expr.ExpressionException;
import com.coe.expr.internal.TokenType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Parser.kt */
/* loaded from: classes5.dex */
public final class ote {

    /* renamed from: a  reason: collision with root package name */
    public final List<pim> f8220a;
    public int b;

    public ote(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "tokens");
        this.f8220a = arrayList;
    }

    public final cl7 a() {
        cl7 h = h();
        while (g(TokenType.PLUS, TokenType.MINUS)) {
            h = new s22(h, i(), h());
        }
        return h;
    }

    public final cl7 b() {
        cl7 f = f();
        while (g(TokenType.AMP_AMP)) {
            f = new r0c(f, i(), f());
        }
        return f;
    }

    public final cl7 c() {
        cl7 b = b();
        while (g(TokenType.BAR_BAR)) {
            b = new r0c(b, i(), b());
        }
        if (!g(TokenType.ASSIGN)) {
            return b;
        }
        cl7 c = c();
        if (b instanceof san) {
            return new p91(((san) b).f9829a, c);
        }
        throw new ExpressionException("Invalid assignment target");
    }

    public final boolean d(TokenType tokenType) {
        boolean z;
        int i = this.b;
        List<pim> list = this.f8220a;
        if (list.get(i).f8520a == TokenType.EOF) {
            z = true;
        } else {
            z = false;
        }
        if (!z && list.get(this.b).f8520a == tokenType) {
            return true;
        }
        return false;
    }

    public final cl7 e() {
        cl7 a2 = a();
        while (g(TokenType.GREATER, TokenType.GREATER_EQUAL, TokenType.LESS, TokenType.LESS_EQUAL)) {
            a2 = new s22(a2, i(), a());
        }
        return a2;
    }

    public final cl7 f() {
        cl7 e = e();
        while (g(TokenType.EQUAL_EQUAL, TokenType.NOT_EQUAL)) {
            e = new s22(e, i(), e());
        }
        return e;
    }

    public final boolean g(TokenType... tokenTypeArr) {
        boolean z = false;
        for (TokenType tokenType : tokenTypeArr) {
            if (d(tokenType)) {
                if (this.f8220a.get(this.b).f8520a == TokenType.EOF) {
                    z = true;
                }
                if (!z) {
                    this.b++;
                }
                i();
                return true;
            }
        }
        return false;
    }

    public final cl7 h() {
        cl7 j = j();
        while (g(TokenType.STAR, TokenType.SLASH, TokenType.MODULO)) {
            j = new s22(j, i(), j());
        }
        return j;
    }

    public final pim i() {
        return this.f8220a.get(this.b - 1);
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x009d  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00c0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.cl7 j() {
        /*
        // Method dump skipped, instructions count: 379
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ote.j():com.oplus.aiunit.vision.cl7");
    }
}
