package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.tool.trackinglib.OpType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: FileOperationTrackHelper.kt */
@SourceDebugExtension({"SMAP\nFileOperationTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileOperationTrackHelper.kt\ncom/oplus/gallery/business_lib/track/FileOperationTrackHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,196:1\n1549#2:197\n1620#2,3:198\n*S KotlinDebug\n*F\n+ 1 FileOperationTrackHelper.kt\ncom/oplus/gallery/business_lib/track/FileOperationTrackHelper\n*L\n183#1:197\n183#1:198,3\n*E\n"})
/* loaded from: classes8.dex */
public final class ov7 {

    /* renamed from: a  reason: collision with root package name */
    public static final ov7 f8236a = new ov7();

    @JvmStatic
    public static final void a(Context context, String str, List<String> list) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "opPath");
        List<String> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new nv7(context, OpType.DELETE, str, "", list, null), 3, null);
        }
    }

    @JvmStatic
    public static final void b(Context context, String str, ArrayList arrayList) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "opPath");
        if (arrayList.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new nv7(context, OpType.RENAME, str, "", arrayList, null), 3, null);
        }
    }
}
