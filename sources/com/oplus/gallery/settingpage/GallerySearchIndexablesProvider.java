package com.oplus.gallery.settingpage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.MatrixCursor;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.iw4;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.vhe;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.settingslib.provider.OplusSearchIndexablesProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GallerySearchIndexablesProvider.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u000e2\u00020\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J!\u0010\b\u001a\u00020\u00072\u0010\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\n\u001a\u00020\u00072\u0010\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\tJ!\u0010\u000b\u001a\u00020\u00072\u0010\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/oplus/gallery/settingpage/GallerySearchIndexablesProvider;", "Lcom/oplus/settingslib/provider/OplusSearchIndexablesProvider;", "", "onCreate", "", "", "projection", "Landroid/database/Cursor;", "queryXmlResources", "([Ljava/lang/String;)Landroid/database/Cursor;", "queryRawData", "queryNonIndexableKeys", "<init>", "()V", "Companion", com.baidu.mapauto.auth.net.a.b, "b", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nGallerySearchIndexablesProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GallerySearchIndexablesProvider.kt\ncom/oplus/gallery/settingpage/GallerySearchIndexablesProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,255:1\n1855#2,2:256\n1855#2,2:258\n*S KotlinDebug\n*F\n+ 1 GallerySearchIndexablesProvider.kt\ncom/oplus/gallery/settingpage/GallerySearchIndexablesProvider\n*L\n62#1:256,2\n89#1:258,2\n*E\n"})
/* loaded from: classes10.dex */
public final class GallerySearchIndexablesProvider extends OplusSearchIndexablesProvider {
    private static final String ACTION_AUTOMATIC_CODING = "com.oplus.gallery.settingpage.automaticcoding";
    private static final String ACTION_PRIVACY_WATERMARK = "com.oplus.gallery.settingpage.privacywatermark";
    private static final String ACTION_SECURITY_SHARE = "com.oplus.gallery.settingpage.securityshare";
    public static final a Companion = new a();
    private static final String KEY_AUTOMATIC_CODING = "key_automatic_coding";
    private static final String KEY_PRIVACY_WATERMARK = "key_privacy_watermark";
    private static final String KEY_SECURITY_SHARE = "key_security_share";
    private static final String PREF_KEY_SECURITY_SHARE_SEND_ERASE_LOCATION = "pref_key_security_share_send_erase_location";
    private static final String PREF_KEY_SECURITY_SHARE_SEND_ERASE_TAKE_PHOTO = "pref_key_security_share_send_erase_take_photo";
    private static final String TAG = "GallerySearchIndexablesProvider";

    /* compiled from: GallerySearchIndexablesProvider.kt */
    /* loaded from: classes10.dex */
    public static final class a {
        public static String a(int i, Context context) {
            String str;
            Resources resources;
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            configuration.setLocale(Locale.US);
            Context createConfigurationContext = context.createConfigurationContext(configuration);
            if (createConfigurationContext == null || (resources = createConfigurationContext.getResources()) == null) {
                str = null;
            } else {
                str = resources.getString(i);
            }
            if (str != null) {
                return str;
            }
            kg8.i(GallerySearchIndexablesProvider.TAG, new d(i, createConfigurationContext), 2);
            return "";
        }

        public static String b(String... strArr) {
            return ArraysKt___ArraysKt.joinToString$default(strArr, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }

        public static b c(Context context, String str) {
            b bVar = new b(context);
            bVar.c = str;
            int hashCode = str.hashCode();
            if (hashCode != -584441856) {
                if (hashCode != 522580386) {
                    if (hashCode == 1663672103 && str.equals(GallerySearchIndexablesProvider.PREF_KEY_SECURITY_SHARE_SEND_ERASE_TAKE_PHOTO)) {
                        a aVar = GallerySearchIndexablesProvider.Companion;
                        int i = R$string.setting_keyword_erase_shooting_information;
                        String string = context.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        aVar.getClass();
                        bVar.i = b(string, a(i, context));
                        String string2 = context.getString(R$string.setting_privacy);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        String string3 = context.getString(R$string.setting_privacy_info_erasure);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        String string4 = context.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        bVar.j = d(string2, string3, string4);
                    }
                } else if (str.equals(GallerySearchIndexablesProvider.PREF_KEY_SECURITY_SHARE_SEND_ERASE_LOCATION)) {
                    a aVar2 = GallerySearchIndexablesProvider.Companion;
                    int i2 = R$string.setting_keyword_erase_location;
                    String string5 = context.getString(i2);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    aVar2.getClass();
                    bVar.i = b(string5, a(i2, context));
                    String string6 = context.getString(R$string.setting_privacy);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    String string7 = context.getString(R$string.setting_privacy_info_erasure);
                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                    String string8 = context.getString(i2);
                    Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                    bVar.j = d(string6, string7, string8);
                }
            } else if (str.equals(GallerySearchIndexablesProvider.KEY_SECURITY_SHARE)) {
                a aVar3 = GallerySearchIndexablesProvider.Companion;
                int i3 = R$string.setting_keyword_share_privately;
                String string9 = context.getString(i3);
                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                aVar3.getClass();
                String a2 = a(i3, context);
                String string10 = context.getString(R$string.setting_keyword_share_safely);
                Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                String a3 = a(i3, context);
                int i4 = R$string.setting_keyword_image_sharing_privacy_protection;
                String string11 = context.getString(i4);
                Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                String a4 = a(i4, context);
                int i5 = R$string.setting_privacy_info_erasure;
                String string12 = context.getString(i5);
                Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                bVar.i = b(string9, a2, string10, a3, string11, a4, string12, a(i5, context));
                String string13 = context.getString(R$string.setting_privacy);
                Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
                String string14 = context.getString(i5);
                Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
                String string15 = context.getString(i5);
                Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
                bVar.j = d(string13, string14, string15);
            }
            int i6 = R$string.setting_privacy_info_erasure;
            bVar.g = context.getString(i6);
            bVar.h = context.getString(i6);
            bVar.d = GallerySearchIndexablesProvider.ACTION_SECURITY_SHARE;
            bVar.e = context.getPackageName();
            bVar.f = SettingSecurityShareActivity.class.getName();
            return bVar;
        }

        public static String d(String... strArr) {
            return ArraysKt___ArraysKt.joinToString$default(strArr, Constants.DataMigration.SPLIT_TAG, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }
    }

    /* compiled from: GallerySearchIndexablesProvider.kt */
    /* loaded from: classes10.dex */
    public static final class b extends vhe {
        public String g;
        public String h;
        public String i;
        public String j;

        public b(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
        }
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        kg8.e(TAG, "onCreate", null);
        return true;
    }

    @Override // com.oplus.settingslib.provider.OplusSearchIndexablesProvider
    public Cursor queryNonIndexableKeys(String[] strArr) {
        kg8.e(TAG, "queryNonIndexableKeys", null);
        if (bq4.e("feature_is_support_system_setting_search", false, 6)) {
            return new MatrixCursor(iw4.b);
        }
        MatrixCursor matrixCursor = new MatrixCursor(iw4.c);
        Companion.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(KEY_SECURITY_SHARE);
        arrayList.add(PREF_KEY_SECURITY_SHARE_SEND_ERASE_LOCATION);
        arrayList.add(PREF_KEY_SECURITY_SHARE_SEND_ERASE_TAKE_PHOTO);
        arrayList.add(KEY_PRIVACY_WATERMARK);
        arrayList.add(KEY_AUTOMATIC_CODING);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            matrixCursor.addRow(new Object[]{(String) it.next()});
        }
        return matrixCursor;
    }

