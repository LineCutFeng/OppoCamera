package com.oplus.aiunit.vision;

import androidx.profileinstaller.ProfileVerifier;
import com.google.android.material.internal.ViewUtils;
import com.oplus.tbl.exoplayer2.extractor.ts.PsExtractor;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: AndesAlbumUtil.kt */
@SourceDebugExtension({"SMAP\nAndesAlbumUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndesAlbumUtil.kt\ncom/oplus/andes/photos/kit/utils/AndesAlbumUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,233:1\n1549#2:234\n1620#2,3:235\n2661#2,7:238\n*S KotlinDebug\n*F\n+ 1 AndesAlbumUtil.kt\ncom/oplus/andes/photos/kit/utils/AndesAlbumUtil\n*L\n205#1:234\n205#1:235,3\n206#1:238,7\n*E\n"})
/* loaded from: classes7.dex */
public final class lt0 {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<? extends Object, String> f6907a = MapsKt.mapOf(TuplesKt.to('%', "/%"), TuplesKt.to("_", "/_"));

    @JvmStatic
    public static final int a(int i) {
        if (i == 1 || i == 2 || i == 3) {
            return 1;
        }
        if (i == 10) {
            return 2;
        }
        if (i == 11 || i == 15) {
            return 1;
        }
        if (i != 16) {
            switch (i) {
                case 5:
                case ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE:
                    return 1;
                case 32:
                case 48:
                case 64:
                case 80:
                case 112:
                case 128:
                case 176:
                case 192:
                case PsExtractor.VIDEO_STREAM_MASK:
                    break;
                case 144:
                    return 5;
                case 160:
                    return 7;
                case 256:
                case 512:
                case ViewUtils.EDGE_TO_EDGE_FLAGS:
                case 1024:
                case VideoUtils.VIDEO_RESOLUTION_1280:
                case 1536:
                case 1792:
                case 3840:
                    return 3;
                case 4096:
                case 8192:
                    return 4;
                default:
                    return 0;
            }
        }
        return 6;
    }

    @JvmStatic
    public static final int b(int i) {
        if (i == 32) {
            return 2;
        }
        if (i == 64) {
            return 4;
        }
        if (i == 80) {
            return 5;
        }
        if (i != 128) {
            return 0;
        }
        return 8;
    }

    @JvmStatic
    public static final String c(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "rawStr");
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return str;
        }
        List<Character> list = StringsKt.toList(str);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (Character ch : list) {
            char charValue = ch.charValue();
            String str2 = f6907a.get(Character.valueOf(charValue));
            if (str2 == null) {
                str2 = String.valueOf(charValue);
            }
            arrayList.add(str2);
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            while (it.hasNext()) {
                next = eq.a((String) next, (String) it.next());
            }
            return (String) next;
        }
        throw new UnsupportedOperationException("Empty collection can't be reduced.");
    }

    @JvmStatic
    public static final boolean d(int i) {
        if (i == 32 || i == 64 || i == 80 || i == 128) {
            return true;
        }
        return false;
    }
}
