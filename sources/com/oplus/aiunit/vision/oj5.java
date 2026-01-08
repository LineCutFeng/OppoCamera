package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.IOUtils;

/* compiled from: Dir.kt */
@SourceDebugExtension({"SMAP\nDir.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Dir.kt\ncom/oplus/gallery/standard_lib/file/Dir\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,154:1\n1#2:155\n*E\n"})
/* loaded from: classes10.dex */
public final class oj5 {
    public static final oj5 e = new oj5("DCIM");
    public static final oj5 f = new oj5("Imported");
    public static final oj5 g = new oj5("Download");
    public static final oj5 h = new oj5("Pictures");
    public static final oj5 i = new oj5("DCIM/Camera");
    public static final oj5 j = new oj5("DCIM/Camera/Cshot");
    public static final oj5 k = new oj5("DCIM/MyAlbums");
    public static final oj5 l = new oj5("Pictures/MyCollections");
    public static final oj5 m = new oj5("DCIM/Screenshots");
    public static final oj5 n = new oj5("DCIM/ShareAlbum");
    public static final oj5 o = new oj5("Pictures/OcrScanner");

    /* renamed from: a  reason: collision with root package name */
    public final String f8082a;
    public final Lazy b = LazyKt.lazy(new a(this));
    public final Lazy c = LazyKt.lazy(new b(this));
    public final Lazy d = LazyKt.lazy(new c(this));

    /* compiled from: Dir.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ oj5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(oj5 oj5) {
            super(0);
            this.this$0 = oj5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "/" + this.this$0.f8082a;
        }
    }

    /* compiled from: Dir.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ oj5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(oj5 oj5) {
            super(0);
            this.this$0 = oj5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String lowerCase = this.this$0.c().toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
    }

    /* compiled from: Dir.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ oj5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(oj5 oj5) {
            super(0);
            this.this$0 = oj5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return q15.a(new StringBuilder(), this.this$0.f8082a, IOUtils.DIR_SEPARATOR_UNIX);
        }
    }

    public oj5(String str) {
        Intrinsics.checkNotNullParameter(str, "dirPath");
        this.f8082a = str;
    }

    public final String a(String str) {
        Intrinsics.checkNotNullParameter(str, "root");
        return str + IOUtils.DIR_SEPARATOR_UNIX + f();
    }

    public final String b(String str) {
        Intrinsics.checkNotNullParameter(str, "root");
        return str + IOUtils.DIR_SEPARATOR_UNIX + this.f8082a;
    }

    public final String c() {
        return (String) this.b.getValue();
    }

    public final String d() {
        String e2 = OplusEnvironment.e();
        if (e2 == null) {
            return null;
        }
        StringBuilder a2 = d61.a(e2, IOUtils.DIR_SEPARATOR_UNIX);
        a2.append(this.f8082a);
        return a2.toString();
    }

    public final String e() {
        String g2 = OplusEnvironment.g();
        if (g2 == null) {
            return null;
        }
        StringBuilder a2 = d61.a(g2, IOUtils.DIR_SEPARATOR_UNIX);
        a2.append(this.f8082a);
        return a2.toString();
    }

    public final String f() {
        return (String) this.d.getValue();
    }

    public final String g(String str) {
        Intrinsics.checkNotNullParameter(str, "child");
        return c() + IOUtils.DIR_SEPARATOR_UNIX + str;
    }

    public final String h(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "root");
        Intrinsics.checkNotNullParameter(str2, "child");
        return str + IOUtils.DIR_SEPARATOR_UNIX + f() + str2;
    }
}
