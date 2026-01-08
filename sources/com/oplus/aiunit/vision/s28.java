package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.gfi;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: FlawScanner.kt */
@SourceDebugExtension({"SMAP\nFlawScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlawScanner.kt\ncom/oplus/gallery/framework/abilities/scan/flaw/FlawScanner\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,181:1\n29#2:182\n81#3:183\n1#4:184\n*S KotlinDebug\n*F\n+ 1 FlawScanner.kt\ncom/oplus/gallery/framework/abilities/scan/flaw/FlawScanner\n*L\n59#1:182\n59#1:183\n*E\n"})
/* loaded from: classes9.dex */
public final class s28 extends vm8 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f9733a;

    /* compiled from: FlawScanner.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ aej $config;
        final /* synthetic */ int $triggerType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, aej aej) {
            super(0);
            this.$triggerType = i;
            this.$config = aej;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan triggerType:" + this.$triggerType + ", config:" + this.$config;
        }
    }

    /* compiled from: FlawScanner.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ s28 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(s28 s28) {
            super(0);
            this.this$0 = s28;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan end, count:" + this.this$0.mScanImageCount + ", cost:" + (System.currentTimeMillis() - this.this$0.mStartScanTime);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s28(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f9733a = context;
    }

    public static String c(int i) {
        return onb.a("((ext_tag_flags>>", i, ") & 3 == 0)");
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final int getScanType() {
        return 32768;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final String getSceneName() {
        return "FlawScanner";
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final void onScan(int i, aej aej) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Object obj;
        Unit unit;
        super.onScan(i, aej);
        kg8.c("FlawScanner", 5, new a(i, aej));
        markConditionsOnStartScan();
        Context context = this.mContext;
        int i2 = at8.f2072a;
        int d = r8j.d(context, null, "pref_current_flaw_scan_version", 0);
        Context context2 = this.f9733a;
        if (1 != d) {
            kg8.i("FlawScanner", new r28(d), 2);
            try {
                Result.Companion companion = Result.Companion;
                long currentTimeMillis = System.currentTimeMillis();
                ContentResolver contentResolver = context2.getContentResolver();
                Bundle bundle = new Bundle();
                bundle.putString("key_sql", "update local_media set ext_tag_flags=(ext_tag_flags & -14289356193793) where (ext_tag_flags & 14289356193792)>0");
                Unit unit2 = Unit.INSTANCE;
                if (contentResolver.call("com.oplus.gallery.database.provider.gallery", "raw-execute", (String) null, bundle) != null) {
                    kg8.i("FlawScanner", new u28(currentTimeMillis), 2);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    kg8.o("FlawScanner", "resetScanState fail", null);
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r14 = Result.m102exceptionOrNullimpl(obj);
            if (r14 != null) {
                kg8.o("FlawScanner", "resetScanState, error: ", r14);
            }
            r8j.j(this.mContext, null, "pref_current_flaw_scan_version", 1);
        }
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new t28();
        aVar.f = "select " + ((Object) m65.P("local_media", qwb.l0)) + ", group_concat(scene_id, ',') as labelIds from local_media inner join scan_label on scan_label._data = local_media._data where local_media.media_type=1 and " + m65.m("local_media") + " and " + m65.q(null) + " and " + m65.v(4) + " and mime_type!='image/gif' and width>=256 and width<=10800 and height>=256 and height<=10800 and  (" + c(32) + " or " + c(34) + " or " + c(36) + " or " + c(38) + ")  or " + c(42) + ") group by media_id order by datetaken DESC";
        Object a2 = new gfi(aVar).a();
        Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
        List list = (List) a2;
        if (!list.isEmpty()) {
            Context applicationContext = context2.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(qaa.class);
            } else {
                autoCloseable = null;
            }
            qaa qaa = (qaa) autoCloseable;
            if (qaa == null) {
                kg8.l("FlawScanner", 3, "onScan, flawDetectAbility is null", null);
                return;
            }
            while (isAllowContinueScan(0, Integer.MAX_VALUE, true)) {
                bindSmallCore();
                int i3 = this.mScanImageCount;
                List subList = list.subList(i3, RangesKt.coerceAtMost(i3 + 10, list.size()));
                qaa.J3(subList, raa.f9347a);
                int size = subList.size() + this.mScanImageCount;
                this.mScanImageCount = size;
                if (size >= list.size()) {
                    break;
                }
            }
            qaa.close();
            updateLastScanTime();
            kg8.i("FlawScanner", new b(this), 2);
        }
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final boolean runTaskIsNeedCharging() {
        return true;
    }
}
