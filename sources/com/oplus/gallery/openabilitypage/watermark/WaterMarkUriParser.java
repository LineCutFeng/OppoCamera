package com.oplus.gallery.openabilitypage.watermark;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.oplus.aiunit.vision.aon;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.oc7;
import com.oplus.aiunit.vision.zt4;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WaterMarkUriParser.kt */
@SourceDebugExtension({"SMAP\nWaterMarkUriParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WaterMarkUriParser.kt\ncom/oplus/gallery/openabilitypage/watermark/WaterMarkUriParser\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
/* loaded from: classes9.dex */
public final class WaterMarkUriParser {

    /* compiled from: WaterMarkUriParser.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/openabilitypage/watermark/WaterMarkUriParser$UriFormType;", "", "(Ljava/lang/String;I)V", "GALLERY_INTERNAL", "SYS_MEDIA_STORE", "OTHER_APP_INTERNAL", "openabilitypage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class UriFormType extends Enum<UriFormType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ UriFormType[] $VALUES;
        public static final UriFormType GALLERY_INTERNAL = new UriFormType("GALLERY_INTERNAL", 0);
        public static final UriFormType SYS_MEDIA_STORE = new UriFormType("SYS_MEDIA_STORE", 1);
        public static final UriFormType OTHER_APP_INTERNAL = new UriFormType("OTHER_APP_INTERNAL", 2);

        private static final /* synthetic */ UriFormType[] $values() {
            return new UriFormType[]{GALLERY_INTERNAL, SYS_MEDIA_STORE, OTHER_APP_INTERNAL};
        }

        static {
            UriFormType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private UriFormType(String str, int i) {
        }

        public static EnumEntries<UriFormType> getEntries() {
            return $ENTRIES;
        }

        public static UriFormType valueOf(String str) {
            return (UriFormType) Enum.valueOf(UriFormType.class, str);
        }

        public static UriFormType[] values() {
            return (UriFormType[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable, java.lang.String] */
    public static String a(WaterMarkUriParser waterMarkUriParser, Uri uri) {
        Cursor query;
        String str;
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!oc7.h(uri) || (query = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null)) == null) {
            return th;
        }
        Cursor cursor = query;
        try {
            Cursor cursor2 = cursor;
            Result.Companion companion = Result.Companion;
            int columnIndexOrThrow = cursor2.getColumnIndexOrThrow("_data");
            if (cursor2.moveToFirst()) {
                str = cursor2.getString(columnIndexOrThrow);
            } else {
                str = th;
            }
            Object r8 = Result.m99constructorimpl(str);
            if (Result.m105isFailureimpl(r8)) {
                r8 = th;
            }
            return (String) r8;
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                CloseableKt.closeFinally(cursor, th);
            }
        }
    }

    public static String b(WaterMarkUriParser waterMarkUriParser, Uri uri, String str) {
        boolean z;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        waterMarkUriParser.getClass();
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(context, "context");
        String type = context.getContentResolver().getType(uri);
        if (type == null || type.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!(true ^ z)) {
            type = null;
        }
        if (type != null) {
            return type;
        }
        if (str != null) {
            return str;
        }
        kg8.s("WaterMarkUriParser", 3, null, aon.INSTANCE, 4);
        return null;
    }
}
