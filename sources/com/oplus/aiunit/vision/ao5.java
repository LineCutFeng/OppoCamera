package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.gallery.foundation.database.trigger.DataOperationProcessorType;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DmpScanLabelMonitor.kt */
/* loaded from: classes9.dex */
public final class ao5 extends mrl {
    public static final List<Pair<String, String>> i = CollectionsKt.listOf((Object[]) new Pair[]{new Pair("_data", "ifTextNotNull"), new Pair("scene_id", "ifTextNull"), new Pair("invalid", "ifIntNull")});
    public final ArrayList h;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ao5(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        ConcurrentHashMap<DataOperationProcessorType, ksd> concurrentHashMap = u35.f10630a;
        DataOperationProcessorType dataOperationProcessorType = DataOperationProcessorType.SCAN_LABEL_DIFF;
        Intrinsics.checkNotNullParameter(dataOperationProcessorType, "processorType");
        arrayList.add(u35.a(dataOperationProcessorType));
        this.h = arrayList;
    }

    @Override // com.oplus.aiunit.vision.mrl
    public final String e(int i2) {
        if (i2 == 0) {
            return "_insert_into_scan_label";
        }
        if (i2 == 1) {
            return "_delete_from_scan_label";
        }
        if (i2 != 2) {
            return "";
        }
        return "_update_to_scan_label";
    }

    @Override // com.oplus.aiunit.vision.mrl
    public final int f() {
        return 3;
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
        return "scan_label";
    }

    @Override // com.oplus.aiunit.vision.mrl
    public final Uri j() {
        Uri a2 = qt8.a();
        Intrinsics.checkNotNullExpressionValue(a2, "getContentUri(...)");
        return a2;
    }

    @Override // com.oplus.aiunit.vision.mrl
    public final String k() {
        return "DmpScanLabelMonitor";
    }

    @Override // com.oplus.aiunit.vision.mrl
    public final String l(int i2) {
        if (i2 == 0) {
            return "tg_insert_scan_label_monitor";
        }
        if (i2 == 1) {
            return "tg_delete_scan_label_monitor";
        }
        if (i2 != 2) {
            return "";
        }
        return "tg_update_scan_label_monitor";
    }
}
