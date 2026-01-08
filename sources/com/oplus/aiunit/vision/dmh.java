package com.oplus.aiunit.vision;

import android.content.ContentUris;
import android.net.Uri;
import android.provider.MediaStore;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PredecodeResourceKey.kt */
/* loaded from: classes9.dex */
public final class dmh extends sxi {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f3335a;
    public final String b;
    public final long c;
    public final int d;
    public final String e;
    public final Lazy f = LazyKt.lazy(new a(this));

    /* compiled from: PredecodeResourceKey.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<fue> {
        final /* synthetic */ dmh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(dmh dmh) {
            super(0);
            this.this$0 = dmh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final fue invoke() {
            fue fue;
            fue c = j45.c(this.this$0.f3335a, null);
            if (c != null) {
                return c;
            }
            Uri uri = this.this$0.f3335a;
            Uri uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            Intrinsics.checkNotNullExpressionValue(uri2, "EXTERNAL_CONTENT_URI");
            Intrinsics.checkNotNullParameter(uri, "<this>");
            Intrinsics.checkNotNullParameter(uri2, "prefix");
            boolean z = false;
            if (Intrinsics.areEqual(uri.getScheme(), uri2.getScheme()) && Intrinsics.areEqual(uri.getAuthority(), uri2.getAuthority())) {
                List<String> pathSegments = uri.getPathSegments();
                List<String> pathSegments2 = uri2.getPathSegments();
                if (pathSegments.size() >= pathSegments2.size()) {
                    int size = pathSegments2.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            z = true;
                            break;
                        } else if (!Intrinsics.areEqual(pathSegments.get(i), pathSegments2.get(i))) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            if (z) {
                fue = lxb.n0.d(ContentUris.parseId(uri));
                Intrinsics.checkNotNull(fue);
            } else {
                fue = uvb.q0.d(ContentUris.parseId(uri));
                Intrinsics.checkNotNull(fue);
            }
            return fue;
        }
    }

    public dmh(Uri uri, String str, long j, int i, String str2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.f3335a = uri;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = str2;
    }
}
