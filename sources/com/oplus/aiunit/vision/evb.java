package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LocalColumnsCvsBuilder.kt */
@SourceDebugExtension({"SMAP\nLocalColumnsCvsBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalColumnsCvsBuilder.kt\ncom/oplus/gallery/foundation/database/builder/LocalColumnsCvsBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,146:1\n1#2:147\n*E\n"})
/* loaded from: classes9.dex */
public final class evb {

    /* renamed from: a  reason: collision with root package name */
    public final ContentValues f3859a = new ContentValues();

    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        this.f3859a.put("_data", str);
    }
}
