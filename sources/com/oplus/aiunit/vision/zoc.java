package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.album.entry.a;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: MediaTypeAlbumSet.kt */
/* loaded from: classes8.dex */
public final class zoc extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<List<a>> $entryList;
    final /* synthetic */ int $mediaType;
    final /* synthetic */ int $scene;
    final /* synthetic */ xoc $this_runCatching;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zoc(xoc xoc, Ref.ObjectRef<List<a>> objectRef, int i, int i2) {
        super(0);
        this.$this_runCatching = xoc;
        this.$entryList = objectRef;
        this.$mediaType = i;
        this.$scene = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("queryAlbums: count:");
        sb.append(this.$this_runCatching.P());
        sb.append("->");
        List<a> list = this.$entryList.element;
        sb.append(list != null ? Integer.valueOf(list.size()) : null);
        sb.append(" mediaType=");
        sb.append(this.$mediaType);
        sb.append(" scene=");
        sb.append(this.$scene);
        return sb.toString();
    }
}
