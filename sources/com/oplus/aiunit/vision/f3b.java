package com.oplus.aiunit.vision;

import android.graphics.RectF;
import androidx.annotation.RequiresExtension;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: IntRangeExt.kt */
@SourceDebugExtension({"SMAP\nIntRangeExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntRangeExt.kt\ncom/oplus/gallery/foundation/util/ext/IntRangeExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,119:1\n766#2:120\n857#2,2:121\n*S KotlinDebug\n*F\n+ 1 IntRangeExt.kt\ncom/oplus/gallery/foundation/util/ext/IntRangeExtKt\n*L\n95#1:120\n95#1:121,2\n*E\n"})
/* loaded from: classes9.dex */
public final class f3b {
    @RequiresExtension(extension = 30, version = 5)

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f3946a = {"id", "date_taken_millis", "sync_generation", "mime_type", "standard_mime_type_extension", "size_bytes", "media_store_uri", "duration_millis", "is_favorite", "width", "height", "orientation"};
    @RequiresExtension(extension = 30, version = 3)
    public static final String[] b = {"id", "date_taken_millis", GalleryOpenProvider.COLUMN_DISPLAY_NAME, "album_media_cover_id", "album_media_count", "ordered_position", "ordered_sub_position", "album_media_type", "authority"};
    @RequiresExtension(extension = 30, version = 16)
    public static final String[] c = {"media_set_id", "display_text", "type", "media_cover_id"};

    public static final IntRange a(IntRange intRange, IntRange intRange2) {
        boolean z;
        Intrinsics.checkNotNullParameter(intRange, "<this>");
        Intrinsics.checkNotNullParameter(intRange2, "that");
        Intrinsics.checkNotNullParameter(intRange, "<this>");
        Intrinsics.checkNotNullParameter(intRange2, "that");
        boolean z2 = true;
        if (intRange.isEmpty() || intRange2.isEmpty() || intRange.getFirst() > intRange.getLast() || intRange2.getFirst() > intRange2.getLast() || intRange.getFirst() > intRange2.getLast() || intRange.getLast() < intRange2.getFirst()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            Intrinsics.checkNotNullParameter(intRange, "<this>");
            Intrinsics.checkNotNullParameter(intRange2, "that");
            if (!(intRange.getLast() + 1 == intRange2.getFirst() || intRange2.getLast() + 1 == intRange.getFirst())) {
                z2 = false;
            }
            if (!z2) {
                return null;
            }
        }
        return new IntRange(RangesKt.coerceAtMost(intRange.getFirst(), intRange2.getFirst()), RangesKt.coerceAtLeast(intRange.getLast(), intRange2.getLast()));
    }

    public static final List b(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<this>");
        return CollectionsKt.mutableListOf(Float.valueOf(rectF.left), Float.valueOf(rectF.top), Float.valueOf(rectF.right), Float.valueOf(rectF.bottom));
    }

    public static final RectF c(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.size() == 4) {
            return new RectF(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue(), ((Number) list.get(2)).floatValue(), ((Number) list.get(3)).floatValue());
        }
        return new RectF();
    }
}
