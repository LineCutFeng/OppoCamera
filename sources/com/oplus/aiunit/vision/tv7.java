package com.oplus.aiunit.vision;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FilePathSourceImpl.kt */
/* loaded from: classes9.dex */
public final class tv7 implements t85 {

    /* renamed from: a  reason: collision with root package name */
    public final String f10543a;
    public final File b;
    public final Lazy c = LazyKt.lazy(new a(this));

    /* compiled from: FilePathSourceImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Long> {
        final /* synthetic */ tv7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(tv7 tv7) {
            super(0);
            this.this$0 = tv7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            long j;
            if (!new File(this.this$0.f10543a).exists()) {
                j = 0;
            } else {
                j = new File(this.this$0.f10543a).length();
            }
            return Long.valueOf(j);
        }
    }

    public tv7(String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        this.f10543a = str;
        this.b = new File(str);
    }

    @Override // com.oplus.aiunit.vision.t85
    public final InputStream a() {
        if (!this.b.exists()) {
            return null;
        }
        return new FileInputStream(this.f10543a);
    }

    @Override // com.oplus.aiunit.vision.t85
    public final long b() {
        return ((Number) this.c.getValue()).longValue();
    }
}