    @Override // com.oplus.settingslib.provider.OplusSearchIndexablesProvider
    public Cursor queryRawData(String[] strArr) {
        kg8.e(TAG, "queryRawData", null);
        boolean e = bq4.e("feature_is_support_system_setting_search", false, 6);
        String[] strArr2 = iw4.b;
        if (!e) {
            return new MatrixCursor(strArr2);
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr2);
        a aVar = Companion;
        Context context = getContext();
        aVar.getClass();
        ArrayList arrayList = new ArrayList();
        if (context != null) {
            arrayList.add(a.c(context, KEY_SECURITY_SHARE));
            arrayList.add(a.c(context, PREF_KEY_SECURITY_SHARE_SEND_ERASE_LOCATION));
            arrayList.add(a.c(context, PREF_KEY_SECURITY_SHARE_SEND_ERASE_TAKE_PHOTO));
            b bVar = new b(context);
            bVar.c = KEY_PRIVACY_WATERMARK;
            int i = R$string.setting_privacy_watermark;
            bVar.g = context.getString(i);
            bVar.h = context.getString(i);
            String string = context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            bVar.i = a.b(string, a.a(i, context));
            int i2 = R$string.setting_privacy;
            String string2 = context.getString(i2);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String string4 = context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            bVar.j = a.d(string2, string3, string4);
            bVar.d = ACTION_PRIVACY_WATERMARK;
            bVar.e = context.getPackageName();
            bVar.f = SettingPrivacyWatermarkInfoActivity.class.getName();
            arrayList.add(bVar);
            if (!bq4.e("is_product_light", false, 6)) {
                b bVar2 = new b(context);
                bVar2.c = KEY_AUTOMATIC_CODING;
                int i3 = R$string.setting_automatic_coding;
                bVar2.g = context.getString(i3);
                bVar2.h = context.getString(i3);
                int i4 = R$string.setting_keyword_one_click_coding;
                String string5 = context.getString(i4);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                String a2 = a.a(i4, context);
                int i5 = R$string.setting_keyword_picture_coding;
                String string6 = context.getString(i5);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                String a3 = a.a(i5, context);
                int i6 = R$string.setting_keyword_blurred_pictures;
                String string7 = context.getString(i6);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                String a4 = a.a(i6, context);
                String string8 = context.getString(i3);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                bVar2.i = a.b(string5, a2, string6, a3, string7, a4, string8, a.a(i3, context));
                String string9 = context.getString(i2);
                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                String string10 = context.getString(i3);
                Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                String string11 = context.getString(i3);
                Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                bVar2.j = a.d(string9, string10, string11);
                bVar2.d = ACTION_AUTOMATIC_CODING;
                bVar2.e = context.getPackageName();
                bVar2.f = SettingAutomaticCodingInfoActivity.class.getName();
                arrayList.add(bVar2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            b bVar3 = (b) it.next();
            Object[] objArr = new Object[16];
            bVar3.getClass();
            objArr[0] = 0;
            objArr[1] = bVar3.g;
            objArr[2] = bVar3.h;
            objArr[5] = bVar3.i;
            objArr[6] = bVar3.j;
            objArr[7] = null;
            objArr[8] = 0;
            objArr[9] = bVar3.d;
            objArr[10] = bVar3.e;
            objArr[11] = bVar3.f;
            objArr[12] = bVar3.c;
            matrixCursor.addRow(objArr);
        }
        return matrixCursor;
    }

    @Override // com.oplus.settingslib.provider.OplusSearchIndexablesProvider
    public Cursor queryXmlResources(String[] strArr) {
        return new MatrixCursor(iw4.f5653a);
    }
}
