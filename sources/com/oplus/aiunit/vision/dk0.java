package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.album.entry.a;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumSetSyncManager.kt */
@SourceDebugExtension({"SMAP\nAlbumSetSyncManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumSetSyncManager.kt\ncom/oplus/gallery/framework/abilities/album/AlbumSetSyncManager$compatDuplicateAlbums$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2472:1\n1#2:2473\n*E\n"})
/* loaded from: classes9.dex */
public final class dk0 extends Lambda implements Function1<Integer, Boolean> {
    final /* synthetic */ List<a> $outDeleteAlbums;
    final /* synthetic */ List<a> $outInsertAlbums;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dk0(List<a> list, List<a> list2) {
        super(1);
        this.$outInsertAlbums = list;
        this.$outDeleteAlbums = list2;
    }

    public final Boolean invoke(Integer num) {
        boolean z;
        Object obj;
        boolean z2;
        Intrinsics.checkNotNullParameter(num, "duplicateAlbumId");
        Iterator<T> it = this.$outInsertAlbums.iterator();
        while (true) {
            z = true;
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            int i = ((a) obj).f13970a;
            if (num != null && i == num.intValue()) {
                z2 = true;
                continue;
            } else {
                z2 = false;
                continue;
            }
            if (z2) {
                break;
            }
        }
        a aVar = (a) obj;
        if (aVar != null) {
            this.$outDeleteAlbums.add(aVar);
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
