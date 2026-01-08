package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.GsonBuilder;
import com.oplus.andes.photos.kit.monitor.DumpStage;
import com.oplus.backup.sdk.common.utils.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AutoTestDump.kt */
@SourceDebugExtension({"SMAP\nAutoTestDump.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoTestDump.kt\ncom/oplus/andes/photos/kit/monitor/AutoTestDump\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,148:1\n372#2,7:149\n372#2,7:164\n1549#3:156\n1620#3,3:157\n1549#3:160\n1620#3,3:161\n1549#3:171\n1620#3,3:172\n1549#3:175\n1620#3,3:176\n*S KotlinDebug\n*F\n+ 1 AutoTestDump.kt\ncom/oplus/andes/photos/kit/monitor/AutoTestDump\n*L\n83#1:149,7\n117#1:164,7\n87#1:156\n87#1:157,3\n103#1:160\n103#1:161,3\n121#1:171\n121#1:172,3\n122#1:175\n122#1:176,3\n*E\n"})
/* loaded from: classes7.dex */
public final class ng1 {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f7584a = 0;

    /* compiled from: AutoTestDump.kt */
    /* loaded from: classes7.dex */
    public static final class a implements ExclusionStrategy {
        @Override // com.google.gson.ExclusionStrategy
        public final boolean shouldSkipClass(Class<?> cls) {
            return false;
        }

        @Override // com.google.gson.ExclusionStrategy
        public final boolean shouldSkipField(FieldAttributes fieldAttributes) {
            Intrinsics.checkNotNullParameter(fieldAttributes, "f");
            if (Intrinsics.areEqual(fieldAttributes.getName(), "queryParseData") || Intrinsics.areEqual(fieldAttributes.getName(), "metaInfoLookUpTable")) {
                return true;
            }
            return false;
        }
    }

    static {
        new LinkedHashMap();
        new GsonBuilder().setExclusionStrategies(new a()).create();
    }

    @JvmStatic
    public static final void a(String str, String str2, List<xt0> list) {
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(str2, Constants.MessagerConstants.ARGS_KEY);
        Intrinsics.checkNotNullParameter(list, "medias");
    }

    public static void b(DumpStage dumpStage, String str, String str2, Function0 function0) {
        Intrinsics.checkNotNullParameter(dumpStage, "stage");
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(str2, Constants.MessagerConstants.ARGS_KEY);
        Intrinsics.checkNotNullParameter(function0, "block");
        function0.invoke();
    }
}
