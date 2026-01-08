package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DeleteRecycledOperation.kt */
@SourceDebugExtension({"SMAP\nDeleteRecycledOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeleteRecycledOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/DeleteRecycledOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n1#2:113\n*E\n"})
/* loaded from: classes8.dex */
public final class kd5 extends gxc<Unit> {
    public List<fue> i = CollectionsKt.emptyList();
    public int j = 2;
    public boolean k = true;
    public boolean l;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kd5(HashMap hashMap, Function2 function2) {
        super(false, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map c() {
        HashMap hashMap = new HashMap();
        hashMap.put("is_contain_cshot_collection", String.valueOf(this.k));
        hashMap.put("is_select_all", String.valueOf(this.l));
        return hashMap;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return gxc.d(this.i);
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "delete_recycle";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        Boolean bool;
        List<fue> list;
        Map<String, Object> map = this.b;
        Object obj = map.get("file_path_list");
        Boolean bool2 = null;
        if (obj != null) {
            if (obj instanceof List) {
                list = (List) obj;
            } else {
                list = null;
            }
            if (list == null) {
                gxc.m(this, "RESULT_FILE_PATH_LIST_PARAMETER_ERROR", null, wv4.a("DeleteRecycledOperation", "onCheckAndPrepare, DeleteList is invalid", null, "failed_param_no_data", null), false, 10);
                return false;
            }
            this.i = list;
        }
        Object obj2 = map.get("delete_cshot_collection");
        if (obj2 instanceof Boolean) {
            bool = (Boolean) obj2;
        } else {
            bool = null;
        }
        if (bool != null) {
            this.k = bool.booleanValue();
        }
        Object obj3 = map.get("delete_all_recycled");
        if (obj3 instanceof Boolean) {
            bool2 = (Boolean) obj3;
        }
        if (bool2 == null) {
            return true;
        }
        this.l = bool2.booleanValue();
        return true;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00e3 A[Catch: all -> 0x0180, TryCatch #0 {all -> 0x0180, blocks: (B:9:0x0075, B:13:0x00a4, B:16:0x00ab, B:19:0x00b3, B:22:0x00b8, B:26:0x00c6, B:28:0x00d3, B:35:0x00e3, B:37:0x00e9, B:38:0x00f1, B:43:0x00fe, B:45:0x010b, B:52:0x0119, B:55:0x0121, B:56:0x012a, B:58:0x0136, B:60:0x0160), top: B:78:0x0075 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00e9 A[Catch: all -> 0x0180, TryCatch #0 {all -> 0x0180, blocks: (B:9:0x0075, B:13:0x00a4, B:16:0x00ab, B:19:0x00b3, B:22:0x00b8, B:26:0x00c6, B:28:0x00d3, B:35:0x00e3, B:37:0x00e9, B:38:0x00f1, B:43:0x00fe, B:45:0x010b, B:52:0x0119, B:55:0x0121, B:56:0x012a, B:58:0x0136, B:60:0x0160), top: B:78:0x0075 }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00f1 A[Catch: all -> 0x0180, TryCatch #0 {all -> 0x0180, blocks: (B:9:0x0075, B:13:0x00a4, B:16:0x00ab, B:19:0x00b3, B:22:0x00b8, B:26:0x00c6, B:28:0x00d3, B:35:0x00e3, B:37:0x00e9, B:38:0x00f1, B:43:0x00fe, B:45:0x010b, B:52:0x0119, B:55:0x0121, B:56:0x012a, B:58:0x0136, B:60:0x0160), top: B:78:0x0075 }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0117  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0119 A[Catch: all -> 0x0180, TRY_LEAVE, TryCatch #0 {all -> 0x0180, blocks: (B:9:0x0075, B:13:0x00a4, B:16:0x00ab, B:19:0x00b3, B:22:0x00b8, B:26:0x00c6, B:28:0x00d3, B:35:0x00e3, B:37:0x00e9, B:38:0x00f1, B:43:0x00fe, B:45:0x010b, B:52:0x0119, B:55:0x0121, B:56:0x012a, B:58:0x0136, B:60:0x0160), top: B:78:0x0075 }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0121 A[Catch: all -> 0x0180, TRY_ENTER, TryCatch #0 {all -> 0x0180, blocks: (B:9:0x0075, B:13:0x00a4, B:16:0x00ab, B:19:0x00b3, B:22:0x00b8, B:26:0x00c6, B:28:0x00d3, B:35:0x00e3, B:37:0x00e9, B:38:0x00f1, B:43:0x00fe, B:45:0x010b, B:52:0x0119, B:55:0x0121, B:56:0x012a, B:58:0x0136, B:60:0x0160), top: B:78:0x0075 }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x012a A[Catch: all -> 0x0180, TryCatch #0 {all -> 0x0180, blocks: (B:9:0x0075, B:13:0x00a4, B:16:0x00ab, B:19:0x00b3, B:22:0x00b8, B:26:0x00c6, B:28:0x00d3, B:35:0x00e3, B:37:0x00e9, B:38:0x00f1, B:43:0x00fe, B:45:0x010b, B:52:0x0119, B:55:0x0121, B:56:0x012a, B:58:0x0136, B:60:0x0160), top: B:78:0x0075 }] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0196  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x019e  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.gxc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.Unit j() {
        /*
        // Method dump skipped, instructions count: 437
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.kd5.j():java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
