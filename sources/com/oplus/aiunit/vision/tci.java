package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.oplus.aiunit.vision.h6n;
import com.oplus.gallery.foundation.exif.raw.b;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: QuickImageMapManager.kt */
/* loaded from: classes8.dex */
public final class tci extends Lambda implements Function0<Unit> {
    final /* synthetic */ int $dstMediaId;
    final /* synthetic */ yp7 $dstMediaItem;

    /* compiled from: QuickImageMapManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<correctQuickImageToFinal> dstQuickFile is not exists, return!";
        }
    }

    /* compiled from: QuickImageMapManager.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<correctQuickImageToFinal> dstFilePath is not exists, return!";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tci(yp7 yp7, int i) {
        super(0);
        this.$dstMediaItem = yp7;
        this.$dstMediaId = i;
    }

    public static final ContentValues invoke$lambda$2(tt7 tt7, Void r3) {
        Intrinsics.checkNotNullParameter(tt7, "$dstQuickFile");
        ContentValues contentValues = new ContentValues();
        contentValues.put("tagflags", (Long) 0L);
        contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, Long.valueOf(tt7.b.length()));
        contentValues.put("invalid", (Integer) 0);
        return contentValues;
    }

    /* JADX INFO: finally extract failed */
    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        String str;
        Unit unit;
        yp7 yp7 = this.$dstMediaItem;
        if (yp7 == null || (str = yp7.b) == null) {
            uci uci = uci.f10755a;
            kg8.H("QuickImageMapManager", 3, b.INSTANCE);
            return;
        }
        tt7 tt7 = new tt7(str);
        if (!tt7.e()) {
            kg8.H("QuickImageMapManager", 3, a.INSTANCE);
            return;
        }
        Uri fromFile = Uri.fromFile(tt7.b);
        uci uci2 = uci.f10755a;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Intrinsics.checkNotNull(fromFile);
        uci2.getClass();
        bi7 bi7 = bi7.f2379a;
        String mode = OpenFileMode.MODE_READ.getMode();
        bi7.getClass();
        ParcelFileDescriptor b2 = bi7.b(context, fromFile, mode);
        if (b2 != null) {
            b.c t = com.oplus.gallery.foundation.exif.raw.b.t(b2.getFileDescriptor());
            yfa.a(b2);
            if (t != null) {
                pd7.b(t, 33554432, 1);
            }
            ParcelFileDescriptor b3 = bi7.b(context, fromFile, OpenFileMode.MODE_READ_AND_WRITE.getMode());
            if (b3 != null) {
                try {
                    com.oplus.gallery.foundation.exif.raw.b.D(b3.getFileDescriptor(), t);
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(b3, null);
                    unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } catch (Throwable th) {
                    }
                }
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.s("QuickImageMapManager", 3, null, kdi.INSTANCE, 4);
            }
        } else {
            kg8.H("QuickImageMapManager", 3, jdi.INSTANCE);
        }
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new sci(tt7, 0);
        aVar.g = "media_id = " + this.$dstMediaId;
        new h6n(aVar).a();
        fwb.n(fromFile);
    }
}
