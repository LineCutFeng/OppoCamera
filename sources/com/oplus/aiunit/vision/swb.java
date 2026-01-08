package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LocalMediaResourceKey.kt */
@SourceDebugExtension({"SMAP\nLocalMediaResourceKey.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalMediaResourceKey.kt\ncom/oplus/gallery/framework/abilities/resourcing/key/LocalMediaResourceKey\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"})
/* loaded from: classes9.dex */
public final class swb extends sxi {

    /* renamed from: a  reason: collision with root package name */
    public final qwb f10117a;

    public swb(qwb qwb) {
        Intrinsics.checkNotNullParameter(qwb, "localMediaItem");
        this.f10117a = qwb;
    }

    public final Uri a() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(this.f10117a.e());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (Uri) obj;
    }

    public final long b() {
        return this.f10117a.p();
    }

    public final String c() {
        String w = this.f10117a.w();
        if (w == null) {
            return "";
        }
        return w;
    }

    public final int d() {
        return this.f10117a.F();
    }

    public final qwb e() {
        return this.f10117a;
    }

    public final String f() {
        String H = this.f10117a.H();
        if (H == null) {
            return "";
        }
        return H;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LocalMediaResourceKey(path=");
        qwb qwb = this.f10117a;
        sb.append(qwb.b);
        sb.append(",dateMod=");
        sb.append(b());
        sb.append("s,id=");
        sb.append(d());
        sb.append(",mimeType='");
        sb.append(f());
        sb.append("',size=");
        sb.append(qwb.x());
        sb.append(",wh=");
        sb.append(qwb.R());
        sb.append('x');
        sb.append(qwb.y());
        sb.append(",cloudWH=");
        sb.append(qwb.Q);
        sb.append('x');
        sb.append(qwb.R);
        sb.append(",cloudId=");
        sb.append(qwb.H);
        sb.append(",cloudGlobalId=");
        sb.append(qwb.G);
        sb.append(",MD5=");
        sb.append(qwb.O);
        sb.append(",cloudSize=");
        sb.append(qwb.P);
        sb.append(",isSupportCompressed=");
        return lg2.c(sb, qwb.S, ')');
    }
}
