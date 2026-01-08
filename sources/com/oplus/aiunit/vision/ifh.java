package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.backup.sdk.common.utils.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: PoiConfigFileParser.kt */
@SourceDebugExtension({"SMAP\nPoiConfigFileParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PoiConfigFileParser.kt\ncom/oplus/gallery/business_lib/model/data/location/utils/PoiConfigFileParser\n+ 2 ReadWrite.kt\nkotlin/io/TextStreamsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 FileReadWrite.kt\nkotlin/io/FilesKt__FileReadWriteKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,173:1\n52#2:174\n1#3:175\n1#3:178\n1#3:182\n230#4,2:176\n766#5:179\n857#5,2:180\n*S KotlinDebug\n*F\n+ 1 PoiConfigFileParser.kt\ncom/oplus/gallery/business_lib/model/data/location/utils/PoiConfigFileParser\n*L\n57#1:174\n57#1:175\n76#1:178\n76#1:176,2\n119#1:179\n119#1:180,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ifh {

    /* renamed from: a  reason: collision with root package name */
    public final List<File> f5474a;
    public final HashMap<Double, List<mgh>> b = new HashMap<>();

    /* compiled from: PoiConfigFileParser.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ List<String> $parts;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<String> list) {
            super(0);
            this.$parts = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("parseFiledForLineString. parts size error. size: ");
            nd5.a(this.$parts, sb, " <= 8, ");
            sb.append(this.$parts);
            return sb.toString();
        }
    }

    public ifh(List list, Context context) {
        BufferedReader bufferedReader;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "files");
        this.f5474a = list;
        if (list.isEmpty()) {
            try {
                long currentTimeMillis = System.currentTimeMillis();
                InputStream open = context.getAssets().open("addressDict.txt");
                Intrinsics.checkNotNullExpressionValue(open, "open(...)");
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(open));
                a(SequencesKt.toList(SequencesKt.filterNot(TextStreamsKt.lineSequence(bufferedReader2), jfh.INSTANCE)));
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedReader2, null);
                kg8.c("PoiConfigFileParser", 3, new kfh(currentTimeMillis, this));
            } catch (IOException e) {
                kg8.s("PoiConfigFileParser", 3, null, new lfh(e), 4);
            }
        } else {
            try {
                long currentTimeMillis2 = System.currentTimeMillis();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream((File) it.next()), Charsets.UTF_8);
                    if (inputStreamReader instanceof BufferedReader) {
                        bufferedReader = (BufferedReader) inputStreamReader;
                    } else {
                        bufferedReader = new BufferedReader(inputStreamReader, 8192);
                    }
                    a(SequencesKt.toList(SequencesKt.filterNot(TextStreamsKt.lineSequence(bufferedReader), ffh.INSTANCE)));
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedReader, null);
                }
                kg8.c("PoiConfigFileParser", 3, new gfh(currentTimeMillis2, this));
            } catch (IOException e2) {
                kg8.s("PoiConfigFileParser", 3, null, new hfh(e2), 4);
            }
        }
    }

    public final void a(List<String> list) {
        ArrayList arrayList;
        boolean z;
        for (String str : list) {
            List list2 = StringsKt__StringsKt.split$default(str, new String[]{Constants.DataMigration.SPLIT_TAG}, false, 0, 6, (Object) null);
            if (list2.size() <= 8) {
                kg8.H("PoiConfigFileParser", 3, new a(list2));
            } else {
                List list3 = StringsKt__StringsKt.split$default((CharSequence) list2.get(2), new String[]{","}, false, 0, 6, (Object) null);
                if (list3.size() == 2) {
                    Double doubleOrNull = StringsKt.toDoubleOrNull(StringsKt.trim((CharSequence) ((String) list3.get(0))).toString());
                    Double doubleOrNull2 = StringsKt.toDoubleOrNull(StringsKt.trim((CharSequence) ((String) list3.get(1))).toString());
                    if (doubleOrNull != null && doubleOrNull2 != null) {
                        long a2 = jyb.a(doubleOrNull.doubleValue(), doubleOrNull2.doubleValue());
                        ArrayList arrayList2 = new ArrayList();
                        double doubleValue = doubleOrNull.doubleValue();
                        double doubleValue2 = doubleOrNull2.doubleValue();
                        String obj = StringsKt.trim((CharSequence) ((String) list2.get(0))).toString();
                        String obj2 = StringsKt.trim((CharSequence) ((String) list2.get(0))).toString();
                        int parseInt = Integer.parseInt(StringsKt.trim((CharSequence) ((String) list2.get(7))).toString());
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj3 : StringsKt__StringsKt.split$default((CharSequence) list2.get(1), new String[]{","}, false, 0, 6, (Object) null)) {
                            if (((String) obj3).length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                arrayList3.add(obj3);
                            }
                        }
                        if (arrayList3.isEmpty()) {
                            arrayList = null;
                        } else {
                            arrayList = arrayList3;
                        }
                        arrayList2.add(new mgh(a2, doubleValue, doubleValue2, obj, obj2, parseInt, a2, arrayList, StringsKt.trim((CharSequence) ((String) list2.get(3))).toString(), StringsKt.trim((CharSequence) ((String) list2.get(4))).toString(), StringsKt.trim((CharSequence) ((String) list2.get(5))).toString(), Intrinsics.areEqual(StringsKt.trim((CharSequence) ((String) list2.get(8))).toString(), "1"), Integer.parseInt(StringsKt.trim((CharSequence) ((String) list2.get(6))).toString())));
                        this.b.put(Double.valueOf((double) a2), arrayList2);
                    }
                }
            }
        }
    }
}
