package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.text.TextUtils;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.rc5;
import com.oplus.gallery.business_lib.api.ICloudSyncProxyDM;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.photoeditor.editingvvm.output.OriginFileProcessType;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProcessOriginFileTask.kt */
/* loaded from: classes10.dex */
public class y4i extends jv1 {
    public final String b = "ProcessOriginFileTask";

    /* compiled from: ProcessOriginFileTask.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12402a;

        static {
            int[] iArr = new int[OriginFileProcessType.values().length];
            try {
                iArr[OriginFileProcessType.DELETE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OriginFileProcessType.RECYCLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f12402a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y4i(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        Context context;
        OriginFileProcessType originFileProcessType;
        ContentValues contentValues;
        int i;
        laj laj = this.f6060a;
        if (((tt7) laj.a("KEY_SAVE_FILE", "ProcessOriginFileTask")) != null && (context = (Context) laj.a("KEY_CONTEXT", "ProcessOriginFileTask")) != null && (originFileProcessType = (OriginFileProcessType) laj.a("KEY_ORIGIN_FILE_PROCESS_TYPE", "ProcessOriginFileTask")) != null && (contentValues = (ContentValues) laj.a("KEY_ORIGIN_CONTENT_VALUES", "ProcessOriginFileTask")) != null) {
            String asString = contentValues.getAsString("_data");
            Integer asInteger = contentValues.getAsInteger(GalleryOpenProvider.COLUMN_MEDIA_ID);
            if (TextUtils.isEmpty(asString)) {
                kg8.G(3, "ProcessOriginFileTask", "run, filePath empty");
            } else if (Intrinsics.areEqual(asString, laj.a("KEY_FILE_PATH", "ProcessOriginFileTask"))) {
                kg8.G(3, "ProcessOriginFileTask", "run, filePath == saveFilePath, return");
            } else {
                ICloudSyncProxyDM c = e01.c();
                Integer asInteger2 = contentValues.getAsInteger("_file_upload_status");
                if (asInteger2 == null) {
                    i = 0;
                } else {
                    i = asInteger2.intValue();
                }
                boolean C0 = c.C0(i);
                OriginFileProcessType c2 = c(originFileProcessType);
                if (c2 == OriginFileProcessType.DELETE && !C0) {
                    c2 = OriginFileProcessType.RECYCLE;
                }
                int i2 = a.f12402a[c2.ordinal()];
                if (i2 == 1) {
                    Intrinsics.checkNotNull(asString);
                    Intrinsics.checkNotNull(asInteger);
                    int intValue = asInteger.intValue();
                    tt7 tt7 = new tt7(asString);
                    if (!tt7.e()) {
                        kg8.l("ProcessOriginFileTask", 3, "processDelete, file doesn't exist", null);
                        return;
                    }
                    ut7 j = ut7.j();
                    rc5.a aVar = new rc5.a();
                    aVar.f9367a = tt7;
                    aVar.b = Boolean.TRUE;
                    aVar.d = String.valueOf(intValue);
                    boolean d = j.d(context, new rc5(aVar));
                    h6n.a aVar2 = new h6n.a();
                    aVar2.f6623a = 0;
                    aVar2.b = 32;
                    aVar2.g = "media_id  = ? ";
                    aVar2.h = new String[]{String.valueOf(intValue)};
                    aVar2.f = new sq4();
                    Integer a2 = new h6n(aVar2).a();
                    e01.c().p0(asString);
                    kg8.c("ProcessOriginFileTask", 3, new z4i(d, a2, asString));
                } else if (i2 == 2) {
                    Intrinsics.checkNotNull(asString);
                    fue k = fwb.k(asString);
                    if (k == null) {
                        kg8.G(3, "ProcessOriginFileTask", "processRecycle, cannot get mediaItemPath");
                    } else {
                        kg8.c("ProcessOriginFileTask", 5, new a5i(new xki().b(CollectionsKt.listOf(k), true)));
                    }
                }
            }
        }
    }

    public OriginFileProcessType c(OriginFileProcessType originFileProcessType) {
        Intrinsics.checkNotNullParameter(originFileProcessType, "inputType");
        return originFileProcessType;
    }

    @Override // com.oplus.aiunit.vision.tka
    public String getName() {
        return this.b;
    }
}
