package com.oplus.gallery.olive_decoder_android.source;

import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.t85;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes9.dex */
public final class a implements t85 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14263a;
    public final Uri b;
    public final Lazy c = LazyKt.lazy(new C0828a(this));

    /* renamed from: com.oplus.gallery.olive_decoder_android.source.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0828a extends Lambda implements Function0<Long> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ a f14264a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0828a(a aVar) {
            super(0);
            this.f14264a = aVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public Long invoke() {
            long available;
            InputStream openInputStream = this.f14264a.f14263a.getContentResolver().openInputStream(this.f14264a.b);
            if (openInputStream == null) {
                available = 0;
            } else {
                try {
                    available = (long) openInputStream.available();
                    th = null;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            return Long.valueOf(available);
        }
    }

    public a(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.f14263a = context;
        this.b = uri;
    }

    @Override // com.oplus.aiunit.vision.t85
    public final InputStream a() {
        return this.f14263a.getContentResolver().openInputStream(this.b);
    }

    @Override // com.oplus.aiunit.vision.t85
    public final long b() {
        return ((Number) this.c.getValue()).longValue();
    }
}
