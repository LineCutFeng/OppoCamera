package com.oplus.gallery.collagepage.viewmodel;

import android.net.Uri;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.m84;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.sf4;
import com.oplus.aiunit.vision.tue;
import com.oplus.aiunit.vision.u74;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CollageDataSource.kt */
@SourceDebugExtension({"SMAP\nCollageDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageDataSource.kt\ncom/oplus/gallery/collagepage/viewmodel/CollagePrebuildArtifact\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,393:1\n1855#2,2:394\n1855#2,2:396\n1855#2,2:398\n1726#2,3:400\n*S KotlinDebug\n*F\n+ 1 CollageDataSource.kt\ncom/oplus/gallery/collagepage/viewmodel/CollagePrebuildArtifact\n*L\n136#1:394,2\n152#1:396,2\n162#1:398,2\n178#1:400,3\n*E\n"})
/* loaded from: classes8.dex */
public final class CollagePrebuildArtifact {

    /* renamed from: a  reason: collision with root package name */
    public u74 f13856a;
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();

    /* compiled from: CollageDataSource.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/collagepage/viewmodel/CollagePrebuildArtifact$ArtifactType;", "", "(Ljava/lang/String;I)V", "TRANSCODE", "LIVE_PHOTO_CONTENT", "LIVE_PHOTO_COVER", "TRANSCODE_FOR_POPOUT", "DOWNSAMPLE_IMAGE_FOR_POPOUT", "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class ArtifactType extends Enum<ArtifactType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ArtifactType[] $VALUES;
        public static final ArtifactType TRANSCODE = new ArtifactType("TRANSCODE", 0);
        public static final ArtifactType LIVE_PHOTO_CONTENT = new ArtifactType("LIVE_PHOTO_CONTENT", 1);
        public static final ArtifactType LIVE_PHOTO_COVER = new ArtifactType("LIVE_PHOTO_COVER", 2);
        public static final ArtifactType TRANSCODE_FOR_POPOUT = new ArtifactType("TRANSCODE_FOR_POPOUT", 3);
        public static final ArtifactType DOWNSAMPLE_IMAGE_FOR_POPOUT = new ArtifactType("DOWNSAMPLE_IMAGE_FOR_POPOUT", 4);

        private static final /* synthetic */ ArtifactType[] $values() {
            return new ArtifactType[]{TRANSCODE, LIVE_PHOTO_CONTENT, LIVE_PHOTO_COVER, TRANSCODE_FOR_POPOUT, DOWNSAMPLE_IMAGE_FOR_POPOUT};
        }

        static {
            ArtifactType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ArtifactType(String str, int i) {
        }

        public static EnumEntries<ArtifactType> getEntries() {
            return $ENTRIES;
        }

        public static ArtifactType valueOf(String str) {
            return (ArtifactType) Enum.valueOf(ArtifactType.class, str);
        }

        public static ArtifactType[] values() {
            return (ArtifactType[]) $VALUES.clone();
        }
    }

    /* compiled from: CollageDataSource.kt */
    /* loaded from: classes8.dex */
    public interface a {

        /* compiled from: CollageDataSource.kt */
        /* renamed from: com.oplus.gallery.collagepage.viewmodel.CollagePrebuildArtifact$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0739a implements a {

            /* renamed from: a  reason: collision with root package name */
            public final ArtifactType f13857a;

