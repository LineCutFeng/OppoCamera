package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.album.entry.b;
import com.oplus.gallery.foundation.database.trigger.operator.entry.UseType;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.List;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetSyncManager.kt */
/* loaded from: classes9.dex */
public final class sl0 extends Lambda implements Function1<com.oplus.gallery.foundation.database.album.entry.a, Boolean> {
    final /* synthetic */ List<String> $existRootPaths;
    final /* synthetic */ List<b> $outDeleteBuckets;
    final /* synthetic */ List<com.oplus.gallery.foundation.database.album.entry.a> $outInsertAlbums;
    final /* synthetic */ List<b> $outInsertBuckets;

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<b, Boolean> {
        final /* synthetic */ List<b> $outDeleteBuckets;
        final /* synthetic */ List<b> $outInsertBuckets;

        /* compiled from: AlbumSetSyncManager.kt */
        /* renamed from: com.oplus.aiunit.vision.sl0$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public /* synthetic */ class C0456a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f9972a;

            static {
                int[] iArr = new int[UseType.values().length];
                try {
                    iArr[UseType.INSERT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[UseType.DELETE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f9972a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<b> list, List<b> list2) {
            super(1);
            this.$outInsertBuckets = list;
            this.$outDeleteBuckets = list2;
        }

        public final Boolean invoke(b bVar) {
            int i;
            Intrinsics.checkNotNullParameter(bVar, "bucket");
            UseType useType = null;
            dge dge = bVar instanceof dge ? (dge) bVar : null;
            if (dge != null) {
                useType = dge.o;
            }
            if (useType == null) {
                i = -1;
            } else {
                i = C0456a.f9972a[useType.ordinal()];
            }
            boolean z = true;
            if (i == 1) {
                this.$outInsertBuckets.add(bVar);
            } else if (i != 2) {
                z = false;
            } else {
                this.$outDeleteBuckets.add(bVar);
            }
            return Boolean.valueOf(z);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sl0(List<String> list, List<com.oplus.gallery.foundation.database.album.entry.a> list2, List<b> list3, List<b> list4) {
        super(1);
        this.$existRootPaths = list;
        this.$outInsertAlbums = list2;
        this.$outInsertBuckets = list3;
        this.$outDeleteBuckets = list4;
    }

    /* access modifiers changed from: private */
    public static final boolean invoke$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public final Boolean invoke(com.oplus.gallery.foundation.database.album.entry.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
        UseType useType = null;
        cge cge = aVar instanceof cge ? (cge) aVar : null;
        if (cge != null) {
            useType = cge.q;
        }
        boolean z = useType == UseType.INSERT;
        if (z) {
            fk0 fk0 = fk0.f4173a;
            List<String> list = this.$existRootPaths;
            fk0.getClass();
            fk0.D(aVar, list);
            this.$outInsertAlbums.add(aVar);
            this.$outInsertBuckets.addAll(aVar.g);
        } else {
            aVar.g.removeIf(new Predicate(new a(this.$outInsertBuckets, this.$outDeleteBuckets)) { // from class: com.oplus.aiunit.vision.rl0

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Function1 f9524a;

                {
                    this.f9524a = r1;
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return sl0.invoke$lambda$0(this.f9524a, obj);
                }
            });
        }
        return Boolean.valueOf(z);
    }
}
