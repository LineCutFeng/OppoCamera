package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.a54;
import com.oplus.aiunit.vision.k54;
import com.oplus.channel.client.utils.Constants;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Query.kt */
/* loaded from: classes8.dex */
public final class e54 implements m9i {

    /* renamed from: a  reason: collision with root package name */
    public final a54 f3546a;
    public final f54 c;
    public Function1<? super m9i, Unit> d;
    public final LinkedHashSet b = new LinkedHashSet();
    public final k54 e = new k54();

    public e54(a54 a54, a54.a aVar) {
        h6e h6e = new h6e();
        Intrinsics.checkNotNullParameter(a54, "queries");
        Intrinsics.checkNotNullParameter(aVar, "queryConfig");
        Intrinsics.checkNotNullParameter(h6e, "conditionChecker");
        this.f3546a = a54;
        LinkedHashSet linkedHashSet = aVar.f1792a;
        LinkedHashSet linkedHashSet2 = aVar.b;
        LinkedHashSet linkedHashSet3 = aVar.c;
        this.c = new f54(linkedHashSet, linkedHashSet2, linkedHashSet3);
        h6e.a(linkedHashSet, linkedHashSet2, linkedHashSet3);
    }

    @Override // com.oplus.aiunit.vision.m9i
    public final LinkedHashSet a() {
        return this.b;
    }

    public final void b(x44 x44) {
        Intrinsics.checkNotNullParameter(x44, Downloads.Impl.COLUMN_APP_DATA);
        Function1<? super m9i, Unit> function1 = this.d;
        if (function1 != null) {
            if (this.c.a(x44)) {
                LinkedHashSet linkedHashSet = this.b;
                linkedHashSet.add(x44);
                this.e.f6155a.invoke((k54.a) linkedHashSet, (LinkedHashSet) x44);
                function1.invoke(this);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void c(Function1<? super m9i, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        this.d = function1;
        this.b.clear();
        this.f3546a.b(this);
    }

    public final void d() {
        this.d = null;
        this.b.clear();
    }
}
