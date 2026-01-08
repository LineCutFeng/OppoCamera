package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.eraser.client.SegmentationClient;
import com.oplus.aiunit.eraser.data.SegmentData;
import com.oplus.aiunit.eraser.data.SegmentTags;
import com.oplus.aiunit.eraser.data.SegmentationResult;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.track.EditExceptionType;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PanoramicSegmentationClient.kt */
@SourceDebugExtension({"SMAP\nPanoramicSegmentationClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PanoramicSegmentationClient.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/PanoramicSegmentationClient\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,190:1\n1559#2:191\n1590#2,3:192\n1593#2:196\n1#3:195\n*S KotlinDebug\n*F\n+ 1 PanoramicSegmentationClient.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/PanoramicSegmentationClient\n*L\n133#1:191\n133#1:192,3\n133#1:196\n*E\n"})
/* loaded from: classes10.dex */
public final class pre {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8634a;
    public final SegmentationClient b;

    /* compiled from: PanoramicSegmentationClient.kt */
    /* loaded from: classes10.dex */
    public static final class a {
        public static final boolean a(SegmentationResult segmentationResult) {
            if ((segmentationResult.getSpecificCode() == 3000603 && segmentationResult.getBitmap() == null) || segmentationResult.getSpecificCode() == ErrorCode.kErrorOperationNoPerm.value()) {
                return true;
            }
            return false;
        }
    }

    static {
        new a();
    }

    public pre(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f8634a = context;
        this.b = new SegmentationClient(context);
    }

    public static sqj a(SegmentationResult segmentationResult) {
        SegmentData data;
        SegmentTags tags;
        List<String> en;
        SegmentData data2;
        List<Integer> ids;
        yqj yqj;
        Bitmap bitmap = segmentationResult.getBitmap();
        if (bitmap == null || (data = segmentationResult.getData()) == null || (tags = data.getTags()) == null || (en = tags.getEn()) == null || (data2 = segmentationResult.getData()) == null || (ids = data2.getIds()) == null) {
            return null;
        }
        byte[] t = a42.t(bitmap);
        int[] d = k17.d(t, en.size());
        List<Integer> list = ids;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Integer num = (Integer) obj;
            String str = en.get(i);
            if (str != null) {
                Intrinsics.checkNotNull(str);
                Intrinsics.checkNotNull(num);
                yqj = new yqj(d[num.intValue()], num.intValue(), str);
            } else {
                yqj = null;
            }
            arrayList.add(yqj);
            i = i2;
        }
        List list2 = CollectionsKt.toList(CollectionsKt.filterNotNull(arrayList));
        kg8.e("PanoramicSegmentationClient", "[parseMask] layers:" + list2, null);
        return new sqj(bitmap, t, new zqj(list2, segmentationResult.getData()));
    }

    public static void b(SegmentationResult segmentationResult) {
        qlc qlc;
        qlc qlc2;
        String str = "";
        if (segmentationResult.getSpecificCode() > 0) {
            int ordinal = EditExceptionType.CLOUD_EXCEPTION.ordinal();
            int specificCode = segmentationResult.getSpecificCode();
            String msg = segmentationResult.getMsg();
            if (y37.c != -1 && (qlc2 = y37.f12385a) != null) {
                if (msg != null) {
                    str = msg;
                }
                sh6.a(ordinal, specificCode, str, R$id.strategy_ai_eliminate, qlc2);
            }
        } else if (segmentationResult.getCode() > 0) {
            int ordinal2 = EditExceptionType.AIUNIT_EXCEPTION.ordinal();
            int code = segmentationResult.getCode();
            String msg2 = segmentationResult.getMsg();
            if (y37.c != -1 && (qlc = y37.f12385a) != null) {
                if (msg2 != null) {
                    str = msg2;
                }
                sh6.a(ordinal2, code, str, R$id.strategy_ai_eliminate, qlc);
            }
        }
    }
}
