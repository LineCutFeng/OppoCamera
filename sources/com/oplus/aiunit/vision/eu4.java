package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.filter.DataFilterType$DataFilterProperty;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ConvertDataFilterManager.kt */
@SourceDebugExtension({"SMAP\nConvertDataFilterManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConvertDataFilterManager.kt\ncom/oplus/gallery/business_lib/model/data/filter/ConvertDataFilterManager\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,56:1\n215#2,2:57\n*S KotlinDebug\n*F\n+ 1 ConvertDataFilterManager.kt\ncom/oplus/gallery/business_lib/model/data/filter/ConvertDataFilterManager\n*L\n36#1:57,2\n*E\n"})
/* loaded from: classes8.dex */
public final class eu4 {

    /* compiled from: ConvertDataFilterManager.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f3849a;

        static {
            int[] iArr = new int[DataFilterType$DataFilterProperty.values().length];
            try {
                iArr[DataFilterType$DataFilterProperty.INNATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DataFilterType$DataFilterProperty.MEDIA_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DataFilterType$DataFilterProperty.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f3849a = iArr;
        }
    }

    @JvmStatic
    public static final String a(HashMap hashMap) {
        Iterator it;
        String str;
        boolean z;
        int i;
        int i2;
        Iterator it2;
        Iterator it3;
        int i3;
        Intrinsics.checkNotNullParameter(hashMap, "map");
        if (hashMap.isEmpty()) {
            return "";
        }
        StringBuilder a2 = wdo.a("(");
        Iterator it4 = hashMap.entrySet().iterator();
        while (it4.hasNext()) {
            Map.Entry entry = (Map.Entry) it4.next();
            Set<Number> set = (Set) entry.getValue();
            int i4 = a.f3849a[((DataFilterType$DataFilterProperty) entry.getKey()).ordinal()];
            int i5 = 3;
            int i6 = 2;
            int i7 = 1;
            if (i4 == 1) {
                it = it4;
                z = false;
                Intrinsics.checkNotNullParameter(set, "valueSet");
                StringBuilder sb = new StringBuilder();
                int i8 = 0;
                for (Number number : set) {
                    int intValue = number.intValue();
                    if (intValue == 2) {
                        i = i8 + 1;
                        Intrinsics.checkNotNullParameter(sb, "builder");
                        if (i8 > 0) {
                            sb.append(" OR ");
                        }
                        sb.append("local_media.media_type = 1");
                    } else if (intValue == 3) {
                        i = i8 + 1;
                        Intrinsics.checkNotNullParameter(sb, "builder");
                        if (i8 > 0) {
                            sb.append(" OR ");
                        }
                        sb.append("local_media.media_type = 3");
                    }
                    i8 = i;
                }
                str = sb.toString();
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            } else if (i4 == 2) {
                it = it4;
                z = false;
                Intrinsics.checkNotNullParameter(set, "valueSet");
                StringBuilder sb2 = new StringBuilder();
                int i9 = 0;
                for (Number number2 : set) {
                    int intValue2 = number2.intValue();
                    if (intValue2 == 1) {
                        i2 = i9 + 1;
                        Intrinsics.checkNotNullParameter(sb2, "builder");
                        if (i9 > 0) {
                            sb2.append(" OR ");
                        }
                        sb2.append("local_media.media_type = 1");
                    } else if (intValue2 == 2) {
                        i2 = i9 + 1;
                        Intrinsics.checkNotNullParameter(sb2, "builder");
                        if (i9 > 0) {
                            sb2.append(" OR ");
                        }
                        sb2.append("local_media.media_type = 3");
                    }
                    i9 = i2;
                }
                str = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            } else if (i4 == 3) {
                Intrinsics.checkNotNullParameter(set, "valueSet");
                StringBuilder sb3 = new StringBuilder();
                Iterator it5 = set.iterator();
                int i10 = 0;
                while (it5.hasNext()) {
                    int intValue3 = ((Number) it5.next()).intValue();
                    if (intValue3 == i7) {
                        it2 = it4;
                        it3 = it5;
                        i3 = i10 + 1;
                        Intrinsics.checkNotNullParameter(sb3, "builder");
                        if (i10 > 0) {
                            sb3.append(" AND ");
                        }
                        sb3.append("local_media.is_favorite = 1");
                    } else if (intValue3 == i6) {
                        it2 = it4;
                        it3 = it5;
                        i3 = i10 + 1;
                        Intrinsics.checkNotNullParameter(sb3, "builder");
                        if (i10 > 0) {
                            sb3.append(" AND ");
                        }
                        sb3.append("((local_media.media_type = 1) AND (mime_type = \"image/jpeg\")) AND (tagflags & 8388608 = 8388608)");
                    } else if (intValue3 == i5) {
                        it2 = it4;
                        it3 = it5;
                        i3 = i10 + 1;
                        Intrinsics.checkNotNullParameter(sb3, "builder");
                        if (i10 > 0) {
                            sb3.append(" AND ");
                        }
                        sb3.append("local_media._data IN ( SELECT edit_info._data FROM edit_info)");
                    } else if (intValue3 == 4) {
                        int i11 = i10 + 1;
                        Intrinsics.checkNotNullParameter(sb3, "builder");
                        if (i10 > 0) {
                            sb3.append(" AND ");
                        }
                        StringBuilder sb4 = new StringBuilder("bucket_id IN (");
                        String[] a3 = OplusEnvironment.a();
                        Intrinsics.checkNotNullExpressionValue(a3, "getAvailableRootPaths(...)");
                        StringBuilder sb5 = new StringBuilder();
                        StringBuilder sb6 = new StringBuilder();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add("/DCIM/Screenshots");
                        arrayList.add("/Pictures/Screenshots");
                        Iterator it6 = arrayList.iterator();
                        while (true) {
                            it2 = it4;
                            if (!it6.hasNext()) {
                                break;
                            }
                            String str2 = (String) it6.next();
                            int length = a3.length;
                            int i12 = 0;
                            while (i12 < length) {
                                String str3 = a3[i12];
                                sb5.setLength(0);
                                sb5.append(str3);
                                sb5.append(str2);
                                String sb7 = sb5.toString();
                                Intrinsics.checkNotNullExpressionValue(sb7, "toString(...)");
                                sb6.append(com.oplus.gallery.standard_lib.file.utils.a.e(sb7));
                                sb6.append(",");
                                i12++;
                                length = length;
                                a3 = a3;
                            }
                            it4 = it2;
                            it5 = it5;
                            i11 = i11;
                        }
                        it3 = it5;
                        boolean z2 = false;
                        if (sb6.length() > 0) {
                            z2 = true;
                        }
                        if (z2 && sb6.lastIndexOf(",") == sb6.length() - 1) {
                            sb6.deleteCharAt(sb6.length() - 1);
                        }
                        String sb8 = sb6.toString();
                        Intrinsics.checkNotNullExpressionValue(sb8, "toString(...)");
                        sb4.append(sb8);
                        sb4.append(')');
                        sb3.append(sb4.toString());
                        i10 = i11;
                        i5 = 3;
                        i6 = 2;
                        i7 = 1;
                        it4 = it2;
                        it5 = it3;
                    }
                    i10 = i3;
                    i5 = 3;
                    i6 = 2;
                    i7 = 1;
                    it4 = it2;
                    it5 = it3;
                }
                it = it4;
                z = false;
                str = sb3.toString();
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            } else {
                throw new NoWhenBranchMatchedException();
            }
            if (str.length() > 0) {
                z = true;
            }
            if (z) {
                if (a2.length() > 1) {
                    a2.append(" AND ");
                }
                mu4.c(a2, "(", str, ")");
            }
            it4 = it;
        }
        return uyj.a(a2, ")", "toString(...)");
    }
}
