package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import com.oplus.gallery.basebiz.R$string;
import java.io.File;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: StoryMigrationManager.kt */
@SourceDebugExtension({"SMAP\nStoryMigrationManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StoryMigrationManager.kt\ncom/oplus/gallery/business_lib/model/data/memories/utils/StoryMigrationManager\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,278:1\n13309#2:279\n13310#2:281\n1#3:280\n1549#4:282\n1620#4,3:283\n*S KotlinDebug\n*F\n+ 1 StoryMigrationManager.kt\ncom/oplus/gallery/business_lib/model/data/memories/utils/StoryMigrationManager\n*L\n139#1:279\n139#1:281\n213#1:282\n213#1:283,3\n*E\n"})
/* loaded from: classes8.dex */
public final class adl {

    /* renamed from: a  reason: collision with root package name */
    public static final adl f1879a = new adl();
    public static final Lazy b = LazyKt.lazy(b.INSTANCE);
    public static final Lazy c = LazyKt.lazy(c.INSTANCE);

    /* compiled from: StoryMigrationManager.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        @SerializedName("Id")

        /* renamed from: a  reason: collision with root package name */
        private final String f1880a;
        @SerializedName("Name")
        private final String b;
        @SerializedName("MediaStoreMediaId")
        private final List<String> c;

        public final String a() {
            return this.f1880a;
        }

        public final List<String> b() {
            return this.c;
        }

        public final String c() {
            return this.b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f1880a, aVar.f1880a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.c.hashCode() + nl.b(this.b, this.f1880a.hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Story(id=");
            sb.append(this.f1880a);
            sb.append(", name=");
            sb.append(this.b);
            sb.append(", mediaStoreMediaIds=");
            return irl.a(sb, this.c, ')');
        }
    }

    /* compiled from: StoryMigrationManager.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Gson> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Gson invoke() {
            return new GsonBuilder().create();
        }
    }

    /* compiled from: StoryMigrationManager.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<File> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final File invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return new File(context.getDataDir(), "stories");
        }
    }

    static {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        if (Boolean.parseBoolean(qxi.j(R$string.op_change_permission, context))) {
            n21.a(2, "stories");
        }
    }

    public static File a() {
        return (File) c.getValue();
    }
}
