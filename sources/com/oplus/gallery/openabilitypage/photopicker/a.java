package com.oplus.gallery.openabilitypage.photopicker;

import android.os.Bundle;
import androidx.annotation.RequiresExtension;
import com.oplus.aiunit.vision.kg8;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudProviderQueryExtra.kt */
/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public String f14305a;
    public String[] b;
    public final long c;
    public int d;
    public final List<String> e;
    public final List<String> f;
    public final String g;
    public final int h;

    /* compiled from: CloudProviderQueryExtra.kt */
    /* renamed from: com.oplus.gallery.openabilitypage.photopicker.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0831a {

        /* compiled from: CloudProviderQueryExtra.kt */
        /* renamed from: com.oplus.gallery.openabilitypage.photopicker.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0832a extends Lambda implements Function0<String> {
            final /* synthetic */ int $albumGroupId;
            final /* synthetic */ int $filterType;
            final /* synthetic */ String[] $mimeTypes;
            final /* synthetic */ int $pageSize;
            final /* synthetic */ String $pageToken;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0832a(int i, int i2, String str, int i3, String[] strArr) {
                super(0);
                this.$filterType = i;
                this.$albumGroupId = i2;
                this.$pageToken = str;
                this.$pageSize = i3;
                this.$mimeTypes = strArr;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[fromCloudMediaBundle] filterType:" + this.$filterType + ", albumGroupId: " + this.$albumGroupId + ", pageToken:" + this.$pageToken + ", pageSize:" + this.$pageSize + ", mimeTypes: " + this.$mimeTypes;
            }
        }

        @RequiresExtension(extension = 30, version = 8)
        public static a a(Bundle bundle) {
            if (bundle == null) {
                return new a(null, null, -1, -1, null, null, null, -1);
            }
            String string = bundle.getString("android.provider.extra.ALBUM_ID", null);
            String[] stringArray = bundle.getStringArray("android.intent.extra.MIME_TYPES");
            bundle.getLong("android.provider.extra.EXTRA_SIZE_LIMIT_BYTES", -1);
            long j = bundle.getLong("android.provider.extra.SYNC_GENERATION", -1);
            int i = bundle.getInt("filter_type");
            int i2 = bundle.getInt("album_group_id");
            bundle.getLong("android:query-date-taken-before-ms", Long.MIN_VALUE);
            bundle.getInt("android:query-row-id", -1);
            String string2 = bundle.getString("android.provider.extra.PAGE_TOKEN", null);
            int i3 = bundle.getInt("android.provider.extra.PAGE_SIZE", -1);
            bundle.getBoolean("android:query-should-screen-selection-uris");
            ArrayList<String> stringArrayList = bundle.getStringArrayList("android:query-local-id-selection");
            ArrayList<String> stringArrayList2 = bundle.getStringArrayList("android:query-cloud-id-selection");
            kg8.c("PhotoPicker.CloudProviderQueryExtra", 3, new C0832a(i, i2, string2, i3, stringArray));
            return new a(string, stringArray, j, i3, stringArrayList, stringArrayList2, string2, i2);
        }
    }

    public a(String str, String[] strArr, long j, int i, List list, List list2, String str2, int i2) {
        this.f14305a = str;
        this.b = strArr;
        this.c = j;
        this.d = i;
        this.e = list;
        this.f = list2;
        this.g = str2;
        this.h = i2;
    }
}
