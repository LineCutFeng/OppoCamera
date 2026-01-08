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

/* compiled from: DmpOcrPagesContentMonitor.kt */
/* loaded from: classes9.dex */
public final class ln5 extends mrl {
    public static final List<Pair<String, String>> i = CollectionsKt.listOf((Object[]) new Pair[]{new Pair("c0_data", "ifTextNotNull"), new Pair("c1invalid", "ifTextNull"), new Pair("c3content", "ifIntNull")});
    public final ArrayList h;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ln5(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        ConcurrentHashMap<DataOperationProcessorType, ksd> concurrentHashMap = u35.f10630a;
        DataOperationProcessorType dataOperationProcessorType = DataOperationProcessorType.OCR_PAGES_DIFF;
        Intrinsics.checkNotNullParameter(dataOperationProcessorType, "processorType");
        arrayList.add(u35.a(dataOperationProcessorType));
        this.h = arrayList;
    }

    @Override // com.oplus.aiunit.vision.mrl
    public final String e(int i2) {
        if (i2 == 0) {
            return "_insert_into_ocr_pages";
        }
        if (i2 == 1) {
            return "_delete_from_ocr_pages";
        }
        if (i2 != 2) {
            return "";
        }
        return "_update_to_ocr_pages";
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
        return "ocr_pages_v2_content";
    }

    @Override // com.oplus.aiunit.vision.mrl
    public final Uri j() {
        Uri parse = Uri.parse("content://com.oplus.gallery.database.provider.gallery/ocr_pages_v2");
        Intrinsics.checkNotNullExpressionValue(parse, "getContentUri(...)");
        return parse;
    }

    @Override // com.oplus.aiunit.vision.mrl
    public final String k() {
        return "DmpOcrPagesContentMonitor";
    }

    @Override // com.oplus.aiunit.vision.mrl
    public final String l(int i2) {
        if (i2 == 0) {
            return "tg_insert_ocr_pages_monitor";
        }
        if (i2 == 1) {
            return "tg_delete_ocr_pages_monitor";
        }
        if (i2 != 2) {
            return "";
        }
        return "tg_update_ocr_pages_monitor";
    }
}