            public C0739a(ArtifactType artifactType) {
                Intrinsics.checkNotNullParameter(artifactType, "type");
                this.f13857a = artifactType;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof C0739a) && this.f13857a == ((C0739a) obj).f13857a) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.f13857a.hashCode();
            }

            public final String toString() {
                return "Disposed(type=" + this.f13857a + ')';
            }
        }

        /* compiled from: CollageDataSource.kt */
        /* loaded from: classes8.dex */
        public static final class b implements a {

            /* renamed from: a  reason: collision with root package name */
            public final ArtifactType f13858a;
            public final m84 b;
            public boolean c = false;

            public b(ArtifactType artifactType, m84 m84) {
                Intrinsics.checkNotNullParameter(artifactType, "type");
                Intrinsics.checkNotNullParameter(m84, "error");
                this.f13858a = artifactType;
                this.b = m84;
            }

            public final boolean equals(Object obj) {
                b bVar;
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof b) && this.f13858a == (bVar = (b) obj).f13858a && Intrinsics.areEqual(this.b, bVar.b) && this.c == bVar.c) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                int hashCode = this.b.hashCode();
                return Boolean.hashCode(this.c) + ((hashCode + (this.f13858a.hashCode() * 31)) * 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Error(type=");
                sb.append(this.f13858a);
                sb.append(", error=");
                sb.append(this.b);
                sb.append(", isTracked=");
                return lg2.c(sb, this.c, ')');
            }
        }

        /* compiled from: CollageDataSource.kt */
        /* loaded from: classes8.dex */
        public static final class c implements a {

            /* renamed from: a  reason: collision with root package name */
            public final ArtifactType f13859a;

            public c(ArtifactType artifactType) {
                Intrinsics.checkNotNullParameter(artifactType, "type");
                this.f13859a = artifactType;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof c) && this.f13859a == ((c) obj).f13859a) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.f13859a.hashCode();
            }

            public final String toString() {
                return "Idle(type=" + this.f13859a + ')';
            }
        }

        /* compiled from: CollageDataSource.kt */
        /* loaded from: classes8.dex */
        public static final class d implements a {

            /* renamed from: a  reason: collision with root package name */
            public final ArtifactType f13860a;
            public final float b;

            public d(ArtifactType artifactType, float f) {
                Intrinsics.checkNotNullParameter(artifactType, "type");
                this.f13860a = artifactType;
                this.b = f;
            }

            public final boolean equals(Object obj) {
                d dVar;
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof d) && this.f13860a == (dVar = (d) obj).f13860a && Float.compare(this.b, dVar.b) == 0) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Float.hashCode(this.b) + (this.f13860a.hashCode() * 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Processing(type=");
                sb.append(this.f13860a);
                sb.append(", progress=");
                return tue.b(sb, this.b, ')');
            }
        }

        /* compiled from: CollageDataSource.kt */
        /* loaded from: classes8.dex */
        public static final class e implements a {

            /* renamed from: a  reason: collision with root package name */
            public final ArtifactType f13861a;
            public final Uri b;

            public e(ArtifactType artifactType, Uri uri) {
                Intrinsics.checkNotNullParameter(artifactType, "type");
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.f13861a = artifactType;
                this.b = uri;
            }

            public final boolean equals(Object obj) {
                e eVar;
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof e) && this.f13861a == (eVar = (e) obj).f13861a && Intrinsics.areEqual(this.b, eVar.b)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.b.hashCode() + (this.f13861a.hashCode() * 31);
            }

            public final String toString() {
                return "Ready(type=" + this.f13861a + ", uri=" + this.b + ')';
            }
        }

        /* compiled from: CollageDataSource.kt */
        /* loaded from: classes8.dex */
        public static final class f implements a {

            /* renamed from: a  reason: collision with root package name */
            public final ArtifactType f13862a;
            public final String b = "Not a livephoto.";

            public f(ArtifactType artifactType) {
                Intrinsics.checkNotNullParameter(artifactType, "type");
                this.f13862a = artifactType;
            }

            public final boolean equals(Object obj) {
                f fVar;
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof f) && this.f13862a == (fVar = (f) obj).f13862a && Intrinsics.areEqual(this.b, fVar.b)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                int i;
                int hashCode = this.f13862a.hashCode() * 31;
                String str = this.b;
                if (str == null) {
                    i = 0;
                } else {
                    i = str.hashCode();
                }
                return hashCode + i;
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Skipped(type=");
                sb.append(this.f13862a);
                sb.append(", reason=");
                return q15.a(sb, this.b, ')');
            }
        }

        /* compiled from: CollageDataSource.kt */
        /* loaded from: classes8.dex */
        public static final class g implements a {

            /* renamed from: a  reason: collision with root package name */
            public final ArtifactType f13863a;

            public g(ArtifactType artifactType) {
                Intrinsics.checkNotNullParameter(artifactType, "type");
                this.f13863a = artifactType;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof g) && this.f13863a == ((g) obj).f13863a) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.f13863a.hashCode();
            }

            public final String toString() {
                return "Using(type=" + this.f13863a + ')';
            }
        }
    }

    public CollagePrebuildArtifact(u74 u74) {
        Intrinsics.checkNotNullParameter(u74, "collageDataSource");
        this.f13856a = u74;
        for (ArtifactType artifactType : ArtifactType.getEntries()) {
            this.c.put(artifactType, new a.c(artifactType));
            this.b.put(artifactType, null);
        }
        if (!this.f13856a.c) {
            h(ArtifactType.LIVE_PHOTO_CONTENT);
            h(ArtifactType.LIVE_PHOTO_COVER);
            h(ArtifactType.TRANSCODE);
            h(ArtifactType.TRANSCODE_FOR_POPOUT);
        }
    }

    public final void a() {
        for (ArtifactType artifactType : ArtifactType.getEntries()) {
            this.c.put(artifactType, new a.C0739a(artifactType));
        }
    }

    public final Map<ArtifactType, a> b() {
        return MapsKt.toMap(this.c);
    }

    public final Map<ArtifactType, Uri> c() {
        return MapsKt.toMap(this.b);
    }

    public final boolean d() {
        Collection<a> values = b().values();
        if ((values instanceof Collection) && values.isEmpty()) {
            return true;
        }
        for (a aVar : values) {
            if (!(aVar instanceof a.C0739a)) {
                return false;
            }
        }
        return true;
    }

    public final void e(ArtifactType artifactType, sf4 sf4) {
        Intrinsics.checkNotNullParameter(artifactType, "type");
        Intrinsics.checkNotNullParameter(sf4, "error");
        this.c.put(artifactType, new a.b(artifactType, sf4));
        this.b.put(artifactType, null);
    }

    public final void f(ArtifactType artifactType, float f) {
        Intrinsics.checkNotNullParameter(artifactType, "type");
        this.c.put(artifactType, new a.d(artifactType, f));
        this.b.put(artifactType, null);
    }

    public final void g(ArtifactType artifactType, Uri uri) {
        Intrinsics.checkNotNullParameter(artifactType, "type");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.c.put(artifactType, new a.e(artifactType, uri));
        this.b.put(artifactType, uri);
    }

    public final void h(ArtifactType artifactType) {
        this.c.put(artifactType, new a.f(artifactType));
        this.b.put(artifactType, null);
    }
}
