package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever;
import java.io.FileDescriptor;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OriginalRetrieveMetadataParser.kt */
@SourceDebugExtension({"SMAP\nOriginalRetrieveMetadataParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OriginalRetrieveMetadataParser.kt\ncom/oplus/gallery/business_lib/model/data/metadata/OriginalRetrieveMetadataParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,80:1\n1855#2,2:81\n*S KotlinDebug\n*F\n+ 1 OriginalRetrieveMetadataParser.kt\ncom/oplus/gallery/business_lib/model/data/metadata/OriginalRetrieveMetadataParser\n*L\n57#1:81,2\n*E\n"})
/* loaded from: classes8.dex */
public final class vke extends mzc {

    /* renamed from: a  reason: collision with root package name */
    public final FileDescriptor f11306a;
    public final Pair<Long, Long> b;

    /* compiled from: OriginalRetrieveMetadataParser.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onParse, failed! e=";
        }
    }

    public vke(FileDescriptor fileDescriptor, Pair<Long, Long> pair) {
        Intrinsics.checkNotNullParameter(fileDescriptor, "fileDescriptor");
        this.f11306a = fileDescriptor;
        this.b = pair;
    }

    @Override // com.oplus.aiunit.vision.mzc
    public final List<Integer> a() {
        return CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 6, 8, 7, 4, 5});
    }

    @Override // com.oplus.aiunit.vision.mzc
    public final Map<Integer, Object> b(List<Integer> list) {
        Throwable th;
        IMediaMetadataRetriever iMediaMetadataRetriever;
        LinkedHashMap linkedHashMap;
        Exception e;
        IMediaMetadataRetriever create;
        Pair<Long, Long> pair;
        Integer num;
        Integer num2;
        Intrinsics.checkNotNullParameter(list, "metadataKeyList");
        if (list.isEmpty()) {
            return MapsKt.emptyMap();
        }
        try {
            linkedHashMap = new LinkedHashMap();
            iMediaMetadataRetriever = null;
            try {
                create = IMediaMetadataRetriever.Companion.create(IMediaMetadataRetriever.MediaMetadataRetrieverVendor.DEFAULT);
                pair = this.b;
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            if (pair == null) {
                create.setDataSource(this.f11306a);
            } else {
                create.setDataSource(this.f11306a, pair.getFirst().longValue(), pair.getSecond().longValue());
            }
            Size videoResolution = create.getVideoResolution();
            for (Number number : list) {
                switch (number.intValue()) {
                    case 1:
                        linkedHashMap.put(1, Integer.valueOf(create.getColorStandard()));
                        break;
                    case 2:
                        linkedHashMap.put(2, Integer.valueOf(create.getColorTransfer()));
                        break;
                    case 4:
                        if (videoResolution != null) {
                            num = Integer.valueOf(videoResolution.getWidth());
                        } else {
                            num = null;
                        }
                        linkedHashMap.put(4, num);
                        break;
                    case 5:
                        if (videoResolution != null) {
                            num2 = Integer.valueOf(videoResolution.getHeight());
                        } else {
                            num2 = null;
                        }
                        linkedHashMap.put(5, num2);
                        break;
                    case 6:
                        linkedHashMap.put(6, Float.valueOf(create.getFps()));
                        break;
                    case 7:
                        linkedHashMap.put(7, create.getCodecType());
                        break;
                    case 8:
                        linkedHashMap.put(8, Long.valueOf(create.getBitRate()));
                        break;
                }
            }
            create.release();
        } catch (Exception e3) {
            e = e3;
            iMediaMetadataRetriever = create;
            kg8.m("OriginalRetrieveMetadataParser", 3, e, a.INSTANCE);
            if (iMediaMetadataRetriever != null) {
                iMediaMetadataRetriever.release();
            }
            return linkedHashMap;
        } catch (Throwable th3) {
            th = th3;
            iMediaMetadataRetriever = create;
            if (iMediaMetadataRetriever != null) {
                iMediaMetadataRetriever.release();
            }
            throw th;
        }
        return linkedHashMap;
    }
}
