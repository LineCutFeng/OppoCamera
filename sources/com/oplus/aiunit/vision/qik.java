package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedMediaResourceKey.kt */
@SourceDebugExtension({"SMAP\nSharedMediaResourceKey.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedMediaResourceKey.kt\ncom/oplus/gallery/framework/abilities/resourcing/key/SharedMediaResourceKey\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,54:1\n1#2:55\n*E\n"})
/* loaded from: classes9.dex */
public final class qik extends sxi {

    /* renamed from: a  reason: collision with root package name */
    public final nik f9008a;

    public qik(nik nik) {
        Intrinsics.checkNotNullParameter(nik, "sharedItem");
        this.f9008a = nik;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SharedMediaResourceKey(path=");
        nik nik = this.f9008a;
        sb.append(nik.b);
        sb.append(",dateModifiedInSecond=");
        sb.append(nik.m);
        sb.append(",mediaId=");
        sb.append(nik.g);
        sb.append(",mimeType='");
        String str = nik.o;
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append("',fileSize=");
        sb.append(nik.k);
        sb.append(",width=");
        sb.append(nik.x);
        sb.append(",height=");
        return kj1.a(sb, nik.y, ')');
    }
}
