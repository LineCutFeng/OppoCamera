package com.oplus.gallery.framework.abilities.data.sortablemodel.sort;

import com.oplus.aiunit.vision.fue;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;

/* compiled from: AlbumMovable.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0016\u0010\b\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/framework/abilities/data/sortablemodel/sort/AlbumMovable;", "Ljava/io/Serializable;", "", "Lcom/oplus/aiunit/vision/fue;", "pathList", "", "moveInSidePane", "moveOutShortcutAlbumSet", "moveInShortcutAlbumSet", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public interface AlbumMovable extends Serializable {
    void moveInShortcutAlbumSet(List<fue> list);

    void moveInSidePane(List<fue> list);

    void moveOutShortcutAlbumSet(List<fue> list);
}
