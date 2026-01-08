package com.oplus.aiunit.vision;

import androidx.media.MediaBrowserServiceCompat;
import com.oplus.aiunit.vision.gxc;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RotateOperation.kt */
@SourceDebugExtension({"SMAP\nRotateOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RotateOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/RotateOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,394:1\n1#2:395\n*E\n"})
/* loaded from: classes8.dex */
public final class x5j extends gxc<Unit> {
    public int i;

    /* compiled from: RotateOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCheckAndPrepare, mediaItem is null";
        }
    }

    /* compiled from: RotateOperation.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCheckAndPrepare, degree is null";
        }
    }

    /* compiled from: RotateOperation.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCheckAndPrepare, filepath is null";
        }
    }

    /* compiled from: RotateOperation.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $degrees;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i) {
            super(0);
            this.$degrees = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCheckAndPrepare, invalid degrees: " + this.$degrees;
        }
    }

    /* compiled from: RotateOperation.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ x5j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(x5j x5j) {
            super(0);
            this.this$0 = x5j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCheckAndPrepare, same rotation: " + this.this$0.i;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x5j(HashMap hashMap, Function2 function2) {
        super(false, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map c() {
        Integer num;
        HashMap hashMap = new HashMap();
        Object obj = this.b.get("degress");
        String str = null;
        if (obj instanceof Integer) {
            num = (Integer) obj;
        } else {
            num = null;
        }
        if (num != null) {
            str = num.toString();
        }
        hashMap.put("degree", str);
        return hashMap;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        qlc qlc;
        Object obj = this.b.get(MediaBrowserServiceCompat.KEY_MEDIA_ITEM);
        ArrayList arrayList = null;
        if (obj instanceof qlc) {
            qlc = (qlc) obj;
        } else {
            qlc = null;
        }
        if (qlc != null) {
            arrayList = CollectionsKt.arrayListOf(qlc.b);
        }
        return gxc.d(arrayList);
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return FFmpegMediaMetadataRetriever.METADATA_KEY_VIDEO_ROTATION;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        boolean z;
        boolean z2;
        Map<String, Object> map = this.b;
        if (map.get(MediaBrowserServiceCompat.KEY_MEDIA_ITEM) == null) {
            kg8.c("RotateOperation", 3, a.INSTANCE);
            gxc.m(this, "result_failed", null, new gxc.c("failed_param_no_data", "mediaitem is null"), false, 10);
            return false;
        } else if (map.get("degress") == null) {
            kg8.c("RotateOperation", 3, b.INSTANCE);
            gxc.m(this, "result_failed", null, new gxc.c("failed_param_no_data", "degree is null"), false, 10);
            return false;
        } else {
            Object obj = map.get(MediaBrowserServiceCompat.KEY_MEDIA_ITEM);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.item.MediaItem");
            qlc qlc = (qlc) obj;
            Object obj2 = map.get("degress");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
            int intValue = ((Integer) obj2).intValue();
            String w = qlc.w();
            if (w == null || w.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                kg8.c("RotateOperation", 3, c.INSTANCE);
                gxc.m(this, "result_failed", null, new gxc.c("failed_param_invalid", "filepath is null"), false, 10);
                return false;
            }
            if (intValue % 90 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                kg8.c("RotateOperation", 3, new d(intValue));
                gxc.m(this, "result_failed", null, new gxc.c("failed_param_invalid", bic.a("invalid degrees: ", intValue)), false, 10);
                return false;
            }
            int floorMod = Math.floorMod(qlc.K() + intValue, 360);
            this.i = floorMod;
            if (floorMod != qlc.K()) {
                return true;
            }
            kg8.c("RotateOperation", 3, new e(this));
            gxc.m(this, "result_failed", null, new gxc.c("failed_param_invalid", "same rotation: " + this.i), false, 10);
            return false;
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARNING: Removed duplicated region for block: B:169:0x01c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00cb A[Catch: Exception -> 0x0154, all -> 0x01a0, TryCatch #0 {all -> 0x01a0, blocks: (B:25:0x0091, B:27:0x009d, B:29:0x00a7, B:31:0x00b1, B:37:0x00c0, B:38:0x00c6, B:40:0x00cb, B:51:0x00e1, B:53:0x00ef, B:55:0x00f9, B:57:0x0104, B:60:0x0110, B:61:0x0122, B:63:0x012c, B:65:0x0132, B:66:0x014b, B:77:0x0165), top: B:165:0x0073 }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00d3  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x012c A[Catch: Exception -> 0x0154, all -> 0x01a0, TryCatch #0 {all -> 0x01a0, blocks: (B:25:0x0091, B:27:0x009d, B:29:0x00a7, B:31:0x00b1, B:37:0x00c0, B:38:0x00c6, B:40:0x00cb, B:51:0x00e1, B:53:0x00ef, B:55:0x00f9, B:57:0x0104, B:60:0x0110, B:61:0x0122, B:63:0x012c, B:65:0x0132, B:66:0x014b, B:77:0x0165), top: B:165:0x0073 }] */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x018d  */
    @Override // com.oplus.aiunit.vision.gxc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.Unit j() {
        /*
        // Method dump skipped, instructions count: 1122
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.x5j.j():java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
