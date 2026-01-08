package com.oplus.aiunit.vision;

import android.content.Context;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.gallery.framework.abilities.privacy.FeedBackRequestDataType;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PrivacyPersonalInfoHelper.kt */
@SourceDebugExtension({"SMAP\nPrivacyPersonalInfoHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivacyPersonalInfoHelper.kt\ncom/oplus/gallery/framework/abilities/privacy/PrivacyPersonalInfoHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,429:1\n1#2:430\n1054#3:431\n1549#3:432\n1620#3,3:433\n1054#3:436\n1549#3:437\n1620#3,3:438\n*S KotlinDebug\n*F\n+ 1 PrivacyPersonalInfoHelper.kt\ncom/oplus/gallery/framework/abilities/privacy/PrivacyPersonalInfoHelper\n*L\n223#1:431\n223#1:432\n223#1:433,3\n330#1:436\n331#1:437\n331#1:438,3\n*E\n"})
/* loaded from: classes9.dex */
public final class lxh {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<String, String> f6957a = MapsKt.mapOf(TuplesKt.to("pref_key_expressage_tel_number", "tel_number"), TuplesKt.to("pref_key_name", "name"), TuplesKt.to("pref_key_face", "facial_contour"), TuplesKt.to("pref_key_location", "location"), TuplesKt.to("pref_key_device_identify_code", "duid"), TuplesKt.to("pref_key_device_brand", "device_brand"), TuplesKt.to("pref_key_device_os_version", "os_version"), TuplesKt.to("pref_key_phone_type", RequestData.TYPE_MODEL), TuplesKt.to("pref_key_device_type", "device_type"), TuplesKt.to("pref_key_device_rom_version", "rom_version"), TuplesKt.to("pref_key_device_app_version", "app_version"), TuplesKt.to("pref_key_device_operator_information", "operator_information"), TuplesKt.to("pref_key_device_language_and_regional_settings", "language_and_regional_settings"), TuplesKt.to("pref_key_token", "token"), TuplesKt.to("pref_key_udid", "udid"), TuplesKt.to("pref_key_oaid", "oaid"), TuplesKt.to("pref_key_aaid", "aaid"), TuplesKt.to("pref_key_text", "picture_text"), TuplesKt.to("pref_key_file", "picture_file"), TuplesKt.to("pref_key_error_log_report", "error_log_report"), TuplesKt.to("pref_key_buried_information", "buried_information"), TuplesKt.to("pref_key_feedback_context_attachment", "feedback_context_attachment"));
    public static final Map<FeedBackRequestDataType, String> b = MapsKt.mapOf(TuplesKt.to(FeedBackRequestDataType.OPENID, "duid"), TuplesKt.to(FeedBackRequestDataType.BRAND, "device_brand"), TuplesKt.to(FeedBackRequestDataType.MODEL, RequestData.TYPE_MODEL), TuplesKt.to(FeedBackRequestDataType.OS, "os_version"), TuplesKt.to(FeedBackRequestDataType.CONTACT, "tel_number"), TuplesKt.to(FeedBackRequestDataType.LOG, "error_log_report"), TuplesKt.to(FeedBackRequestDataType.STATISTICS, "buried_information"), TuplesKt.to(FeedBackRequestDataType.FEEDBACK, "feedback_context_attachment"));

    public static String a(int i) {
        if (i == 0) {
            return uam.p(7);
        }
        if (i == 1) {
            return uam.q(1);
        }
        if (i == 2) {
            return uam.q(3);
        }
        if (i != 3) {
            return null;
        }
        return uam.r();
    }

    public static ArrayList b(Context context, List list) {
        Locale locale;
        if (context == null) {
            return null;
        }
        List<h3f> sortedWith = CollectionsKt.sortedWith(list, new hxh());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sortedWith, 10));
        for (h3f h3f : sortedWith) {
            long j = h3f.f;
            if (xxb.f(context)) {
                locale = Locale.getDefault();
                Intrinsics.checkNotNull(locale);
            } else {
                locale = Locale.ENGLISH;
                Intrinsics.checkNotNull(locale);
            }
            String o = uam.o(j, locale);
            String valueOf = String.valueOf(h3f.f4902a);
            String str = h3f.d;
            if (str == null) {
                str = "";
            }
            Intrinsics.checkNotNull(o);
            arrayList.add(new uwh(valueOf, o, str));
        }
        return arrayList;
    }

    @JvmStatic
    public static final void c(FeedBackRequestDataType feedBackRequestDataType) {
        Intrinsics.checkNotNullParameter(feedBackRequestDataType, "feedBackRequestDataType");
        String str = b.get(feedBackRequestDataType);
        if (str != null) {
            nxh.d(str);
        }
    }
}
