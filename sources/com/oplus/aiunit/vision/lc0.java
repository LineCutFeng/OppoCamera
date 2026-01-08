package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.foundation.database.album.entry.a;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumCacheDataUpdater.kt */
/* loaded from: classes9.dex */
public final class lc0 extends Lambda implements Function0<String> {
    final /* synthetic */ Map<Integer, cge> $allAlbumMap;
    final /* synthetic */ List<cge> $allNewAlbums;
    final /* synthetic */ int $allSize;
    final /* synthetic */ cge $compatRootAlbum;
    final /* synthetic */ List<a> $outOrderedNewAlbumsInBottom;
    final /* synthetic */ Map<Integer, cge> $virtualAlbumMap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lc0(int i, Map<Integer, cge> map, List<cge> list, List<a> list2, Map<Integer, cge> map2, cge cge) {
        super(0);
        this.$allSize = i;
        this.$allAlbumMap = map;
        this.$allNewAlbums = list;
        this.$outOrderedNewAlbumsInBottom = list2;
        this.$virtualAlbumMap = map2;
        this.$compatRootAlbum = cge;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("updateToTableAfterOrder: allSize=");
        sb.append(this.$allSize);
        sb.append("->");
        q62.b(this.$allAlbumMap, sb, ",newSize=");
        nd5.a(this.$allNewAlbums, sb, ",bottomSize=");
        nd5.a(this.$outOrderedNewAlbumsInBottom, sb, ",vSize=");
        q62.b(this.$virtualAlbumMap, sb, ",root=[");
        cge cge = this.$compatRootAlbum;
        Integer num = null;
        sb.append(cge != null ? cge.c : null);
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        cge cge2 = this.$compatRootAlbum;
        if (cge2 != null) {
            num = Integer.valueOf(cge2.f13970a);
        }
        sb.append(num);
        sb.append("}]");
        return sb.toString();
    }
}
