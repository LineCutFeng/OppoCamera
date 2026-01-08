package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.android.providers.downloads.Downloads;
import com.oplus.gallery.foundation.database.trigger.operator.entry.UseType;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OperationEntry.kt */
/* loaded from: classes9.dex */
public final class cge extends com.oplus.gallery.foundation.database.album.entry.a {
    public UseType q;

    /* compiled from: OperationEntry.kt */
    @SourceDebugExtension({"SMAP\nOperationEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OperationEntry.kt\ncom/oplus/gallery/foundation/database/trigger/operator/entry/OperationAlbumEntry$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,250:1\n1#2:251\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a {
        public static cge a(Cursor cursor, LinkedHashMap linkedHashMap) {
            Intrinsics.checkNotNullParameter(linkedHashMap, "columnIndexMap");
            Intrinsics.checkNotNullParameter(cursor, "cursor");
            int B = m65.B((Integer) linkedHashMap.get("album_id"), cursor);
            String u = m65.u((Integer) linkedHashMap.get(GalleryOpenProvider.COLUMN_DISPLAY_NAME), cursor);
            String u2 = m65.u((Integer) linkedHashMap.get("album_path"), cursor);
            Intrinsics.checkNotNullExpressionValue(u2, "getNotNullString(...)");
            cge cge = new cge(B, u, u2, m65.B((Integer) linkedHashMap.get(Downloads.Impl.COLUMN_FLAGS), cursor), null, 16);
            cge.h(cursor, linkedHashMap);
            return cge;
        }
    }

    public /* synthetic */ cge(int i, String str, String str2, int i2, UseType useType, int i3) {
        this(i, (i3 & 2) != 0 ? null : str, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? UseType.UNKNOWN : useType);
    }

    public final void i(UseType useType) {
        Intrinsics.checkNotNullParameter(useType, "<set-?>");
        this.q = useType;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cge(int i, String str, String str2, int i2, UseType useType) {
        super(i, i2, str, str2);
        Intrinsics.checkNotNullParameter(str2, "albumPath");
        Intrinsics.checkNotNullParameter(useType, "useType");
        this.q = useType;
    }
}
