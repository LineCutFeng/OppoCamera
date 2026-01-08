package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.foundation.database.trigger.DataOperationProcessorType;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: LocalMediaMonitor.kt */
@SourceDebugExtension({"SMAP\nLocalMediaMonitor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalMediaMonitor.kt\ncom/oplus/gallery/foundation/database/trigger/monitor/LocalMediaMonitor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,185:1\n1#2:186\n*E\n"})
/* loaded from: classes9.dex */
public final class rwb extends mrl {
    public static final List<Pair<String, String>> i = CollectionsKt.listOf((Object[]) new Pair[]{new Pair("_data", "ifTextNotNull"), new Pair("_id", "ifIntNotNull"), new Pair(GalleryOpenProvider.COLUMN_MEDIA_ID, "ifIntNotNull"), new Pair(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, "ifLongNull"), new Pair(GalleryOpenProvider.COLUMN_DATE_ADD, "ifLongNull"), new Pair(GalleryOpenProvider.COLUMN_ITEM_MODIFIED, "ifLongNull"), new Pair("datetaken", "ifLongNull"), new Pair("mime_type", "ifTextNull"), new Pair("title", "ifTextNull"), new Pair("orientation", "ifIntNull"), new Pair("bucket_id", "ifIntNull"), new Pair(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, "ifTextNull"), new Pair("duration", "ifIntNull"), new Pair("resolution", "ifTextNull"), new Pair("media_type", "ifIntNull"), new Pair("width", "ifIntNull"), new Pair("height", "ifIntNull"), new Pair("cshot_id", "ifLongNull"), new Pair("tagflags", "ifLongNull"), new Pair("sync_status", "ifIntNull"), new Pair("bit_format", "ifIntNull"), new Pair("is_favorite", "ifIntNull"), new Pair("latitude", "ifDoubleNull"), new Pair("longitude", "ifDoubleNull"), new Pair("scan_error", "ifIntNull"), new Pair("crop_rect", "ifTextNull"), new Pair("crop_rect_version", "ifIntNull"), new Pair("ext_tag_flags", "ifLongNull"), new Pair("scan_state", "ifIntNull"), new Pair("codec_type", "ifTextNull"), new Pair("_global_id", "ifTextNull"), new Pair("_file_id", "ifTextNull"), new Pair("_md5", "ifTextNull"), new Pair("cloud_size", "ifLongNull"), new Pair("cloud_width", "ifIntNull"), new Pair("cloud_height", "ifIntNull"), new Pair("_is_support_compressed", "ifIntNull"), new Pair("local_file_status", "ifIntNull"), new Pair("year", "ifIntNull"), new Pair("month", "ifIntNull"), new Pair("day", "ifIntNull"), new Pair("is_trashed", "ifIntNull"), new Pair("invalid", "ifIntNull"), new Pair("extra_msg", "ifTextNull"), new Pair("relative_path", "ifTextNull"), new Pair("generation_modified", "ifLongNull")});
    public final ArrayList h;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rwb(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        ConcurrentHashMap<DataOperationProcessorType, ksd> concurrentHashMap = u35.f10630a;
        DataOperationProcessorType dataOperationProcessorType = DataOperationProcessorType.LOCAL_MEDIA_DIFF;
        Intrinsics.checkNotNullParameter(dataOperationProcessorType, "processorType");
        arrayList.add(u35.a(dataOperationProcessorType));
        DataOperationProcessorType dataOperationProcessorType2 = DataOperationProcessorType.ALBUM_MEDIA_DIFF;
        Intrinsics.checkNotNullParameter(dataOperationProcessorType2, "processorType");
        arrayList.add(u35.a(dataOperationProcessorType2));
        DataOperationProcessorType dataOperationProcessorType3 = DataOperationProcessorType.EDIT_MEDIA_DIFF;
        Intrinsics.checkNotNullParameter(dataOperationProcessorType3, "processorType");
        arrayList.add(u35.a(dataOperationProcessorType3));
        this.h = arrayList;
    }

    @Override // com.oplus.aiunit.vision.mrl
    public final String e(int i2) {
        if (i2 == 0) {
            return "_insert_into_local_media";
        }
        if (i2 == 1) {
            return "_delete_from_local_media";
        }
        if (i2 != 2) {
            return "";
        }
        return "_update_to_local_media";
    }

    @Override // com.oplus.aiunit.vision.mrl
    public final int f() {
        return 46;
    }

    @Override // com.oplus.aiunit.vision.mrl
    public final ArrayList g() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.mrl
    public final List<Pair<String, String>> h() {
        return i;
    }

    @Override // com.oplus.aiunit.vision.mrl
    public final String i() {
        return "local_media";
    }

    @Override // com.oplus.aiunit.vision.mrl
    public final Uri j() {
        Uri uri = jt8.b;
        Intrinsics.checkNotNullExpressionValue(uri, "getLocalContentUri(...)");
        return uri;
    }

    @Override // com.oplus.aiunit.vision.mrl
    public final String k() {
        return "LocalMediaMonitor";
    }

    @Override // com.oplus.aiunit.vision.mrl
    public final String l(int i2) {
        if (i2 == 0) {
            return "tg_insert_local_media_monitor";
        }
        if (i2 == 1) {
            return "tg_delete_local_media_monitor";
        }
        if (i2 != 2) {
            return "";
        }
        return "tg_update_local_media_monitor";
    }

    @Override // com.oplus.aiunit.vision.mrl
    public final ContentValues m(int i2, String str, List list, List list2) {
        boolean z;
        int lastIndexOf;
        Intrinsics.checkNotNullParameter(list, "rowFieldsList");
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(list2, "projections");
        ContentValues m = super.m(i2, str, list, list2);
        String str2 = null;
        if (m == null) {
            return null;
        }
        String asString = m.getAsString("relative_path");
        String asString2 = m.getAsString("_data");
        if (asString != null) {
            if (StringsKt.trim((CharSequence) asString).toString().length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                asString = null;
            }
            if (asString != null) {
                String str3 = a.f15554a;
                if (!TextUtils.isEmpty(asString) && (lastIndexOf = asString.lastIndexOf("/")) != 0 && lastIndexOf > 0) {
                    str2 = "/" + asString.substring(0, lastIndexOf);
                } else {
                    str2 = "";
                }
            }
        }
        if (str2 == null) {
            str2 = a.j(asString2);
            Intrinsics.checkNotNullExpressionValue(str2, "getBucketPathFromData(...)");
        }
        m.put("bucket_path", str2);
        return m;
    }
}
